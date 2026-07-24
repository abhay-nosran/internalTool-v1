package com.medineti.internalTool_v1.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class R2Configuration {

    @Bean
    public CloudflareR2Client cloudflareR2Client(
            @Value("${s3.account.id}") String accountId ,
            @Value("${s3.access.key}")  String accessKey ,
            @Value("${s3.secret.key}")  String secretKey
    ){
        CloudflareR2Client.S3Config config =  new CloudflareR2Client.S3Config(accountId , accessKey , secretKey) ;
//        System.out.println(config);
        return new CloudflareR2Client(config) ;
    }

}
