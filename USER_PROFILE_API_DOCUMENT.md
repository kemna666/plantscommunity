# 用户个人信息接口文档

## 1. 概述

本文档详细描述了前端如何通过API接口获取和修改用户个人信息。所有接口都遵循统一的响应格式，并需要通过JWT令牌进行身份验证。

## 2. 认证机制

所有用户个人信息相关的接口都需要在请求头中包含有效的JWT令牌：

```
Authorization: Bearer <token>
```

## 3. 统一响应格式

### 3.1 成功响应格式
```json
{
  "status": "success",
  "data": {...},
  "timestamp": "2025-09-26T10:00:00Z",
  "version": "1.0"
}
```

### 3.2 错误响应格式
```json
{
  "status": "error",
  "message": "错误描述",
  "code": 400,
  "timestamp": "2025-09-26T10:00:00Z"
}
```

## 4. 接口列表

### 4.1 获取当前用户信息

#### 接口地址
```
GET /api/users/me
```

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应格式
```json
{
  "status": "success",
  "data": {
    "id": 1,
    "username": "用户名",
    "phone": "手机号",
    "avatar": "头像URL",
    "introduction": "个人简介",
    "gender": "性别",
    "email": "邮箱",
    "following": 10,
    "followers": 20,
    "createdAt": "2025-09-26 10:00:00",
    "updatedAt": "2025-09-26 10:00:00"
  },
  "timestamp": "2025-09-26T10:00:00Z",
  "version": "1.0"
}
```

### 4.2 更新当前用户信息

#### 接口地址
```
PUT /api/users/me
```

#### 请求头
```
Authorization: Bearer <token>
Content-Type: application/json
```

#### 请求体
```json
{
  "username": "新用户名",
  "introduction": "新的个人简介",
  "avatar": "新的头像URL",
  "gender": "新性别",
  "email": "新邮箱"
}
```

#### 响应格式
```json
{
  "status": "success",
  "data": {
    "id": 1,
    "username": "新用户名",
    "phone": "手机号",
    "avatar": "新的头像URL",
    "introduction": "新的个人简介",
    "gender": "新性别",
    "email": "新邮箱",
    "following": 10,
    "followers": 20,
    "createdAt": "2025-09-26 10:00:00",
    "updatedAt": "2025-09-26 10:00:00"
  },
  "timestamp": "2025-09-26T10:00:00Z",
  "version": "1.0"
}
```

### 4.3 单独更新用户头像

#### 接口地址
```
PUT /api/users/{id}/avatar
```

#### 请求参数
- `id`: 用户ID（路径参数）
- `avatarUrl`: 头像URL（请求参数）

#### 请求头
```
Authorization: Bearer <token>
Content-Type: application/x-www-form-urlencoded
```

#### 请求示例
```
PUT /api/users/1/avatar?avatarUrl=https://example.com/avatar.jpg
```

#### 响应格式
```json
{
  "status": "success",
  "data": {},
  "message": "操作成功",
  "code": 200,
  "timestamp": "2025-09-26T10:00:00Z",
  "version": "1.0"
}
```

### 4.4 单独更新用户个人简介

#### 接口地址
```
PUT /api/users/{id}/introduction
```

#### 请求参数
- `id`: 用户ID（路径参数）
- `introduction`: 个人简介（请求参数）

#### 请求头
```
Authorization: Bearer <token>
Content-Type: application/x-www-form-urlencoded
```

#### 请求示例
```
PUT /api/users/1/introduction?introduction=新的个人简介
```

#### 响应格式
```json
{
  "status": "success",
  "data": {},
  "message": "操作成功",
  "code": 200,
  "timestamp": "2025-09-26T10:00:00Z",
  "version": "1.0"
}
```

### 4.5 单独更新用户性别

#### 接口地址
```
PUT /api/users/{id}/gender
```

#### 请求参数
- `id`: 用户ID（路径参数）
- `gender`: 性别（请求参数）

#### 请求头
```
Authorization: Bearer <token>
Content-Type: application/x-www-form-urlencoded
```

#### 请求示例
```
PUT /api/users/1/gender?gender=男
```

