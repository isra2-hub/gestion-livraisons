package com.fsb.projet1.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.fsb.projet1.services.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
//jwtfilter y9ra jwt w ytl3 tb3a ama user
@Component 
//OncePerRequestFilter garantit que le filtre est exécuté une seule fois pour chaque requête.
public class JwtFilter extends OncePerRequestFilter {
    private final JwtService jwtservice;
    private final UserDetailsService userDetailsService;
    public  JwtFilter(JwtService jwtService,UserDetailsService userDetailsService){
        this.jwtservice=jwtService;
        this.userDetailsService=userDetailsService;

    }
    @Override 
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {
                //authHeader = "Bearer ABC123" yrj3li l  code 3ibra bit9t t3rif mt3 client eli d5l
                String authHeader=request.getHeader("Authorization");
                //client null w ella m3ndouch barer eli fih el code pas de JWT
                if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                            filterChain.doFilter(request, response);
                            return ;
                }
        //yrj3li el code brk sans Bearer
        String token=authHeader.substring(7);
        String email = jwtservice.ExtractEmail(token);
        UserDetails userDetails=userDetailsService.loadUserByUsername(email);
        //n9oulou l spring htha l user eli 3ml l requete
        UsernamePasswordAuthenticationToken authentication =
        new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
                //yjib l role mt3 user
                userDetails.getAuthorities()
        );
        //SecurityContextHolder y5zn fi spring security chkn user l7ali fi authentication
        SecurityContextHolder.getContext()
        .setAuthentication(authentication);
        filterChain.doFilter(request, response);
        
    }
    
    
}
