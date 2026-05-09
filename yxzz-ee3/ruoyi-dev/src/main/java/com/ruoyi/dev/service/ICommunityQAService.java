package com.ruoyi.dev.service;

import java.util.List;
import java.util.Map;

public interface ICommunityQAService {
    List<Map<String, Object>> listQuestions(Map<String, Object> query);
    Map<String, Object> getQuestionDetail(Long id);
    List<Map<String, Object>> listAnswers(Long questionId, Map<String, Object> query);
    Long createQuestion(Map<String, Object> body);
    Long submitAnswer(Long questionId, Map<String, Object> body);
    boolean toggleFollow(Long questionId, boolean follow);
    boolean toggleFavorite(Long questionId, boolean favorite);
    void addView(Long questionId);
}
