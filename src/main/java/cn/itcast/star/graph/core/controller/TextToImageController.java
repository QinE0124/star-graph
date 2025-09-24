package cn.itcast.star.graph.core.controller;

import cn.itcast.star.graph.core.utils.UserUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/authed/1.0/t2i")
public class TextToImageController {

    @PostMapping("/list")
    public String list() {
        System.out.println("当前用户ID：" + UserUtils.get().getId());
        return "hello";
    }
}
