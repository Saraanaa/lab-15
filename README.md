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

`Calculator` нь бүхэл тооны нэмэх, хасах, үржүүлэх, хуваах болон хувийн тооцооллыг дэмжинэ. Хуваалт нь Java-ийн бүхэл тооны хуваалтын адил бутархай хэсгийг тэг рүү тасална; хуваагч `0` бол `IllegalArgumentException` шиднэ. `percentOf(a, b)` нь `a * 100.0 / b`-ээр хувийг тооцож, `b == 0` үед `0` буцаана.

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

## Хэсэг 4: PR #2 — хувь тооцоолол

[PR #2](https://github.com/Saraanaa/lab-15/pull/2)-т `percentOf` нэмсэн. Эхний commit-д зориуд үлдээсэн naming, brace болон whitespace алдаанаас Checkstyle зургаан зөрчил илрүүлж улаан болсон; гаралт [pr2-1-checkstyle.txt](./results/pr2-1-checkstyle.txt)-д байна. Зөвхөн хэв маягийг зассаны дараа 12 тест амжилттай болсон ч JaCoCo 70% coverage харуулж, 80%-ийн шаардлагад хүрээгүй; гаралт [pr2-2-coverage.txt](./results/pr2-2-coverage.txt)-д байна. Энгийн хувь болон тэг хуваагчийн замын хоёр тест нэмсний дараа 14 тест, Checkstyle, coverage бүгд амжилттай болж GitHub `build` ногоон болсон; гаралт [mvn-verify-pr2-final.txt](./results/mvn-verify-pr2-final.txt)-д байна. Zero-divisor behavior-ийн inline асуултад хариулж, thread-ийг resolve хийсний дараа PR #2 squash merge хийгдсэн. Дэлгэрэнгүй review тэмдэглэл [review-ai.md](./review-ai.md)-д бий.

## Дүгнэлт

Энэ лабт GitHub repository-г starter commit-оор эхлүүлж, feature branch-аас PR нээх workflow ашиглав. `main` branch-ийг PR болон `build` status check шаарддаг ruleset-ээр хамгаалж, шууд push татгалзсаныг логт хадгалсан. PR #1-д үржүүлэх, хуваах үйлдэл болон boundary тестүүд нэмэгдэж, review-ийн хоёр олдвор тестээр баталгаажсаны дараа squash merge хийгдсэн. PR #2-ын эхний зориудын хэв маягийн алдаанууд Checkstyle-ийн зургаан зөрчлөөр илэрсэн. Зөвхөн хэв маягийг засахад 12 тест амжилттай боловч JaCoCo 70% coverage тул 80%-ийн босго унасан. Энгийн болон тэг хуваагчийн хоёр тест нэмсний дараа 14 тест, Checkstyle, coverage болон GitHub Actions бүгд амжилттай болсон. Zero-divisor behavior-ийн review асуултад тайлбар өгч thread-ийг resolve хийгээд PR #2 squash merge хийв. Энэ ажлын урсгал CI-ийн хаалга бүрийг дараалалтай ашиглаж, алдаа ба засварыг лог, review, тусдаа commit-уудаар нотлохын ач холбогдлыг харууллаа.
