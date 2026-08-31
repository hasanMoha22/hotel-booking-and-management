package com.hasan.HasanHotel.service.interfac;

import com.hasan.HasanHotel.dto.LoginRequest;
import com.hasan.HasanHotel.dto.Response;
import com.hasan.HasanHotel.entity.User;

public interface IUserService {
    Response register(User user);

    Response login(LoginRequest loginRequest);

    Response getAllUsers();

    Response getUserBookingHistory(String userId);

    Response deleteUser(String userId);

    Response getUserById(String userId);

    Response getMyInfo(String email);

}
