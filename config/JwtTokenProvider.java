package com.example.finalshop.config;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenProvider {
    @Value("${app.jwtSecret}")
	private String jwtSecret;
	
    
    @Value("${app.jwtExpirationInMs}")
    private int jwtExpirationInMs;
    
    
    public String generateToken(Authentication authentication) {
    	
    	String username=authentication.getName();
    		
    	Date now =new Date();
    	
    	Date expiryDate=new Date(now.getTime()+jwtExpirationInMs);
    	
    	return Jwts.builder().setSubject(username)
    			.setIssuedAt(new Date()).setExpiration(expiryDate)
    			.signWith(Keys.hmacShaKeyFor(jwtSecret.getBytes()), SignatureAlgorithm.HS512).compact();
    
    	
    }
		
	public String getUsernameFromJWT(String token) { 
		
		Claims claims = Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(jwtSecret.getBytes()))
                .build()
                .parseClaimsJws(token)
                .getBody();
		
		return claims.getSubject();	
		
	}
	
	public boolean validateToken(String authToken) {
		try {
			
			Jwts.parserBuilder().setSigningKey(Keys.hmacShaKeyFor(jwtSecret.getBytes())).build().parseClaimsJws(authToken);			
			return true;			
		}catch(Exception ex) {		
			System.out.println("JWT token sehvdir ve ya vaxti bitib:"+ex.getMessage());
			return false;
		}
	}
}