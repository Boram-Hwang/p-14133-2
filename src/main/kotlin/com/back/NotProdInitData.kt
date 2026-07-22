package com.back

import org.springframework.boot.ApplicationRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Lazy
import org.springframework.transaction.annotation.Transactional

@Configuration

@Suppress("SelfReferenceConstructorParameter")
class NotProdInitData(
    private val postService: PostService,
    @param:Lazy private val self: NotProdInitData
) {
    @Bean
    fun notProdInitDataApplicationRunner(): ApplicationRunner =
        ApplicationRunner { self.work1() }

    @Transactional
    fun work1() {
        if (postService.count() > 0) return

        postService.write("user1")
        postService.write("user2")
        postService.write("user3")
    }
}
