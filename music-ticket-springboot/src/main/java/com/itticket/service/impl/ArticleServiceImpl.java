package com.itticket.service.impl;

import com.itticket.service.IArticleService;
import com.itticket.entity.Article;
import com.itticket.mapper.ArticleMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 * @author 
 * @version 1.1.0
 * @date 2025/7/11 9:24
 * @Description
 */
@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements IArticleService {

}
