# 用户信息更新接口使用说明

## 接口概述

本文档说明如何使用经过鉴权的用户信息更新接口。用户可以通过JWT令牌更新自己的个人信息。

## 接口详情

### 1. 更新用户个人信息

**URL**: `/api/users/me`
**方法**: `PUT`
**描述**: 经过身份验证的用户可以更新自己的个人信息

#### 请求头
```
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json
```

#### 请求体
```json
{
  "username": "新用户名",
  "introduction": "个人简介",
  "avatar": "头像URL",
  "gender": "性别",
  "email": "邮箱地址"
}
```

#### 响应示例
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "id": 1,
    "username": "新用户名",
    "phone": "13800138000",
    "introduction": "个人简介",
    "avatar": "头像URL",
    "email": "邮箱地址",
    "gender": "性别",
    "createdAt": "2023-01-01 12:00:00",
    "updatedAt": "2023-01-02 12:00:00"
  }
}
```

### 2. 获取当前用户信息

**URL**: `/api/users/me`
**方法**: `GET`
**描述**: 获取经过身份验证的当前用户信息

#### 请求头
```
Authorization: Bearer <JWT_TOKEN>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "id": 1,
    "username": "用户名",
    "phone": "13800138000",
    "introduction": "个人简介",
    "avatar": "头像URL",
    "email": "邮箱地址",
    "gender": "性别",
    "createdAt": "2023-01-01 12:00:00",
    "updatedAt": "2023-01-02 12:00:00"
  }
}
```

## 使用流程

1. 用户首先通过登录接口获取JWT令牌
2. 在后续请求的Header中添加 `Authorization: Bearer <JWT_TOKEN>`
3. 调用 `/api/users/me` 接口进行个人信息更新或获取

## 注意事项

1. 用户只能更新自己的信息，无法修改其他用户的信息
2. 所有字段都是可选的，只需要提供需要更新的字段
3. 必须提供有效的JWT令牌才能访问这些接口
4. 如果JWT令牌过期或无效，接口将返回401错误