# Độ phủ test theo thẻ

Sinh bởi `python3 -I tools/bench/e2e/coverage.py --write` (workflow.md mục 2). Phủ: 45/50 thẻ (90.0 %).

| Nhóm | Thẻ | id | Unit | Integration | E2E gần nhất | Phủ |
|---|---|---|---|---|---|---|
| Auto luyện tập | Tàn sát | farm | FarmPlannerTest, CombatCoreTest | CatalogIntegrationTest | PASS 2026-11-24 19:05 | đủ |
| Auto luyện tập | Ngưỡng HP quái cần tấn công | farmhp | FarmPlannerTest | CatalogIntegrationTest | PASS 2026-11-08 14:46 | đủ |
| Auto luyện tập | Tự đánh | autohit | TargetKeeperTest | CatalogIntegrationTest | PASS 2026-11-08 19:58 | đủ |
| Auto luyện tập | Tự động đổi khu khi hết quái | farmhop | ZoneHopTest | CatalogIntegrationTest | PASS 2026-11-08 12:06 | đủ |
| Auto luyện tập | Chỉ định quái để đánh | farmmobs | FarmCardsTest | CatalogIntegrationTest | PASS 2026-11-08 11:19 | đủ |
| Auto luyện tập | Đánh siêu quái | farmsuper | FarmCardsTest | CatalogIntegrationTest | PASS 2026-11-08 11:46 | đủ |
| Auto luyện tập | Đóng băng quái | dbq | MobFreezeTest | CatalogIntegrationTest | PASS 2026-11-08 14:40 | đủ |
| Auto luyện tập | Tự hồi sinh bằng ngọc | hoisinh | DeadHomeTest | CatalogIntegrationTest | PASS 2026-11-08 22:21 | đủ |
| Auto luyện tập | Go back | goback | GoBackTaskTest | CatalogIntegrationTest | PASS 2026-11-24 19:11 | đủ |
| Auto luyện tập | Skill auto luyện tập | farmskill | SkillPickTest, StockAutoSkillTest | CatalogIntegrationTest | PASS 2026-11-08 12:21 | đủ |
| Auto skill | Đóng băng skill | skilllock | SkillPickTest | CatalogIntegrationTest | PASS 2026-11-08 12:50 | đủ |
| Auto skill | Skill được chọn | autoskill | SkillKeeperTest | CatalogIntegrationTest | PASS 2026-11-08 11:32 | đủ |
| Auto map | Map đích | mapgoal | SlotControllerTest | CatalogIntegrationTest | PASS 2026-11-24 18:56 | đủ |
| Auto map | Phương tiện | mapvehicle | CapsulePaceTest, MapRouteTest | CatalogIntegrationTest | PASS 2026-11-24 19:00 | đủ |
| Auto map | Tốc chạy | speed | RunSpeedTest | CatalogIntegrationTest | PASS 2026-11-08 14:53 | đủ |
| Auto boss | Boss cần auto đánh | bossauto | BossAttackTest | CatalogIntegrationTest | FAIL 2026-11-08 19:12 | **treo (người dùng 2026-11-08): nhân vật test yếu, hết giờ trên đường tới boss** |
| Auto boss | Rà boss | bossscan | SlotControllerTest | CatalogIntegrationTest | PASS 2026-11-08 14:34 | đủ |
| Auto boss | Đi săn boss được thông báo | bosshunt | BossHuntTest | CatalogIntegrationTest | PASS 2026-11-08 15:06 | đủ |
| Auto boss | Skill săn boss | bossskill | SkillKeeperTest | CatalogIntegrationTest | FAIL 2026-11-08 06:48 | **treo (người dùng 2026-11-08): chưa gặp boss trong 5 lượt** |
| Auto nhặt | Item cần auto nhặt | pick | PickCoreTest | CatalogIntegrationTest | PASS 2026-11-08 12:08 | đủ |
| Auto nhặt | Item auto bỏ qua không nhặt | nopick | PickCoreTest | CatalogIntegrationTest | PASS 2026-11-08 21:32 | đủ |
| Auto nhặt | Item auto bỏ trong hành trang | drop | DropQueueTest | CatalogIntegrationTest | FAIL 2026-11-24 21:23 | **chưa** |
| Auto nhặt | Cất đồ vào rương khi đầy túi | stashfull | StashFullTest, GoBackTaskTest | CatalogIntegrationTest | FAIL 2026-11-08 05:32 | **treo (người dùng 2026-11-08): tài khoản test không có đồ sao/+N/set** |
| Auto đậu thần | Đậu thần | bean | BeanKeeperTest, HomeHealTest | CatalogIntegrationTest | PASS 2026-11-24 19:56 | đủ |
| Cấu hình đồ hoạ | Đồ hoạ | light | HideObjectsTest, LoginMaskTest | CatalogIntegrationTest | PASS 2026-11-24 21:21 | đủ |
| Cấu hình đồ hoạ | Nền | background | ModOptionsTest | CatalogIntegrationTest | PASS 2026-11-08 11:35 | đủ |
| Cấu hình đồ hoạ | Mod Skin | modskin | ModSkinTest, CustomBackgroundTest | CatalogIntegrationTest | PASS 2026-11-24 22:48 | đủ |
| Cấu hình hiển thị | Bảng thông tin | views | HudTest | CatalogIntegrationTest | PASS 2026-11-08 13:12 | đủ |
| Cấu hình hiển thị | Danh sách trong khu | zonelist | StripTapTest | CatalogIntegrationTest | PASS 2026-11-24 22:43 | đủ |
| Cấu hình hiển thị | Thông báo boss | bossnotice | BossNoticeTest | CatalogIntegrationTest | PASS 2026-11-08 12:41 | đủ |
| Auto item | Item dùng tự động | items | BuffTimerTest | CatalogIntegrationTest | PASS 2026-11-24 19:51 | đủ |
| Auto item | Sử dụng nhanh, Bán nhanh | quickitems | QuickItemsTest, ItemMenuTest | CatalogIntegrationTest | **chưa có kịch bản** | **chưa** |
| Auto item | TDLT (tự động luyện tập) | tdlt | TdltKeeperTest | CatalogIntegrationTest | PASS 2026-11-08 18:59 | đủ |
| Auto cộng chỉ số | Auto cộng chỉ số | autopoint | PointPlanTest | CatalogIntegrationTest | PASS 2026-11-24 19:48 | đủ |
| Auto up đệ | Đánh quái khi đệ gọi | petcall | PetCallTest | CatalogIntegrationTest | PASS 2026-11-08 19:52 | đủ |
| Auto up đệ | Chống mất kết nối | antiidle | PetCardsTest | CatalogIntegrationTest | PASS 2026-11-08 11:19 | đủ |
| Auto up đệ | Up đệ Kaioken | kaioken | AutoKaiokenTest | CatalogIntegrationTest | PASS 2026-11-08 12:24 | đủ |
| Auto up đệ | Cờ khi bị đánh | flag | FlagTest | CatalogIntegrationTest | PASS 2026-11-08 14:29 | đủ |
| Auto up đệ | Item x2 TNSM đệ tử | petx2 | PetCardsTest | CatalogIntegrationTest | PASS 2026-11-08 02:41 | đủ |
| Auto up đệ | Tự tách hợp thể | petunfuse | PetCardsTest | CatalogIntegrationTest | PASS 2026-11-08 12:16 | đủ |
| Auto up đệ | Tự hợp thể | petfuse | PetFuseTest, PetInfoSourceTest | CatalogIntegrationTest | PASS 2026-11-24 18:20 | đủ |
| Auto up đệ | Tự buff Namếc | namekbuff | NamekBuffTest | CatalogIntegrationTest | PASS 2026-11-24 22:47 | đủ |
| Auto up đệ | Hợp thể theo HP, theo thời gian | fusemodes | FuseModesTest | CatalogIntegrationTest | PASS 2026-11-24 20:49 | đủ |
| Auto up đệ | Trạng thái đệ | petmode | PetModeResetTest | CatalogIntegrationTest | PASS 2026-11-08 12:47 | đủ |
| Auto login | Auto login | autologin | AutoLoginTest | CatalogIntegrationTest | PASS 2026-11-24 19:11 | đủ |
| Auto login | Tự thoát game | autoclose | AutoCloseTest | CatalogIntegrationTest | PASS 2026-11-24 20:22 | đủ |
| Auto chat | Auto chat | chat | AutoChatTest | CatalogIntegrationTest | PASS 2026-11-24 20:53 | đủ |
| Lịch sử nhặt | Ghi lịch sử nhặt | pickhist | PickHistoryTest | CatalogIntegrationTest | PASS 2026-11-08 12:08 | đủ |
| Săn boss sự kiện | Săn boss Halloween | evhunt | EventHunterTest | CatalogIntegrationTest | PASS 2026-11-08 13:29 | đủ |
| Săn boss sự kiện | Boss cần săn | evboss | EventHunterTest | CatalogIntegrationTest | PASS 2026-11-08 19:21 | đủ |
