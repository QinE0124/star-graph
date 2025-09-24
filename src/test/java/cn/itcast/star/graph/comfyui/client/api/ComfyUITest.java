package cn.itcast.star.graph.comfyui.client.api;

import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiRequestDto;
import com.alibaba.fastjson2.JSON;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import retrofit2.Call;

import java.io.IOException;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class ComfyUITest {

    @Autowired
    private ComfyUI comfyUI;

    @Test
    public void getSystemStats() throws IOException {
        System.out.println(comfyUI.getSystemStats().execute().body());
    }

    @Test
    public void testPrompt() throws IOException {
        String prompt = getPrompt();
        Call<HashMap> response = comfyUI.addQueueTask(new ComfyuiRequestDto("star-graph", JSON.parse(prompt)));
        HashMap body = response.execute().body();
        System.out.println(body);
    }

    private String getPrompt() {
        return """
                {
                  "1": {
                    "inputs": {
                      "ckpt_name": "WAI-SHUFFLE-NOOB_V-Pred-02.safetensors"
                    },
                    "class_type": "CheckpointLoaderSimple",
                    "_meta": {
                      "title": "Checkpoint加载器(简易)"
                    }
                  },
                  "2": {
                    "inputs": {
                      "text": "(masterpiece, best quality, newest, absurdres, highres, very aesthetic:1.3), 1girl, solo, \\nIrene Elenia (from Majo no Tabitabi), [beautiful face, perfect detailed eyes], \\n(silver-white long hair:1.2), (beautiful deep blue eyes:1.2), \\nlooking at viewer, slight smile, \\n(beautiful detailed jk uniform:1.1), (white sailor collar), (blue ribbon), \\n(pleated skirt:1.1), (thigh-high white socks:1.2), (beautiful legs), \\nfull body, standing, elegant pose, \\ncinematic lighting, soft light, outdoors, street, daytime",
                      "clip": [
                        "1",
                        1
                      ]
                    },
                    "class_type": "CLIPTextEncode",
                    "_meta": {
                      "title": "CLIP文本编码器"
                    }
                  },
                  "3": {
                    "inputs": {
                      "text": "(worst quality, low quality, normal quality:1.4), \\ntext, signature, jpeg artifacts, username, watermark, copyright name, artist name, \\nbad anatomy, disfigured, malformed limbs, missing limbs, extra limbs, fused fingers, too many fingers, poorly drawn hands, poorly drawn face, deformed iris, deformed pupils, \\n3d, render, cartoon, cgi, doll, \\nhat, cap, witch hat, hood, (headwear:1.3), \\nbare legs, black socks, pantyhose, \\nnsfw, nude, \\nblurry, out of focus, grainy",
                      "clip": [
                        "1",
                        1
                      ]
                    },
                    "class_type": "CLIPTextEncode",
                    "_meta": {
                      "title": "CLIP文本编码器"
                    }
                  },
                  "4": {
                    "inputs": {
                      "seed": 4056258229563431,
                      "steps": 50,
                      "cfg": 5,
                      "sampler_name": "euler_ancestral",
                      "scheduler": "karras",
                      "denoise": 1,
                      "model": [
                        "1",
                        0
                      ],
                      "positive": [
                        "2",
                        0
                      ],
                      "negative": [
                        "3",
                        0
                      ],
                      "latent_image": [
                        "5",
                        0
                      ]
                    },
                    "class_type": "KSampler",
                    "_meta": {
                      "title": "K采样器"
                    }
                  },
                  "5": {
                    "inputs": {
                      "width": 1920,
                      "height": 1080,
                      "batch_size": 1
                    },
                    "class_type": "EmptyLatentImage",
                    "_meta": {
                      "title": "空Latent"
                    }
                  },
                  "6": {
                    "inputs": {
                      "samples": [
                        "4",
                        0
                      ],
                      "vae": [
                        "1",
                        2
                      ]
                    },
                    "class_type": "VAEDecode",
                    "_meta": {
                      "title": "VAE解码"
                    }
                  },
                  "7": {
                    "inputs": {
                      "images": [
                        "11",
                        0
                      ]
                    },
                    "class_type": "PreviewImage",
                    "_meta": {
                      "title": "预览图像"
                    }
                  },
                  "11": {
                    "inputs": {
                      "upscale_model": [
                        "12",
                        0
                      ],
                      "image": [
                        "6",
                        0
                      ]
                    },
                    "class_type": "ImageUpscaleWithModel",
                    "_meta": {
                      "title": "图像通过模型放大"
                    }
                  },
                  "12": {
                    "inputs": {
                      "model_name": "通用RealESRGAN_x4plus.pth"
                    },
                    "class_type": "UpscaleModelLoader",
                    "_meta": {
                      "title": "放大模型加载器"
                    }
                  }
                }
                """;
    }
}