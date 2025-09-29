# 文章API接口文档

## 1. 文章数据结构

### Article 对象

| 字段名 | 类型 | 描述 | 示例 |
|--------|------|------|------|
| id | Long | 文章唯一标识符 | 1 |
| title | String | 文章标题 | "室内观叶植物养护大全" |
| content | String | 文章内容 | "室内观叶植物不仅能够美化环境..." |
| author | String | 作者名称 | "张三" |
| authorId | Long | 作者ID | 123 |
| create_time | String | 创建时间 (格式: yyyy-MM-dd HH:mm:ss) | "2023-01-01 12:00:00" |
| likes | Integer | 点赞数 | 30 |
| views | Integer | 浏览数 | 180 |
| collections | Integer | 收藏数 | 15 |
| comments | Integer | 评论数 | 5 |
| coverImage | String | 封面图片URL | "/uploads/cover1.jpg" |
| imageUrls | String | 文章内图片URL列表 | "[\"/uploads/img1.jpg\", \"/uploads/img2.jpg\"]" |

## 2. API 响应格式

所有API接口都使用统一的响应格式：

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {}
}
```

### 响应状态码

| 状态码 | 描述 |
|--------|------|
| 200 | 操作成功 |
| 400 | 参数错误 |
| 401 | 未授权/认证失败 |
| 403 | 权限不足 |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

## 3. 文章相关接口

### 3.1 获取文章列表

**接口地址**: `GET /api/articles`

**请求参数**:
| 参数名 | 类型 | 必填 | 默认值 | 描述 |
|--------|------|------|--------|------|
| page | Integer | 否 | 0 | 页码 |
| size | Integer | 否 | 10 | 每页条数 |

**响应示例**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "data": [
      {
        "id": 1,
        "title": "室内观叶植物养护大全",
        "content": "室内观叶植物不仅能够美化环境...",
        "author": "张三",
        "authorId": 123,
        "create_time": "2023-01-01 12:00:00",
        "likes": 30,
        "views": 180,
        "collections": 15,
        "comments": 5,
        "coverImage": "/uploads/cover1.jpg",
        "imageUrls": "[\"/uploads/img1.jpg\", \"/uploads/img2.jpg\"]"
      }
    ],
    "totalElements": 100,
    "totalPages": 10,
    "size": 10,
    "number": 0,
    "numberOfElements": 10
  }
}
```

### 3.2 获取文章详情

**接口地址**: `GET /api/articles/{id}`

**路径参数**:
| 参数名 | 类型 | 必填 | 描述 |
|--------|------|------|------|
| id | Long | 是 | 文章ID |

**响应示例**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "id": 1,
    "title": "室内观叶植物养护大全",
    "content": "室内观叶植物不仅能够美化环境...",
    "author": "张三",
    "authorId": 123,
    "create_time": "2023-01-01 12:00:00",
    "likes": 30,
    "views": 180,
    "collections": 15,
    "comments": 5,
    "coverImage": "/uploads/cover1.jpg",
    "imageUrls": "[\"/uploads/img1.jpg\", \"/uploads/img2.jpg\"]"
  }
}
```

### 3.3 创建文章

**接口地址**: `POST /api/articles`

**请求体**:
```json
{
  "title": "新文章标题",
  "content": "文章内容",
  "author": "作者名称",
  "authorId": 123
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "id": 2,
    "title": "新文章标题",
    "content": "文章内容",
    "author": "作者名称",
    "authorId": 123,
    "create_time": "2023-01-02 12:00:00",
    "likes": 0,
    "views": 0,
    "collections": 0,
    "comments": 0
  }
}
```

### 3.4 更新文章

**接口地址**: `PUT /api/articles/{id}`

**路径参数**:
| 参数名 | 类型 | 必填 | 描述 |
|--------|------|------|------|
| id | Long | 是 | 文章ID |

**请求体**:
```json
{
  "title": "更新后的标题",
  "content": "更新后的内容"
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "id": 1,
    "title": "更新后的标题",
    "content": "更新后的内容",
    "author": "张三",
    "authorId": 123,
    "create_time": "2023-01-01 12:00:00",
    "likes": 30,
    "views": 180,
    "collections": 15,
    "comments": 5
  }
}
```

### 3.5 删除文章

**接口地址**: `DELETE /api/articles/{id}`

**路径参数**:
| 参数名 | 类型 | 必填 | 描述 |
|--------|------|------|------|
| id | Long | 是 | 文章ID |

**响应示例**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {}
}
```

