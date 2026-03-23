package com.hmdp.utils;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

@Component
public class RedisIdWorker {
    private static final long BEGIN_TIMESTAMP=1767225600;
    private static final int COUNT_BITS=32;
    private StringRedisTemplate stringRedisTemplate;
    public RedisIdWorker(StringRedisTemplate stringRedisTemplate) {
        this.stringRedisTemplate = stringRedisTemplate;
    }
   public long nextId(String keyPrefix)//keyPrefix代表业务
    {
        //生成时间戳
        LocalDateTime now = LocalDateTime.now();
        long nowSecond=now.toEpochSecond(ZoneOffset.UTC);//获取当前秒数
        long timestamp=nowSecond-BEGIN_TIMESTAMP;

        //生成序列号
        //获取当前日期精确到天
        String date=now.format(DateTimeFormatter.ofPattern("yyyy:MM:dd"));
        //自增长
        long count =stringRedisTemplate.opsForValue().increment("icr"+keyPrefix+":"+date);//拼上icr代表则这是一个自增id
        //拼接
        return timestamp<<COUNT_BITS|count;
    };

    public static void main(String[] args)
    {
        LocalDateTime time=LocalDateTime.of(2026,1,1,0,0,0);
        long second=time.toEpochSecond(ZoneOffset.UTC);
        System.out.println(second);
    }

}
