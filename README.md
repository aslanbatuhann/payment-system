# 💳 Payment System - SOLID Example

## 📌 Açıklama

Bu projede, mevcut bir ödeme sistemine yeni bir ödeme yöntemi **SOLID prensiplerine uygun şekilde** entegre edilmiştir.

## 💳 Ödeme Yöntemleri

* Mevcut: **Credit Card**
* Yeni: **PayPal**

Yeni ödeme yöntemi eklemek için mevcut kod değiştirilmemiş, sadece yeni bir implementasyon eklenmiştir.

## 🚀 API

**POST** `/api/payments`

### Request

```json
{
  "paymentType": "creditCard",
  "amount": 100
}
```

### Response

```json
{
  "message": "Ödeme başarıyla tamamlandı",
  "paymentType": "creditCard",
  "amount": 100.0
}
```

---

## 🧪 Test

### Credit Card

![Credit Card Test](images/creditcard.PNG)

### PayPal

![PayPal Test](images/paypal.PNG)

---

## 🎯 Sonuç

Sistem, yeni ödeme yöntemleri eklenebilecek şekilde esnek ve genişletilebilir hale getirilmiştir.
