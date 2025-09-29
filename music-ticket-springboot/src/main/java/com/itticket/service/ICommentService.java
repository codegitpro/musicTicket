package com.itticket.service;

import com.itticket.entity.Comment;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 * @author 
 * @version 1.1.0
 * @date 2025/7/11 9:25
 * @Description
 */
public interface ICommentService extends IService<Comment> {

    List<Comment> findCommentDetail(Integer articleId);
}
