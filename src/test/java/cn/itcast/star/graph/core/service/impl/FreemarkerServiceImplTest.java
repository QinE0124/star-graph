package cn.itcast.star.graph.core.service.impl;

import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiModel;
import cn.itcast.star.graph.core.service.FreemarkerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
@SpringBootTest
public class FreemarkerServiceImplTest {

    @Autowired
    private FreemarkerService freemarkerService;

    @Test
    public void testRenderText2Image() throws Exception {
        ComfyuiModel comfyuiModel = new ComfyuiModel();
        comfyuiModel.setModelName("WAI-SHUFFLE-NOOB_V-Pred-02.safetensors");
        comfyuiModel.setPrompt("write long hair girls");
        comfyuiModel.setReverse("bad legs");
        comfyuiModel.setSamplerName("euler_ancestral");
        comfyuiModel.setScheduler("karras");
        comfyuiModel.setStep(30);
        comfyuiModel.setSize(1);
        comfyuiModel.setCfg(6);
        comfyuiModel.setWidth(542);
        comfyuiModel.setHeight(320);
        comfyuiModel.setSeed(22488);
        String s = freemarkerService.renderText2Image(comfyuiModel);
        System.out.println(s);

    }
}