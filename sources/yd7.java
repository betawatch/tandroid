// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class yd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ yd7(h68 h68Var, TLObject tLObject, String str, duc ducVar, a01 a01Var, jxb jxbVar, nw3 nw3Var) {
        this.a = (byte) 15;
        this.b = h68Var;
        this.f = tLObject;
        this.h = str;
        this.c = ducVar;
        this.e = a01Var;
        this.d = jxbVar;
        this.n = nw3Var;
    }

    private final void a() {
        l0b l0bVar = (l0b) this.b;
        List list = (List) this.f;
        ly4 ly4Var = (ly4) this.h;
        n7c n7cVar = (n7c) this.c;
        ayc aycVar = (ayc) this.d;
        zj0 zj0Var = (zj0) this.e;
        Activity activity = (Activity) this.n;
        byte b = 0;
        if (list.isEmpty()) {
            pm.h3(new aza(ly4Var, b));
            return;
        }
        zt8 zt8Var = (zt8) list.get(0);
        wt8 a = zt8Var.a();
        if (a == null) {
            pm.h3(new aza(ly4Var, (byte) 1));
            return;
        }
        n7cVar.currency = a.c;
        n7cVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
        pge pgeVar = new pge();
        pgeVar.purpose = n7cVar;
        ConnectionsManager.getInstance(l0bVar.a).sendRequest(pgeVar, new bp0(zt8Var, zj0Var, (rjf) ly4Var, activity, (h7c) n7cVar, list, (byte) 6));
    }

    private final void b() {
        l0b l0bVar = (l0b) this.b;
        TLObject tLObject = (TLObject) this.f;
        z77 z77Var = (z77) this.h;
        g2c g2cVar = (g2c) this.c;
        yjf yjfVar = (yjf) this.e;
        j41 j41Var = (j41) this.n;
        jxb jxbVar = (jxb) this.d;
        if (tLObject instanceof kqd) {
            l0bVar.Y(z77Var, g2cVar, (kqd) tLObject, yjfVar);
        } else {
            yjfVar.a(Boolean.FALSE);
            j41Var.Q(R.raw.error, 36, rf6.a0(null, null, 2131743291, jxbVar != null ? jxbVar.text : "FAILED_GETTING_FORM")).j();
        }
    }

    private final void c() {
        e3b e3bVar = (e3b) this.b;
        tc6[] tc6VarArr = (tc6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        q99 q99Var = (q99) this.e;
        n99 n99Var = (n99) this.n;
        if (!e3bVar.m1) {
            view.getLocationInWindow(iArr);
            rectF.set(pm.M(4.0f) + iArr[0] + q99Var.b + n99Var.w, ((n99Var.A - pm.M(22.0f)) / 2.0f) + iArr[1] + q99Var.c + n99Var.x, pm.M(26.0f) + iArr[0] + q99Var.b + n99Var.w, ((pm.M(22.0f) + n99Var.A) / 2.0f) + iArr[1] + q99Var.c + n99Var.x);
            return;
        }
        tc6 tc6Var = tc6VarArr[0];
        if (tc6Var == null) {
            tc6Var = e3bVar.I1.c(e3bVar.J1);
            tc6VarArr[0] = tc6Var;
        }
        if (tc6Var != null) {
            tc6Var.setDrawStar(false);
            tc6Var.getLocationInWindow(iArr);
            TextView textView = tc6Var.I;
            fn2[] fn2VarArr = tc6Var.K;
            if (fn2VarArr[0] != null && textView.getLayout() != null) {
                float x = textView.getX() + textView.getPaddingLeft() + fn2VarArr[0].r;
                float y = textView.getY() + textView.getPaddingTop() + fn2VarArr[0].s;
                rectF.set(x, y, r0.c.getBounds().width() + x, fn2VarArr[0].c.getBounds().height() + y);
            }
            rectF.offset(iArr[0], iArr[1]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:228:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0167 A[Catch: Exception -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x01ca, blocks: (B:76:0x00bd, B:78:0x00c1, B:80:0x00cf, B:21:0x00dd, B:24:0x00e3, B:25:0x00e5, B:27:0x00f2, B:28:0x00fc, B:30:0x0106, B:32:0x0123, B:35:0x0167, B:39:0x01a5, B:44:0x01c1, B:69:0x0114, B:71:0x011a, B:73:0x0120, B:81:0x00d5), top: B:75:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a5 A[Catch: Exception -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x01ca, blocks: (B:76:0x00bd, B:78:0x00c1, B:80:0x00cf, B:21:0x00dd, B:24:0x00e3, B:25:0x00e5, B:27:0x00f2, B:28:0x00fc, B:30:0x0106, B:32:0x0123, B:35:0x0167, B:39:0x01a5, B:44:0x01c1, B:69:0x0114, B:71:0x011a, B:73:0x0120, B:81:0x00d5), top: B:75:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c1 A[Catch: Exception -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x01ca, blocks: (B:76:0x00bd, B:78:0x00c1, B:80:0x00cf, B:21:0x00dd, B:24:0x00e3, B:25:0x00e5, B:27:0x00f2, B:28:0x00fc, B:30:0x0106, B:32:0x0123, B:35:0x0167, B:39:0x01a5, B:44:0x01c1, B:69:0x0114, B:71:0x011a, B:73:0x0120, B:81:0x00d5), top: B:75:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0242 A[Catch: Exception -> 0x02bb, TryCatch #4 {Exception -> 0x02bb, blocks: (B:16:0x0089, B:19:0x00d9, B:33:0x0163, B:36:0x018a, B:42:0x01ac, B:50:0x01cc, B:53:0x01df, B:56:0x01e8, B:58:0x0242, B:60:0x0246, B:61:0x02a0, B:64:0x0261, B:65:0x0280, B:74:0x015d), top: B:15:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0280 A[Catch: Exception -> 0x02bb, TryCatch #4 {Exception -> 0x02bb, blocks: (B:16:0x0089, B:19:0x00d9, B:33:0x0163, B:36:0x018a, B:42:0x01ac, B:50:0x01cc, B:53:0x01df, B:56:0x01e8, B:58:0x0242, B:60:0x0246, B:61:0x02a0, B:64:0x0261, B:65:0x0280, B:74:0x015d), top: B:15:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01aa  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        m mVar;
        m mVar2;
        bbb m;
        char c;
        char c2;
        int i3;
        int i4;
        boolean z;
        int i5;
        int nextInt;
        tee teeVar;
        byte b = this.a;
        byte b2 = 21;
        int i6 = -1;
        byte b3 = 4;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        Object obj = this.n;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.h;
        Object obj6 = this.f;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj7;
                Context context = (Context) obj5;
                bf bfVar = (bf) obj4;
                jxb jxbVar = (jxb) obj3;
                e eVar = (e) obj2;
                yce yceVar = (yce) obj;
                ((qi7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        bfVar.dismiss();
                        i = 1;
                    } catch (Exception e) {
                        i = 1;
                        qe4.g(e, true);
                    }
                    int i7 = gg7Var.currentAccount;
                    Object[] objArr = new Object[i];
                    objArr[0] = Boolean.FALSE;
                    sk.c0(i7, jxbVar, eVar, yceVar, objArr);
                    break;
                }
                break;
            case 1:
                gg7 gg7Var2 = (gg7) obj7;
                Activity activity = (Activity) obj5;
                bf bfVar2 = (bf) obj4;
                jxb jxbVar2 = (jxb) obj3;
                e eVar2 = (e) obj2;
                z1e z1eVar = (z1e) obj;
                gg7Var2.getClass();
                ((ni7) obj6).s(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        bfVar2.dismiss();
                        i2 = 1;
                    } catch (Exception e2) {
                        i2 = 1;
                        qe4.g(e2, true);
                    }
                    int i8 = gg7Var2.currentAccount;
                    Object[] objArr2 = new Object[i2];
                    objArr2[0] = Boolean.FALSE;
                    sk.c0(i8, jxbVar2, eVar2, z1eVar, objArr2);
                    break;
                }
                break;
            case 2:
                jxb jxbVar3 = (jxb) obj3;
                yjf yjfVar = (yjf) obj6;
                TLObject tLObject = (TLObject) obj5;
                gg7 gg7Var3 = (gg7) obj7;
                k2c k2cVar = (k2c) obj4;
                e eVar3 = (e) obj2;
                yjf yjfVar2 = (yjf) obj;
                if (jxbVar3 != null) {
                    yjfVar.a(jxbVar3);
                    break;
                } else {
                    if (tLObject instanceof hqd) {
                        hqd hqdVar = (hqd) tLObject;
                        hqdVar.invoice.recurring = true;
                        gg7Var3.o4(hqdVar.users, false);
                        mVar = new m(hqdVar, k2cVar, eVar3);
                    } else {
                        mVar = tLObject instanceof lqd ? new m((lqd) tLObject) : null;
                    }
                    if (mVar != null) {
                        mVar.d1 = new n(yjfVar2, yjfVar, b2);
                        LaunchActivity.R().showAsSheet(mVar, new uh0());
                        break;
                    } else {
                        yjfVar.a(null);
                        break;
                    }
                }
            case 3:
                jxb jxbVar4 = (jxb) obj3;
                kp0 kp0Var = (kp0) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                gg7 gg7Var4 = (gg7) obj7;
                k2c k2cVar2 = (k2c) obj4;
                e eVar4 = (e) obj2;
                kp0 kp0Var2 = (kp0) obj;
                if (jxbVar4 != null) {
                    kp0Var.a(jxbVar4);
                    break;
                } else {
                    if (tLObject2 instanceof hqd) {
                        hqd hqdVar2 = (hqd) tLObject2;
                        hqdVar2.invoice.recurring = true;
                        gg7Var4.o4(hqdVar2.users, false);
                        mVar2 = new m(hqdVar2, k2cVar2, eVar4);
                    } else {
                        mVar2 = tLObject2 instanceof lqd ? new m((lqd) tLObject2) : null;
                    }
                    if (mVar2 != null) {
                        mVar2.d1 = new n(kp0Var2, kp0Var, (byte) 22);
                        LaunchActivity.R().showAsSheet(mVar2, new uh0());
                        break;
                    } else {
                        kp0Var.a(null);
                        break;
                    }
                }
            case 4:
                ww0 ww0Var = (ww0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                bf bfVar3 = (bf) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i9 = iArr[1];
                    int i10 = iArr[2];
                    int b1 = i9 > pm.b1(false) ? pm.b1(false) : i9;
                    int b12 = i10 > pm.b1(false) ? pm.b1(false) : i10;
                    File w = bbb.w(zhf.w0, "jpg");
                    tn tnVar = new tn(file, true, 0L, 0, null, null, null, 0L, zhf.w0, true, b1, b12, null, 0, true);
                    Bitmap p = tnVar.p();
                    tnVar.u();
                    if (p != null) {
                        try {
                            c = 4;
                        } catch (Exception e3) {
                            e = e3;
                            c = 4;
                        }
                        try {
                            p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                            c2 = c;
                        } catch (Exception e4) {
                            e = e4;
                            qe4.g(e, true);
                            w = null;
                            c2 = c;
                            m = bbb.o(file, w != null ? null : w.getAbsolutePath(), iArr[c2]);
                            m.k0 = i9;
                            m.l0 = i10;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            bfVar3.b(500L);
                            return;
                        }
                    } else {
                        c2 = 4;
                    }
                    m = bbb.o(file, w != null ? null : w.getAbsolutePath(), iArr[c2]);
                    m.k0 = i9;
                    m.l0 = i10;
                    m.z();
                } else {
                    m = bbb.m(file, ((Integer) pm.N0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && zhf.h(ww0Var.Q).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        zlf zlfVar = new zlf();
                        zlfVar.a = (byte) 7;
                        zlfVar.b = (byte) -1;
                        zlfVar.l = -1;
                        r96 r96Var = new r96();
                        zlfVar.a0 = r96Var;
                        r96Var.c = str2;
                        if (str3 != null) {
                            r96Var.a |= 2;
                            r96Var.b = str3;
                        }
                        m.T0.add(zlfVar);
                    }
                    neb.D(ww0Var.d0, zhf.w0).U(null, m);
                    bfVar3.b(500L);
                    break;
                } else {
                    bfVar3.b(500L);
                }
                break;
            case 5:
                wu1 wu1Var = (wu1) obj7;
                z77 z77Var = (z77) obj5;
                hc2 hc2Var = (hc2) obj4;
                String str4 = (String) obj3;
                sec secVar = (sec) obj2;
                ny9 ny9Var = (ny9) obj;
                ((wx5) obj6).J0 = true;
                if (!TextUtils.isEmpty(z77Var.z)) {
                    str4 = hc2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(z77Var.v)) {
                    str4 = hc2Var.getMessageObject().v.toString();
                }
                pm.G(wu1Var.getParentActivity(), secVar.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (secVar.long_time || secVar.short_time) ? false : true);
                ny9Var.dismiss();
                break;
            case 6:
                wu1 wu1Var2 = (wu1) obj7;
                jxb jxbVar5 = (jxb) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                bn1 bn1Var = (bn1) obj4;
                String str5 = (String) obj2;
                tq1 tq1Var = (tq1) obj;
                boolean z5 = jxbVar5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(jxbVar5.text);
                if (tLObject3 != null || (jxbVar5 == null && loa.d(flb.b, tLObject4))) {
                    bn1Var.a(tLObject3, Boolean.valueOf(z5));
                    break;
                } else {
                    n5e n5eVar = new n5e();
                    n5eVar.username = str5;
                    tq1Var.b = new nm1(wu1Var2, wu1Var2.getConnectionsManager().sendRequest(n5eVar, new tj1((Object) wu1Var2, (Object) tq1Var, (Object) bn1Var, z5, (byte) 1)), (byte) 9);
                    tq1Var.d();
                    break;
                }
                break;
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                e2c e2cVar = (e2c) obj2;
                z77 z77Var2 = (z77) obj;
                jxb jxbVar6 = (jxb) obj3;
                wu1 wu1Var3 = ((iu1) obj7).a;
                ((bf) obj4).dismiss();
                if (tLObject5 instanceof csd) {
                    csd csdVar = (csd) tLObject5;
                    wu1Var3.getMessagesController().o4(csdVar.users, false);
                    wu1Var3.getMessagesController().h4(csdVar.chats, false);
                    if (csdVar.participants.isEmpty()) {
                        wu1Var3.showDialog(new r13(wu1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = wu1Var3.getParentActivity();
                        i3 = ((e) wu1Var3).currentAccount;
                        pei.g(parentActivity, i3, e2cVar, z77Var2.k.action.video, csdVar.call, null);
                        break;
                    }
                } else if (jxbVar6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(jxbVar6.text)) {
                        wu1Var3.showDialog(new r13(wu1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        j41.b0(wu1Var3).f0(jxbVar6, false);
                        break;
                    }
                }
                break;
            case 8:
                aa5 aa5Var = (aa5) obj7;
                v75 v75Var = (v75) obj6;
                u1d u1dVar = (u1d) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                s1d s1dVar = (s1d) obj2;
                i75 i75Var = (i75) obj;
                aa5Var.getClass();
                try {
                    pm.h3(new vb7((Object) aa5Var, str6, (Object) bArr, (Object) i75Var, (Object) u1dVar, (Object) aa5.t(v75Var, u1dVar, str6, bArr, s1dVar.event_id), (byte) 13));
                    break;
                } catch (Exception e5) {
                    i75Var.a(aa5.h("prepare disconnect", e5));
                    return;
                }
            case 9:
                aa5 aa5Var2 = (aa5) obj7;
                v75 v75Var2 = (v75) obj6;
                u1d u1dVar2 = (u1d) obj5;
                String str7 = (String) obj4;
                byte[] bArr2 = (byte[]) obj3;
                w95 w95Var = (w95) obj2;
                i75 i75Var2 = (i75) obj;
                aa5Var2.getClass();
                try {
                    pm.h3(new ep0((Object) aa5Var2, (Object) w95Var, (Object) u1dVar2, (Serializable) str7, (Object) bArr2, (Object) aa5.r(v75Var2, u1dVar2, str7, bArr2, w95Var.a, w95Var.b, w95Var.d, null, aa5Var2.f.getCurrentTime()), (Object) i75Var2, (Object) v75Var2, (byte) 3));
                    break;
                } catch (Exception e6) {
                    pm.h3(new x85(i75Var2, aa5.h("prepare connect", e6), z3 ? 1 : 0));
                    return;
                }
            case 10:
                aa5 aa5Var3 = (aa5) obj7;
                w95 w95Var2 = (w95) obj6;
                u1d u1dVar3 = (u1d) obj5;
                r7g r7gVar = (r7g) obj2;
                byte[] bArr3 = (byte[]) r7gVar.b;
                i75 i75Var3 = (i75) obj;
                if (aa5Var3.c(w95Var2, u1dVar3, (String) obj4, (byte[]) obj3)) {
                    loe loeVar = new loe();
                    loeVar.session_id = u1dVar3.id;
                    loeVar.challenge_answer = bArr3;
                    loeVar.body = (byte[]) r7gVar.c;
                    loeVar.trace_id = w95Var2.c;
                    aa5Var3.f.sendRequestTyped(loeVar, new mc(z4 ? 1 : 0), new p((Object) aa5Var3, (Object) r7gVar, (Object) i75Var3, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr3, (byte) 0);
                    i75Var3.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                na5 na5Var = (na5) obj5;
                no7 no7Var = na5Var.a;
                la5 la5Var = na5Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    j41.d0(str8);
                    na5Var.d = false;
                    if (!na5Var.f) {
                        na5Var.f = true;
                        la5Var.a();
                    }
                    if (!na5Var.e) {
                        no7Var.dismiss();
                        break;
                    }
                } else {
                    sdd sddVar = new sdd();
                    dad dadVar = new dad();
                    dadVar.address = str9;
                    dadVar.balance = cVar.C();
                    if (bArr5 != null) {
                        dadVar.public_key = bArr4;
                        dadVar.state_init = bArr5;
                    }
                    sddVar.wallet = dadVar;
                    nub nubVar = new nub();
                    sddVar.sign_data = nubVar;
                    nubVar.data = jSONObject.toString();
                    na5Var.d = false;
                    if (!na5Var.f) {
                        na5Var.f = true;
                        la5Var.d(sddVar);
                    }
                    if (!na5Var.e) {
                        no7Var.dismiss();
                        break;
                    }
                }
                break;
            case 12:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                jxb jxbVar7 = (jxb) obj3;
                String str10 = (String) obj6;
                Bundle bundle = (Bundle) obj5;
                TLObject tLObject6 = (TLObject) obj2;
                eyd eydVar = (eyd) obj;
                String str11 = LaunchActivity.I1;
                ((bf) obj4).dismiss();
                if (jxbVar7 == null) {
                    tl6 tl6Var = new tl6();
                    tl6Var.K = str10;
                    tl6Var.L = bundle;
                    tl6Var.M = (ahd) tLObject6;
                    tl6Var.J = (byte) 1;
                    launchActivity.u0(tl6Var);
                    break;
                } else {
                    sk.c0(launchActivity.S, jxbVar7, launchActivity.O().getLastFragment(), eydVar, new Object[0]);
                    break;
                }
            case 13:
                dl6 dl6Var = (dl6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                i7c i7cVar = (i7c) obj3;
                pge pgeVar = (pge) obj2;
                tb5 tb5Var = (tb5) obj;
                if (((zj0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            nge ngeVar = new nge();
                            nub nubVar2 = new nub();
                            ngeVar.receipt = nubVar2;
                            nubVar2.data = purchase.a;
                            i7cVar.restore = true;
                            ngeVar.purpose = i7cVar;
                            dl6Var.w.getConnectionsManager().sendRequest(ngeVar, new zo0((Object) dl6Var, (Object) i7cVar, (Object) purchase, (Object) pgeVar, (Object) tb5Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                tb5Var.run();
                break;
            case 14:
                cw6 cw6Var = (cw6) obj7;
                cw6Var.getMessagesController().o4((ArrayList) obj6, true);
                cw6Var.getMessagesController().h4((ArrayList) obj5, true);
                cw6Var.r1 = false;
                cw6Var.q1 = true;
                cw6Var.m1 = (ArrayList) obj4;
                cw6Var.n1 = (ArrayList) obj3;
                cw6Var.o1 = (ArrayList) obj2;
                cw6Var.p1 = (ArrayList) obj;
                cw6Var.p();
                cw6Var.getNotificationCenter().k(84, new Object[0]);
                cw6Var.getNotificationCenter().k(85, new Object[0]);
                cw6Var.getNotificationCenter().k(86, new Object[0]);
                cw6Var.getNotificationCenter().k(87, new Object[0]);
                if (Math.abs(cw6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z6 = n21.a;
                    break;
                } else {
                    cw6Var.Q0(false);
                    break;
                }
            case 15:
                TLObject tLObject7 = (TLObject) obj6;
                String str13 = (String) obj5;
                duc ducVar = (duc) obj4;
                a01 a01Var = (a01) obj2;
                jxb jxbVar8 = (jxb) obj3;
                nw3 nw3Var = (nw3) obj;
                a01 a01Var2 = ((h68) obj7).p;
                if (tLObject7 != null) {
                    ffd ffdVar = (ffd) tLObject7;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str13);
                    hashMap.put("pattern", ffdVar.email_pattern);
                    x68 x68Var = (x68) a01Var2.e;
                    x68 x68Var2 = new x68(6, x68Var.H, x68Var.N, ducVar, (guc) null, (duc) null, (guc) null, hashMap, (HashMap) null);
                    i4 = ((e) x68Var).currentAccount;
                    ((e) x68Var2).currentAccount = i4;
                    x68Var2.X0 = ffdVar.length;
                    x68Var2.i1 = x68Var.i1;
                    x68Var2.g1 = x68Var.g1;
                    x68Var2.F1 = a01Var;
                    x68Var.presentFragment(x68Var2, true);
                    break;
                } else {
                    ((x68) a01Var2.e).X1(rf6.M0(2131747107, null), jxbVar8.text);
                    if (nw3Var != null) {
                        nw3Var.W(jxbVar8.text, str13);
                        break;
                    }
                }
                break;
            case 16:
                t1a t1aVar = (t1a) obj7;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj6;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj5;
                fac facVar = (fac) obj4;
                f1c f1cVar = (f1c) obj3;
                z77 z77Var3 = (z77) obj2;
                String str14 = (String) obj;
                try {
                    TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
                    int i11 = encryptedChat.layer;
                    Typeface typeface = pm.a;
                    tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i11 & 65535), Math.max(46, pm.Z0(encryptedChat.layer)));
                    tL_decryptedMessageLayer.message = decryptedMessage;
                    byte[] bArr6 = new byte[15];
                    tL_decryptedMessageLayer.random_bytes = bArr6;
                    SecureRandom secureRandom = Utilities.b;
                    secureRandom.nextBytes(bArr6);
                    int i12 = encryptedChat.seq_in;
                    if (i12 == 0) {
                        try {
                            if (encryptedChat.seq_out == 0) {
                                if (encryptedChat.admin_id == t1aVar.getUserConfig().e()) {
                                    encryptedChat.seq_out = 1;
                                    i6 = -2;
                                    encryptedChat.seq_in = -2;
                                } else {
                                    encryptedChat.seq_in = -1;
                                }
                                i5 = facVar.seq_in;
                                if (i5 == 0 || facVar.seq_out != 0) {
                                    tL_decryptedMessageLayer.in_seq_no = i5;
                                    tL_decryptedMessageLayer.out_seq_no = facVar.seq_out;
                                } else {
                                    if (i6 <= 0) {
                                        i6 += 2;
                                    }
                                    tL_decryptedMessageLayer.in_seq_no = i6;
                                    int i13 = encryptedChat.seq_out;
                                    tL_decryptedMessageLayer.out_seq_no = i13;
                                    encryptedChat.seq_out = i13 + 2;
                                    int i14 = encryptedChat.key_create_date;
                                    if (i14 == 0) {
                                        i14 = t1aVar.getConnectionsManager().getCurrentTime();
                                        encryptedChat.key_create_date = i14;
                                    }
                                    short s = (short) (encryptedChat.key_use_count_out + 1);
                                    encryptedChat.key_use_count_out = s;
                                    if ((s >= 100 || i14 < t1aVar.getConnectionsManager().getCurrentTime() - 604800) && encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                                        t1aVar.o(encryptedChat);
                                    }
                                    wi7 messagesStorage = t1aVar.getMessagesStorage();
                                    messagesStorage.a.b(new pv6(messagesStorage, encryptedChat, z2, b3));
                                    facVar.seq_in = tL_decryptedMessageLayer.in_seq_no;
                                    facVar.seq_out = tL_decryptedMessageLayer.out_seq_no;
                                    wi7 messagesStorage2 = t1aVar.getMessagesStorage();
                                    messagesStorage2.a.b(new pl2(messagesStorage2, facVar.id, facVar.seq_in, facVar.seq_out, (byte) 1));
                                }
                                if (n21.a) {
                                    qe4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
                                }
                                int objectSize = tL_decryptedMessageLayer.getObjectSize();
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(objectSize + 4);
                                nativeByteBuffer.writeInt32(objectSize);
                                tL_decryptedMessageLayer.serializeToStream(nativeByteBuffer);
                                int length = nativeByteBuffer.length();
                                nextInt = (length % 16 == 0 ? 16 - (length % 16) : 0) + ((secureRandom.nextInt(3) + 2) << 4);
                                NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(length + nextInt);
                                nativeByteBuffer.position(0);
                                nativeByteBuffer2.writeBytes(nativeByteBuffer);
                                if (nextInt != 0) {
                                    byte[] bArr7 = new byte[nextInt];
                                    secureRandom.nextBytes(bArr7);
                                    nativeByteBuffer2.writeBytes(bArr7);
                                }
                                byte[] bArr8 = new byte[16];
                                boolean z7 = encryptedChat.admin_id == t1aVar.getUserConfig().e();
                                byte[] bArr9 = encryptedChat.auth_key;
                                int i15 = !z7 ? 8 : 0;
                                ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
                                System.arraycopy(Utilities.q(bArr9, 88 + i15, byteBuffer, 0, byteBuffer.limit()), 8, bArr8, 0, 16);
                                nativeByteBuffer.reuse();
                                oj3 m2 = oj3.m(2, z7, encryptedChat.auth_key, bArr8);
                                Utilities.c(nativeByteBuffer2.buffer, (byte[]) m2.b, (byte[]) m2.c, true, false, 0, nativeByteBuffer2.limit());
                                NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(24 + nativeByteBuffer2.length());
                                nativeByteBuffer2.position(0);
                                nativeByteBuffer3.writeInt64(encryptedChat.key_fingerprint);
                                nativeByteBuffer3.writeBytes(bArr8);
                                nativeByteBuffer3.writeBytes(nativeByteBuffer2);
                                nativeByteBuffer2.reuse();
                                nativeByteBuffer3.position(0);
                                if (f1cVar == null) {
                                    tee teeVar2 = new tee();
                                    teeVar2.silent = facVar.silent;
                                    teeVar2.data = nativeByteBuffer3;
                                    teeVar2.random_id = decryptedMessage.random_id;
                                    e1c e1cVar = new e1c();
                                    teeVar2.peer = e1cVar;
                                    e1cVar.chat_id = encryptedChat.id;
                                    e1cVar.access_hash = encryptedChat.access_hash;
                                    teeVar2.file = f1cVar;
                                    teeVar = teeVar2;
                                } else if (decryptedMessage instanceof TLRPC.TL_decryptedMessageService) {
                                    uee ueeVar = new uee();
                                    ueeVar.data = nativeByteBuffer3;
                                    ueeVar.random_id = decryptedMessage.random_id;
                                    e1c e1cVar2 = new e1c();
                                    ueeVar.peer = e1cVar2;
                                    e1cVar2.chat_id = encryptedChat.id;
                                    e1cVar2.access_hash = encryptedChat.access_hash;
                                    teeVar = ueeVar;
                                } else {
                                    see seeVar = new see();
                                    seeVar.silent = facVar.silent;
                                    seeVar.data = nativeByteBuffer3;
                                    seeVar.random_id = decryptedMessage.random_id;
                                    e1c e1cVar3 = new e1c();
                                    seeVar.peer = e1cVar3;
                                    e1cVar3.chat_id = encryptedChat.id;
                                    e1cVar3.access_hash = encryptedChat.access_hash;
                                    teeVar = seeVar;
                                }
                                t1aVar.getConnectionsManager().sendRequest(teeVar, new zo0(t1aVar, decryptedMessage, encryptedChat, facVar, z77Var3, str14), 64);
                                break;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            z = true;
                            qe4.g(e, z);
                            return;
                        }
                    }
                    i6 = i12;
                    i5 = facVar.seq_in;
                    if (i5 == 0) {
                    }
                    tL_decryptedMessageLayer.in_seq_no = i5;
                    tL_decryptedMessageLayer.out_seq_no = facVar.seq_out;
                    if (n21.a) {
                    }
                    int objectSize2 = tL_decryptedMessageLayer.getObjectSize();
                    NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(objectSize2 + 4);
                    nativeByteBuffer4.writeInt32(objectSize2);
                    tL_decryptedMessageLayer.serializeToStream(nativeByteBuffer4);
                    int length2 = nativeByteBuffer4.length();
                    nextInt = (length2 % 16 == 0 ? 16 - (length2 % 16) : 0) + ((secureRandom.nextInt(3) + 2) << 4);
                    NativeByteBuffer nativeByteBuffer22 = new NativeByteBuffer(length2 + nextInt);
                    nativeByteBuffer4.position(0);
                    nativeByteBuffer22.writeBytes(nativeByteBuffer4);
                    if (nextInt != 0) {
                    }
                    byte[] bArr82 = new byte[16];
                    if (encryptedChat.admin_id == t1aVar.getUserConfig().e()) {
                    }
                    byte[] bArr92 = encryptedChat.auth_key;
                    if (!z7) {
                    }
                    ByteBuffer byteBuffer2 = nativeByteBuffer22.buffer;
                    System.arraycopy(Utilities.q(bArr92, 88 + i15, byteBuffer2, 0, byteBuffer2.limit()), 8, bArr82, 0, 16);
                    nativeByteBuffer4.reuse();
                    oj3 m22 = oj3.m(2, z7, encryptedChat.auth_key, bArr82);
                    Utilities.c(nativeByteBuffer22.buffer, (byte[]) m22.b, (byte[]) m22.c, true, false, 0, nativeByteBuffer22.limit());
                    NativeByteBuffer nativeByteBuffer32 = new NativeByteBuffer(24 + nativeByteBuffer22.length());
                    nativeByteBuffer22.position(0);
                    nativeByteBuffer32.writeInt64(encryptedChat.key_fingerprint);
                    nativeByteBuffer32.writeBytes(bArr82);
                    nativeByteBuffer32.writeBytes(nativeByteBuffer22);
                    nativeByteBuffer22.reuse();
                    nativeByteBuffer32.position(0);
                    if (f1cVar == null) {
                    }
                    t1aVar.getConnectionsManager().sendRequest(teeVar, new zo0(t1aVar, decryptedMessage, encryptedChat, facVar, z77Var3, str14), 64);
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                }
                break;
            case 17:
                a();
                break;
            case 18:
                b();
                break;
            case 19:
                ((boolean[]) obj6)[0] = true;
                ((l0b) obj7).Z((String) obj5, (bsb) obj4, new pya((boolean[]) obj3, (rjf) obj2, (yjf) obj));
                break;
            case 20:
                c();
                break;
            default:
                ecf ecfVar = (ecf) obj7;
                e0d e0dVar = (e0d) obj6;
                ecfVar.getClass();
                e0dVar.translatedLng = (String) obj5;
                e0dVar.translatedText = paf.L0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                ecfVar.getMessagesController().S1().k.h(e0dVar.dialogId, e0dVar);
                ecfVar.T.remove((qci) obj2);
                ((uu) obj).run();
                break;
        }
    }

    public /* synthetic */ yd7(wu1 wu1Var, jxb jxbVar, TLObject tLObject, TLObject tLObject2, bn1 bn1Var, String str, tq1 tq1Var) {
        this.a = (byte) 6;
        this.b = wu1Var;
        this.d = jxbVar;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = bn1Var;
        this.e = str;
        this.n = tq1Var;
    }

    public /* synthetic */ yd7(iu1 iu1Var, bf bfVar, TLObject tLObject, HashSet hashSet, e2c e2cVar, z77 z77Var, jxb jxbVar) {
        this.a = (byte) 7;
        this.b = iu1Var;
        this.c = bfVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = e2cVar;
        this.n = z77Var;
        this.d = jxbVar;
    }

    public /* synthetic */ yd7(l0b l0bVar, TLObject tLObject, z77 z77Var, g2c g2cVar, yjf yjfVar, j41 j41Var, jxb jxbVar) {
        this.a = (byte) 18;
        this.b = l0bVar;
        this.f = tLObject;
        this.h = z77Var;
        this.c = g2cVar;
        this.e = yjfVar;
        this.n = j41Var;
        this.d = jxbVar;
    }

    public /* synthetic */ yd7(jxb jxbVar, yjf yjfVar, TLObject tLObject, gg7 gg7Var, k2c k2cVar, e eVar, yjf yjfVar2, byte b) {
        this.a = b;
        this.d = jxbVar;
        this.f = yjfVar;
        this.h = tLObject;
        this.b = gg7Var;
        this.c = k2cVar;
        this.e = eVar;
        this.n = yjfVar2;
    }

    public /* synthetic */ yd7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ yd7(LaunchActivity launchActivity, bf bfVar, jxb jxbVar, String str, Bundle bundle, TLObject tLObject, eyd eydVar) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = bfVar;
        this.d = jxbVar;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = eydVar;
    }
}
