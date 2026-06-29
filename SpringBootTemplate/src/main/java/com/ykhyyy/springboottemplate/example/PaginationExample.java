package com.ykhyyy.springboottemplate.example;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

/**
 * MyBatis-Plus 分页使用示例
 * 
 * 这个类展示了如何在 Service 层正确使用分页功能
 * 确保返回的 total 不为 0
 */
public class PaginationExample {

    /**
     * 基础分页查询示例
     * 
     * 使用场景：简单的分页查询，不需要额外的查询条件
     */
    public void basicPaginationExample() {
        // 示例代码结构（需要在实际 Service 中使用）
        
        /*
        @Override
        public IPage<User> pageQuery(Integer pageNum, Integer pageSize) {
            // 1. 创建分页对象（必须使用 Page）
            Page<User> page = new Page<>(pageNum, pageSize);
            
            // 2. 直接调用 BaseMapper 的 page 方法
            // 会自动执行 COUNT 查询和数据查询
            return baseMapper.selectPage(page, null);
        }
        */
    }

    /**
     * 带条件的分页查询示例
     * 
     * 使用场景：需要根据关键词或其他条件进行分页查询
     */
    public void conditionalPaginationExample() {
        // 示例代码结构
        
        /*
        @Override
        public IPage<User> pageQuery(Integer pageNum, Integer pageSize, String keyword) {
            // 1. 创建分页对象
            Page<User> page = new Page<>(pageNum, pageSize);
            
            // 2. 构建查询条件（使用 LambdaQueryWrapper 避免字段名写错）
            LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
            
            // 3. 添加条件：如果关键词不为空，进行模糊查询
            if (StrUtil.isNotBlank(keyword)) {
                wrapper.like(User::getUsername, keyword)
                       .or()
                       .like(User::getNickname, keyword)
                       .or()
                       .like(User::getEmail, keyword);
            }
            
            // 4. 添加排序
            wrapper.orderByDesc(User::getCreateTime);
            
            // 5. 执行分页查询（继承了 ServiceImpl 可以直接用 this.page）
            return this.page(page, wrapper);
            
            // 或者直接用 baseMapper
            // return baseMapper.selectPage(page, wrapper);
        }
        */
    }

    /**
     * 复杂条件分页查询示例
     * 
     * 使用场景：需要多个筛选条件的分页查询
     */
    public void complexPaginationExample() {
        // 示例代码结构
        
        /*
        @Override
        public IPage<Article> pageQuery(ArticleQueryDTO queryDTO) {
            // 1. 创建分页对象
            Page<Article> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());
            
            // 2. 构建复杂查询条件
            LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();
            
            // 关键词搜索（标题或内容）
            if (StrUtil.isNotBlank(queryDTO.getKeyword())) {
                wrapper.and(w -> w
                    .like(Article::getTitle, queryDTO.getKeyword())
                    .or()
                    .like(Article::getContent, queryDTO.getKeyword())
                );
            }
            
            // 分类筛选
            if (queryDTO.getCategoryId() != null) {
                wrapper.eq(Article::getCategoryId, queryDTO.getCategoryId());
            }
            
            // 状态筛选
            if (queryDTO.getStatus() != null) {
                wrapper.eq(Article::getStatus, queryDTO.getStatus());
            }
            
            // 作者筛选
            if (queryDTO.getAuthorId() != null) {
                wrapper.eq(Article::getAuthorId, queryDTO.getAuthorId());
            }
            
            // 日期范围筛选
            if (queryDTO.getStartDate() != null) {
                wrapper.ge(Article::getCreateTime, queryDTO.getStartDate());
            }
            if (queryDTO.getEndDate() != null) {
                wrapper.le(Article::getCreateTime, queryDTO.getEndDate());
            }
            
            // 排序（支持多种排序方式）
            String sortField = queryDTO.getSortField();
            if ("viewCount".equals(sortField)) {
                wrapper.orderByDesc(Article::getViewCount);
            } else if ("likeCount".equals(sortField)) {
                wrapper.orderByDesc(Article::getLikeCount);
            } else {
                wrapper.orderByDesc(Article::getCreateTime);
            }
            
            // 3. 执行分页查询
            return this.page(page, wrapper);
        }
        */
    }

