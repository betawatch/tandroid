// default package

import android.util.Pair;
import android.view.KeyEvent;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class vm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vm6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        k03 k03Var;
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 4;
        int i2 = 2;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        byte b4 = 0;
        switch (b) {
            case 0:
                wm6 wm6Var = (wm6) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                l61 l61Var = wm6Var.b;
                nn6 nn6Var = wm6Var.w;
                wm6Var.s = -1;
                if (tLObject instanceof TLRPC.auth_SentCode) {
                    wm6Var.f = false;
                    l61Var.setLoading(false);
                    iq5 parentLayout = nn6Var.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) kq1.o(1, fragmentStack);
                        ArrayList arrayList2 = new ArrayList(fragmentStack);
                        int size = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj4 = arrayList2.get(i3);
                            i3++;
                            e eVar2 = (e) obj4;
                            if ((eVar2 instanceof p) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof p) {
                            ((ActionBarLayout) parentLayout).j(true, false);
                        }
                    }
                    nn6Var.r1(wm6Var.d, (TLRPC.auth_SentCode) tLObject, true);
                    break;
                } else if (tL_error != null) {
                    String str2 = tL_error.text;
                    if (str2 == null || !str2.startsWith("FLOOD_WAIT_")) {
                        String str3 = tL_error.text;
                        if (str3 == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(str3)) {
                            wm6Var.e = tL_error.text;
                            wm6Var.f = false;
                            l61Var.setLoading(false);
                            new m41(nn6Var.a0, null).H(R.raw.error, jh6.a0(null, null, 2131743452, tL_error.text));
                            break;
                        } else {
                            nn6Var.L1(0, true, null, true);
                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, null));
                            break;
                        }
                    } else {
                        am.g3(new rm6(wm6Var, b4), Integer.parseInt(tL_error.text.substring(11)) * 1000);
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj2;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) obj;
                nn6 nn6Var2 = ((wm6) obj3).w;
                nn6Var2.e = true;
                nn6 nn6Var3 = (nn6) LaunchActivity.M();
                if (nn6Var3 == null) {
                    i = ((e) nn6Var2).currentAccount;
                    nn6Var3 = new nn6(i);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(nn6Var3);
                    }
                }
                nn6Var3.H1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
            case 2:
                mn6 mn6Var = (mn6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                kn6 kn6Var = mn6Var.a;
                if (tLObject2 != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject2;
                    if (kn6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList3 = mn6Var.H;
                        if (((String) hashMap.get(upperCase)) != null && arrayList3 != null) {
                            int i4 = 0;
                            while (true) {
                                if (i4 >= arrayList3.size()) {
                                    k03Var = null;
                                } else if (arrayList3.get(i4) == null || !((k03) arrayList3.get(i4)).a.equals(upperCase)) {
                                    i4++;
                                } else {
                                    k03Var = (k03) arrayList3.get(i4);
                                }
                            }
                            if (k03Var != null) {
                                kn6Var.setText(k03Var.c);
                                mn6Var.F = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                zp6 zp6Var = (zp6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj2;
                if (((TLRPC.TL_error) obj) != null) {
                    zp6Var.getClass();
                    break;
                } else {
                    zp6 zp6Var2 = zp6Var.t0.a;
                    while (true) {
                        ArrayList arrayList4 = zp6Var2.k0;
                        if (b4 >= arrayList4.size()) {
                            break;
                        } else if (((TLRPC.TL_chatInviteExported) arrayList4.get(b4)).link.equals(tL_chatInviteExported.link)) {
                            rp6 m0 = zp6Var2.m0();
                            arrayList4.remove(b4);
                            zp6Var2.o0(m0);
                            break;
                        } else {
                            b4++;
                        }
                    }
                }
            case 4:
                rx6 rx6Var = (rx6) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                rx6Var.R.put(str4, tL_messages_stickerSet);
                rx6Var.S.k(tL_messages_stickerSet.set.id, str4);
                rx6Var.getNotificationCenter().k(64, str4);
                break;
            case 5:
                ((rx6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                break;
            case 6:
                rx6 rx6Var2 = (rx6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                pv6 pv6Var = (pv6) obj;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    ca7 ca7Var = (ca7) arrayList5.get(i5);
                    TLRPC.TL_message e0 = rx6Var2.getMessagesStorage().e0(ca7Var.f1(), ca7.B0(ca7Var.k));
                    TLRPC.Message message = ca7Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    ca7Var.i6(false);
                }
                pv6Var.run();
                break;
            case 7:
                rx6 rx6Var3 = (rx6) obj3;
                ArrayList arrayList6 = (ArrayList) obj2;
                yk7 yk7Var = (yk7) obj;
                HashMap hashMap2 = rx6Var3.A1;
                vn6 vn6Var = rx6Var3.B1;
                vn6 vn6Var2 = rx6Var3.z1;
                if (arrayList6 != null) {
                    for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                        int intValue = ((Integer) arrayList6.get(i6)).intValue();
                        long j = intValue;
                        yk7 yk7Var2 = (yk7) vn6Var.f(j);
                        if (yk7Var2 != null) {
                            hashMap2.remove(yk7Var2);
                            ArrayList arrayList7 = (ArrayList) vn6Var2.f(yk7Var2.a);
                            if (arrayList7 != null) {
                                int i7 = 0;
                                while (i7 < arrayList7.size()) {
                                    TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i7);
                                    if (message2 == null || message2.id == intValue) {
                                        arrayList7.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (arrayList7.isEmpty()) {
                                    vn6Var2.l(yk7Var2.a);
                                }
                            }
                            vn6Var.l(j);
                            rx6Var3.getNotificationCenter().k(72, null, yk7Var2);
                        }
                    }
                    break;
                } else if (yk7Var != null) {
                    hashMap2.remove(yk7Var);
                    vn6Var2.l(yk7Var.a);
                    rx6Var3.getNotificationCenter().k(72, null, yk7Var);
                    break;
                }
                break;
            case 8:
                rx6 rx6Var4 = (rx6) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject3 != null) {
                    boolean z3 = tLObject3 instanceof TL_account.TL_savedRingtoneConverted;
                    ku9 ku9Var = rx6Var4.A0;
                    if (z3) {
                        ku9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject3).document);
                        break;
                    } else {
                        ku9Var.a(document);
                        break;
                    }
                }
                break;
            case 9:
                int i8 = 3;
                rx6 rx6Var5 = (rx6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str5 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = rx6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = rx6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        rx6Var5.getMessagesStorage().b.beginTransaction();
                        int size2 = tL_emojiKeywordsDifference.keywords.size();
                        int i9 = 0;
                        while (i9 < size2) {
                            TLRPC.EmojiKeyword emojiKeyword = tL_emojiKeywordsDifference.keywords.get(i9);
                            if (emojiKeyword instanceof TLRPC.TL_emojiKeyword) {
                                TLRPC.TL_emojiKeyword tL_emojiKeyword = (TLRPC.TL_emojiKeyword) emojiKeyword;
                                String lowerCase = tL_emojiKeyword.keyword.toLowerCase();
                                int size3 = tL_emojiKeyword.emoticons.size();
                                int i10 = 0;
                                while (i10 < size3) {
                                    executeFast.requery();
                                    executeFast.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(i8, tL_emojiKeyword.emoticons.get(i10));
                                    executeFast.step();
                                    i10++;
                                    i8 = 3;
                                }
                            } else if (emojiKeyword instanceof TLRPC.TL_emojiKeywordDeleted) {
                                TLRPC.TL_emojiKeywordDeleted tL_emojiKeywordDeleted = (TLRPC.TL_emojiKeywordDeleted) emojiKeyword;
                                String lowerCase2 = tL_emojiKeywordDeleted.keyword.toLowerCase();
                                int size4 = tL_emojiKeywordDeleted.emoticons.size();
                                for (int i11 = 0; i11 < size4; i11++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast2.bindString(2, lowerCase2);
                                    executeFast2.bindString(3, tL_emojiKeywordDeleted.emoticons.get(i11));
                                    executeFast2.step();
                                }
                            }
                            i9++;
                            i8 = 3;
                        }
                        rx6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = rx6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str5);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    am.f3(new hv6(rx6Var5, str5, b3));
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 10:
                b57 b57Var = (b57) obj;
                lc3 lc3Var = ((hz6) obj3).c;
                dh9 f = ((yt5) obj2).f();
                dq dqVar = lc3Var.d;
                a94 a94Var = lc3Var.h;
                a94Var.getClass();
                dqVar.b = bu5.q(f);
                if (!f.isEmpty()) {
                    dqVar.e = (b57) f.get(0);
                    b57Var.getClass();
                    dqVar.f = b57Var;
                }
                if (((b57) dqVar.d) == null) {
                    dqVar.d = dq.e(a94Var, (bu5) dqVar.b, (b57) dqVar.e, (g0c) dqVar.a);
                }
                dqVar.s(a94Var.y0());
                break;
            case 11:
                e37 e37Var = (e37) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                st6 st6Var = e37Var.u;
                if (st6Var != null) {
                    e37Var.t.p0(st6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    e37Var.h.n0();
                    e37Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 12:
                b37 b37Var = (b37) obj3;
                d27 d27Var = (d27) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                e37 e37Var2 = b37Var.b;
                if (e37Var2.h(d27Var)) {
                    e37Var2.a(keyEvent, false, false);
                } else {
                    w37 w37Var = e37Var2.h;
                    x37 x37Var = d27Var.a;
                    x37Var.getClass();
                    w37Var.getClass();
                    w37Var.g0(1, new i37(w37Var, (byte) 9), x37Var, true);
                }
                b37Var.a = null;
                break;
            case 13:
                e37 e37Var3 = (e37) obj3;
                e27 e27Var = (e27) obj;
                if (!e37Var3.i()) {
                    e37Var3.t();
                    q2f.b(e37Var3.t, e27Var);
                    break;
                }
                break;
            case 14:
                Pair pair = (Pair) obj2;
                ((l57) obj3).b.i.N(((Integer) pair.first).intValue(), (b57) pair.second, (pl2) obj);
                break;
            case 15:
                Pair pair2 = (Pair) obj2;
                ((l57) obj3).b.i.a(((Integer) pair2.first).intValue(), (b57) pair2.second, (Exception) obj);
                break;
            case 16:
                y67 y67Var = (y67) obj3;
                String str6 = (String) obj;
                TLObject tLObject4 = (TLObject) obj2;
                y67Var.F0 = 0;
                if (str6.equals(y67Var.E0) && (tLObject4 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject4;
                    ArrayList arrayList8 = y67Var.B0;
                    int size5 = arrayList8 != null ? arrayList8.size() : 0;
                    y67Var.F("sticker_search_".concat(str6), tL_messages_stickers.stickers);
                    ArrayList arrayList9 = y67Var.B0;
                    int size6 = arrayList9 != null ? arrayList9.size() : 0;
                    if (!y67Var.p0 && (arrayList = y67Var.B0) != null && !arrayList.isEmpty()) {
                        y67Var.H();
                        y67Var.W.a(y67Var.K() > 0);
                        y67Var.p0 = true;
                    }
                    if (size5 != size6) {
                        y67Var.f();
                        break;
                    }
                }
                break;
            case 17:
                y67 y67Var2 = (y67) obj3;
                y67Var2.q0 = null;
                y67Var2.W((vn6) obj, (ArrayList) obj2, true);
                break;
            case 18:
                hb7 hb7Var = (hb7) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                TLObject tLObject5 = (TLObject) obj2;
                ewb ewbVar = hb7Var.c;
                TextView textView = hb7Var.f;
                TextView textView2 = hb7Var.e;
                if (tL_error2 != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error2.text)) {
                        textView2.setText(jh6.M0(2131746851, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error2.text)) {
                        hb7Var.F = true;
                        textView2.setText(jh6.M0(2131746855, null));
                        textView.setText(jh6.M0(2131746853, null));
                    } else {
                        textView2.setText(jh6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new m41(x21.a(hb7Var.getContext()), ewbVar).g0(tL_error2, false);
                    }
                } else if (tLObject5 instanceof TLRPC.TL_outboxReadDate) {
                    long j2 = ((TLRPC.TL_outboxReadDate) tLObject5).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i12 = calendar.get(6);
                        int i13 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i14 = calendar.get(6);
                        int i15 = calendar.get(1);
                        str = (i14 == i12 && i13 == i15) ? jh6.a0(null, null, 2131746852, jh6.D0().o0().format(new Date(j2))) : (i14 + 1 == i12 && i13 == i15) ? jh6.a0(null, null, 2131746850, jh6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? jh6.a0(null, null, 2131746854, jh6.D0().p0().format(new Date(j2)), jh6.D0().o0().format(new Date(j2))) : jh6.a0(null, null, 2131746854, jh6.D0().B0().format(new Date(j2)), jh6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = hb7Var.d.animate().alpha(1.0f);
                r63 r63Var = r63.h;
                zr8.t(alpha, r63Var, 320L);
                hb7Var.h.animate().alpha(0.0f).setInterpolator(r63Var).setDuration(320L).start();
                if (hb7Var.F) {
                    int i16 = jwb.i6;
                    pg0 Y = jwb.Y(jwb.w0(i16, ewbVar), 6, 0);
                    dxb M = hxb.M(i16);
                    hb7Var.setBackground(Y);
                    hxb.j(hb7Var, Y, null, M, ewbVar);
                    hb7Var.setOnClickListener(new fb7(hb7Var, b4));
                    break;
                } else {
                    hb7Var.setBackground(null);
                    hb7Var.setOnClickListener(null);
                    break;
                }
            case 19:
                li7 li7Var = (li7) obj3;
                TLObject tLObject6 = (TLObject) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                vn6 vn6Var3 = li7Var.X4;
                if (tLObject6 instanceof Vector) {
                    ArrayList<T> arrayList11 = ((Vector) tLObject6).objects;
                    int i17 = 0;
                    z = false;
                    while (i17 < Math.min(arrayList10.size(), arrayList11.size())) {
                        long longValue = ((Long) arrayList10.get(i17)).longValue();
                        if (arrayList11.get(i17) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList11.get(i17);
                            z = z;
                            if (!rjc.d((TL_account.RequirementToContact) vn6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact == null || (requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    vn6Var3.l(longValue);
                                } else {
                                    vn6Var3.k(longValue, requirementToContact);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Y1 = li7Var.Y1(longValue);
                            if (Y1 == null) {
                                zk7 messagesStorage = li7Var.getMessagesStorage();
                                messagesStorage.a.b(new jv6((Object) messagesStorage, longValue, (Object) requirementToContact, (byte) 8));
                            } else if (rjc.a(Y1, requirementToContact)) {
                                li7Var.getMessagesStorage().m2(Y1, true);
                            }
                            z = true;
                        }
                        i17++;
                        z = z;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    li7Var.getNotificationCenter().k(ru7.l3, new Object[0]);
                    break;
                }
                break;
            case 20:
                li7 li7Var2 = (li7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i18 = (int) jArr[1];
                li7Var2.getSendMessagesHelper().c0(i18);
                li7Var2.getSendMessagesHelper().h0(i18, false);
                ru7 notificationCenter = li7Var2.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i18);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                li7Var2.getNotificationCenter().k(22, Integer.valueOf(i18), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                break;
            case 21:
                ((li7) obj3).getNotificationCenter().k(ru7.O2, (iwb) obj2, (hwb) obj);
                break;
            case 22:
                ce[] ceVarArr = (ce[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar3 = (e) obj;
                ce ceVar = ceVarArr[0];
                if (ceVar != null) {
                    ceVar.setOnCancelListener(new kp1(zArr, b3));
                    eVar3.showDialog(ceVarArr[0]);
                    break;
                }
                break;
            case 23:
                li7 li7Var3 = (li7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                vn6 vn6Var4 = li7Var3.T;
                ArrayList arrayList12 = li7Var3.y;
                if (longSparseIntArray != null) {
                    int i19 = 0;
                    z2 = false;
                    while (i19 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i19);
                        TLRPC.Dialog dialog = (TLRPC.Dialog) vn6Var4.f(keyAt);
                        int i20 = i2;
                        if (dialog == null) {
                            int i21 = 0;
                            while (true) {
                                if (i21 < arrayList12.size()) {
                                    if (((TLRPC.Dialog) arrayList12.get(i21)).id == keyAt) {
                                        vn6Var4.k(keyAt, (TLRPC.Dialog) arrayList12.get(i21));
                                        dialog = (TLRPC.Dialog) arrayList12.get(i21);
                                    } else {
                                        i21++;
                                    }
                                }
                            }
                        }
                        if (dialog == null) {
                            boolean z4 = o21.a;
                            li7Var3.d0.put(keyAt, longSparseIntArray.valueAt(i19));
                        } else {
                            int i22 = dialog.unread_count;
                            int valueAt = longSparseIntArray.valueAt(i19);
                            dialog.unread_count = valueAt;
                            boolean z5 = o21.a;
                            if (i22 != 0) {
                                if (valueAt == 0) {
                                    li7Var3.p2(keyAt, 0L, null);
                                    if (!z2) {
                                        z2 = li7Var3.l0();
                                    }
                                }
                            } else if (!dialog.unread_mark && valueAt != 0) {
                                li7Var3.p2(keyAt, 0L, null);
                                if (!z2) {
                                    z2 = li7Var3.l0();
                                }
                            }
                        }
                        i19++;
                        i2 = i20;
                    }
                } else {
                    z2 = false;
                }
                int i23 = i2;
                if (longSparseIntArray2 != null) {
                    for (int i24 = 0; i24 < longSparseIntArray2.size(); i24++) {
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) vn6Var4.f(longSparseIntArray2.keyAt(i24));
                        if (dialog2 != null) {
                            dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i24);
                            if (li7Var3.p0.contains(Long.valueOf(dialog2.id))) {
                                ru7 notificationCenter2 = li7Var3.getNotificationCenter();
                                Long valueOf4 = Long.valueOf(dialog2.id);
                                Integer valueOf5 = Integer.valueOf(dialog2.unread_mentions_count);
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf4;
                                objArr[1] = 0L;
                                objArr[i23] = valueOf5;
                                notificationCenter2.k(96, objArr);
                            }
                            if (!z2) {
                                int i25 = 0;
                                while (true) {
                                    qh7[] qh7VarArr = li7Var3.N;
                                    if (i25 < qh7VarArr.length) {
                                        qh7 qh7Var = qh7VarArr[i25];
                                        if (qh7Var == null || (qh7Var.g & 32) == 0) {
                                            i25++;
                                        } else {
                                            z2 = true;
                                        }
                                    }
                                }
                                if (!z2) {
                                    z2 = li7Var3.l0();
                                }
                            }
                        }
                    }
                }
                if (z2) {
                    li7Var3.i5(null);
                    li7Var3.getNotificationCenter().k(3, new Object[0]);
                }
                li7Var3.getNotificationCenter().k(i23, 256);
                if (longSparseIntArray != null) {
                    li7Var3.getNotificationsController().J(longSparseIntArray);
                    break;
                }
                break;
            case 24:
                ((li7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (of7) obj);
                break;
            case 25:
                ((li7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (xj3) obj);
                break;
            case 26:
                li7 li7Var4 = (li7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                li7Var4.k4(updates.users, false);
                li7Var4.d4(updates.chats, false);
                ((Runnable) obj).run();
                break;
            case 27:
                li7 li7Var5 = (li7) obj3;
                ArrayList arrayList13 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList13.isEmpty()) {
                    am.f3(new zc7(li7Var5, arrayList13, b2));
                }
                li7Var5.getMessagesStorage().l1(updates_channeldifference.new_messages, true, false, false, li7Var5.getDownloadController().l(), false, 0, 0L);
                break;
            case 28:
                ((li7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                break;
            default:
                li7 li7Var6 = (li7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                chatFull.about = (String) obj;
                li7Var6.getMessagesStorage().Q1(chatFull, false);
                ru7 notificationCenter3 = li7Var6.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter3.k(33, chatFull, 0, bool2, bool2);
                break;
        }
    }

    public /* synthetic */ vm6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