#### 响应格式
```json
{
  "status": "success",
  "data": {},
  "message": "操作成功",
  "code": 200,
  "timestamp": "2025-09-26T10:00:00Z",
  "version": "1.0"
}
```

## 5. 字段说明

| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | Long | 用户唯一标识 |
| username | String | 用户名 |
| phone | String | 手机号 |
| avatar | String | 头像URL |
| introduction | String | 个人简介 |
| gender | String | 性别（男/女/hidden）|
| email | String | 邮箱地址 |
| following | Integer | 关注数 |
| followers | Integer | 粉丝数 |
| createdAt | String | 创建时间 |
| updatedAt | String | 更新时间 |

## 6. 错误码说明

| 错误码 | 说明 |
|--------|------|
| 400 | 请求参数错误 |
| 401 | 未提供有效的认证令牌 |
| 404 | 用户不存在 |
| 500 | 服务器内部错误 |

## 7. 使用示例

### 7.1 获取当前用户信息（JavaScript/fetch）

```javascript
async function getCurrentUser() {
  try {
    const response = await fetch('/api/users/me', {
      method: 'GET',
      headers: {
        'Authorization': 'Bearer ' + localStorage.getItem('token'),
        'Content-Type': 'application/json'
      }
    });
    
    const result = await response.json();
    
    if (result.status === 'success') {
      console.log('用户信息:', result.data);
      return result.data;
    } else {
      console.error('获取用户信息失败:', result.message);
      return null;
    }
  } catch (error) {
    console.error('请求失败:', error);
    return null;
  }
}
```

### 7.2 更新当前用户信息（JavaScript/fetch）

```javascript
async function updateUserInfo(userInfo) {
  try {
    const response = await fetch('/api/users/me', {
      method: 'PUT',
      headers: {
        'Authorization': 'Bearer ' + localStorage.getItem('token'),
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(userInfo)
    });
    
    const result = await response.json();
    
    if (result.status === 'success') {
      console.log('用户信息更新成功:', result.data);
      return result.data;
    } else {
      console.error('更新用户信息失败:', result.message);
      return null;
    }
  } catch (error) {
    console.error('请求失败:', error);
    return null;
  }
}

// 使用示例
updateUserInfo({
  username: '新用户名',
  introduction: '新的个人简介',
  avatar: 'https://example.com/avatar.jpg',
  gender: '男',
  email: 'newemail@example.com'
});
```

### 7.3 单独更新用户头像（JavaScript/fetch）

```javascript
async function updateUserAvatar(userId, avatarUrl) {
  try {
    const response = await fetch(`/api/users/${userId}/avatar?avatarUrl=${encodeURIComponent(avatarUrl)}`, {
      method: 'PUT',
      headers: {
        'Authorization': 'Bearer ' + localStorage.getItem('token')
      }
    });
    
    const result = await response.json();
    
    if (result.status === 'success') {
      console.log('头像更新成功');
      return true;
    } else {
      console.error('更新头像失败:', result.message);
      return false;
    }
  } catch (error) {
    console.error('请求失败:', error);
    return false;
  }
}
```

## 8. 注意事项

1. 所有请求必须包含有效的JWT令牌
2. 用户只能访问和修改自己的信息
3. 头像URL应该是可公开访问的图片地址
4. 性别字段建议使用标准值（如：男、女、hidden）
5. 邮箱字段需要符合邮箱格式
6. 个人简介建议限制在合理长度内（如200字符以内）
7. 单独更新字段的接口需要确保用户ID与当前登录用户一致

## 9. 安全性说明

1. 系统通过JWT令牌验证用户身份
2. 用户只能操作自己的数据，无法访问或修改其他用户的信息
3. 所有敏感操作都经过权限验证
4. 密码等敏感信息不会通过这些接口返回或修改

## 10. 频率限制

为了防止滥用，系统对用户信息访问和修改接口实施了频率限制：
- 同一设备在1小时内对同一接口的请求次数不得超过10000次
- 超过限制时会返回429状态码和"請勿頻繁操作"的提示信息
- 可通过配置文件中的`frequency.limit.enabled`参数控制是否启用频率限制