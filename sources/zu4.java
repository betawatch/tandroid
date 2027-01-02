// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu4 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zu4(c cVar, b2g b2gVar) {
        this.a = (byte) 5;
        this.b = b2gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0193  */
    @Override // qjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        xjf xjfVar;
        int i;
        int V0;
        float f;
        String str;
        ArrayList arrayList;
        w8d b2;
        ayc aycVar;
        b3b b3bVar;
        ArrayList<a9c> arrayList2;
        int i2;
        byte b = this.a;
        byte b3 = 6;
        boolean z = true;
        z = true;
        final byte b4 = 0;
        r11 = 0;
        r11 = 0;
        r11 = 0;
        int i3 = 0;
        r11 = false;
        boolean z2 = false;
        int i4 = 0;
        int i5 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                bv4 bv4Var = (bv4) obj3;
                if (obj != null && bv4Var.n1 == null && (obj instanceof vp6) && (xjfVar = bv4Var.o1) != null) {
                    xjfVar.a((vp6) obj);
                    break;
                }
                break;
            case 1:
                xw4 xw4Var = (xw4) obj3;
                ard ardVar = (ard) obj;
                bvb bvbVar = (bvb) obj2;
                if (ardVar != null && bvbVar == null && (ardVar instanceof brd)) {
                    brd brdVar = (brd) ardVar;
                    xw4Var.getMessagesController().o4(brdVar.users, false);
                    xw4Var.getMessagesController().h4(brdVar.chats, false);
                    ArrayList<dwc> arrayList3 = brdVar.auctions;
                    int size = arrayList3.size();
                    while (b4 < size) {
                        dwc dwcVar = arrayList3.get(b4);
                        xw4Var.a(dwcVar.gift, dwcVar.state, dwcVar.user_state);
                        b4++;
                    }
                    break;
                }
                break;
            case 2:
                mz4 mz4Var = (mz4) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                ((jgf) obj2).J = true;
                if (mz4Var.i2) {
                    float f2 = 8.0f;
                    arrayList4.add(zef.F(pm.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(mz4Var.j2)) {
                        x8d c2 = rd7.w1(mz4Var.a).c2(yhf.h(mz4Var.a).e());
                        if (c2 == null) {
                            rd7.w1(mz4Var.a).i3(yhf.h(mz4Var.a).f(), 0, true, null);
                        }
                        if (mz4Var.U1 != null) {
                            int size2 = arrayList4.size();
                            if (mz4Var.U1.a) {
                                mm2 mm2Var = mz4Var.V1;
                                if (mm2Var == null) {
                                    mm2Var = mz4Var.W0(R.drawable.filled_gift_send, eve.u0(eve.xi, mz4Var.K0));
                                    mz4Var.V1 = mm2Var;
                                }
                                String M0 = md6.M0(2131749985, null);
                                int i6 = kz4.b;
                                zef M = zef.M(kz4.class);
                                M.d = -97;
                                M.l = mm2Var;
                                M.m = M0;
                                M.n = null;
                                arrayList4.add(M);
                            }
                            g09 g09Var = mz4Var.U1;
                            if (g09Var.b) {
                                int i7 = g09Var.c;
                                CharSequence G = i7 > 0 ? md6.G(i7, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (rd7.w1(mz4Var.a).r4.D0.f) {
                                    if (mz4Var.W1 == null) {
                                        mz4Var.W1 = mz4Var.W0(R.drawable.filled_wallet_move, eve.u0(eve.xi, mz4Var.K0));
                                    }
                                    String A = c.F(mz4Var.a).A();
                                    if (G == null && A != null && A.length() >= 20) {
                                        G = mz4.X0(eve.u0(eve.l5, mz4Var.K0), A);
                                    }
                                    mm2 mm2Var2 = mz4Var.W1;
                                    String M02 = md6.M0(2131749982, null);
                                    int i8 = kz4.b;
                                    zef M2 = zef.M(kz4.class);
                                    M2.d = -98;
                                    M2.l = mm2Var2;
                                    M2.m = M02;
                                    M2.n = G;
                                    arrayList4.add(M2);
                                } else {
                                    mm2 mm2Var3 = mz4Var.X1;
                                    if (mm2Var3 == null) {
                                        mm2Var3 = mz4Var.W0(R.drawable.fragment, -16777216);
                                        mz4Var.X1 = mm2Var3;
                                    }
                                    String M03 = md6.M0(2131749856, null);
                                    int i9 = kz4.b;
                                    zef M3 = zef.M(kz4.class);
                                    M3.d = -99;
                                    M3.l = mm2Var3;
                                    M3.m = M03;
                                    M3.n = G;
                                    arrayList4.add(M3);
                                }
                            }
                            i = pm.M(56.0f) * (arrayList4.size() - size2);
                        } else {
                            i = 0;
                        }
                        if (!mz4Var.R1 && mz4Var.T1 == null && mz4Var.U1 == null && c2 != null && c2.birthday == null) {
                            zef c = zef.c(1, R.drawable.menu_birthday, md6.M0(2131749235, null));
                            c.r = true;
                            arrayList4.add(c);
                            i += pm.M(50.0f);
                        }
                        if (mz4Var.S1 != null) {
                            i = i + mz4Var.V0(arrayList4, 2, md6.M0(2131753665, null), (ArrayList) mz4Var.S1.d, null) + mz4Var.V0(arrayList4, 3, md6.M0(2131753658, null), (ArrayList) mz4Var.S1.c, null) + mz4Var.V0(arrayList4, 4, md6.M0(2131753659, null), (ArrayList) mz4Var.S1.e, null);
                        }
                        w8d f3 = yhf.h(mz4Var.a).f();
                        if (!mz4Var.R1 && mz4Var.T1 == null && mz4Var.U1 == null && f3 != null) {
                            ArrayList arrayList5 = new ArrayList(1);
                            arrayList5.add(f3);
                            i += mz4Var.V0(arrayList4, 5, md6.M0(2131749977, null), arrayList5, md6.M0(2131749978, null));
                        }
                        rd7 w1 = rd7.w1(mz4Var.a);
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = mz4Var.d2;
                        int size3 = arrayList7.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj4 = arrayList7.get(i10);
                            i10++;
                            w8d b22 = w1.b2(Long.valueOf(((z1d) obj4).peer.user_id));
                            if (b22 != null && !b22.self && !hif.z(b22)) {
                                long j = b22.id;
                                m7g m7gVar = mz4Var.S1;
                                if (m7gVar == null || !m7gVar.q(j)) {
                                    arrayList6.add(b22);
                                }
                            }
                        }
                        if (!mz4Var.Y1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList6.size();
                            int i11 = 0;
                            while (i11 < size4) {
                                Object obj5 = arrayList6.get(i11);
                                i11++;
                                hashSet.add(Long.valueOf(((w8d) obj5).id));
                            }
                            ArrayList arrayList8 = mz4Var.a2;
                            int size5 = arrayList8.size();
                            int i12 = 0;
                            while (i12 < size5) {
                                Object obj6 = arrayList8.get(i12);
                                i12++;
                                hashSet.add(Long.valueOf(((ppb) obj6).user_id));
                            }
                            ArrayList arrayList9 = new ArrayList();
                            for (w8d w8dVar : mz4Var.Y1.values()) {
                                if (!hashSet.contains(Long.valueOf(w8dVar.id))) {
                                    arrayList9.add(w8dVar);
                                }
                            }
                            i += mz4Var.V0(arrayList4, 7, null, arrayList9, null);
                        }
                        ArrayList arrayList10 = arrayList6;
                        V0 = i + mz4Var.V0(arrayList4, 6, md6.M0(2131749361, null), arrayList6, null);
                        long e = yhf.h(mz4Var.a).e();
                        int i13 = 0;
                        while (i13 < mz4Var.c2.size()) {
                            String str2 = (String) mz4Var.c2.get(i13);
                            ArrayList arrayList11 = (ArrayList) mz4Var.b2.get(str2);
                            if (arrayList11 == null) {
                                f = f2;
                                arrayList = arrayList10;
                                str = r9;
                            } else {
                                arrayList10.clear();
                                int size6 = arrayList11.size();
                                int i14 = 0;
                                while (i14 < size6) {
                                    Object obj7 = arrayList11.get(i14);
                                    i14++;
                                    ppb ppbVar = (ppb) obj7;
                                    float f4 = f2;
                                    int i15 = V0;
                                    long j2 = ppbVar.user_id;
                                    if (j2 != e) {
                                        String str3 = r9;
                                        m7g m7gVar2 = mz4Var.S1;
                                        if ((m7gVar2 == null || !m7gVar2.q(j2)) && (b2 = w1.b2(Long.valueOf(ppbVar.user_id))) != null) {
                                            arrayList10.add(b2);
                                        }
                                        f2 = f4;
                                        V0 = i15;
                                        r9 = str3;
                                    } else {
                                        f2 = f4;
                                        V0 = i15;
                                    }
                                }
                                f = f2;
                                str = r9;
                                arrayList = arrayList10;
                                V0 += mz4Var.V0(arrayList4, i13 + 8, str2.toUpperCase(), arrayList, null);
                            }
                            i13++;
                            f2 = f;
                            arrayList10 = arrayList;
                            r9 = str;
                        }
                    } else if (!mz4Var.e2.isEmpty() || !mz4Var.f2.isEmpty()) {
                        int V02 = mz4Var.V0(arrayList4, 1, null, mz4Var.e2, null);
                        boolean isEmpty = mz4Var.e2.isEmpty();
                        ArrayList arrayList12 = mz4Var.f2;
                        int i16 = 0;
                        for (int i17 = 0; i17 < arrayList12.size(); i17++) {
                            if (i17 == 0 && isEmpty) {
                                i16 += mz4.f1(null, arrayList4);
                            }
                            jlb jlbVar = (jlb) arrayList12.get(i17);
                            int i18 = iz4.b;
                            zef M4 = zef.M(iz4.class);
                            M4.d = 1;
                            M4.y = -jlbVar.id;
                            M4.H = jlbVar;
                            arrayList4.add(M4);
                            i16 += pm.M(56.0f);
                        }
                        V0 = V02 + i16;
                    } else if (mz4Var.k2 >= 0) {
                        int f1 = mz4.f1(null, arrayList4);
                        for (int i19 = 0; i19 < 3; i19++) {
                            arrayList4.add(zef.q(i19, 6));
                        }
                        V0 = pm.M(168.0f) + f1;
                    } else {
                        arrayList4.add(n12.i(md6.M0(2131745336, null), md6.M0(2131747703, null)));
                        V0 = pm.M(200.0f);
                    }
                    float f5 = f2;
                    arrayList4.add(zef.E(r9));
                    int M5 = pm.M(12.0f) + V0;
                    int measuredHeight = mz4Var.m1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = pm.q.y;
                    }
                    arrayList4.add(zef.F(Math.max(0, pm.M(2.0f) + (((measuredHeight - pm.m) - (pm.M(f5) + a.getCurrentActionBarHeight())) - M5))));
                    break;
                }
                break;
            case 3:
                ((h05) obj3).U0((ArrayList) obj, (jgf) obj2);
                break;
            case 4:
                hyc hycVar = (hyc) obj;
                ((gw7) obj3).a(Long.valueOf(Math.max(0L, (hycVar == null || (aycVar = hycVar.available_balance) == null || !hycVar.withdrawal_enabled) ? 0L : aycVar.amount)), (bvb) obj2);
                break;
            case 5:
                b2g b2gVar = (b2g) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str4 = (String) obj2;
                if (wallettransaction == null) {
                    c.o("emulate disable backup, no transaction: ".concat(str4 != null ? str4 : "NULL_ERROR"));
                    if (str4 == null) {
                        str4 = "NULL_ERROR";
                    }
                    b2gVar.a(null, str4);
                    break;
                } else {
                    b2gVar.a(Long.valueOf(wallettransaction.fee), null);
                    break;
                }
            case 6:
                l65 l65Var = (l65) obj3;
                fvd fvdVar = (fvd) obj;
                bvb bvbVar2 = (bvb) obj2;
                ArrayList arrayList13 = l65Var.v;
                l65Var.e = -1;
                l65Var.d = fvdVar == null ? SystemClock.elapsedRealtime() : 0L;
                if (fvdVar != null) {
                    l65Var.p(fvdVar);
                } else if (bvbVar2 != null) {
                    xc4.d("wallet staking: getStakingInfo " + bvbVar2.text);
                    if ("WALLET_STAKING_DISABLED".equals(bvbVar2.text) || "WALLET_CREATING".equals(bvbVar2.text) || "WALLET_UNAVAILABLE".equals(bvbVar2.text)) {
                        l65Var.p(null);
                    }
                }
                ArrayList arrayList14 = new ArrayList(arrayList13);
                arrayList13.clear();
                int size7 = arrayList14.size();
                while (i5 < size7) {
                    Object obj8 = arrayList14.get(i5);
                    i5++;
                    ((Runnable) obj8).run();
                }
                break;
            case 7:
                bvb bvbVar3 = (bvb) obj2;
                ((m55) obj3).a((bvbVar3 == null && dja.b(xfb.b, (TLEnumObject) obj)) ? null : e85.z(bvbVar3, "closeSession"));
                break;
            case 8:
                e85 e85Var = (e85) obj3;
                lvd lvdVar = (lvd) obj;
                bvb bvbVar4 = (bvb) obj2;
                c cVar = e85Var.b;
                ArrayList arrayList15 = e85Var.d;
                e85Var.e = -1;
                if (bvbVar4 != null || lvdVar == null) {
                    e85.z(bvbVar4, "getSessions");
                    cVar.Z();
                    break;
                } else {
                    arrayList15.clear();
                    ArrayList<y1d> arrayList16 = lvdVar.sessions;
                    if (arrayList16 != null) {
                        arrayList15.addAll(arrayList16);
                    }
                    cVar.Z();
                    break;
                }
            case 9:
                ((w85) obj3).g0((ArrayList) obj, (jgf) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(zef.j(-1, ((pf5) obj3).S1));
                break;
            case 11:
                ng5 ng5Var = (ng5) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                ArrayList arrayList18 = new ArrayList(0);
                ng5Var.c = arrayList18;
                arrayList18.addAll(ug5.a(ng5Var.a).f);
                if (!ng5Var.c.isEmpty()) {
                    for (int i20 = 0; i20 < ng5Var.c.size(); i20++) {
                        String str5 = (String) ng5Var.c.get(i20);
                        if (str5.startsWith("#") || str5.startsWith("$")) {
                            arrayList17.add(zef.c(i20 + 1, str5.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str5.substring(1)));
                        }
                    }
                    arrayList17.add(zef.c(0, R.drawable.msg_clear_recent, md6.M0(2131752012, null)));
                    break;
                }
                break;
            case 12:
                sw9 sw9Var = (sw9) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                ArrayList arrayList20 = sw9Var.U;
                boolean z3 = sw9Var.V && (b3bVar = sw9Var.W) != null && b3bVar.i.size() > 0;
                if (z3) {
                    b3b b3bVar2 = sw9Var.W;
                    int i21 = td7.b;
                    zef M6 = zef.M(td7.class);
                    M6.H = b3bVar2;
                    arrayList19.add(M6);
                }
                sw9Var.X = z3;
                while (i4 < arrayList20.size()) {
                    int i22 = i4 + 1;
                    n57 n57Var = (n57) arrayList20.get(i4);
                    zef zefVar = new zef(33);
                    zefVar.d = i22;
                    zefVar.H = n57Var;
                    arrayList19.add(zefVar);
                    i4 = i22;
                }
                if (sw9Var.Y || !sw9Var.b0) {
                    arrayList19.add(zef.q(-2, 1));
                    arrayList19.add(zef.q(-3, 1));
                    arrayList19.add(zef.q(-4, 1));
                }
                if (!sw9Var.X && z3) {
                    pm.h3(new c55(sw9Var, (byte) 17));
                    break;
                }
                break;
            case 13:
                qv5 qv5Var = (qv5) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                uv5 uv5Var = qv5Var.O;
                uv5Var.f.setAlpha(1.0f);
                if (uv5Var.u) {
                    qv5Var.d = bitmap;
                }
                j25 j25Var = uv5Var.n;
                if (j25Var != null) {
                    j25Var.b(bitmap2);
                    mm0.d(uv5Var.n, qv5Var);
                    ViewGroup viewGroup = uv5Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                m76 m76Var = (m76) obj3;
                egd egdVar = (egd) obj;
                bvb bvbVar5 = (bvb) obj2;
                m76Var.c();
                if (egdVar instanceof fgd) {
                    fgd fgdVar = (fgd) egdVar;
                    rd7.w1(m76Var.b).o4(fgdVar.users, false);
                    e T = LaunchActivity.T();
                    if (T != null && !fgdVar.tones.isEmpty()) {
                        new e0(T.getContext(), fgdVar.tones.get(0), T.getResourceProvider()).show();
                        break;
                    }
                } else if (bvbVar5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(bvbVar5.text)) {
                        sr2.u(null, 2131754971, m76.d(), R.raw.error, 36);
                        break;
                    } else {
                        m76.d().f0(bvbVar5, false);
                        break;
                    }
                }
                break;
            case 15:
                pe6 pe6Var = (pe6) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                String M04 = md6.M0(2131752641, null);
                String M05 = md6.M0(2131752635, null);
                zef zefVar2 = new zef(2);
                zefVar2.m = M04;
                zefVar2.p = M05;
                zefVar2.k = R.raw.biz_map;
                arrayList21.add(zefVar2);
                arrayList21.add(zef.k(pe6Var.d));
                arrayList21.add(zef.E(null));
                zef i23 = zef.i(1, md6.M0(2131752634, null));
                i23.N(pe6Var.x != null);
                arrayList21.add(i23);
                if (pe6Var.x != null) {
                    arrayList21.add(zef.k(pe6Var.f));
                }
                arrayList21.add(zef.E(null));
                if (pe6Var.w != null && (pe6Var.x != null || !TextUtils.isEmpty(pe6Var.y))) {
                    z2 = true;
                }
                pe6Var.J = z2;
                if (z2) {
                    zef e2 = zef.e(2, md6.M0(2131752639, null));
                    e2.s = true;
                    arrayList21.add(e2);
                    arrayList21.add(zef.E(null));
                }
                pe6Var.e0(true);
                break;
            case 16:
                bi6 bi6Var = (bi6) obj3;
                hgd hgdVar = (hgd) obj;
                bvb bvbVar6 = (bvb) obj2;
                pj6 pj6Var = bi6Var.U;
                bi6Var.N = false;
                if (hgdVar instanceof igd) {
                    bi6Var.n();
                    pj6Var.b2(false, true);
                    bi6Var.postDelayed(new hh6(bi6Var, hgdVar, true ? (byte) 1 : (byte) 0), 150L);
                    break;
                } else {
                    pj6Var.O1(false, true);
                    if (bvbVar6.text.contains("PHONE_NUMBER_INVALID")) {
                        pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131748821, "InvalidPhoneNumber"));
                        break;
                    } else if (!bvbVar6.text.contains("PHONE_CODE_EMPTY") && !bvbVar6.text.contains("PHONE_CODE_INVALID")) {
                        if (bvbVar6.text.contains("PHONE_CODE_EXPIRED")) {
                            bi6Var.c(true);
                            pj6Var.a2(0, true, null, true);
                            pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751944, "CodeExpired"));
                            break;
                        } else if (bvbVar6.text.contains("FIRSTNAME_INVALID")) {
                            pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131748824, "InvalidFirstName"));
                            break;
                        } else if (bvbVar6.text.contains("LASTNAME_INVALID")) {
                            pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131748822, "InvalidLastName"));
                            break;
                        } else {
                            pj6Var.P1(md6.M0(2131745599, null), bvbVar6.text);
                            break;
                        }
                    } else {
                        pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131748825, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                ut6 ut6Var = (ut6) obj3;
                qid qidVar = (qid) obj;
                if (qidVar instanceof rid) {
                    rid ridVar = (rid) qidVar;
                    ut6Var.getMessagesController().o4(ridVar.users, false);
                    ut6Var.getMessagesController().h4(ridVar.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i24 = 0; i24 < ridVar.categories.size(); i24++) {
                        b2d b2dVar = ridVar.categories.get(i24);
                        a2d a2dVar = b2dVar.category;
                        if (a2dVar == a2d.c) {
                            ut6Var.n1 = b2dVar.peers;
                            ut6Var.getUserConfig().I = currentTimeMillis;
                        } else if (a2dVar == a2d.a) {
                            ut6Var.p1 = b2dVar.peers;
                            ut6Var.getUserConfig().K = currentTimeMillis;
                        } else {
                            a2d a2dVar2 = a2d.b;
                            ArrayList<z1d> arrayList22 = b2dVar.peers;
                            if (a2dVar == a2dVar2) {
                                ut6Var.o1 = arrayList22;
                                ut6Var.getUserConfig().J = currentTimeMillis;
                            } else {
                                ut6Var.m1 = arrayList22;
                                long e3 = ut6Var.getUserConfig().e();
                                int i25 = 0;
                                while (true) {
                                    if (i25 < ut6Var.m1.size()) {
                                        if (((z1d) ut6Var.m1.get(i25)).peer.user_id == e3) {
                                            ut6Var.m1.remove(i25);
                                        } else {
                                            i25++;
                                        }
                                    }
                                }
                                ut6Var.getUserConfig().H = (int) (System.currentTimeMillis() / 1000);
                            }
                        }
                    }
                    ut6Var.getUserConfig().u(false);
                    ut6Var.p();
                    ut6Var.getNotificationCenter().k(84, new Object[0]);
                    ut6Var.getNotificationCenter().k(85, new Object[0]);
                    ut6Var.getNotificationCenter().k(86, new Object[0]);
                    ut6Var.getNotificationCenter().k(87, new Object[0]);
                    ut6Var.getMessagesStorage().a.b(new hh6((Object) ut6Var, (Object) ridVar, (byte) 25));
                    break;
                } else if (qidVar instanceof sid) {
                    ut6Var.getUserConfig().Z = false;
                    ut6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    ut6Var.getUserConfig().u(false);
                    ut6Var.I();
                    break;
                }
                break;
            case 18:
                j08 j08Var = (j08) obj3;
                j08Var.D0 = ((Integer) obj).intValue();
                j08Var.E0 = ((Integer) obj2).intValue();
                pm.i3(new ht6(j08Var, b3), 60L);
                break;
            case 19:
                dt2 dt2Var = (dt2) obj3;
                und undVar = (und) obj;
                if (((bvb) obj2) == null && undVar != null && (arrayList2 = undVar.messages) != null && !arrayList2.isEmpty()) {
                    i3 = undVar.messages.get(0).id;
                }
                pm.h3(new kb7(dt2Var, i3, (byte) 1));
                break;
            case 20:
                ym2 ym2Var = (ym2) obj3;
                bvb bvbVar7 = (bvb) obj2;
                if (bvbVar7 != null) {
                    ym2Var.a(null, bvbVar7);
                    break;
                } else {
                    ym2Var.a(new TLEnumObject(xfb.b), null);
                    break;
                }
            case 21:
                c81 c81Var = (c81) obj3;
                tfd tfdVar = (tfd) obj;
                bvb bvbVar8 = (bvb) obj2;
                if (tfdVar instanceof ufd) {
                    ufd ufdVar = (ufd) tfdVar;
                    c81Var.a(Boolean.FALSE, ufdVar, Long.valueOf(ufdVar.hash), Boolean.TRUE);
                    break;
                } else if (tfdVar instanceof vfd) {
                    Boolean bool = Boolean.TRUE;
                    c81Var.a(bool, null, 0L, bool);
                    break;
                } else {
                    xc4.d("getting web settings error ".concat(bvbVar8 != null ? bvbVar8.code + " " + bvbVar8.text : ""));
                    Boolean bool2 = Boolean.FALSE;
                    if (bvbVar8 != null && ((i2 = bvbVar8.code) == -2000 || i2 == -2001)) {
                        z = false;
                    }
                    c81Var.a(bool2, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(zef.k(((qm7) obj3).S1));
                break;
            case 23:
                final jo7 jo7Var = (jo7) obj3;
                final long longValue = ((Long) obj).longValue();
                uv5 K = uv5.K(jo7Var, (View) obj2);
                K.Z(eve.Z(pm.M(16.0f), jo7Var.getThemedColor(eve.X5)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, md6.M0(2131747812, null), new Runnable() { // from class: go7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        long j3 = longValue;
                        jo7 jo7Var2 = jo7Var;
                        switch (b5) {
                            case 0:
                                jo7Var2.p0(j3);
                                break;
                            default:
                                jo7Var2.m0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = md6.M0(2131747343, null);
                final byte b5 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: go7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b5;
                        long j3 = longValue;
                        jo7 jo7Var2 = jo7Var;
                        switch (b52) {
                            case 0:
                                jo7Var2.p0(j3);
                                break;
                            default:
                                jo7Var2.m0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                vv7 vv7Var = (vv7) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = vv7Var.Z1;
                vv7Var.d2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        vv7Var.e2 = j3;
                        textView.setText(md6.a0(null, null, 2131749480, ww7.n(j3)));
                        if (!vv7Var.j2) {
                            vv7Var.j2 = false;
                            pm.r(vv7Var.k2);
                            vv7Var.b2.setLoading(false);
                            vv7Var.W0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!vv7Var.j2) {
                }
                break;
            case 25:
                ((hx7) obj3).h0((ArrayList) obj);
                break;
            case 26:
                jx7 jx7Var = (jx7) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                ArrayList arrayList24 = jx7Var.b;
                String M07 = md6.M0(2131752695, null);
                zef zefVar3 = new zef(9);
                zefVar3.d = -1;
                zefVar3.m = M07;
                zefVar3.N(jx7Var.r);
                arrayList23.add(zefVar3);
                arrayList23.add(zef.E(null));
                if (jx7Var.r) {
                    for (int i26 = 0; i26 < arrayList24.size(); i26++) {
                        if (i26 > 0) {
                            arrayList23.add(zef.E(null));
                        }
                        gx7 gx7Var = (gx7) arrayList24.get(i26);
                        if (!jx7Var.e0()) {
                            int i27 = i26 * 3;
                            arrayList23.add(zef.f(md6.M0(2131752694, null), gx7.a(gx7Var.a), i27));
                            arrayList23.add(zef.f(md6.M0(2131752700, null), gx7.a(gx7Var.b), i27 + 1));
                            zef e4 = zef.e(i27 + 2, md6.M0(2131745852, null));
                            e4.s = true;
                            arrayList23.add(e4);
                        }
                    }
                    if (jx7Var.g0()) {
                        arrayList23.add(zef.E(null));
                        zef c3 = zef.c(-2, R.drawable.menu_premium_clock_add, md6.M0(2131752701, null));
                        c3.r = true;
                        arrayList23.add(c3);
                    }
                    arrayList23.add(zef.E(md6.M0(2131752696, null)));
                    break;
                }
                break;
            case 27:
                q08 q08Var = (q08) obj3;
                q08Var.U(q08Var.a0((fec) obj, (m8c) obj2));
                break;
            case 28:
                ((d9b) obj3).Q(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                tk8 tk8Var = (tk8) obj3;
                j25 j25Var2 = tk8Var.J;
                Bitmap bitmap3 = (Bitmap) obj2;
                tk8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                tk8Var.x = paint;
                Bitmap bitmap4 = tk8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                tk8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                pm.i(colorMatrix, eve.I.o() ? 0.05f : 0.25f);
                pm.h(colorMatrix, eve.I.o() ? -0.02f : -0.04f);
                tk8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                tk8Var.y = new Matrix();
                j25Var2.b(bitmap3);
                mm0.d(j25Var2, tk8Var.c);
                tk8Var.K.d();
                break;
        }
    }

    public /* synthetic */ zu4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
