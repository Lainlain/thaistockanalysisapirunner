# Build stage
FROM golang:1.21-alpine AS builder

# Install dependencies
RUN apk add --no-cache git make tzdata

WORKDIR /build

# Copy go mod files
COPY go.mod go.sum ./
RUN go mod download

# Copy source code
COPY . .

# Build binary
RUN CGO_ENABLED=0 GOOS=linux go build \
    -ldflags="-w -s" \
    -o analyzer \
    cmd/analyzer/main.go

# Runtime stage
FROM alpine:latest

# Install CA certificates and timezone data
RUN apk --no-cache add ca-certificates tzdata

WORKDIR /app

# Copy binary from builder
COPY --from=builder /build/analyzer .

# Copy config
COPY --from=builder /build/config ./config

# Create non-root user
RUN addgroup -g 1000 analyzer && \
    adduser -D -u 1000 -G analyzer analyzer && \
    chown -R analyzer:analyzer /app

USER analyzer

# Set timezone
ENV TZ=Asia/Yangon

# Health check
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
    CMD pgrep analyzer || exit 1

# Run
CMD ["./analyzer", "-config", "config/config.yaml"]
