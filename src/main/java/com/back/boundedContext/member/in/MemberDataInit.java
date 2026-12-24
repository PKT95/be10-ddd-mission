package com.back.boundedContext.member.in;

import com.back.boundedContext.member.app.facade.MemberFacade;
import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.app.facade.PostFacade;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import com.back.global.rsData.RsData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.transaction.annotation.Transactional;

@Configuration
@Slf4j
public class MemberDataInit {
    private final MemberDataInit self;
    private final MemberFacade memberFacede;

    public MemberDataInit(@Lazy MemberDataInit self, MemberFacade memberFacede) {
        this.self = self;
        this.memberFacede = memberFacede;
    }

    @Bean
    @Order(1)
    public ApplicationRunner memberDataInitApplicationRunner() {
        return args -> {
            self.makeBaseMembers();
        };
    }

    @Transactional
    public void makeBaseMembers() {
        if (memberFacede.count() > 0) return;

        Member systemMember = memberFacede.join("system", "1234", "시스템").getData();
        Member holdingMember = memberFacede.join("holding", "1234", "홀딩").getData();
        Member adminMember = memberFacede.join("admin", "1234", "관리자").getData();
        Member user1Member = memberFacede.join("user1", "1234", "유저1").getData();
        Member user2Member = memberFacede.join("user2", "1234", "유저2").getData();
        Member user3Member = memberFacede.join("user3", "1234", "유저3").getData();
    }
}