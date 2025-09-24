package cn.itcast.star.graph.core.service;

import cn.itcast.star.graph.core.dto.request.UserLoginReqDTO;
import cn.itcast.star.graph.core.dto.respone.UserLoginResDTO;
import cn.itcast.star.graph.core.pojo.User;
import com.baomidou.mybatisplus.extension.service.IService;
import org.apache.coyote.BadRequestException;

public interface UserService extends IService<User> {

    UserLoginResDTO login(UserLoginReqDTO userLoginReqDTO) throws BadRequestException;
}
