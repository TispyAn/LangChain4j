package com.tispy.an.controller;

import com.tispy.an.service.ConsultantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * LangChain4j 测试接口
 *
 * @Author GuihaoLv
 */
@RestController
@RequestMapping("/web/lc")
public class ChatController {

    @Autowired
    private ConsultantService consultantService;

    @RequestMapping(value = "/chat", produces = "text/html;charset=utf-8")
    public Flux<String> chat(@RequestParam String memoryId, @RequestParam("prompt") String prompt) {
        return consultantService.chat(memoryId, prompt);
    }

}