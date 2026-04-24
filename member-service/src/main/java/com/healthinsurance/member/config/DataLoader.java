package com.healthinsurance.member.config;

import com.healthinsurance.member.model.Member;
import com.healthinsurance.member.repository.MemberRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner loadMembers(MemberRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Member m1 = new Member();
                m1.setFullName("Ravi Kumar");
                m1.setAge(68);
                m1.setGender("Male");
                m1.setAnnualIncome(250000.0);
                m1.setFamilySize(2);
                m1.setPhone("9000000001");
                m1.setCity("Hyderabad");

                Member m2 = new Member();
                m2.setFullName("Anitha Reddy");
                m2.setAge(30);
                m2.setGender("Female");
                m2.setAnnualIncome(120000.0);
                m2.setFamilySize(3);
                m2.setPhone("9000000002");
                m2.setCity("Warangal");

                repository.saveAll(List.of(m1, m2));
            }
        };
    }
}
