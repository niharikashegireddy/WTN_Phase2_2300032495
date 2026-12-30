# Exercise 1 — Generate REST API test cases using GenAI

## Example API
`POST /api/students`

Request:
```json
{
  "name": "Asha",
  "email": "asha@example.com",
  "department": "CSE"
}
```

Expected successful response: HTTP 201 Created, with generated student ID and submitted fields.

## Sample test cases
| ID | Scenario | Input/condition | Expected result |
|---|---|---|---|
| TC01 | Create valid student | All fields valid | 201 Created |
| TC02 | Missing name | `name` omitted | 400 Bad Request |
| TC03 | Blank name | `name` is empty | 400 Bad Request |
| TC04 | Invalid email | `email` = `asha@` | 400 Bad Request |
| TC05 | Duplicate email | Existing email reused | 409 Conflict (if uniqueness is enforced) |
| TC06 | Missing department | `department` omitted | 400 if required; otherwise documented default |
| TC07 | Unsupported content type | Send non-JSON content | 415 Unsupported Media Type |
| TC08 | Read existing student | `GET /api/students/1` | 200 OK |
| TC09 | Read unknown student | `GET /api/students/9999` | 404 Not Found |
| TC10 | Delete existing student | `DELETE /api/students/1` | 204 No Content (if API uses this convention) |

## GenAI prompt
Act as a senior Spring Boot QA engineer. Based only on the endpoint contract and validation rules I provide, generate positive, negative, boundary, and security-oriented REST API test cases. For each, provide test ID, HTTP method, endpoint, request body, expected status, expected response, and purpose. Clearly mark assumptions. Do not invent implemented behavior. Suggest Postman tests and MockMvc tests separately.

## Student task
Add at least five additional test cases, execute the API with Postman, and record actual versus expected results.
