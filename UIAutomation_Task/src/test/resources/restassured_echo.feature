Feature: Verify GET and POST to echo.free.beeceptor.com

  Scenario: GET request should return path, ip and headers
    Given a GET request to "https://echo.free.beeceptor.com/sample-request?author=beeceptor"
    Then response should contain path "sample-request" and header "Host"

  Scenario: POST request should return posted payload fields
    Given a POST request to "http://echo.free.beeceptor.com/sample-request?author=beeceptor" with payload
      """
      {
        "order_id": "12345",
        "customer": {
          "name": "Jane Smith",
          "email": "janesmith@example.com",
          "phone": "1-987-654-3210",
          "address": {
            "street": "456 Oak Street",
            "city": "Metropolis",
            "state": "NY",
            "zipcode": "10001",
            "country": "USA"
          }
        },
        "items": [
          {
            "product_id": "A101",
            "name": "Wireless Headphones",
            "quantity": 1,
            "price": 79.99
          },
          {
            "product_id": "B202",
            "name": "Smartphone Case",
            "quantity": 2,
            "price": 15.99
          }
        ],
        "payment": {
          "method": "credit_card",
          "transaction_id": "txn_67890",
          "amount": 111.97,
          "currency": "USD"
        },
        "shipping": {
          "method": "standard",
          "cost": 5.99,
          "estimated_delivery": "2024-11-15"
        },
        "order_status": "processing",
        "created_at": "2024-11-07T12:00:00Z"
      }
      """
    Then the response should contain "order_id" with value "12345"
    And customer name should be "Jane Smith"
    And payment.amount should be 111.97
