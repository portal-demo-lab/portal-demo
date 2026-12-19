# 作業のルール（デモ）

- ブランチ：develop から feature/<内容> を作る。develop と main への直接 push はしない
- PR：feature → develop。CI の成功とレビュー承認1名でマージ（squash）。マージ後にブランチを削除
- ワークフロー（.github/）の変更は、保守チームのレビューが必須（CODEOWNERS）
- タグ：ST.x.x.x でステージング、PROD.x.x.x で本番へ配布。PROD タグを作れるのは保守チームだけ
- 本番：production 環境の承認者が承認してから配布される