#!/bin/bash
set -e

print_json() {
  local data="$1"
  if command -v jq >/dev/null 2>&1; then
    echo "$data" | jq .
  else
    echo "$data"
  fi
}

echo "=== 1. LISTAR HOTÉIS ==="
RESPONSE=$(curl -s http://localhost:8080/api/hotels)
print_json "$RESPONSE"
echo -e "\n"

echo "=== 2. LISTAR QUARTOS DO HOTEL 1 ==="
RESPONSE=$(curl -s http://localhost:8080/api/hotels/1/rooms)
print_json "$RESPONSE"
echo -e "\n"

echo "=== 3. QUARTOS DISPONÍVEIS HOTEL 1 ==="
RESPONSE=$(curl -s "http://localhost:8080/api/hotels/1/rooms/available?checkIn=2026-07-01&checkOut=2026-07-05")
print_json "$RESPONSE"
echo -e "\n"

echo "=== 4. CRIAR UMA RESERVA ==="
RESERVATION_JSON='{
  "hotelId": 1,
  "roomType": "STANDARD",
  "guestName": "João Silva",
  "guestEmail": "joao@email.com",
  "checkIn": "2026-07-01",
  "checkOut": "2026-07-05",
  "extras": ["BREAKFAST", "PARKING"],
  "paymentMethod": "CREDIT_CARD"
}'

RESPONSE=$(curl -s -X POST -H "Content-Type: application/json" -d "$RESERVATION_JSON" http://localhost:8080/api/reservations)
print_json "$RESPONSE"
echo -e "\n"

echo "=== 5. BUSCAR RESERVA CRIADA ==="
RESPONSE=$(curl -s http://localhost:8080/api/reservations/1)
print_json "$RESPONSE"
echo -e "\n"

echo "=== 6. QUARTOS DISPONÍVEIS DEPOIS DA RESERVA (STANDARD DEVE ESTAR OCUPADO/INDISPONÍVEL) ==="
RESPONSE=$(curl -s "http://localhost:8080/api/hotels/1/rooms/available?checkIn=2026-07-01&checkOut=2026-07-05")
print_json "$RESPONSE"
echo -e "\n"

echo "=== 7. TENTAR RESERVAR O MESMO QUARTO STANDARD NOVAMENTE (DEVE FALHAR/CONFLITO) ==="
RESPONSE=$(curl -s -X POST -H "Content-Type: application/json" -d "$RESERVATION_JSON" http://localhost:8080/api/reservations)
print_json "$RESPONSE"
echo -e "\n"

echo "=== 8. CANCELAR RESERVA ==="
RESPONSE=$(curl -s -X DELETE http://localhost:8080/api/reservations/1)
print_json "$RESPONSE"
echo -e "\n"

echo "=== 9. QUARTOS DISPONÍVEIS DEPOIS DO CANCELAMENTO (STANDARD DEVE RETORNAR) ==="
RESPONSE=$(curl -s "http://localhost:8080/api/hotels/1/rooms/available?checkIn=2026-07-01&checkOut=2026-07-05")
print_json "$RESPONSE"
echo -e "\n"

echo "=== 10. ADICIONAR UM NOVO QUARTO (FACTORY PATTERN) ==="
ROOM_JSON='{
  "number": "104",
  "type": "DELUXE"
}'
RESPONSE=$(curl -s -X POST -H "Content-Type: application/json" -d "$ROOM_JSON" http://localhost:8080/api/hotels/1/rooms)
print_json "$RESPONSE"
echo -e "\n"

echo "=== 11. LISTAR TODOS OS QUARTOS DO HOTEL 1 (104 DEVE ESTAR PRESENTE) ==="
RESPONSE=$(curl -s http://localhost:8080/api/hotels/1/rooms)
print_json "$RESPONSE"
echo -e "\n"