### 3.6 删除自己的文章（需认证）

**接口地址**: `DELETE /api/articles/{id}/me`

**请求头**:
```
Authorization: Bearer <JWT_TOKEN>
```

**路径参数**:
| 参数名 | 类型 | 必填 | 描述 |
|--------|------|------|------|
| id | Long | 是 | 文章ID |

**响应示例**:
```json
{
  "code": 200,
  "message": "文章删除成功",
  "data": {}
}
```

### 3.7 点赞文章

**接口地址**: `POST /api/articles/{id}/like`

**路径参数**:
| 参数名 | 类型 | 必填 | 描述 |
|--------|------|------|------|
| id | Long | 是 | 文章ID |

**响应示例**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {}
}
```

### 3.8 取消点赞文章

**接口地址**: `DELETE /api/articles/{id}/like`

**路径参数**:
| 参数名 | 类型 | 必填 | 描述 |
|--------|------|------|------|
| id | Long | 是 | 文章ID |

**响应示例**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {}
}
```

### 3.9 获取用户的文章列表

**接口地址**: `GET /api/articles/user/{userId}`

**路径参数**:
| 参数名 | 类型 | 必填 | 描述 |
|--------|------|------|------|
| userId | Long | 是 | 用户ID |

**请求参数**:
| 参数名 | 类型 | 必填 | 默认值 | 描述 |
|--------|------|------|--------|------|
| page | Integer | 否 | 0 | 页码 |
| size | Integer | 否 | 10 | 每页条数 |

**响应示例**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "data": [
      {
        "id": 1,
        "title": "室内观叶植物养护大全",
        "content": "室内观叶植物不仅能够美化环境...",
        "author": "张三",
        "authorId": 123,
        "create_time": "2023-01-01 12:00:00",
        "likes": 30,
        "views": 180,
        "collections": 15,
        "comments": 5
      }
    ],
    "totalElements": 5,
    "totalPages": 1,
    "size": 10,
    "number": 0,
    "numberOfElements": 5
  }
}
```

### 3.10 获取用户点赞的文章列表

**接口地址**: `GET /api/articles/user/{userId}/liked`

**路径参数**:
| 参数名 | 类型 | 必填 | 描述 |
|--------|------|------|------|
| userId | Long | 是 | 用户ID |

**请求参数**:
| 参数名 | 类型 | 必填 | 默认值 | 描述 |
|--------|------|------|--------|------|
| page | Integer | 否 | 0 | 页码 |
| size | Integer | 否 | 10 | 每页条数 |

**响应示例**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "data": [
      {
        "id": 2,
        "title": "多肉植物品种推荐",
        "content": "多肉植物凭借其萌萌的外表...",
        "author": "李四",
        "authorId": 124,
        "create_time": "2023-01-01 13:00:00",
        "likes": 45,
        "views": 230,
        "collections": 20,
        "comments": 8
      }
    ],
    "totalElements": 3,
    "totalPages": 1,
    "size": 10,
    "number": 0,
    "numberOfElements": 3
  }
}
```

### 3.11 上传文章图片

**接口地址**: `POST /api/articles/upload-image`

**请求头**:
```
Content-Type: multipart/form-data
```

**请求参数**:
| 参数名 | 类型 | 必填 | 描述 |
|--------|------|------|------|
| file | File | 是 | 要上传的图片文件 |

**响应示例**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "data": "/uploads/abc123def456.jpg"
  }
}
```

## 4. 错误响应示例

### 400 参数错误
```json
{
  "code": 400,
  "message": "Article ID is required",
  "data": {}
}
```

### 401 认证失败
```json
{
  "code": 401,
  "message": "未提供有效的认证令牌",
  "data": {}
}
```

### 403 权限不足
```json
{
  "code": 403,
  "message": "您没有权限删除此文章",
  "data": {}
}
```

### 404 资源不存在
```json
{
  "code": 404,
  "message": "文章不存在",
  "data": {}
}
```

### 500 服务器错误
```json
{
  "code": 500,
  "message": "删除文章失败: 数据库连接异常",
  "data": {}
}
```