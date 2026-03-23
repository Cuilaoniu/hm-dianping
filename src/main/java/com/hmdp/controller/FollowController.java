package com.hmdp.controller;


import com.hmdp.dto.Result;
import com.hmdp.service.IFollowService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-22
 */
@RestController
@RequestMapping("/follow")
public class FollowController {
    /**
     * 关注或取关
     * @param followUserId
     * @param isFollow
     * @return
     */
    @Resource
    IFollowService followService;
    @PutMapping("/{id}/{isfollow}")
    public Result follow(@PathVariable("id")Long followUserId,@PathVariable("isfollow")Boolean isFollow) {
        return followService.follow(followUserId,isFollow);

    }

    /**
     * 查看是否关注了当前用户
     * @param followUserId
     * @return
     */
    @GetMapping("/or/not/{id}")
    public Result isFollow(@PathVariable("id")Long followUserId) {
        return followService.isFollow(followUserId);

    }

    @GetMapping("/common/{id}")
    public Result followCommon(@PathVariable("id")Long id) {
        return followService.followCommons(id);
    }

}
