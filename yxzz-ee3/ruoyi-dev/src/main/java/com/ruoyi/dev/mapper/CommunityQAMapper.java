package com.ruoyi.dev.mapper;

import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface CommunityQAMapper {
    List<Map<String, Object>> selectQuestions(@Param("params") Map<String, Object> params);
    Map<String, Object> selectQuestionDetail(@Param("id") Long id);
    List<Map<String, Object>> selectAnswers(@Param("questionId") Long questionId, @Param("params") Map<String, Object> params);
    int insertQuestion(Map<String, Object> q);
    int insertQuestionTag(@Param("questionId") Long questionId, @Param("tag") String tag);
    int insertQuestionImage(@Param("questionId") Long questionId, @Param("url") String url);
    int ensureQuestionTable();
    int ensureQuestionTagTable();
    int ensureQuestionImageTable();
    int ensureAnswerTable();
    int ensureQuestionFollowTable();
    int ensureAnswerImageTable();
    int insertAnswer(Map<String, Object> a);
    int insertAnswerImage(@Param("answerId") Long answerId, @Param("url") String url);
    int insertFollow(@Param("questionId") Long questionId, @Param("userId") Long userId);
    int deleteFollow(@Param("questionId") Long questionId, @Param("userId") Long userId);
    int ensureFavoriteTable();
    int insertFavorite(@Param("questionId") Long questionId, @Param("userId") Long userId);
    int deleteFavorite(@Param("questionId") Long questionId, @Param("userId") Long userId);
    int incView(@Param("questionId") Long questionId);
    int updateQuestionStatus(@Param("questionId") Long questionId, @Param("status") String status);
}
