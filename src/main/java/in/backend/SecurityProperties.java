package in.backend;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@ConfigurationProperties(prefix = "app")
public class SecurityProperties {
	
	private Security security;
	
	@Data
	public static class Security{
		public boolean enabled;
		public List<String> roles;
	}
}
