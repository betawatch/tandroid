// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw4 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yw4(c cVar, p pVar) {
        this.a = (byte) 5;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b5  */
    @Override // iic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        pic picVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        lk0 lk0Var;
        float f3;
        TL_stars.StarsAmount starsAmount;
        kbb kbbVar;
        ArrayList<TLRPC.Message> arrayList5;
        int i3;
        byte b = this.a;
        byte b2 = 9;
        byte b3 = 8;
        boolean z = true;
        int i4 = 0;
        r14 = 0;
        r14 = 0;
        r14 = 0;
        int i5 = 0;
        r14 = false;
        boolean z2 = false;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ax4 ax4Var = (ax4) obj3;
                if (obj != null && ax4Var.k1 == null && (obj instanceof ks6) && (picVar = ax4Var.l1) != null) {
                    picVar.a((ks6) obj);
                    break;
                }
                break;
            case 1:
                wy4 wy4Var = (wy4) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    wy4Var.getMessagesController().i4(tL_starGiftActiveAuctions.users, false);
                    wy4Var.getMessagesController().b4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList6 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList6.size();
                    int i6 = 0;
                    while (i6 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList6.get(i6);
                        i6++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        wy4Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                j05 j05Var = (j05) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ((kfc) obj2).G = true;
                if (j05Var.f2) {
                    float f4 = 8.0f;
                    arrayList7.add(bec.E(ol.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(j05Var.g2)) {
                        f = 8.0f;
                        TLRPC.UserFull Y1 = yg7.s1(j05Var.a).Y1(xgc.h(j05Var.a).e());
                        if (Y1 == null) {
                            yg7.s1(j05Var.a).e3(xgc.h(j05Var.a).f(), 0, true, null);
                        }
                        if (j05Var.R1 != null) {
                            int size2 = arrayList7.size();
                            if (j05Var.R1.b) {
                                po2 po2Var = j05Var.S1;
                                if (po2Var == null) {
                                    po2Var = j05Var.V0(R.drawable.filled_gift_send, wtb.v0(wtb.Fi, j05Var.H0));
                                    j05Var.S1 = po2Var;
                                }
                                String M0 = of6.M0(2131750058, null);
                                int i7 = g05.b;
                                bec L = bec.L(g05.class);
                                f3 = 56.0f;
                                L.d = -97;
                                L.l = po2Var;
                                L.m = M0;
                                L.n = null;
                                arrayList7.add(L);
                            } else {
                                f3 = 56.0f;
                            }
                            h05 h05Var = j05Var.R1;
                            if (h05Var.c) {
                                int i8 = h05Var.d;
                                String G = i8 > 0 ? of6.G(i8, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (yg7.s1(j05Var.a).l4.w0.f) {
                                    if (j05Var.T1 == null) {
                                        j05Var.T1 = j05Var.V0(R.drawable.filled_wallet_move, wtb.v0(wtb.Fi, j05Var.H0));
                                    }
                                    String y = c.D(j05Var.a).y();
                                    if (G != null || y == null || y.length() < 20) {
                                        f2 = 12.0f;
                                    } else {
                                        int v0 = wtb.v0(wtb.r5, j05Var.H0);
                                        int length = y.length();
                                        f2 = 12.0f;
                                        int i9 = length - 8;
                                        int i10 = length - 4;
                                        String[] strArr = {y.substring(0, 4), y.substring(4, 8), y.substring(8, 10).concat(y.substring(length - 10, i9)), y.substring(i9, i10), y.substring(i10, length)};
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i11 = 0;
                                        while (i11 < 5) {
                                            int length2 = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) strArr[i11]);
                                            spannableStringBuilder.setSpan(new c05(v0, i11 == 2), length2, spannableStringBuilder.length(), 33);
                                            i11++;
                                        }
                                        G = spannableStringBuilder;
                                    }
                                    po2 po2Var2 = j05Var.T1;
                                    String M02 = of6.M0(2131750055, null);
                                    int i12 = g05.b;
                                    bec L2 = bec.L(g05.class);
                                    L2.d = -98;
                                    L2.l = po2Var2;
                                    L2.m = M02;
                                    L2.n = G;
                                    arrayList7.add(L2);
                                } else {
                                    f2 = 12.0f;
                                    po2 po2Var3 = j05Var.U1;
                                    if (po2Var3 == null) {
                                        po2Var3 = j05Var.V0(R.drawable.fragment, -16777216);
                                        j05Var.U1 = po2Var3;
                                    }
                                    String M03 = of6.M0(2131749928, null);
                                    int i13 = g05.b;
                                    bec L3 = bec.L(g05.class);
                                    L3.d = -99;
                                    L3.l = po2Var3;
                                    L3.m = M03;
                                    L3.n = G;
                                    arrayList7.add(L3);
                                }
                            } else {
                                f2 = 12.0f;
                            }
                            i = ol.M(f3) * (arrayList7.size() - size2);
                        } else {
                            f2 = 12.0f;
                            i = 0;
                        }
                        if (!j05Var.O1 && j05Var.Q1 == null && j05Var.R1 == null && Y1 != null && Y1.birthday == null) {
                            bec c = bec.c(1, R.drawable.menu_birthday, of6.M0(2131749339, null));
                            c.r = true;
                            arrayList7.add(c);
                            i += ol.M(50.0f);
                        }
                        if (j05Var.P1 != null) {
                            arrayList = arrayList7;
                            i = i + j05Var.U0(arrayList, 2, of6.M0(2131753696, null), j05Var.P1.c, null) + j05Var.U0(arrayList, 3, of6.M0(2131753689, null), j05Var.P1.b, null) + j05Var.U0(arrayList, 4, of6.M0(2131753690, null), j05Var.P1.d, null);
                        } else {
                            arrayList = arrayList7;
                        }
                        TLRPC.User f5 = xgc.h(j05Var.a).f();
                        if (!j05Var.O1 && j05Var.Q1 == null && j05Var.R1 == null && f5 != null) {
                            ArrayList arrayList8 = new ArrayList(1);
                            arrayList8.add(f5);
                            i += j05Var.U0(arrayList, 5, of6.M0(2131750050, null), arrayList8, of6.M0(2131750051, null));
                        }
                        yg7 s1 = yg7.s1(j05Var.a);
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = j05Var.a2;
                        int size3 = arrayList10.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            Object obj4 = arrayList10.get(i14);
                            i14++;
                            TLRPC.User X1 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (X1 != null && !X1.self && !lhc.z(X1)) {
                                long j = X1.id;
                                lk0 lk0Var2 = j05Var.P1;
                                if (lk0Var2 == null || !lk0Var2.a(j)) {
                                    arrayList9.add(X1);
                                }
                            }
                        }
                        if (!j05Var.V1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList9.size();
                            int i15 = 0;
                            while (i15 < size4) {
                                Object obj5 = arrayList9.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList11 = j05Var.X1;
                            int size5 = arrayList11.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj6 = arrayList11.get(i16);
                                i16++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList12 = new ArrayList();
                            for (TLRPC.User user : j05Var.V1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList12.add(user);
                                }
                            }
                            i += j05Var.U0(arrayList, 7, null, arrayList12, null);
                        }
                        ArrayList arrayList13 = arrayList9;
                        int U0 = i + j05Var.U0(arrayList, 6, of6.M0(2131749453, null), arrayList9, null);
                        long e = xgc.h(j05Var.a).e();
                        int i17 = 0;
                        while (i17 < j05Var.Z1.size()) {
                            String str = (String) j05Var.Z1.get(i17);
                            ArrayList arrayList14 = (ArrayList) j05Var.Y1.get(str);
                            if (arrayList14 == null) {
                                arrayList3 = arrayList13;
                                arrayList4 = arrayList;
                            } else {
                                arrayList13.clear();
                                int size6 = arrayList14.size();
                                int i18 = 0;
                                while (i18 < size6) {
                                    Object obj7 = arrayList14.get(i18);
                                    i18++;
                                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj7;
                                    long j2 = tL_contact.user_id;
                                    if (j2 != e && ((lk0Var = j05Var.P1) == null || !lk0Var.a(j2))) {
                                        TLRPC.User X12 = s1.X1(Long.valueOf(tL_contact.user_id));
                                        if (X12 != null) {
                                            arrayList13.add(X12);
                                        }
                                    }
                                }
                                arrayList3 = arrayList13;
                                int U02 = j05Var.U0(arrayList, i17 + 8, str.toUpperCase(), arrayList3, null);
                                arrayList4 = arrayList;
                                U0 += U02;
                            }
                            i17++;
                            arrayList = arrayList4;
                            arrayList13 = arrayList3;
                        }
                        arrayList2 = arrayList;
                        i2 = U0;
                    } else if (j05Var.b2.isEmpty() && j05Var.c2.isEmpty()) {
                        if (j05Var.h2 >= 0) {
                            int d1 = j05.d1(null, arrayList7);
                            for (int i19 = 0; i19 < 3; i19++) {
                                arrayList7.add(bec.q(i19, 6));
                            }
                            i2 = ol.M(168.0f) + d1;
                        } else {
                            arrayList7.add(e32.i(of6.M0(2131745522, null), of6.M0(2131747885, null)));
                            i2 = ol.M(200.0f);
                        }
                        f = 8.0f;
                        f2 = 12.0f;
                        arrayList2 = arrayList7;
                    } else {
                        int U03 = j05Var.U0(arrayList7, 1, null, j05Var.b2, null);
                        boolean isEmpty = j05Var.b2.isEmpty();
                        ArrayList arrayList15 = j05Var.c2;
                        int i20 = 0;
                        int i21 = 0;
                        while (i20 < arrayList15.size()) {
                            if (i20 == 0 && isEmpty) {
                                i21 += j05.d1(null, arrayList7);
                            }
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList15.get(i20);
                            int i22 = d05.b;
                            bec L4 = bec.L(d05.class);
                            L4.d = 1;
                            L4.y = -chat.id;
                            L4.H = chat;
                            arrayList7.add(L4);
                            i21 += ol.M(56.0f);
                            i20++;
                            f4 = f4;
                            isEmpty = isEmpty;
                        }
                        f = f4;
                        i2 = U03 + i21;
                        f2 = 12.0f;
                        arrayList2 = arrayList7;
                    }
                    arrayList2.add(bec.D(null));
                    int M = ol.M(f2) + i2;
                    int measuredHeight = j05Var.j1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = ol.q.y;
                    }
                    arrayList2.add(bec.E(Math.max(0, ol.M(2.0f) + (((measuredHeight - ol.m) - (ol.M(f) + a.getCurrentActionBarHeight())) - M))));
                    break;
                }
                break;
            case 3:
                ((g15) obj3).T0((ArrayList) obj, (kfc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((dy7) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
                break;
            case 5:
                p pVar = (p) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction == null) {
                    c.m("emulate disable backup, no transaction: ".concat(str2 != null ? str2 : "NULL_ERROR"));
                    if (str2 == null) {
                        str2 = "NULL_ERROR";
                    }
                    pVar.a(null, str2);
                    break;
                } else {
                    pVar.a(Long.valueOf(wallettransaction.fee), null);
                    break;
                }
            case 6:
                y65 y65Var = (y65) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                y65Var.d = -1;
                if (walletstakinginfo != null) {
                    y65Var.l(walletstakinginfo);
                    break;
                } else if (tL_error2 != null) {
                    ue4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        y65Var.l(null);
                        break;
                    }
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((t65) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : r85.z(tL_error3, "closeSession"));
                break;
            case 8:
                r85 r85Var = (r85) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = r85Var.b;
                ArrayList arrayList16 = r85Var.d;
                r85Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    r85.z(tL_error4, "getSessions");
                    cVar.W();
                    break;
                } else {
                    arrayList16.clear();
                    ArrayList<TL_wallet.tonConnectSession> arrayList17 = tonconnectsessions.sessions;
                    if (arrayList17 != null) {
                        arrayList16.addAll(arrayList17);
                    }
                    cVar.W();
                    break;
                }
            case 9:
                ((i95) obj3).a0((ArrayList) obj, (kfc) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(bec.j(-1, ((qh5) obj3).P1));
                break;
            case 11:
                pi5 pi5Var = (pi5) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                ArrayList arrayList19 = new ArrayList(0);
                pi5Var.c = arrayList19;
                arrayList19.addAll(wi5.a(pi5Var.a).f);
                if (!pi5Var.c.isEmpty()) {
                    for (int i23 = 0; i23 < pi5Var.c.size(); i23++) {
                        String str3 = (String) pi5Var.c.get(i23);
                        if (str3.startsWith("#") || str3.startsWith("$")) {
                            arrayList18.add(bec.c(i23 + 1, str3.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str3.substring(1)));
                        }
                    }
                    arrayList18.add(bec.c(0, R.drawable.msg_clear_recent, of6.M0(2131752046, null)));
                    break;
                }
                break;
            case 12:
                xi5 xi5Var = (xi5) obj3;
                ArrayList arrayList20 = (ArrayList) obj;
                ArrayList arrayList21 = xi5Var.R;
                boolean z3 = xi5Var.S && (kbbVar = xi5Var.T) != null && kbbVar.i.size() > 0;
                if (z3) {
                    kbb kbbVar2 = xi5Var.T;
                    int i24 = ah7.b;
                    bec L5 = bec.L(ah7.class);
                    L5.H = kbbVar2;
                    arrayList20.add(L5);
                }
                xi5Var.U = z3;
                while (i4 < arrayList21.size()) {
                    int i25 = i4 + 1;
                    s87 s87Var = (s87) arrayList21.get(i4);
                    bec becVar = new bec(33);
                    becVar.d = i25;
                    becVar.H = s87Var;
                    arrayList20.add(becVar);
                    i4 = i25;
                }
                if (xi5Var.V || !xi5Var.Y) {
                    arrayList20.add(bec.q(-2, 1));
                    arrayList20.add(bec.q(-3, 1));
                    arrayList20.add(bec.q(-4, 1));
                }
                if (!xi5Var.U && z3) {
                    ol.d3(new qc5(xi5Var, b2));
                    break;
                }
                break;
            case 13:
                xx5 xx5Var = (xx5) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                by5 by5Var = xx5Var.G;
                by5Var.f.setAlpha(1.0f);
                if (by5Var.u) {
                    xx5Var.c = bitmap;
                }
                w25 w25Var = by5Var.n;
                if (w25Var != null) {
                    w25Var.a(bitmap2);
                    rl0.d(by5Var.n, xx5Var);
                    ViewGroup viewGroup = by5Var.F;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                ba6 ba6Var = (ba6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ba6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    yg7.s1(ba6Var.b).i4(tL_tones.users, false);
                    e S = LaunchActivity.S();
                    if (S != null && !tL_tones.tones.isEmpty()) {
                        new f0(S.getContext(), tL_tones.tones.get(0), S.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        wt2.v(null, 2131754971, ba6.d(), R.raw.error, 36);
                        break;
                    } else {
                        ba6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                tg6 tg6Var = (tg6) obj3;
                ArrayList arrayList22 = (ArrayList) obj;
                String M04 = of6.M0(2131752671, null);
                String M05 = of6.M0(2131752665, null);
                bec becVar2 = new bec(2);
                becVar2.m = M04;
                becVar2.p = M05;
                becVar2.k = R.raw.biz_map;
                arrayList22.add(becVar2);
                arrayList22.add(bec.k(tg6Var.d));
                arrayList22.add(bec.D(null));
                bec i26 = bec.i(1, of6.M0(2131752664, null));
                i26.M(tg6Var.x != null);
                arrayList22.add(i26);
                if (tg6Var.x != null) {
                    arrayList22.add(bec.k(tg6Var.f));
                }
                arrayList22.add(bec.D(null));
                if (tg6Var.w != null && (tg6Var.x != null || !TextUtils.isEmpty(tg6Var.y))) {
                    z2 = true;
                }
                tg6Var.G = z2;
                if (z2) {
                    bec e2 = bec.e(2, of6.M0(2131752669, null));
                    e2.s = true;
                    arrayList22.add(e2);
                    arrayList22.add(bec.D(null));
                }
                tg6Var.Z(true);
                break;
            case 16:
                dk6 dk6Var = (dk6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                rl6 rl6Var = dk6Var.Q;
                dk6Var.J = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    dk6Var.n();
                    rl6Var.K1(false, true);
                    dk6Var.postDelayed(new w96(dk6Var, auth_authorization, (byte) 15), 150L);
                    break;
                } else {
                    rl6Var.y1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131748925, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            dk6Var.c(true);
                            rl6Var.J1(0, true, null, true);
                            rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751978, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131748928, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131748926, "InvalidLastName"));
                            break;
                        } else {
                            rl6Var.z1(of6.M0(2131745785, null), tL_error6.text);
                            break;
                        }
                    } else {
                        rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131748929, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                gw6 gw6Var = (gw6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    gw6Var.getMessagesController().i4(tL_contacts_topPeers.users, false);
                    gw6Var.getMessagesController().b4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i27 = 0; i27 < tL_contacts_topPeers.categories.size(); i27++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i27);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList23 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            gw6Var.k1 = arrayList23;
                            gw6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            gw6Var.m1 = arrayList23;
                            gw6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            gw6Var.l1 = arrayList23;
                            gw6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            gw6Var.j1 = arrayList23;
                            long e3 = gw6Var.getUserConfig().e();
                            int i28 = 0;
                            while (true) {
                                if (i28 < gw6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) gw6Var.j1.get(i28)).peer.user_id == e3) {
                                        gw6Var.j1.remove(i28);
                                    } else {
                                        i28++;
                                    }
                                }
                            }
                            gw6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    gw6Var.getUserConfig().u(false);
                    gw6Var.o();
                    gw6Var.getNotificationCenter().k(82, new Object[0]);
                    gw6Var.getNotificationCenter().k(83, new Object[0]);
                    gw6Var.getNotificationCenter().k(84, new Object[0]);
                    gw6Var.getNotificationCenter().k(85, new Object[0]);
                    gw6Var.getMessagesStorage().a.c(new lr6(gw6Var, tL_contacts_topPeers, b3));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    gw6Var.getUserConfig().W = false;
                    gw6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    gw6Var.getUserConfig().u(false);
                    gw6Var.H();
                    break;
                }
                break;
            case 18:
                s18 s18Var = (s18) obj3;
                s18Var.A0 = ((Integer) obj).intValue();
                s18Var.B0 = ((Integer) obj2).intValue();
                ol.e3(new pc6(s18Var, (byte) 26), 60L);
                break;
            case 19:
                lv2 lv2Var = (lv2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList5 = messages_messages.messages) != null && !arrayList5.isEmpty()) {
                    i5 = messages_messages.messages.get(0).id;
                }
                ol.d3(new me7(lv2Var, i5, (byte) 1));
                break;
            case 20:
                bp2 bp2Var = (bp2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    bp2Var.a(null, tL_error7);
                    break;
                } else {
                    bp2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 21:
                y71 y71Var = (y71) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    y71Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Object obj8 = Boolean.TRUE;
                    y71Var.a(obj8, null, 0L, obj8);
                    break;
                } else {
                    ue4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj9 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    y71Var.a(obj9, null, 0L, Boolean.valueOf(z));
                    break;
                }
                break;
            case 22:
                ((ArrayList) obj).add(bec.k(((lp7) obj3).P1));
                break;
            case 23:
                jx7 jx7Var = (jx7) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = jx7Var.W1;
                jx7Var.a2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        jx7Var.b2 = j3;
                        textView.setText(of6.a0(null, null, 2131749569, fy7.l(j3)));
                        if (!jx7Var.g2) {
                            jx7Var.g2 = false;
                            ol.r(jx7Var.h2);
                            jx7Var.Y1.setLoading(false);
                            jx7Var.V0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!jx7Var.g2) {
                }
                break;
            case 24:
                ((sy7) obj3).b0((ArrayList) obj);
                break;
            case 25:
                uy7 uy7Var = (uy7) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                ArrayList arrayList25 = uy7Var.b;
                String M06 = of6.M0(2131752725, null);
                bec becVar3 = new bec(9);
                becVar3.d = -1;
                becVar3.m = M06;
                becVar3.M(uy7Var.r);
                arrayList24.add(becVar3);
                arrayList24.add(bec.D(null));
                if (uy7Var.r) {
                    for (int i29 = 0; i29 < arrayList25.size(); i29++) {
                        if (i29 > 0) {
                            arrayList24.add(bec.D(null));
                        }
                        ry7 ry7Var = (ry7) arrayList25.get(i29);
                        if (!uy7Var.Z()) {
                            int i30 = i29 * 3;
                            arrayList24.add(bec.f(of6.M0(2131752724, null), ry7.a(ry7Var.a), i30));
                            arrayList24.add(bec.f(of6.M0(2131752730, null), ry7.a(ry7Var.b), i30 + 1));
                            bec e4 = bec.e(i30 + 2, of6.M0(2131746035, null));
                            e4.s = true;
                            arrayList24.add(e4);
                        }
                    }
                    if (uy7Var.a0()) {
                        arrayList24.add(bec.D(null));
                        bec c2 = bec.c(-2, R.drawable.menu_premium_clock_add, of6.M0(2131752731, null));
                        c2.r = true;
                        arrayList24.add(c2);
                    }
                    arrayList24.add(bec.D(of6.M0(2131752726, null)));
                    break;
                }
                break;
            case 26:
                b28 b28Var = (b28) obj3;
                b28Var.c0(b28Var.i0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 27:
                ((mhb) obj3).Z(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            case 28:
                on8 on8Var = (on8) obj3;
                w25 w25Var2 = on8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                on8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                on8Var.x = paint;
                Bitmap bitmap4 = on8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                on8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                ol.i(colorMatrix, wtb.I.o() ? 0.05f : 0.25f);
                ol.h(colorMatrix, wtb.I.o() ? -0.02f : -0.04f);
                on8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                on8Var.y = new Matrix();
                w25Var2.a(bitmap3);
                rl0.d(w25Var2, on8Var.c);
                on8Var.H.d();
                break;
            default:
                ArrayList arrayList26 = (ArrayList) obj;
                a7b a7bVar = ((rn8) obj3).P1;
                if (a7bVar != null) {
                    arrayList26.add(bec.E(ol.M(12.0f)));
                    arrayList26.add(bec.h(0, 0, a7bVar));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yw4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
