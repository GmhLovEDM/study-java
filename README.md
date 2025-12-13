```mermaid
flowchart TD
    domain实体类
    Controller请求 --> Service业务 --> Mapper数据库访问
```

```mermaid
flowchart TD
    A[Controller] --> B[Service]
    B --> C[Mapper]

    B --> D{业务异常?}
    D -- 是 --> E[抛出 BizException]
    E --> F[GlobalExceptionHandler 捕获]
    F --> A
```