# Лаб 15 — Git workflow, PR review, CI

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

**Оюутан:** Г. Саранчимэг (B232274001)

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2
Apache Maven 3.9.11
```

Maven төсөл: энгийн тооны машин + гурван хаалгатай CI.

## Тооны машины үйлдлүүд

`Calculator` нь бүхэл тооны нэмэх, хасах, үржүүлэх, хуваах үйлдлийг дэмжинэ. Хуваалт нь Java-ийн бүхэл тооны хуваалтын адил бутархай хэсгийг тэг рүү тасална; хуваагч `0` бол `IllegalArgumentException` шиднэ.

## CI-ийн хаалганууд (`mvn -B verify`)

1. **Checkstyle** — кодын хэв маяг (`checkstyle.xml`), зөрчил байвал шууд улаан
2. **Surefire** — нэгжийн тестүүд, нэг ч тест унавал улаан
3. **JaCoCo** — шугамын хамралт **80%-иас доош** бол улаан

## Хэсэг 1: `main` хамгаалалт

`Protect main branch` ruleset идэвхтэй; зөвхөн `main`-д үйлчилнэ. PR шаардана (solo хувилбар тул approvals = 0), `build` status check болон up-to-date branch шаардана, force push хориглоно, bypass list хоосон.

Шууд push-ийн туршилт татгалзсан: `GH013: Repository rule violations found for refs/heads/main`, `Changes must be made through a pull request`, `Required status check "build" is expected`. Бүрэн гаралт: `results/direct-push-rejected.txt`.

## Локал ажиллуулах

```bash
mvn verify
```

## Ажлын урсгал

Шууд `main`-д push хийхгүй! Feature branch -> PR -> review -> CI ногоон -> merge.
Дэлгэрэнгүйг лабораторийн удирдамжаас харна уу.

## Review

PR бүрийг `review-checklist.md`-ээр шалгана.

## Хэсэг 2–3: PR #1 ба review

[PR #1](https://github.com/Saraanaa/lab-15/pull/1) дээр хоёр boundary асуултыг inline байдлаар бичиж, хоёуланд нь тайлбар хариу өгсөн. AI review-ийн дэлгэрэнгүй [review-ai.md](./review-ai.md)-д байна.

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| `multiply`-ийн `int` overflow-ийн үр дүн тестгүй байсан | Зөв байдал / BVA | Java `int` wrap-around-ийг зориуд хадгалж, boundary тестээр баталгаажуулсан |
| `Integer.MIN_VALUE / -1` тусгай тохиолдол тестгүй байсан | Зөв байдал / BVA | Java-ийн `int` үр дүнг regression тестээр баталгаажуулсан |
