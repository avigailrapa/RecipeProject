package com.example.recipetproject.config;
import com.example.recipetproject.Repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

import static org.springframework.http.HttpHeaders.AUTHORIZATION;
//מקבל בקשה → בודק אם יש טוקן.
//אם יש טוקן — שולף אימייל → בודק אם הטוקן תקף.
//אם תקף — מזהה את המשתמש ומחבר אותו ל־Spring Security.

@Component
public class JwtAuthFilter extends OncePerRequestFilter
{ // פילטר שמופעל פעם אחת בכל בקשה HTTP
    @Autowired
    private final JwtUtil jwtUtil;
    @Autowired
    private final UserRepository userRepository;

    public JwtAuthFilter(JwtUtil jwtUtil, UserRepository userRepository) {
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }

// מתודה שמופעלת בכל בקשה שמגיעה לשרת
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader(AUTHORIZATION);//שולפת את הטוקן
        String userName;
        String jwtToken;
        if (authHeader == null || !authHeader.startsWith("Bearer")) {
            filterChain.doFilter(request, response);
            return;
        }
        jwtToken = authHeader.substring(7);//חותך מהמקום ה7 בגלל bearer
       userName = jwtUtil.extractUserName(jwtToken);
//בודק אם עוד לא אותחל משתמש בSpring Security (שלא תהיה כפילות)
        if (userName!=null && SecurityContextHolder.getContext().getAuthentication() == null) {

            UserDetails userDetails = userRepository.findByEmail(userName);
            if (jwtUtil.isTokenValid(jwtToken, userDetails)) {
                UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                // מגדיר את המשתמש הזה כמחובר עבור Spring Security מרגע זה הוא יזוהה כמאומת בכל שאר הבקשה
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        filterChain.doFilter(request, response);
    }
}
