package com.ruoyi.web.controller.community;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.dev.service.ICommunityQAService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/community/qa")
public class CommunityQAController extends BaseController {

    @Autowired
    private ICommunityQAService qaService;

    @Anonymous
    @GetMapping("/questions")
    public com.ruoyi.common.core.page.TableDataInfo list(@RequestParam Map<String, Object> query) {
        startPage();
        List<Map<String, Object>> list = qaService.listQuestions(query);
        return getDataTable(list);
    }

    @Anonymous
    @GetMapping("/questions/{id}")
    public AjaxResult detail(@PathVariable("id") Long id) {
        Map<String, Object> data = qaService.getQuestionDetail(id);
        return AjaxResult.success(data);
    }

    @Anonymous
    @GetMapping("/questions/{id}/answers")
    public com.ruoyi.common.core.page.TableDataInfo answers(@PathVariable("id") Long id,
                                                           @RequestParam Map<String, Object> query) {
        startPage();
        List<Map<String, Object>> list = qaService.listAnswers(id, query);
        return getDataTable(list);
    }

    @PostMapping("/questions")
    public AjaxResult createQuestion(@RequestBody Map<String, Object> body) {
        Long id = qaService.createQuestion(body);
        return AjaxResult.success(Map.of("id", id));
    }

    @PostMapping("/questions/{id}/answers")
    public AjaxResult submitAnswer(@PathVariable("id") Long questionId, @RequestBody Map<String, Object> body) {
        Long answerId = qaService.submitAnswer(questionId, body);
        return AjaxResult.success(Map.of("id", answerId));
    }

    @PostMapping("/questions/{id}/follow")
    public AjaxResult follow(@PathVariable("id") Long questionId) {
        boolean followed = qaService.toggleFollow(questionId, true);
        return AjaxResult.success(Map.of("followed", followed));
    }

    @DeleteMapping("/questions/{id}/follow")
    public AjaxResult unfollow(@PathVariable("id") Long questionId) {
        boolean followed = qaService.toggleFollow(questionId, false);
        return AjaxResult.success(Map.of("followed", followed));
    }

    @PostMapping("/questions/{id}/favorite")
    public AjaxResult favorite(@PathVariable("id") Long questionId) {
        boolean favored = qaService.toggleFavorite(questionId, true);
        return AjaxResult.success(Map.of("favored", favored));
    }

    @DeleteMapping("/questions/{id}/favorite")
    public AjaxResult unfavorite(@PathVariable("id") Long questionId) {
        boolean favored = qaService.toggleFavorite(questionId, false);
        return AjaxResult.success(Map.of("favored", favored));
    }

    @PostMapping("/questions/{id}/view")
    @Anonymous
    public AjaxResult addView(@PathVariable("id") Long questionId) {
        qaService.addView(questionId);
        return AjaxResult.success();
    }
}
