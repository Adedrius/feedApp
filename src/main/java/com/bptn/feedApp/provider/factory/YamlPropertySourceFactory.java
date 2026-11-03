package com.bptn.feedApp.provider.factory;

import java.io.IOException;

import org.jspecify.annotations.Nullable;
import org.springframework.core.env.PropertySource;
import org.springframework.core.io.support.EncodedResource;
import org.springframework.core.io.support.PropertySourceFactory;

public class YamlPropertySourceFactory implements PropertySourceFactory {

	public YamlPropertySourceFactory() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public PropertySource<?> createPropertySource(@Nullable String name, EncodedResource resource) throws IOException {
		// TODO Auto-generated method stub
		return null;
	}

}
