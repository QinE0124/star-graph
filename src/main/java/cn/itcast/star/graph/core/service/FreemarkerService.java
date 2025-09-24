package cn.itcast.star.graph.core.service;

import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiModel;
import freemarker.template.TemplateException;

import java.io.IOException;

public interface FreemarkerService {

    String renderText2Image(ComfyuiModel comfyuiModel) throws IOException, TemplateException;
}
