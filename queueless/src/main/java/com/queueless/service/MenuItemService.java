package com.queueless.service;

import com.queueless.entity.MenuItem;

import java.util.List;

public interface MenuItemService {

    MenuItem saveMenuItem(MenuItem menuItem);

    List<MenuItem> getAllMenuItems();
}