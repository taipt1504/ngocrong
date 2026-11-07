# Độ phủ test theo thẻ

Sinh bởi `python3 -I tools/bench/e2e/coverage.py --write` (workflow.md mục 2). Phủ: 27/43 thẻ (62.8 %).

| Nhóm | Thẻ | id | Unit | Integration | E2E gần nhất | Phủ |
|---|---|---|---|---|---|---|
| Auto luyện tập | Tàn sát | farm | FarmPlannerTest, CombatCoreTest | CatalogIntegrationTest | PASS 2026-11-07 04:21 | đủ |
| Auto luyện tập | Ngưỡng HP quái cần tấn công | farmhp | FarmPlannerTest | CatalogIntegrationTest | PASS 2026-11-07 04:40 | đủ |
| Auto luyện tập | Tự đánh | autohit | TargetKeeperTest | CatalogIntegrationTest | PASS 2026-11-07 05:24 | đủ |
| Auto luyện tập | Tự động đổi khu khi hết quái | farmhop | ZoneHopTest | CatalogIntegrationTest | PASS 2026-11-07 04:45 | đủ |
| Auto luyện tập | Chỉ định quái để đánh | farmmobs | FarmCardsTest | CatalogIntegrationTest | FAIL 2026-11-07 07:53 | **chưa** |
| Auto luyện tập | Đánh siêu quái | farmsuper | FarmCardsTest | CatalogIntegrationTest | **chưa chạy** | **chưa** |
| Auto luyện tập | Đóng băng quái | dbq | MobFreezeTest | CatalogIntegrationTest | PASS 2026-11-07 05:23 | đủ |
| Auto luyện tập | Tự hồi sinh bằng ngọc | hoisinh | DeadHomeTest | CatalogIntegrationTest | FAIL 2026-11-07 07:59 | **chưa** |
| Auto luyện tập | Go back | goback | GoBackTaskTest | CatalogIntegrationTest | PASS 2026-11-07 04:49 | đủ |
| Auto luyện tập | Skill auto luyện tập | farmskill | SkillPickTest, StockAutoSkillTest | CatalogIntegrationTest | PASS 2026-11-07 05:13 | đủ |
| Auto skill | Đóng băng skill | skilllock | SkillPickTest | CatalogIntegrationTest | PASS 2026-11-07 05:25 | đủ |
| Auto skill | Skill được chọn | autoskill | SkillKeeperTest | CatalogIntegrationTest | PASS 2026-11-07 04:22 | đủ |
| Auto map | Map đích | mapgoal | SlotControllerTest | CatalogIntegrationTest | PASS 2026-11-07 04:38 | đủ |
| Auto map | Phương tiện | mapvehicle | CapsulePaceTest, MapRouteTest | CatalogIntegrationTest | **chưa chạy** | **chưa** |
| Auto map | Tốc chạy | speed | RunSpeedTest | CatalogIntegrationTest | PASS 2026-11-07 04:24 | đủ |
| Auto boss | Boss cần auto đánh | bossauto | BossAttackTest | CatalogIntegrationTest | FAIL 2026-11-07 07:59 | **chưa** |
| Auto boss | Rà boss | bossscan | SlotControllerTest | CatalogIntegrationTest | PASS 2026-11-07 07:06 | đủ |
| Auto boss | Đi săn boss được thông báo | bosshunt | BossHuntTest | CatalogIntegrationTest | PASS 2026-11-07 07:21 | đủ |
| Auto boss | Skill săn boss | bossskill | SkillKeeperTest | CatalogIntegrationTest | **chưa chạy** | **chưa** |
| Auto nhặt | Item cần auto nhặt | pick | PickCoreTest | CatalogIntegrationTest | PASS 2026-11-07 06:26 | đủ |
| Auto nhặt | Item auto bỏ qua không nhặt | nopick | PickCoreTest | CatalogIntegrationTest | **chưa có kịch bản** | **chưa** |
| Auto nhặt | Item auto bỏ trong hành trang | drop | DropQueueTest | CatalogIntegrationTest | PASS 2026-11-07 07:43 | đủ |
| Auto nhặt | Cất đồ vào rương khi đầy túi | stashfull | StashFullTest, GoBackTaskTest | CatalogIntegrationTest | **chưa chạy** | **chưa** |
| Auto đậu thần | Đậu thần | bean | BeanKeeperTest, HomeHealTest | CatalogIntegrationTest | PASS 2026-11-07 04:29 | đủ |
| Cấu hình đồ hoạ | Đồ hoạ | light | HideObjectsTest, LoginMaskTest | CatalogIntegrationTest | **chưa chạy** | **chưa** |
| Cấu hình đồ hoạ | Nền | background | ModOptionsTest | CatalogIntegrationTest | PASS 2026-11-07 05:31 | đủ |
| Cấu hình hiển thị | Bảng thông tin | views | HudTest | CatalogIntegrationTest | **chưa chạy** | **chưa** |
| Cấu hình hiển thị | Thông báo boss | bossnotice | BossNoticeTest | CatalogIntegrationTest | FAIL 2026-11-07 08:04 | **chưa** |
| Auto item | Item dùng tự động | items | BuffTimerTest | CatalogIntegrationTest | PASS 2026-11-07 04:35 | đủ |
| Auto item | TDLT (tự động luyện tập) | tdlt | TdltKeeperTest | CatalogIntegrationTest | PASS 2026-11-07 05:29 | đủ |
| Auto up đệ | Đánh quái khi đệ gọi | petcall | PetCallTest | CatalogIntegrationTest | FAIL 2026-11-07 08:09 | **chưa** |
| Auto up đệ | Chống mất kết nối | antiidle | PetCardsTest | CatalogIntegrationTest | PASS 2026-11-07 05:03 | đủ |
| Auto up đệ | Up đệ Kaioken | kaioken | AutoKaiokenTest | CatalogIntegrationTest | PASS 2026-11-07 06:40 | đủ |
| Auto up đệ | Cờ khi bị đánh | flag | FlagTest | CatalogIntegrationTest | FAIL 2026-11-07 08:17 | **chưa** |
| Auto up đệ | Bùa x2 đệ | petx2 | PetCardsTest | CatalogIntegrationTest | **chưa có kịch bản** | **chưa** |
| Auto up đệ | Tự tách hợp thể | petunfuse | PetCardsTest | CatalogIntegrationTest | PASS 2026-11-07 04:15 | đủ |
| Auto up đệ | Tự hợp thể | petfuse | PetFuseTest, PetInfoSourceTest | CatalogIntegrationTest | PASS 2026-11-07 05:21 | đủ |
| Auto up đệ | Trạng thái đệ | petmode | PetModeResetTest | CatalogIntegrationTest | PASS 2026-11-07 04:26 | đủ |
| Auto login | Auto login | autologin | AutoLoginTest | CatalogIntegrationTest | PASS 2026-11-07 04:49 | đủ |
| Auto chat | Auto chat | chat | AutoChatTest | CatalogIntegrationTest | PASS 2026-11-07 05:30 | đủ |
| Lịch sử nhặt | Ghi lịch sử nhặt | pickhist | PickHistoryTest | CatalogIntegrationTest | **chưa chạy** | **chưa** |
| Săn boss sự kiện | Săn boss Halloween | evhunt | EventHunterTest | CatalogIntegrationTest | PASS 2026-11-07 06:05 | đủ |
| Săn boss sự kiện | Boss cần săn | evboss | EventHunterTest | CatalogIntegrationTest | **chưa chạy** | **chưa** |
