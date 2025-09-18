# User Management API 명세서

## 개요
Spring Boot 기반의 사용자 관리 시스템 API입니다. 사용자의 생성, 조회, 수정, 삭제(CRUD) 기능을 제공합니다.

**Base URL**: `http://localhost:8080`

---

## 엔드포인트 목록

### 1. 사용자 목록 조회 (부서별 필터링)
**GET** `/user`

특정 부서(part)에 속한 사용자들을 조회합니다.

#### Request Parameters
| 파라미터 | 타입 | 필수 | 설명 |
|---------|------|------|------|
| `part` | String | ✅ | 조회할 부서명 |

#### Request Example
```http
GET /user?part=개발팀
```

#### Response
**Status Code**: `200 OK`

**Response Body**:
```json
[
  {
    "id": 1,
    "name": "김철수",
    "age": 25,
    "part": "개발팀"
  },
  {
    "id": 2,
    "name": "이영희",
    "age": 28,
    "part": "개발팀"
  }
]
```

---

### 2. 사용자 생성
**POST** `/user`

새로운 사용자를 생성합니다.

#### Request Body
```json
{
  "user_name": "홍길동",
  "user_age": 30,
  "pard_part": "마케팅팀"
}
```

#### Request Body Schema
| 필드 | 타입 | 필수 | 설명 |
|------|------|------|------|
| `user_name` | String | ✅ | 사용자 이름 |
| `user_age` | Integer | ✅ | 사용자 나이 |
| `pard_part` | String | ✅ | 소속 부서 |

#### Response
**Status Code**: `200 OK`

응답 본문 없음 (void)

#### Request Example
```http
POST /user
Content-Type: application/json

{
  "user_name": "홍길동",
  "user_age": 30,
  "pard_part": "마케팅팀"
}
```

---

### 3. 사용자 정보 수정
**PATCH** `/user/{id}`

기존 사용자의 정보를 수정합니다.

#### Path Parameters
| 파라미터 | 타입 | 필수 | 설명 |
|---------|------|------|------|
| `id` | Long | ✅ | 수정할 사용자의 ID |

#### Request Body
```json
{
  "user_name": "홍길동",
  "user_age": 31,
  "pard_part": "기획팀"
}
```

#### Request Body Schema
| 필드 | 타입 | 필수 | 설명 |
|------|------|------|------|
| `user_name` | String | ✅ | 수정할 사용자 이름 |
| `user_age` | Integer | ✅ | 수정할 사용자 나이 |
| `pard_part` | String | ✅ | 수정할 소속 부서 |

#### Response
**Status Code**: `200 OK`

응답 본문 없음 (void)

#### Request Example
```http
PATCH /user/1
Content-Type: application/json

{
  "user_name": "홍길동",
  "user_age": 31,
  "pard_part": "기획팀"
}
```

---

### 4. 사용자 삭제
**DELETE** `/user/{id}`

특정 사용자를 삭제합니다.

#### Path Parameters
| 파라미터 | 타입 | 필수 | 설명 |
|---------|------|------|------|
| `id` | Long | ✅ | 삭제할 사용자의 ID |

#### Response
**Status Code**: `200 OK`

응답 본문 없음 (void)

#### Request Example
```http
DELETE /user/1
```

---

## 데이터 모델

### User Entity
사용자 정보를 나타내는 기본 엔티티입니다.

```json
{
  "id": 1,
  "name": "홍길동",
  "age": 30,
  "part": "개발팀"
}
```

| 필드 | 타입 | 설명 |
|------|------|------|
| `id` | Long | 사용자 고유 식별자 (자동 생성) |
| `name` | String | 사용자 이름 |
| `age` | Integer | 사용자 나이 |
| `part` | String | 소속 부서 |

---

## 에러 처리

### 일반적인 HTTP 상태 코드
- `200 OK`: 요청 성공
- `400 Bad Request`: 잘못된 요청 (필수 파라미터 누락 등)
- `404 Not Found`: 리소스를 찾을 수 없음
- `500 Internal Server Error`: 서버 내부 오류

---

## 프론트엔드 개발 가이드

### 1. 사용자 목록 조회 예시 (JavaScript)
```javascript
// 특정 부서의 사용자 목록 조회
async function getUsersByPart(part) {
  try {
    const response = await fetch(`/user?part=${encodeURIComponent(part)}`);
    const users = await response.json();
    return users;
  } catch (error) {
    console.error('사용자 조회 실패:', error);
  }
}
```

### 2. 사용자 생성 예시 (JavaScript)
```javascript
// 새 사용자 생성
async function createUser(userData) {
  try {
    const response = await fetch('/user', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        user_name: userData.name,
        user_age: userData.age,
        pard_part: userData.part
      })
    });
    
    if (response.ok) {
      console.log('사용자 생성 성공');
    }
  } catch (error) {
    console.error('사용자 생성 실패:', error);
  }
}
```

### 3. 사용자 수정 예시 (JavaScript)
```javascript
// 사용자 정보 수정
async function updateUser(userId, userData) {
  try {
    const response = await fetch(`/user/${userId}`, {
      method: 'PATCH',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        user_name: userData.name,
        user_age: userData.age,
        pard_part: userData.part
      })
    });
    
    if (response.ok) {
      console.log('사용자 수정 성공');
    }
  } catch (error) {
    console.error('사용자 수정 실패:', error);
  }
}
```

### 4. 사용자 삭제 예시 (JavaScript)
```javascript
// 사용자 삭제
async function deleteUser(userId) {
  try {
    const response = await fetch(`/user/${userId}`, {
      method: 'DELETE'
    });
    
    if (response.ok) {
      console.log('사용자 삭제 성공');
    }
  } catch (error) {
    console.error('사용자 삭제 실패:', error);
  }
}
```

---

## 주의사항

1. **필드명 매핑**: 
   - Request DTO에서는 `user_name`, `user_age`, `pard_part` 사용
   - Response에서는 `name`, `age`, `part` 사용

2. **CORS 설정**: 
   - 프로젝트에 CORS 설정이 포함되어 있어 프론트엔드에서 API 호출 가능

3. **Swagger 문서**: 
   - Swagger UI를 통해 실시간 API 테스트 가능
   - URL: `http://localhost:8080/swagger-ui.html`

4. **데이터 검증**: 
   - 필수 필드 누락 시 400 에러 발생
   - 나이는 양의 정수여야 함
