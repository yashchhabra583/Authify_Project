package com.yashChhabra.authify.service;


import com.yashChhabra.authify.io.ProfileRequest;
import com.yashChhabra.authify.io.ProfileResponse;

public interface ProfileService {

     ProfileResponse createProfile(ProfileRequest request);

     ProfileResponse getProfile(String email);

     void sendRestOtp(String email);

     void resetPassword(String email , String otp , String newPassword);

     void sendOtp(String email);

     void verifyOtp(String email , String otp);
}
