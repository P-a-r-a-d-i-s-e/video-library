package com.sololevelingdev.service.mapper;

public interface Mapper<F, T> {

    T mapFrom (F object);
}
