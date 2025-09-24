package cn.itcast.star.graph.core.service.impl;

import cn.itcast.star.graph.core.service.OllamaServcie;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class OllamaServiceImplTest {

    @Autowired
    private OllamaServcie ollamaServcie;

    @Test
    public void testPrompt() {
        String translate = ollamaServcie.translate("在充满阳光的大道上，光屁股的你在快乐奔跑。");
        System.out.println(translate);
    }
}