    /**
     * 关联查询分页示例（使用自定义 SQL）
     * 
     * 使用场景：需要关联多个表查询时
     */
    public void joinPaginationExample() {
        // 这种情况需要在 Mapper 中自定义方法
        
        /*
        // UserMapper.java
        public interface UserMapper extends BaseMapper<User> {
            
            // 自定义分页查询方法
            // 第一个参数必须是 IPage 类型
            IPage<UserVO> selectUserVoPage(Page<?> page, @Param("keyword") String keyword);
        }
        
        // UserMapper.xml
        <select id="selectUserVoPage" resultType="com.ykhyyy.springboottemplate.domain.vo.UserVO">
            SELECT 
                u.id,
                u.username,
                u.nickname,
                u.email,
                GROUP_CONCAT(r.role_name) as roleNames
            FROM t_user u
            LEFT JOIN t_user_role ur ON u.id = ur.user_id
            LEFT JOIN t_role r ON ur.role_id = r.id
            WHERE u.deleted = 0
            <if test="keyword != null and keyword != ''">
                AND (
                    u.username LIKE CONCAT('%', #{keyword}, '%')
                    OR u.nickname LIKE CONCAT('%', #{keyword}, '%')
                )
            </if>
            GROUP BY u.id
            ORDER BY u.create_time DESC
        </select>
        
        // Service 实现
        @Override
        public IPage<UserVO> pageQueryWithRoles(Integer pageNum, Integer pageSize, String keyword) {
            Page<UserVO> page = new Page<>(pageNum, pageSize);
            return baseMapper.selectUserVoPage(page, keyword);
        }
        */
    }

    /**
     * 禁用 COUNT 查询的分页示例
     * 
     * 使用场景：只需要数据不需要总数，或者自己计算总数时
     * 可以提高性能
     */
    public void paginationWithoutCountExample() {
        // 示例代码结构
        
        /*
        @Override
        public IPage<User> pageQueryWithoutCount(Integer pageNum, Integer pageSize) {
            // 创建分页对象，第三个参数传 false 表示不查询 total
            Page<User> page = new Page<>(pageNum, pageSize, false);
            
            // 执行查询（不会执行 COUNT 语句）
            return this.page(page, null);
        }
        */
    }

    /**
     * 游标分页示例（适合大数据量）
     * 
     * 使用场景：数据量很大时，offset 分页性能差，使用 ID 游标分页
     */
    public void cursorPaginationExample() {
        // 示例代码结构
        
        /*
        @Override
        public List<User> pageQueryByCursor(Long lastId, Integer pageSize) {
            LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
            
            // 如果有 lastId，查询 ID 大于 lastId 的记录
            if (lastId != null) {
                wrapper.gt(User::getId, lastId);
            }
            
            // 按 ID 升序排序，限制数量
            wrapper.orderByAsc(User::getId)
                   .last("LIMIT " + pageSize);
            
            return this.list(wrapper);
        }
        */
    }

    /**
     * Controller 层使用示例
     */
    public void controllerExample() {
        /*
        @RestController
        @RequestMapping("/api/user")
        @Api(tags = "用户管理")
        public class UserController {
            
            @Autowired
            private UserService userService;
            
            @GetMapping("/page")
            @ApiOperation("分页查询用户")
            public Result<IPage<User>> page(
                    @RequestParam(defaultValue = "1") Integer pageNum,
                    @RequestParam(defaultValue = "10") Integer pageSize,
                    @RequestParam(required = false) String keyword) {
                
                // 调用 Service 层的分页方法
                IPage<User> page = userService.pageQuery(pageNum, pageSize, keyword);
                
                // 返回结果（IPage 包含 records、total、size、current、pages 等信息）
                return Result.success(page);
            }
        }
        */
    }

    /**
     * 前端调用示例（JavaScript/Axios）
     */
    public void frontendExample() {
        /*
        // 调用分页接口
        axios.get('/api/user/page', {
            params: {
                pageNum: 1,
                pageSize: 10,
                keyword: 'admin'
            }
        }).then(response => {
            const page = response.data.data;
            
            console.log('总记录数:', page.total);
            console.log('当前页:', page.current);
            console.log('总页数:', page.pages);
            console.log('每页条数:', page.size);
            console.log('数据列表:', page.records);
            
            // 渲染到表格
            this.tableData = page.records;
            this.total = page.total;
        });
        */
    }

    /**
     * 重要提醒
     * 
     * 1. 必须配置分页插件（MybatisPlusConfig.java）
     * 2. 必须使用 Page 对象创建分页
     * 3. Service 层必须调用 page() 或 selectPage() 方法
     * 4. 查看控制台日志，确认执行了 COUNT 和 SELECT 两条 SQL
     * 5. 如果 total 仍为 0，检查是否重启了应用
     */
}

