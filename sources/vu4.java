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
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu4 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vu4(c cVar, p pVar) {
        this.a = (byte) 5;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c2  */
    @Override // zec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        gfc gfcVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        CharSequence charSequence;
        ArrayList arrayList3;
        ArrayList arrayList4;
        nj0 nj0Var;
        float f3;
        TL_stars.StarsAmount starsAmount;
        g8b g8bVar;
        ArrayList<TLRPC.Message> arrayList5;
        int i3;
        byte b = this.a;
        byte b2 = 5;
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
                xu4 xu4Var = (xu4) obj3;
                if (obj != null && xu4Var.o1 == null && (obj instanceof rp6) && (gfcVar = xu4Var.p1) != null) {
                    gfcVar.a((rp6) obj);
                    break;
                }
                break;
            case 1:
                lw4 lw4Var = (lw4) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    lw4Var.getMessagesController().j4(tL_starGiftActiveAuctions.users, false);
                    lw4Var.getMessagesController().c4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList6 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList6.size();
                    int i6 = 0;
                    while (i6 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList6.get(i6);
                        i6++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        lw4Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                yx4 yx4Var = (yx4) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ((ccc) obj2).G = true;
                if (yx4Var.j2) {
                    float f4 = 8.0f;
                    arrayList7.add(tac.D(gl.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(yx4Var.k2)) {
                        f = 8.0f;
                        TLRPC.UserFull Y1 = ce7.s1(yx4Var.a).Y1(pdc.h(yx4Var.a).e());
                        if (Y1 == null) {
                            ce7.s1(yx4Var.a).f3(pdc.h(yx4Var.a).f(), 0, true, null);
                        }
                        if (yx4Var.V1 != null) {
                            int size2 = arrayList7.size();
                            if (yx4Var.V1.b) {
                                in2 in2Var = yx4Var.W1;
                                if (in2Var == null) {
                                    in2Var = yx4Var.b1(R.drawable.filled_gift_send, pqb.v0(pqb.Fi, yx4Var.J0));
                                    yx4Var.W1 = in2Var;
                                }
                                String M0 = sc6.M0(2131750058, null);
                                int i7 = vx4.b;
                                f3 = 56.0f;
                                tac K = tac.K(vx4.class);
                                f2 = 12.0f;
                                K.d = -97;
                                K.l = in2Var;
                                K.m = M0;
                                K.n = null;
                                arrayList7.add(K);
                            } else {
                                f3 = 56.0f;
                                f2 = 12.0f;
                            }
                            wx4 wx4Var = yx4Var.V1;
                            if (wx4Var.c) {
                                int i8 = wx4Var.d;
                                String G = i8 > 0 ? sc6.G(i8, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (ce7.s1(yx4Var.a).l4.v0.f) {
                                    if (yx4Var.X1 == null) {
                                        yx4Var.X1 = yx4Var.b1(R.drawable.filled_wallet_move, pqb.v0(pqb.Fi, yx4Var.J0));
                                    }
                                    String x = c.C(yx4Var.a).x();
                                    if (G == null && x != null && x.length() >= 20) {
                                        int v0 = pqb.v0(pqb.r5, yx4Var.J0);
                                        int length = x.length();
                                        int i9 = length - 8;
                                        int i10 = length - 4;
                                        String[] strArr = {x.substring(0, 4), x.substring(4, 8), x.substring(8, 10).concat(x.substring(length - 10, i9)), x.substring(i9, i10), x.substring(i10, length)};
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i11 = 0;
                                        while (i11 < 5) {
                                            int length2 = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) strArr[i11]);
                                            spannableStringBuilder.setSpan(new rx4(v0, i11 == 2), length2, spannableStringBuilder.length(), 33);
                                            i11++;
                                        }
                                        G = spannableStringBuilder;
                                    }
                                    in2 in2Var2 = yx4Var.X1;
                                    String M02 = sc6.M0(2131750055, null);
                                    int i12 = vx4.b;
                                    tac K2 = tac.K(vx4.class);
                                    K2.d = -98;
                                    K2.l = in2Var2;
                                    K2.m = M02;
                                    K2.n = G;
                                    arrayList7.add(K2);
                                } else {
                                    in2 in2Var3 = yx4Var.Y1;
                                    if (in2Var3 == null) {
                                        in2Var3 = yx4Var.b1(R.drawable.fragment, -16777216);
                                        yx4Var.Y1 = in2Var3;
                                    }
                                    String M03 = sc6.M0(2131749928, null);
                                    int i13 = vx4.b;
                                    tac K3 = tac.K(vx4.class);
                                    K3.d = -99;
                                    K3.l = in2Var3;
                                    K3.m = M03;
                                    K3.n = G;
                                    arrayList7.add(K3);
                                }
                            }
                            i = gl.M(f3) * (arrayList7.size() - size2);
                        } else {
                            f2 = 12.0f;
                            i = 0;
                        }
                        if (!yx4Var.S1 && yx4Var.U1 == null && yx4Var.V1 == null && Y1 != null && Y1.birthday == null) {
                            tac c = tac.c(1, R.drawable.menu_birthday, sc6.M0(2131749339, null));
                            c.r = true;
                            arrayList7.add(c);
                            i += gl.M(50.0f);
                        }
                        if (yx4Var.T1 != null) {
                            arrayList = arrayList7;
                            i = i + yx4Var.a1(arrayList, 2, sc6.M0(2131753696, null), yx4Var.T1.c, null) + yx4Var.a1(arrayList, 3, sc6.M0(2131753689, null), yx4Var.T1.b, null) + yx4Var.a1(arrayList, 4, sc6.M0(2131753690, null), yx4Var.T1.d, null);
                        } else {
                            arrayList = arrayList7;
                        }
                        TLRPC.User f5 = pdc.h(yx4Var.a).f();
                        if (!yx4Var.S1 && yx4Var.U1 == null && yx4Var.V1 == null && f5 != null) {
                            ArrayList arrayList8 = new ArrayList(1);
                            arrayList8.add(f5);
                            i += yx4Var.a1(arrayList, 5, sc6.M0(2131750050, null), arrayList8, sc6.M0(2131750051, null));
                        }
                        ce7 s1 = ce7.s1(yx4Var.a);
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = yx4Var.e2;
                        int size3 = arrayList10.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            Object obj4 = arrayList10.get(i14);
                            i14++;
                            TLRPC.User X1 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (X1 != null && !X1.self && !cec.z(X1)) {
                                long j = X1.id;
                                nj0 nj0Var2 = yx4Var.T1;
                                if (nj0Var2 == null || !nj0Var2.a(j)) {
                                    arrayList9.add(X1);
                                }
                            }
                        }
                        if (!yx4Var.Z1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList9.size();
                            int i15 = 0;
                            while (i15 < size4) {
                                Object obj5 = arrayList9.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList11 = yx4Var.b2;
                            int size5 = arrayList11.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj6 = arrayList11.get(i16);
                                i16++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList12 = new ArrayList();
                            for (TLRPC.User user : yx4Var.Z1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList12.add(user);
                                }
                            }
                            i += yx4Var.a1(arrayList, 7, null, arrayList12, null);
                        }
                        ArrayList arrayList13 = arrayList9;
                        int a1 = i + yx4Var.a1(arrayList, 6, sc6.M0(2131749453, null), arrayList9, null);
                        long e = pdc.h(yx4Var.a).e();
                        int i17 = 0;
                        while (i17 < yx4Var.d2.size()) {
                            String str = (String) yx4Var.d2.get(i17);
                            ArrayList arrayList14 = (ArrayList) yx4Var.c2.get(str);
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
                                    if (j2 != e && ((nj0Var = yx4Var.T1) == null || !nj0Var.a(j2))) {
                                        TLRPC.User X12 = s1.X1(Long.valueOf(tL_contact.user_id));
                                        if (X12 != null) {
                                            arrayList13.add(X12);
                                        }
                                    }
                                }
                                arrayList3 = arrayList13;
                                int a12 = yx4Var.a1(arrayList, i17 + 8, str.toUpperCase(), arrayList3, null);
                                arrayList4 = arrayList;
                                a1 += a12;
                            }
                            i17++;
                            arrayList = arrayList4;
                            arrayList13 = arrayList3;
                        }
                        arrayList2 = arrayList;
                        i2 = a1;
                        charSequence = null;
                    } else if (yx4Var.f2.isEmpty() && yx4Var.g2.isEmpty()) {
                        if (yx4Var.l2 >= 0) {
                            int j1 = yx4.j1(null, arrayList7);
                            for (int i19 = 0; i19 < 3; i19++) {
                                arrayList7.add(tac.q(i19, 6));
                            }
                            i2 = gl.M(168.0f) + j1;
                        } else {
                            arrayList7.add(a22.i(sc6.M0(2131745527, null), sc6.M0(2131747890, null)));
                            i2 = gl.M(200.0f);
                        }
                        f = 8.0f;
                        f2 = 12.0f;
                        charSequence = null;
                        arrayList2 = arrayList7;
                    } else {
                        int a13 = yx4Var.a1(arrayList7, 1, null, yx4Var.f2, null);
                        boolean isEmpty = yx4Var.f2.isEmpty();
                        ArrayList arrayList15 = yx4Var.g2;
                        int i20 = 0;
                        int i21 = 0;
                        while (i20 < arrayList15.size()) {
                            if (i20 == 0 && isEmpty) {
                                i21 += yx4.j1(null, arrayList7);
                            }
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList15.get(i20);
                            int i22 = sx4.b;
                            tac K4 = tac.K(sx4.class);
                            K4.d = 1;
                            K4.y = -chat.id;
                            K4.H = chat;
                            arrayList7.add(K4);
                            i21 += gl.M(56.0f);
                            i20++;
                            f4 = f4;
                            isEmpty = isEmpty;
                        }
                        f = f4;
                        i2 = a13 + i21;
                        f2 = 12.0f;
                        charSequence = null;
                        arrayList2 = arrayList7;
                    }
                    arrayList2.add(tac.C(charSequence));
                    int M = gl.M(f2) + i2;
                    int measuredHeight = yx4Var.n1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = gl.q.y;
                    }
                    arrayList2.add(tac.D(Math.max(0, gl.M(2.0f) + (((measuredHeight - gl.m) - (gl.M(f) + a.getCurrentActionBarHeight())) - M))));
                    break;
                }
                break;
            case 3:
                ((vy4) obj3).Z0((ArrayList) obj, (ccc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((cv7) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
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
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ((s45) obj3).a((tL_error2 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : x55.z(tL_error2, "closeSession"));
                break;
            case 7:
                x55 x55Var = (x55) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                c cVar = x55Var.b;
                ArrayList arrayList16 = x55Var.d;
                x55Var.e = -1;
                if (tL_error3 != null || tonconnectsessions == null) {
                    x55.z(tL_error3, "getSessions");
                    cVar.T();
                    break;
                } else {
                    arrayList16.clear();
                    ArrayList<TL_wallet.tonConnectSession> arrayList17 = tonconnectsessions.sessions;
                    if (arrayList17 != null) {
                        arrayList16.addAll(arrayList17);
                    }
                    cVar.T();
                    break;
                }
            case 8:
                ((o65) obj3).Y((ArrayList) obj, (ccc) obj2);
                break;
            case 9:
                ((ArrayList) obj).add(tac.j(-1, ((ve5) obj3).T1));
                break;
            case 10:
                uf5 uf5Var = (uf5) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                ArrayList arrayList19 = new ArrayList(0);
                uf5Var.c = arrayList19;
                arrayList19.addAll(bg5.a(uf5Var.a).f);
                if (!uf5Var.c.isEmpty()) {
                    for (int i23 = 0; i23 < uf5Var.c.size(); i23++) {
                        String str3 = (String) uf5Var.c.get(i23);
                        if (str3.startsWith("#") || str3.startsWith("$")) {
                            arrayList18.add(tac.c(i23 + 1, str3.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str3.substring(1)));
                        }
                    }
                    arrayList18.add(tac.c(0, R.drawable.msg_clear_recent, sc6.M0(2131752046, null)));
                    break;
                }
                break;
            case 11:
                cg5 cg5Var = (cg5) obj3;
                ArrayList arrayList20 = (ArrayList) obj;
                ArrayList arrayList21 = cg5Var.R;
                boolean z3 = cg5Var.S && (g8bVar = cg5Var.T) != null && g8bVar.i.size() > 0;
                if (z3) {
                    g8b g8bVar2 = cg5Var.T;
                    int i24 = ee7.b;
                    tac K5 = tac.K(ee7.class);
                    K5.H = g8bVar2;
                    arrayList20.add(K5);
                }
                cg5Var.U = z3;
                while (i4 < arrayList21.size()) {
                    int i25 = i4 + 1;
                    y57 y57Var = (y57) arrayList21.get(i4);
                    tac tacVar = new tac(33);
                    tacVar.d = i25;
                    tacVar.H = y57Var;
                    arrayList20.add(tacVar);
                    i4 = i25;
                }
                if (cg5Var.V || !cg5Var.Y) {
                    arrayList20.add(tac.q(-2, 1));
                    arrayList20.add(tac.q(-3, 1));
                    arrayList20.add(tac.q(-4, 1));
                }
                if (!cg5Var.U && z3) {
                    gl.d3(new ib5(cg5Var, b2));
                    break;
                }
                break;
            case 12:
                cv5 cv5Var = (cv5) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                gv5 gv5Var = cv5Var.G;
                gv5Var.f.setAlpha(1.0f);
                if (gv5Var.u) {
                    cv5Var.c = bitmap;
                }
                k05 k05Var = gv5Var.n;
                if (k05Var != null) {
                    k05Var.a(bitmap2);
                    uk0.c(gv5Var.n, cv5Var);
                    ViewGroup viewGroup = gv5Var.F;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 13:
                h76 h76Var = (h76) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                h76Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    ce7.s1(h76Var.b).j4(tL_tones.users, false);
                    e S = LaunchActivity.S();
                    if (S != null && !tL_tones.tones.isEmpty()) {
                        new f0(S.getContext(), tL_tones.tones.get(0), S.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error4 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error4.text)) {
                        ks2.v(null, 2131754971, h76.d(), R.raw.error, 36);
                        break;
                    } else {
                        h76.d().g0(tL_error4, false);
                        break;
                    }
                }
                break;
            case 14:
                xd6 xd6Var = (xd6) obj3;
                ArrayList arrayList22 = (ArrayList) obj;
                String M04 = sc6.M0(2131752671, null);
                String M05 = sc6.M0(2131752665, null);
                tac tacVar2 = new tac(2);
                tacVar2.m = M04;
                tacVar2.p = M05;
                tacVar2.k = R.raw.biz_map;
                arrayList22.add(tacVar2);
                arrayList22.add(tac.k(xd6Var.d));
                arrayList22.add(tac.C(null));
                tac i26 = tac.i(1, sc6.M0(2131752664, null));
                i26.L(xd6Var.x != null);
                arrayList22.add(i26);
                if (xd6Var.x != null) {
                    arrayList22.add(tac.k(xd6Var.f));
                }
                arrayList22.add(tac.C(null));
                if (xd6Var.w != null && (xd6Var.x != null || !TextUtils.isEmpty(xd6Var.y))) {
                    z2 = true;
                }
                xd6Var.G = z2;
                if (z2) {
                    tac e2 = tac.e(2, sc6.M0(2131752669, null));
                    e2.s = true;
                    arrayList22.add(e2);
                    arrayList22.add(tac.C(null));
                }
                xd6Var.X(true);
                break;
            case 15:
                hh6 hh6Var = (hh6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                vi6 vi6Var = hh6Var.Q;
                hh6Var.J = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    hh6Var.n();
                    vi6Var.J1(false, true);
                    hh6Var.postDelayed(new c76(hh6Var, auth_authorization, (byte) 15), 150L);
                    break;
                } else {
                    vi6Var.x1(false, true);
                    if (tL_error5.text.contains("PHONE_NUMBER_INVALID")) {
                        vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131748925, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error5.text.contains("PHONE_CODE_EMPTY") && !tL_error5.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error5.text.contains("PHONE_CODE_EXPIRED")) {
                            hh6Var.c(true);
                            vi6Var.I1(0, true, null, true);
                            vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, "CodeExpired"));
                            break;
                        } else if (tL_error5.text.contains("FIRSTNAME_INVALID")) {
                            vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131748928, "InvalidFirstName"));
                            break;
                        } else if (tL_error5.text.contains("LASTNAME_INVALID")) {
                            vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131748926, "InvalidLastName"));
                            break;
                        } else {
                            vi6Var.y1(sc6.M0(2131745790, null), tL_error5.text);
                            break;
                        }
                    } else {
                        vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131748929, "InvalidCode"));
                        break;
                    }
                }
            case 16:
                ot6 ot6Var = (ot6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    ot6Var.getMessagesController().j4(tL_contacts_topPeers.users, false);
                    ot6Var.getMessagesController().c4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i27 = 0; i27 < tL_contacts_topPeers.categories.size(); i27++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i27);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList23 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            ot6Var.k1 = arrayList23;
                            ot6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            ot6Var.m1 = arrayList23;
                            ot6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            ot6Var.l1 = arrayList23;
                            ot6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            ot6Var.j1 = arrayList23;
                            long e3 = ot6Var.getUserConfig().e();
                            int i28 = 0;
                            while (true) {
                                if (i28 < ot6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) ot6Var.j1.get(i28)).peer.user_id == e3) {
                                        ot6Var.j1.remove(i28);
                                    } else {
                                        i28++;
                                    }
                                }
                            }
                            ot6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    ot6Var.getUserConfig().u(false);
                    ot6Var.o();
                    ot6Var.getNotificationCenter().k(82, new Object[0]);
                    ot6Var.getNotificationCenter().k(83, new Object[0]);
                    ot6Var.getNotificationCenter().k(84, new Object[0]);
                    ot6Var.getNotificationCenter().k(85, new Object[0]);
                    ot6Var.getMessagesStorage().a.c(new ro6(ot6Var, tL_contacts_topPeers, b3));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    ot6Var.getUserConfig().W = false;
                    ot6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    ot6Var.getUserConfig().u(false);
                    ot6Var.H();
                    break;
                }
                break;
            case 17:
                ry7 ry7Var = (ry7) obj3;
                ry7Var.A0 = ((Integer) obj).intValue();
                ry7Var.B0 = ((Integer) obj2).intValue();
                gl.e3(new gb6(ry7Var, (byte) 23), 60L);
                break;
            case 18:
                yt2 yt2Var = (yt2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList5 = messages_messages.messages) != null && !arrayList5.isEmpty()) {
                    i5 = messages_messages.messages.get(0).id;
                }
                gl.d3(new rb7(yt2Var, i5, (byte) 1));
                break;
            case 19:
                vn2 vn2Var = (vn2) obj3;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (tL_error6 != null) {
                    vn2Var.a(null, tL_error6);
                    break;
                } else {
                    vn2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 20:
                b71 b71Var = (b71) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    b71Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Object obj8 = Boolean.TRUE;
                    b71Var.a(obj8, null, 0L, obj8);
                    break;
                } else {
                    yc4.d("getting web settings error ".concat(tL_error7 != null ? tL_error7.code + " " + tL_error7.text : ""));
                    Object obj9 = Boolean.FALSE;
                    if (tL_error7 != null && ((i3 = tL_error7.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    b71Var.a(obj9, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 21:
                ((ArrayList) obj).add(tac.k(((um7) obj3).T1));
                break;
            case 22:
                hu7 hu7Var = (hu7) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = hu7Var.a2;
                hu7Var.e2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        hu7Var.f2 = j3;
                        textView.setText(sc6.a0(null, null, 2131749569, ev7.l(j3)));
                        if (!hu7Var.k2) {
                            hu7Var.k2 = false;
                            gl.r(hu7Var.l2);
                            hu7Var.c2.setLoading(false);
                            hu7Var.b1();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!hu7Var.k2) {
                }
                break;
            case 23:
                ((rv7) obj3).Z((ArrayList) obj);
                break;
            case 24:
                tv7 tv7Var = (tv7) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                ArrayList arrayList25 = tv7Var.b;
                String M06 = sc6.M0(2131752725, null);
                tac tacVar3 = new tac(9);
                tacVar3.d = -1;
                tacVar3.m = M06;
                tacVar3.L(tv7Var.r);
                arrayList24.add(tacVar3);
                arrayList24.add(tac.C(null));
                if (tv7Var.r) {
                    for (int i29 = 0; i29 < arrayList25.size(); i29++) {
                        if (i29 > 0) {
                            arrayList24.add(tac.C(null));
                        }
                        qv7 qv7Var = (qv7) arrayList25.get(i29);
                        if (!tv7Var.X()) {
                            int i30 = i29 * 3;
                            arrayList24.add(tac.f(sc6.M0(2131752724, null), qv7.a(qv7Var.a), i30));
                            arrayList24.add(tac.f(sc6.M0(2131752730, null), qv7.a(qv7Var.b), i30 + 1));
                            tac e4 = tac.e(i30 + 2, sc6.M0(2131746040, null));
                            e4.s = true;
                            arrayList24.add(e4);
                        }
                    }
                    if (tv7Var.Y()) {
                        arrayList24.add(tac.C(null));
                        tac c2 = tac.c(-2, R.drawable.menu_premium_clock_add, sc6.M0(2131752731, null));
                        c2.r = true;
                        arrayList24.add(c2);
                    }
                    arrayList24.add(tac.C(sc6.M0(2131752726, null)));
                    break;
                }
                break;
            case 25:
                az7 az7Var = (az7) obj3;
                az7Var.a0(az7Var.g0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 26:
                ((ieb) obj3).X(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            case 27:
                lk8 lk8Var = (lk8) obj3;
                k05 k05Var2 = lk8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                lk8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                lk8Var.x = paint;
                Bitmap bitmap4 = lk8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                lk8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                gl.i(colorMatrix, pqb.I.o() ? 0.05f : 0.25f);
                gl.h(colorMatrix, pqb.I.o() ? -0.02f : -0.04f);
                lk8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                lk8Var.y = new Matrix();
                k05Var2.a(bitmap3);
                uk0.c(k05Var2, lk8Var.c);
                lk8Var.H.d();
                break;
            case 28:
                ArrayList arrayList26 = (ArrayList) obj;
                w3b w3bVar = ((nk8) obj3).T1;
                if (w3bVar != null) {
                    arrayList26.add(tac.D(gl.M(12.0f)));
                    arrayList26.add(tac.h(0, 0, w3bVar));
                    break;
                }
                break;
            default:
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                break;
        }
    }

    public /* synthetic */ vu4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
