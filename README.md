# portal-demo

GitHub による内製保守の勉強会で使うデモ用リポジトリです。実在のシステムとは関係ありません。

- `/greeting`：あいさつを返す API
- `/version`：配布されたタグ・コミット・環境を返す API

ワークフローは「入口」（ci / cd-dev / cd-st / cd-prod）と「本体」（reusable-ci / reusable-cd）に分かれています。