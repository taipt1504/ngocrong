# Độ phủ test theo thẻ

Sinh bởi `python3 -I tools/bench/e2e/coverage.py --write` (workflow.md mục 2). Phủ: 41/43 thẻ (95.3 %).

| Nhóm | Thẻ | id | Unit | Integration | E2E gần nhất | Phủ |
|---|---|---|---|---|---|---|
| Auto luyện tập | Tàn sát | farm | FarmPlannerTest, CombatCoreTest | CatalogIntegrationTest | PASS 2026-11-07 04:21 | đủ |
| Auto luyện tập | Ngưỡng HP quái cần tấn công | farmhp | FarmPlannerTest | CatalogIntegrationTest | PASS 2026-11-07 12:10 | đủ |
| Auto luyện tập | Tự đánh | autohit | TargetKeeperTest | CatalogIntegrationTest | PASS 2026-11-07 05:24 | đủ |
| Auto luyện tập | Tự động đổi khu khi hết quái | farmhop | ZoneHopTest | CatalogIntegrationTest | PASS 2026-11-07 04:45 | đủ |
| Auto luyện tập | Chỉ định quái để đánh | farmmobs | FarmCardsTest | CatalogIntegrationTest | PASS 2026-11-07 12:18 | đủ |
| Auto luyện tập | Đánh siêu quái | farmsuper | FarmCardsTest | CatalogIntegrationTest | PASS 2026-11-07 16:19 | đủ |
| Auto luyện tập | Đóng băng quái | dbq | MobFreezeTest | CatalogIntegrationTest | PASS 2026-11-07 05:23 | đủ |
| Auto luyện tập | Tự hồi sinh bằng ngọc | hoisinh | DeadHomeTest | CatalogIntegrationTest | PASS 2026-11-07 14:49 | đủ |
| Auto luyện tập | Go back | goback | GoBackTaskTest | CatalogIntegrationTest | PASS 2026-11-07 04:49 | đủ |
| Auto luyện tập | Skill auto luyện tập | farmskill | SkillPickTest, StockAutoSkillTest | CatalogIntegrationTest | PASS 2026-11-07 05:13 | đủ |
| Auto skill | Đóng băng skill | skilllock | SkillPickTest | CatalogIntegrationTest | PASS 2026-11-07 05:25 | đủ |
| Auto skill | Skill được chọn | autoskill | SkillKeeperTest | CatalogIntegrationTest | PASS 2026-11-07 04:22 | đủ |
| Auto map | Map đích | mapgoal | SlotControllerTest | CatalogIntegrationTest | PASS 2026-11-07 04:38 | đủ |
| Auto map | Phương tiện | mapvehicle | CapsulePaceTest, MapRouteTest | CatalogIntegrationTest | PASS 2026-11-07 16:03 | đủ |
| Auto map | Tốc chạy | speed | RunSpeedTest | CatalogIntegrationTest | PASS 2026-11-07 04:24 | đủ |
| Auto boss | Boss cần auto đánh | bossauto | BossAttackTest | CatalogIntegrationTest | PASS 2026-11-07 14:49 | đủ |
| Auto boss | Rà boss | bossscan | SlotControllerTest | CatalogIntegrationTest | PASS 2026-11-07 13:52 | đủ |
| Auto boss | Đi săn boss được thông báo | bosshunt | BossHuntTest | CatalogIntegrationTest | PASS 2026-11-07 07:21 | đủ |
| Auto boss | Skill săn boss | bossskill | SkillKeeperTest | CatalogIntegrationTest | FAIL 2026-11-08 06:48 | **treo (người dùng 2026-11-08): chưa gặp boss trong 5 lượt** |
| Auto nhặt | Item cần auto nhặt | pick | PickCoreTest | CatalogIntegrationTest | PASS 2026-11-07 13:46 | đủ |
| Auto nhặt | Item auto bỏ qua không nhặt | nopick | PickCoreTest | CatalogIntegrationTest | PASS 2026-11-08 03:28 | đủ |
| Auto nhặt | Item auto bỏ trong hành trang | drop | DropQueueTest | CatalogIntegrationTest | PASS 2026-11-07 07:43 | đủ |
| Auto nhặt | Cất đồ vào rương khi đầy túi | stashfull | StashFullTest, GoBackTaskTest | CatalogIntegrationTest | FAIL 2026-11-08 05:32 | **treo (người dùng 2026-11-08): tài khoản test không có đồ sao/+N/set** |
| Auto đậu thần | Đậu thần | bean | BeanKeeperTest, HomeHealTest | CatalogIntegrationTest | PASS 2026-11-07 04:29 | đủ |
| Cấu hình đồ hoạ | Đồ hoạ | light | HideObjectsTest, LoginMaskTest | CatalogIntegrationTest | PASS 2026-11-07 12:26 | đủ |
| Cấu hình đồ hoạ | Nền | background | ModOptionsTest | CatalogIntegrationTest | PASS 2026-11-07 13:21 | đủ |
| Cấu hình hiển thị | Bảng thông tin | views | HudTest | CatalogIntegrationTest | PASS 2026-11-07 12:27 | đủ |
| Cấu hình hiển thị | Thông báo boss | bossnotice | BossNoticeTest | CatalogIntegrationTest | PASS 2026-11-07 12:57 | đủ |
| Auto item | Item dùng tự động | items | BuffTimerTest | CatalogIntegrationTest | PASS 2026-11-07 04:35 | đủ |
| Auto item | TDLT (tự động luyện tập) | tdlt | TdltKeeperTest | CatalogIntegrationTest | PASS 2026-11-07 05:29 | đủ |
| Auto up đệ | Đánh quái khi đệ gọi | petcall | PetCallTest | CatalogIntegrationTest | PASS 2026-11-08 06:00 | đủ |
| Auto up đệ | Chống mất kết nối | antiidle | PetCardsTest | CatalogIntegrationTest | PASS 2026-11-07 05:03 | đủ |
| Auto up đệ | Up đệ Kaioken | kaioken | AutoKaiokenTest | CatalogIntegrationTest | PASS 2026-11-07 06:40 | đủ |
| Auto up đệ | Cờ khi bị đánh | flag | FlagTest | CatalogIntegrationTest | PASS 2026-11-08 03:29 | đủ |
| Auto up đệ | Bùa x2 đệ | petx2 | PetCardsTest | CatalogIntegrationTest | PASS 2026-11-08 02:41 | đủ |
| Auto up đệ | Tự tách hợp thể | petunfuse | PetCardsTest | CatalogIntegrationTest | PASS 2026-11-07 04:15 | đủ |
| Auto up đệ | Tự hợp thể | petfuse | PetFuseTest, PetInfoSourceTest | CatalogIntegrationTest | PASS 2026-11-07 05:21 | đủ |
| Auto up đệ | Trạng thái đệ | petmode | PetModeResetTest | CatalogIntegrationTest | PASS 2026-11-07 04:26 | đủ |
| Auto login | Auto login | autologin | AutoLoginTest | CatalogIntegrationTest | PASS 2026-11-07 04:49 | đủ |
| Auto chat | Auto chat | chat | AutoChatTest | CatalogIntegrationTest | PASS 2026-11-07 13:54 | đủ |
| Lịch sử nhặt | Ghi lịch sử nhặt | pickhist | PickHistoryTest | CatalogIntegrationTest | PASS 2026-11-07 13:46 | đủ |
| Săn boss sự kiện | Săn boss Halloween | evhunt | EventHunterTest | CatalogIntegrationTest | PASS 2026-11-07 06:05 | đủ |
| Săn boss sự kiện | Boss cần săn | evboss | EventHunterTest | CatalogIntegrationTest | PASS 2026-11-07 16:36 | đủ |
