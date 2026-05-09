import { http } from '@/utils/request'

// 文章列表与详情
export interface ArticleListParams {
  pageNum?: number
  pageSize?: number
  listType?: 'recommend' | 'latest' | 'hot' | 'following'
  sortBy?: 'publish_time' | 'update_time' | 'views' | 'likes' | 'hot'
  keyword?: string
  category?: string
}

export function getArticles(params: ArticleListParams) {
  const finalParams: ArticleListParams = { ...params }
  if (finalParams.listType === 'hot' && !finalParams.sortBy) {
    finalParams.sortBy = 'hot'
  }
  return request.get('/api/community/articles', { params: finalParams })
}

export const getArticleDetail = (id: number | string) => {
  return http.get(`/api/community/articles/${id}`)
}

// 创建 / 更新 / 发布
export const createArticle = (payload: any) => {
  return http.post('/api/community/articles', payload)
}

export const updateArticle = (id: number | string, payload: any) => {
  return http.put(`/api/community/articles/${id}`, payload)
}

export const publishArticle = (id: number | string) => {
  return http.post(`/api/community/articles/${id}/publish`)
}

// 可见性与评论设置
export const updateVisibility = (id: number | string, visibility: 'public' | 'private' | 'link') => {
  return http.put(`/api/community/articles/${id}/visibility`, { visibility })
}

export const updateCommentSetting = (id: number | string, commentSetting: 'all' | 'followers' | 'none') => {
  return http.put(`/api/community/articles/${id}/comment-setting`, { commentSetting })
}

// 点赞 / 收藏 / 分享
export const likeArticle = (id: number | string, liked: boolean) => {
  return http.post(`/api/community/articles/${id}/like`, { liked })
}

export const collectArticle = (id: number | string, collected: boolean) => {
  return http.post(`/api/community/articles/${id}/collect`, { collected })
}

export const shareArticle = (id: number | string) => {
  return http.post(`/api/community/articles/${id}/share`)
}

// 关注作者
export const followAuthor = (authorId: number | string, followed: boolean) => {
  return http.post(`/api/community/authors/${authorId}/follow`, { followed })
}

// 首页聚合
export const getCommunityStats = () => {
  return http.get('/api/community/stats')
}

export const getHotTags = () => {
  return http.get('/api/community/hot-tags')
}

export const getRecommendAuthors = () => {
  return http.get('/api/community/recommend-authors')
}

// 上传
export const uploadImage = (file: File) => {
  const form = new FormData()
  form.append('image', file)
  return http.post('/api/upload-image', form, {
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}

export const uploadCover = (file: File) => {
  const form = new FormData()
  form.append('cover', file)
  return http.post('/api/upload-cover', form, {
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}