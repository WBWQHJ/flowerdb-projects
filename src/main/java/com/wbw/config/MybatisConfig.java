package com.wbw.config;

import com.github.pagehelper.PageInterceptor;
import org.apache.ibatis.plugin.Interceptor;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.mapper.MapperScannerConfigurer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.Properties;


public class MybatisConfig {

//分页查询
    @Bean
    public PageInterceptor getPageInterceptor(){
        PageInterceptor pageInterceptor = new PageInterceptor();
        Properties properties = new Properties();
        properties.setProperty("value","ture");
        pageInterceptor.setProperties(properties);
        return  pageInterceptor;
    }
//核心工厂
    @Bean
    public SqlSessionFactoryBean getSqlSessionFactoryBean(@Autowired DataSource dataSource,@Autowired PageInterceptor pageInterceptor) throws IOException {
        SqlSessionFactoryBean sqlSessionFactoryBean=new SqlSessionFactoryBean();
        //设置数据源
        sqlSessionFactoryBean.setDataSource(dataSource);
        Interceptor[] plugins={pageInterceptor};
        sqlSessionFactoryBean.setPlugins(plugins);
        //设置别名
        sqlSessionFactoryBean.setTypeAliasesPackage("com.wbw.pojo");
        ResourcePatternResolver resolver=new PathMatchingResourcePatternResolver();//转成resource[]
        //设置映射文件的路径
        sqlSessionFactoryBean.setMapperLocations(resolver.getResources("classpath:mappers/**"));

        return sqlSessionFactoryBean;
    }

    @Bean
    public MapperScannerConfigurer getMapperScannerConfigurer(){
        MapperScannerConfigurer mapperScannerConfigurer=new MapperScannerConfigurer();
        mapperScannerConfigurer.setBasePackage("com.wbw.mapper");
        return mapperScannerConfigurer;
    }
}