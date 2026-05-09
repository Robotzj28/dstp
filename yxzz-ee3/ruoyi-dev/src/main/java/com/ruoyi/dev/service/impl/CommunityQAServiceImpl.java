package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.mapper.CommunityQAMapper;
import com.ruoyi.dev.service.ICommunityQAService;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CommunityQAServiceImpl implements ICommunityQAService {

    @Autowired(required = false)
    private CommunityQAMapper qaMapper;

    @Override
    public List<Map<String, Object>> listQuestions(Map<String, Object> query) {
        List<Map<String, Object>> list;
        if (qaMapper != null) {
            try {
                list = qaMapper.selectQuestions(query);
                list = normalizeQuestionRows(list);
            } catch (Exception ignore) { list = sampleQuestions(); }
        } else {
            list = sampleQuestions();
        }

        String keyword = toString(query.get("keyword"));
        String status = toString(query.get("status"));
        String domain = toString(query.get("domain"));
        String sortBy = toString(query.get("sortBy"));
        Integer rewardMin = toInt(query.get("rewardMin"));
        Integer rewardMax = toInt(query.get("rewardMax"));
        String dateFrom = toString(query.get("dateFrom"));
        String dateTo = toString(query.get("dateTo"));
        if (keyword != null && !keyword.isEmpty()) {
            String k = keyword.toLowerCase();
            list = list.stream().filter(q -> toString(q.get("title")).toLowerCase().contains(k) || toString(q.get("description")).toLowerCase().contains(k)).collect(Collectors.toList());
        }
        if (status != null && !status.isEmpty()) {
            list = list.stream().filter(q -> status.equals(q.get("status"))).collect(Collectors.toList());
        }
        if (domain != null && !domain.isEmpty()) {
            list = list.stream().filter(q -> {
                Object tags = q.get("tags");
                if (tags instanceof List) {
                    return ((List<?>) tags).stream().anyMatch(t -> String.valueOf(t).toLowerCase().contains(domain.toLowerCase()));
                }
                return false;
            }).collect(Collectors.toList());
        }
        if (rewardMin != null) list = list.stream().filter(q -> toInt(q.get("reward")) == null || toInt(q.get("reward")) >= rewardMin).collect(Collectors.toList());
        if (rewardMax != null) list = list.stream().filter(q -> toInt(q.get("reward")) == null || toInt(q.get("reward")) <= rewardMax).collect(Collectors.toList());
        if (dateFrom != null || dateTo != null) {
            list = list.stream().filter(q -> {
                String d = toString(q.get("publishTime"));
                return d != null && betweenDate(d, dateFrom, dateTo);
            }).collect(Collectors.toList());
        }
        if ("latest".equals(sortBy)) list.sort((a, b) -> compareDate(toString(b.get("publishTime")), toString(a.get("publishTime"))));
        else if ("reward".equals(sortBy)) list.sort((a, b) -> Integer.compare(toInt(b.get("reward")), toInt(a.get("reward"))));
        else if ("follow".equals(sortBy)) list.sort((a, b) -> Integer.compare(toInt(b.get("followCount")), toInt(a.get("followCount"))));
        else if ("view".equals(sortBy)) list.sort((a, b) -> Integer.compare(toInt(b.get("viewCount")), toInt(a.get("viewCount"))));
        return list;
    }

    @Override
    public Map<String, Object> getQuestionDetail(Long id) {
        if (qaMapper != null) {
            try {
                Map<String, Object> r = qaMapper.selectQuestionDetail(id);
                if (r != null && !r.isEmpty()) return normalizeQuestionDetail(r);
            } catch (Exception ignore) {}
        }
        return sampleDetail(id);
    }

    @Override
    public List<Map<String, Object>> listAnswers(Long questionId, Map<String, Object> query) {
        List<Map<String, Object>> list;
        if (qaMapper != null) {
            try {
                list = qaMapper.selectAnswers(questionId, query);
                list = normalizeAnswerRows(list);
            } catch (Exception ignore) { list = sampleAnswers(questionId); }
        } else {
            list = sampleAnswers(questionId);
        }

        String sortBy = toString(query.get("sortBy"));
        if ("time".equals(sortBy)) list.sort((a, b) -> compareDate(toString(b.get("createdAt")), toString(a.get("createdAt"))));
        else if ("likes".equals(sortBy)) list.sort((a, b) -> Integer.compare(toInt(b.get("upvotes")) - toInt(b.get("downvotes")), toInt(a.get("upvotes")) - toInt(a.get("downvotes"))));
        else list.sort((a, b) -> {
            boolean ab = Boolean.TRUE.equals(a.get("isBest"));
            boolean bb = Boolean.TRUE.equals(b.get("isBest"));
            if (ab && !bb) return -1;
            if (!ab && bb) return 1;
            return Integer.compare(toInt(b.get("upvotes")) - toInt(b.get("downvotes")), toInt(a.get("upvotes")) - toInt(a.get("downvotes")));
        });
        return list;
    }

    @Override
    public Long createQuestion(Map<String, Object> body) {
        String title = toString(body.get("title"));
        String description = toString(body.get("description"));
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("标题不能为空");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("问题详情不能为空");
        }
        Long uid = SecurityUtils.getUserId();
        if (uid == null || uid <= 0) {
            throw new IllegalStateException("用户未登录或登录状态无效");
        }

        // 确保表结构存在（首次运行环境下执行一次）
        try { qaMapper.ensureQuestionTable(); } catch (Exception ignore) {}
        try { qaMapper.ensureQuestionTagTable(); } catch (Exception ignore) {}
        try { qaMapper.ensureQuestionImageTable(); } catch (Exception ignore) {}
        try { qaMapper.ensureAnswerTable(); } catch (Exception ignore) {}
        try { qaMapper.ensureQuestionFollowTable(); } catch (Exception ignore) {}

        Map<String, Object> q = new HashMap<>();
        q.put("title", title);
        q.put("description", description);
        q.put("reward", toInt(body.getOrDefault("bounty", body.getOrDefault("reward", 0))));
        q.put("domain", toString(body.get("domain")));
        q.put("askerId", uid);

        if (qaMapper == null) {
            throw new IllegalStateException("数据访问层未初始化");
        }
        int rows = qaMapper.insertQuestion(q);
        if (rows <= 0) {
            throw new IllegalStateException("问题插入失败");
        }
        Object idObj = q.get("id");
        Long questionId = null;
        try { questionId = idObj == null ? null : Long.valueOf(String.valueOf(idObj)); } catch (Exception ignore) {}
        if (questionId == null) {
            throw new IllegalStateException("未获取到问题ID");
        }
        Object tagsObj = body.get("tags");
        if (tagsObj instanceof List<?>) {
            for (Object t : (List<?>) tagsObj) {
                if (t == null) continue;
                String tag = String.valueOf(t).trim();
                if (!tag.isEmpty()) {
                    try { qaMapper.insertQuestionTag(questionId, tag); } catch (Exception ignore) {}
                }
            }
        }
        Object imagesObj = body.get("images");
        if (imagesObj instanceof List<?>) {
            for (Object img : (List<?>) imagesObj) {
                if (img == null) continue;
                String url = String.valueOf(img).trim();
                if (!url.isEmpty()) {
                    try { qaMapper.insertQuestionImage(questionId, url); } catch (Exception ignore) {}
                }
            }
        }
        return questionId;
    }

    @Override
    public Long submitAnswer(Long questionId, Map<String, Object> body) {
        String content = toString(body.get("content"));
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("回答内容不能为空");
        }
        Long uid = SecurityUtils.getUserId();
        if (uid == null || uid <= 0) {
            throw new IllegalStateException("用户未登录或登录状态无效");
        }
        if (qaMapper == null) {
            throw new IllegalStateException("数据访问层未初始化");
        }
        try { qaMapper.ensureAnswerTable(); } catch (Exception ignore) {}
        try { qaMapper.ensureAnswerImageTable(); } catch (Exception ignore) {}

        Map<String, Object> a = new HashMap<>();
        a.put("questionId", questionId);
        a.put("userId", uid);
        a.put("content", content);
        int rows = qaMapper.insertAnswer(a);
        if (rows <= 0) {
            throw new IllegalStateException("回答插入失败");
        }
        Object idObj = a.get("id");
        Long answerId = null;
        try { answerId = idObj == null ? null : Long.valueOf(String.valueOf(idObj)); } catch (Exception ignore) {}
        if (answerId == null) {
            throw new IllegalStateException("未获取到回答ID");
        }
        Object imagesObj = body.get("images");
        if (imagesObj instanceof List<?>) {
            for (Object img : (List<?>) imagesObj) {
                if (img == null) continue;
                String url = String.valueOf(img).trim();
                if (!url.isEmpty()) {
                    try { qaMapper.insertAnswerImage(answerId, url); } catch (Exception ignore) {}
                }
            }
        }
        try { qaMapper.updateQuestionStatus(questionId, "answered"); } catch (Exception ignore) {}
        return answerId;
    }

    @Override
    public boolean toggleFollow(Long questionId, boolean follow) {
        Long uid = SecurityUtils.getUserId();
        if (uid == null || uid <= 0) throw new IllegalStateException("用户未登录或登录状态无效");
        if (qaMapper == null) throw new IllegalStateException("数据访问层未初始化");
        try { qaMapper.ensureQuestionFollowTable(); } catch (Exception ignore) {}
        if (follow) {
            qaMapper.insertFollow(questionId, uid);
            return true;
        } else {
            qaMapper.deleteFollow(questionId, uid);
            return false;
        }
    }

    @Override
    public boolean toggleFavorite(Long questionId, boolean favorite) {
        Long uid = SecurityUtils.getUserId();
        if (uid == null || uid <= 0) throw new IllegalStateException("用户未登录或登录状态无效");
        if (qaMapper == null) throw new IllegalStateException("数据访问层未初始化");
        try { qaMapper.ensureFavoriteTable(); } catch (Exception ignore) {}
        if (favorite) {
            qaMapper.insertFavorite(questionId, uid);
            return true;
        } else {
            qaMapper.deleteFavorite(questionId, uid);
            return false;
        }
    }

    @Override
    public void addView(Long questionId) {
        if (qaMapper == null) return;
        try { qaMapper.incView(questionId); } catch (Exception ignore) {}
    }

    private List<Map<String, Object>> normalizeQuestionRows(List<Map<String, Object>> list) {
        if (list == null) return Collections.emptyList();
        return list.stream().map(this::normalizeQuestionDetail).collect(Collectors.toList());
    }

    private Map<String, Object> normalizeQuestionDetail(Map<String, Object> r) {
        if (r == null) return Collections.emptyMap();
        Object tagsStr = r.get("tagsStr");
        if (tagsStr != null && !r.containsKey("tags")) {
            String s = String.valueOf(tagsStr);
            if (!s.isEmpty()) r.put("tags", Arrays.stream(s.split(",")).map(String::trim).filter(t -> !t.isEmpty()).collect(Collectors.toList()));
            else r.put("tags", Collections.emptyList());
        }
        if (!r.containsKey("asker") && (r.containsKey("askerId") || r.containsKey("askerName") || r.containsKey("askerAvatar"))) {
            Map<String, Object> asker = new HashMap<>();
            asker.put("id", r.get("askerId"));
            asker.put("name", r.get("askerName"));
            asker.put("avatar", r.get("askerAvatar"));
            r.put("asker", asker);
        }
        return r;
    }

    private List<Map<String, Object>> normalizeAnswerRows(List<Map<String, Object>> list) {
        if (list == null) return Collections.emptyList();
        return list.stream().map(r -> {
            if (!r.containsKey("author") && (r.containsKey("authorId") || r.containsKey("authorName") || r.containsKey("authorAvatar"))) {
                Map<String, Object> author = new HashMap<>();
                author.put("id", r.get("authorId"));
                author.put("name", r.get("authorName"));
                author.put("avatar", r.get("authorAvatar"));
                r.put("author", author);
            }
            return r;
        }).collect(Collectors.toList());
    }

    private List<Map<String, Object>> sampleQuestions() {
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, Object> q1 = new HashMap<>();
        q1.put("id", 1L);
        q1.put("title", "在Vue 3中使用Composition API时，如何优雅地处理异步数据？");
        q1.put("description", "最近在学习Vue 3的Composition API，发现在处理异步数据时经常遇到一些问题，比如加载状态管理、错误处理等。想了解一下最佳实践。");
        q1.put("asker", Map.of("id", 1, "name", "前端新手", "avatar", "https://images.unsplash.com/photo-1494790108755-2616b612b789?w=150&h=150&fit=crop&crop=face"));
        q1.put("tags", Arrays.asList("Vue3", "Composition API", "异步处理"));
        q1.put("viewCount", 1250);
        q1.put("answerCount", 8);
        q1.put("followCount", 23);
        q1.put("isFollowed", false);
        q1.put("createdAt", "2024-01-15T10:30:00Z");
        q1.put("bestAnswer", Map.of("author", Map.of("name", "Vue专家", "avatar", "https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=150&h=150&fit=crop&crop=face"), "content", "建议使用组合式函数来封装异步逻辑"));
        q1.put("status", "answered");
        q1.put("reward", 30);
        q1.put("isHot", true);
        q1.put("publishTime", "2024-01-15");
        Map<String, Object> q2 = new HashMap<>();
        q2.put("id", 2L);
        q2.put("title", "TypeScript在大型前端项目中的最佳实践有哪些？");
        q2.put("description", "我们团队准备在新项目中全面使用TypeScript，想了解一下在大型前端项目中使用TypeScript的最佳实践和注意事项。");
        q2.put("asker", Map.of("id", 2, "name", "技术主管", "avatar", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=150&h=150&fit=crop&crop=face"));
        q2.put("tags", Arrays.asList("TypeScript", "前端架构", "最佳实践"));
        q2.put("viewCount", 980);
        q2.put("answerCount", 12);
        q2.put("followCount", 31);
        q2.put("isFollowed", true);
        q2.put("createdAt", "2024-01-14T16:20:00Z");
        q2.put("bestAnswer", Map.of("author", Map.of("name", "TS大神", "avatar", "https://images.unsplash.com/photo-1519085360753-af0119f7cbe7?w=150&h=150&fit=crop&crop=face"), "content", "严格的类型定义规范"));
        q2.put("status", "answered");
        q2.put("reward", 50);
        q2.put("isHot", true);
        q2.put("publishTime", "2024-01-14");
        Map<String, Object> q3 = new HashMap<>();
        q3.put("id", 3L);
        q3.put("title", "如何在React项目中实现高性能的虚拟滚动？");
        q3.put("description", "项目中需要展示大量数据列表，普通的滚动性能不够好，想实现虚拟滚动来优化性能。");
        q3.put("asker", Map.of("id", 3, "name", "React开发者", "avatar", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150&h=150&fit=crop&crop=face"));
        q3.put("tags", Arrays.asList("React", "性能优化", "虚拟滚动"));
        q3.put("viewCount", 756);
        q3.put("answerCount", 0);
        q3.put("followCount", 15);
        q3.put("isFollowed", false);
        q3.put("createdAt", "2024-01-13T09:15:00Z");
        q3.put("status", "pending");
        q3.put("reward", 0);
        q3.put("isHot", false);
        q3.put("publishTime", "2024-01-13");
        Map<String, Object> q4 = new HashMap<>();
        q4.put("id", 4L);
        q4.put("title", "微前端架构的实际落地经验分享？");
        q4.put("description", "公司正在考虑采用微前端架构来重构现有系统，想了解一下实际落地过程中会遇到哪些坑和解决方案。");
        q4.put("asker", Map.of("id", 4, "name", "架构师", "avatar", "https://images.unsplash.com/photo-1560250097-0b93528c311a?w=150&h=150&fit=crop&crop=face"));
        q4.put("tags", Arrays.asList("微前端", "架构设计", "工程化"));
        q4.put("viewCount", 1340);
        q4.put("answerCount", 6);
        q4.put("followCount", 45);
        q4.put("isFollowed", true);
        q4.put("createdAt", "2024-01-12T14:45:00Z");
        q4.put("status", "answered");
        q4.put("reward", 100);
        q4.put("isHot", true);
        q4.put("publishTime", "2024-01-12");
        list.add(q1);
        list.add(q2);
        list.add(q3);
        list.add(q4);
        return list;
    }

    private Map<String, Object> sampleDetail(Long id) {
        Map<String, Object> d1 = new HashMap<>();
        d1.put("id", 1L);
        d1.put("title", "React Hooks和Class组件的性能差异有多大？在大型应用中应该如何选择？");
        d1.put("description", "我正在开发一个大型的企业级应用，目前团队内部对于是使用React Hooks还是Class组件存在分歧。有人说Hooks在大型应用中性能会有问题，而另一些人则认为Hooks代码更清晰。想请教下在实际大型项目中的经验和建议。\n\n具体遇到的问题包括：\n1. 如何优雅地处理loading状态\n2. 错误处理的最佳实践\n3. 数据缓存策略\n4. 组件卸载时如何取消请求");
        d1.put("asker", Map.of("id", 1, "name", "李明", "avatar", "https://images.unsplash.com/photo-1568602471122-7832951cc4c5?ixlib=rb-1.2.1&auto=format&fit=crop&w=100&q=80"));
        d1.put("tags", Arrays.asList("前端开发", "React", "Hooks"));
        d1.put("viewCount", 245);
        d1.put("answerCount", 3);
        d1.put("followCount", 12);
        d1.put("isFollowed", false);
        d1.put("createdAt", "2024-01-18T10:30:00Z");
        d1.put("images", Collections.emptyList());
        Map<String, Object> d2 = new HashMap<>();
        d2.put("id", 2L);
        d2.put("title", "如何有效地进行前端性能优化？有哪些工具和最佳实践？");
        d2.put("description", "我们的Web应用在加载速度和交互响应上存在一些问题，特别是在移动设备上表现不佳。作为前端专家，您能分享一些实用的性能优化策略和工具吗？特别是针对SPA应用的优化方案。");
        d2.put("asker", Map.of("id", 2, "name", "张小月", "avatar", "https://images.unsplash.com/photo-1580489944761-15a19d654956?ixlib=rb-1.2.1&auto=format&fit=crop&w=100&q=80"));
        d2.put("tags", Arrays.asList("前端开发", "性能优化"));
        d2.put("viewCount", 178);
        d2.put("answerCount", 3);
        d2.put("followCount", 8);
        d2.put("isFollowed", false);
        d2.put("createdAt", "2024-01-15T14:20:00Z");
        d2.put("images", Collections.emptyList());
        Map<Long, Map<String, Object>> m = new HashMap<>();
        m.put(1L, d1);
        m.put(2L, d2);
        return m.getOrDefault(id, d1);
    }

    private List<Map<String, Object>> sampleAnswers(Long id) {
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, Object> a1 = new HashMap<>();
        a1.put("id", 1L);
        a1.put("author", Map.of("name", "Vue专家", "title", "前端架构师 @ 字节跳动", "avatar", "https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=150&h=150&fit=crop&crop=face"));
        a1.put("content", "建议使用组合式函数（composables）来封装异步逻辑，配合ref和reactive来管理状态。");
        a1.put("upvotes", 125);
        a1.put("downvotes", 3);
        a1.put("userVote", null);
        a1.put("isBest", true);
        a1.put("createdAt", "2024-01-15T14:20:00Z");
        a1.put("images", Collections.emptyList());
        a1.put("replies", List.of(Map.of("id", 1L, "author", Map.of("name", "学习者A", "avatar", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=150&h=150&fit=crop&crop=face"), "content", "这个方案很棒！请问如何处理组件卸载时取消请求的情况？", "createdAt", "2024-01-15T15:10:00Z")));
        Map<String, Object> a2 = new HashMap<>();
        a2.put("id", 2L);
        a2.put("author", Map.of("name", "React转Vue", "title", "全栈开发工程师", "avatar", "https://images.unsplash.com/photo-1519085360753-af0119f7cbe7?w=150&h=150&fit=crop&crop=face"));
        a2.put("content", "我推荐使用VueUse库中的useFetch或者useAsyncState，这些工具已经帮你处理了大部分边界情况。");
        a2.put("upvotes", 45);
        a2.put("downvotes", 1);
        a2.put("userVote", "up");
        a2.put("isBest", false);
        a2.put("createdAt", "2024-01-15T16:45:00Z");
        a2.put("images", Collections.emptyList());
        a2.put("replies", Collections.emptyList());
        Map<String, Object> a3 = new HashMap<>();
        a3.put("id", 3L);
        a3.put("author", Map.of("name", "Vue初学者", "title", "前端开发实习生", "avatar", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150&h=150&fit=crop&crop=face"));
        a3.put("content", "我一般直接在组件里处理，感觉挺简单的：const loading = ref(false) ...");
        a3.put("upvotes", 8);
        a3.put("downvotes", 12);
        a3.put("userVote", null);
        a3.put("isBest", false);
        a3.put("createdAt", "2024-01-15T18:30:00Z");
        a3.put("images", Collections.emptyList());
        a3.put("replies", Collections.emptyList());
        list.add(a1);
        list.add(a2);
        list.add(a3);
        return list;
    }

    private String toString(Object o) { return o == null ? null : String.valueOf(o); }

    private Integer toInt(Object o) { try { return o == null ? null : Integer.valueOf(String.valueOf(o)); } catch (Exception e) { return 0; } }

    private int compareDate(String a, String b) { return parseInstant(a).compareTo(parseInstant(b)); }

    private boolean betweenDate(String d, String f, String t) {
        Instant di = parseInstant(d);
        Instant fi = f == null ? null : parseInstant(f);
        Instant ti = t == null ? null : parseInstant(t);
        if (fi != null && di.isBefore(fi)) return false;
        if (ti != null && di.isAfter(ti)) return false;
        return true;
    }

    private Instant parseInstant(String s) {
        try {
            if (s == null) return Instant.EPOCH;
            if (s.contains("T")) return OffsetDateTime.parse(s).toInstant();
            LocalDate d = LocalDate.parse(s, DateTimeFormatter.ISO_DATE);
            return d.atStartOfDay(ZoneId.of("UTC")).toInstant();
        } catch (Exception e) {
            return Instant.EPOCH;
        }
    }
}
