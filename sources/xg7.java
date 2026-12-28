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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ xg7(c98 c98Var, TLObject tLObject, String str, cnc cncVar, l01 l01Var, TLRPC.TL_error tL_error, jf4 jf4Var) {
        this.a = (byte) 15;
        this.b = c98Var;
        this.f = tLObject;
        this.h = str;
        this.c = cncVar;
        this.e = l01Var;
        this.d = tL_error;
        this.n = jf4Var;
    }

    private final void a() {
        o5b o5bVar = (o5b) this.b;
        List list = (List) this.f;
        a15 a15Var = (a15) this.h;
        s8c s8cVar = (s8c) this.c;
        lqc lqcVar = (lqc) this.d;
        fk0 fk0Var = (fk0) this.e;
        Activity activity = (Activity) this.n;
        byte b = 0;
        if (list.isEmpty()) {
            nm.h3(new f4b(a15Var, b));
            return;
        }
        ix8 ix8Var = (ix8) list.get(0);
        fx8 a = ix8Var.a();
        if (a == null) {
            nm.h3(new f4b(a15Var, (byte) 1));
            return;
        }
        s8cVar.currency = a.c;
        s8cVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
        r4e r4eVar = new r4e();
        r4eVar.purpose = s8cVar;
        ConnectionsManager.getInstance(o5bVar.a).sendRequest(r4eVar, new ip0(ix8Var, fk0Var, (w7f) a15Var, activity, (m8c) s8cVar, list, (byte) 6));
    }

    private final void b() {
        o5b o5bVar = (o5b) this.b;
        TLObject tLObject = (TLObject) this.f;
        xa7 xa7Var = (xa7) this.h;
        l4c l4cVar = (l4c) this.c;
        d8f d8fVar = (d8f) this.e;
        u41 u41Var = (u41) this.n;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        if (tLObject instanceof bfd) {
            o5bVar.Y(xa7Var, l4cVar, (bfd) tLObject, d8fVar);
        } else {
            d8fVar.a(Boolean.FALSE);
            u41Var.Q(R.raw.error, 36, ki6.a0(null, null, 2131743327, tL_error != null ? tL_error.text : "FAILED_GETTING_FORM")).j();
        }
    }

    private final void c() {
        j8b j8bVar = (j8b) this.b;
        dg6[] dg6VarArr = (dg6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        jd9 jd9Var = (jd9) this.e;
        gd9 gd9Var = (gd9) this.n;
        if (!j8bVar.m1) {
            view.getLocationInWindow(iArr);
            rectF.set(nm.M(4.0f) + iArr[0] + jd9Var.b + gd9Var.w, ((gd9Var.A - nm.M(22.0f)) / 2.0f) + iArr[1] + jd9Var.c + gd9Var.x, nm.M(26.0f) + iArr[0] + jd9Var.b + gd9Var.w, ((nm.M(22.0f) + gd9Var.A) / 2.0f) + iArr[1] + jd9Var.c + gd9Var.x);
            return;
        }
        dg6 dg6Var = dg6VarArr[0];
        if (dg6Var == null) {
            dg6Var = j8bVar.I1.c(j8bVar.J1);
            dg6VarArr[0] = dg6Var;
        }
        if (dg6Var != null) {
            dg6Var.setDrawStar(false);
            dg6Var.getLocationInWindow(iArr);
            TextView textView = dg6Var.I;
            so2[] so2VarArr = dg6Var.K;
            if (so2VarArr[0] != null && textView.getLayout() != null) {
                float x = textView.getX() + textView.getPaddingLeft() + so2VarArr[0].r;
                float y = textView.getY() + textView.getPaddingTop() + so2VarArr[0].s;
                rectF.set(x, y, r0.c.getBounds().width() + x, so2VarArr[0].c.getBounds().height() + y);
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
        kgb m;
        char c;
        char c2;
        int i3;
        int i4;
        boolean z;
        int i5;
        int nextInt;
        v2e v2eVar;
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
                gj7 gj7Var = (gj7) obj7;
                Context context = (Context) obj5;
                ze zeVar = (ze) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                a1e a1eVar = (a1e) obj;
                ((rl7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        zeVar.dismiss();
                        i = 1;
                    } catch (Exception e) {
                        i = 1;
                        tg4.g(e, true);
                    }
                    int i7 = gj7Var.currentAccount;
                    Object[] objArr = new Object[i];
                    objArr[0] = Boolean.FALSE;
                    qk.c0(i7, tL_error, eVar, a1eVar, objArr);
                    break;
                }
                break;
            case 1:
                gj7 gj7Var2 = (gj7) obj7;
                Activity activity = (Activity) obj5;
                ze zeVar2 = (ze) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                cqd cqdVar = (cqd) obj;
                gj7Var2.getClass();
                ((ol7) obj6).n(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        zeVar2.dismiss();
                        i2 = 1;
                    } catch (Exception e2) {
                        i2 = 1;
                        tg4.g(e2, true);
                    }
                    int i8 = gj7Var2.currentAccount;
                    Object[] objArr2 = new Object[i2];
                    objArr2[0] = Boolean.FALSE;
                    qk.c0(i8, tL_error2, eVar2, cqdVar, objArr2);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                rp0 rp0Var = (rp0) obj6;
                TLObject tLObject = (TLObject) obj5;
                gj7 gj7Var3 = (gj7) obj7;
                p4c p4cVar = (p4c) obj4;
                e eVar3 = (e) obj2;
                rp0 rp0Var2 = (rp0) obj;
                if (tL_error3 != null) {
                    rp0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof yed) {
                        yed yedVar = (yed) tLObject;
                        yedVar.invoice.recurring = true;
                        gj7Var3.q4(yedVar.users, false);
                        mVar = new m(yedVar, p4cVar, eVar3);
                    } else {
                        mVar = tLObject instanceof cfd ? new m((cfd) tLObject) : null;
                    }
                    if (mVar != null) {
                        mVar.d1 = new n(rp0Var2, rp0Var, b2);
                        LaunchActivity.R().showAsSheet(mVar, new ai0());
                        break;
                    } else {
                        rp0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                d8f d8fVar = (d8f) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                gj7 gj7Var4 = (gj7) obj7;
                p4c p4cVar2 = (p4c) obj4;
                e eVar4 = (e) obj2;
                d8f d8fVar2 = (d8f) obj;
                if (tL_error4 != null) {
                    d8fVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof yed) {
                        yed yedVar2 = (yed) tLObject2;
                        yedVar2.invoice.recurring = true;
                        gj7Var4.q4(yedVar2.users, false);
                        mVar2 = new m(yedVar2, p4cVar2, eVar4);
                    } else {
                        mVar2 = tLObject2 instanceof cfd ? new m((cfd) tLObject2) : null;
                    }
                    if (mVar2 != null) {
                        mVar2.d1 = new n(d8fVar2, d8fVar, (byte) 22);
                        LaunchActivity.R().showAsSheet(mVar2, new ai0());
                        break;
                    } else {
                        d8fVar.a(null);
                        break;
                    }
                }
            case 4:
                hx0 hx0Var = (hx0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                ze zeVar3 = (ze) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i9 = iArr[1];
                    int i10 = iArr[2];
                    int b1 = i9 > nm.b1(false) ? nm.b1(false) : i9;
                    int b12 = i10 > nm.b1(false) ? nm.b1(false) : i10;
                    File w = kgb.w(b6f.w0, "jpg");
                    rn rnVar = new rn(file, true, 0L, 0, null, null, null, 0L, b6f.w0, true, b1, b12, null, 0, true);
                    Bitmap p = rnVar.p();
                    rnVar.u();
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
                            tg4.g(e, true);
                            w = null;
                            c2 = c;
                            m = kgb.o(file, w != null ? null : w.getAbsolutePath(), iArr[c2]);
                            m.k0 = i9;
                            m.l0 = i10;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            zeVar3.b(500L);
                            return;
                        }
                    } else {
                        c2 = 4;
                    }
                    m = kgb.o(file, w != null ? null : w.getAbsolutePath(), iArr[c2]);
                    m.k0 = i9;
                    m.l0 = i10;
                    m.z();
                } else {
                    m = kgb.m(file, ((Integer) nm.N0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && b6f.h(hx0Var.Q).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        baf bafVar = new baf();
                        bafVar.a = (byte) 7;
                        bafVar.b = (byte) -1;
                        bafVar.l = -1;
                        bd6 bd6Var = new bd6();
                        bafVar.a0 = bd6Var;
                        bd6Var.c = str2;
                        if (str3 != null) {
                            bd6Var.a |= 2;
                            bd6Var.b = str3;
                        }
                        m.T0.add(bafVar);
                    }
                    xjb.D(hx0Var.d0, b6f.w0).U(null, m);
                    zeVar3.b(500L);
                    break;
                } else {
                    zeVar3.b(500L);
                }
                break;
            case 5:
                yv1 yv1Var = (yv1) obj7;
                xa7 xa7Var = (xa7) obj5;
                od2 od2Var = (od2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                q2a q2aVar = (q2a) obj;
                ((g16) obj6).J0 = true;
                if (!TextUtils.isEmpty(xa7Var.z)) {
                    str4 = od2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(xa7Var.v)) {
                    str4 = od2Var.getMessageObject().v.toString();
                }
                nm.G(yv1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                q2aVar.dismiss();
                break;
            case 6:
                yv1 yv1Var2 = (yv1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                zn1 zn1Var = (zn1) obj4;
                String str5 = (String) obj2;
                kr1 kr1Var = (kr1) obj;
                boolean z5 = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && emb.d(hqb.b, tLObject4))) {
                    zn1Var.a(tLObject3, Boolean.valueOf(z5));
                    break;
                } else {
                    qtd qtdVar = new qtd();
                    qtdVar.username = str5;
                    kr1Var.b = new fn1(yv1Var2, yv1Var2.getConnectionsManager().sendRequest(qtdVar, new ik1((Object) yv1Var2, (Object) kr1Var, (Object) zn1Var, z5, (byte) 1)), (byte) 9);
                    kr1Var.d();
                    break;
                }
                break;
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                j4c j4cVar = (j4c) obj2;
                xa7 xa7Var2 = (xa7) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                yv1 yv1Var3 = ((kv1) obj7).a;
                ((ze) obj4).dismiss();
                if (tLObject5 instanceof ogd) {
                    ogd ogdVar = (ogd) tLObject5;
                    yv1Var3.getMessagesController().q4(ogdVar.users, false);
                    yv1Var3.getMessagesController().j4(ogdVar.chats, false);
                    if (ogdVar.participants.isEmpty()) {
                        yv1Var3.showDialog(new e33(yv1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = yv1Var3.getParentActivity();
                        i3 = ((e) yv1Var3).currentAccount;
                        yhf.g(parentActivity, i3, j4cVar, xa7Var2.k.action.video, ogdVar.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        yv1Var3.showDialog(new e33(yv1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        u41.b0(yv1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                sc5 sc5Var = (sc5) obj7;
                oa5 oa5Var = (oa5) obj6;
                ssc sscVar = (ssc) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                oc5 oc5Var = (oc5) obj2;
                aa5 aa5Var = (aa5) obj;
                sc5Var.getClass();
                try {
                    nm.h3(new lp0((Object) sc5Var, (Object) oc5Var, (Object) sscVar, (Serializable) str6, (Object) bArr, (Object) sc5.r(oa5Var, sscVar, str6, bArr, oc5Var.a, oc5Var.b, oc5Var.d, null, sc5Var.f.getCurrentTime()), (Object) aa5Var, (Object) oa5Var, (byte) 3));
                    break;
                } catch (Exception e5) {
                    nm.h3(new rb5(aa5Var, sc5.h("prepare connect", e5), z3 ? 1 : 0));
                    return;
                }
            case 9:
                sc5 sc5Var2 = (sc5) obj7;
                oc5 oc5Var2 = (oc5) obj6;
                ssc sscVar2 = (ssc) obj5;
                ewf ewfVar = (ewf) obj2;
                byte[] bArr2 = (byte[]) ewfVar.c;
                aa5 aa5Var2 = (aa5) obj;
                if (sc5Var2.c(oc5Var2, sscVar2, (String) obj4, (byte[]) obj3)) {
                    oce oceVar = new oce();
                    oceVar.session_id = sscVar2.id;
                    oceVar.challenge_answer = bArr2;
                    oceVar.body = (byte[]) ewfVar.d;
                    oceVar.trace_id = oc5Var2.c;
                    sc5Var2.f.sendRequestTyped(oceVar, new lc(z4 ? 1 : 0), new p((Object) sc5Var2, (Object) ewfVar, (Object) aa5Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    aa5Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                sc5 sc5Var3 = (sc5) obj7;
                oa5 oa5Var2 = (oa5) obj6;
                ssc sscVar3 = (ssc) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                qsc qscVar = (qsc) obj2;
                aa5 aa5Var3 = (aa5) obj;
                sc5Var3.getClass();
                try {
                    nm.h3(new jf7((Object) sc5Var3, str7, (Object) bArr3, (Object) aa5Var3, (Object) sscVar3, (Object) sc5.t(oa5Var2, sscVar3, str7, bArr3, qscVar.event_id), (byte) 13));
                    break;
                } catch (Exception e6) {
                    aa5Var3.a(sc5.h("prepare disconnect", e6));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                fd5 fd5Var = (fd5) obj5;
                or7 or7Var = fd5Var.a;
                dd5 dd5Var = fd5Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    u41.c0(str8);
                    fd5Var.d = false;
                    if (!fd5Var.f) {
                        fd5Var.f = true;
                        dd5Var.a();
                    }
                    if (!fd5Var.e) {
                        or7Var.dismiss();
                        break;
                    }
                } else {
                    w2d w2dVar = new w2d();
                    x0d x0dVar = new x0d();
                    x0dVar.address = str9;
                    x0dVar.balance = cVar.C();
                    if (bArr5 != null) {
                        x0dVar.public_key = bArr4;
                        x0dVar.state_init = bArr5;
                    }
                    w2dVar.wallet = x0dVar;
                    vxb vxbVar = new vxb();
                    w2dVar.sign_data = vxbVar;
                    vxbVar.data = jSONObject.toString();
                    fd5Var.d = false;
                    if (!fd5Var.f) {
                        fd5Var.f = true;
                        dd5Var.d(w2dVar);
                    }
                    if (!fd5Var.e) {
                        or7Var.dismiss();
                        break;
                    }
                }
                break;
            case 12:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj3;
                String str10 = (String) obj6;
                Bundle bundle = (Bundle) obj5;
                TLObject tLObject6 = (TLObject) obj2;
                hmd hmdVar = (hmd) obj;
                String str11 = LaunchActivity.I1;
                ((ze) obj4).dismiss();
                if (tL_error7 == null) {
                    po6 po6Var = new po6();
                    po6Var.K = str10;
                    po6Var.L = bundle;
                    po6Var.M = (e6d) tLObject6;
                    po6Var.J = (byte) 1;
                    launchActivity.u0(po6Var);
                    break;
                } else {
                    qk.c0(launchActivity.S, tL_error7, launchActivity.O().getLastFragment(), hmdVar, new Object[0]);
                    break;
                }
            case 13:
                zn6 zn6Var = (zn6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                n8c n8cVar = (n8c) obj3;
                r4e r4eVar = (r4e) obj2;
                ke5 ke5Var = (ke5) obj;
                if (((fk0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            p4e p4eVar = new p4e();
                            vxb vxbVar2 = new vxb();
                            p4eVar.receipt = vxbVar2;
                            vxbVar2.data = purchase.a;
                            n8cVar.restore = true;
                            p4eVar.purpose = n8cVar;
                            zn6Var.w.getConnectionsManager().sendRequest(p4eVar, new hp0((Object) zn6Var, (Object) n8cVar, (Object) purchase, (Object) r4eVar, (Object) ke5Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                ke5Var.run();
                break;
            case 14:
                sy6 sy6Var = (sy6) obj7;
                sy6Var.getMessagesController().q4((ArrayList) obj6, true);
                sy6Var.getMessagesController().j4((ArrayList) obj5, true);
                sy6Var.r1 = false;
                sy6Var.q1 = true;
                sy6Var.m1 = (ArrayList) obj4;
                sy6Var.n1 = (ArrayList) obj3;
                sy6Var.o1 = (ArrayList) obj2;
                sy6Var.p1 = (ArrayList) obj;
                sy6Var.p();
                sy6Var.getNotificationCenter().k(84, new Object[0]);
                sy6Var.getNotificationCenter().k(85, new Object[0]);
                sy6Var.getNotificationCenter().k(86, new Object[0]);
                sy6Var.getNotificationCenter().k(87, new Object[0]);
                if (Math.abs(sy6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z6 = y21.a;
                    break;
                } else {
                    sy6Var.Q0(false);
                    break;
                }
            case 15:
                TLObject tLObject7 = (TLObject) obj6;
                String str13 = (String) obj5;
                cnc cncVar = (cnc) obj4;
                l01 l01Var = (l01) obj2;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                jf4 jf4Var = (jf4) obj;
                l01 l01Var2 = ((c98) obj7).p;
                if (tLObject7 != null) {
                    j4d j4dVar = (j4d) tLObject7;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str13);
                    hashMap.put("pattern", j4dVar.email_pattern);
                    u98 u98Var = (u98) l01Var2.e;
                    u98 u98Var2 = new u98(6, u98Var.H, u98Var.N, cncVar, (fnc) null, (cnc) null, (fnc) null, hashMap, (HashMap) null);
                    i4 = ((e) u98Var).currentAccount;
                    ((e) u98Var2).currentAccount = i4;
                    u98Var2.X0 = j4dVar.length;
                    u98Var2.i1 = u98Var.i1;
                    u98Var2.g1 = u98Var.g1;
                    u98Var2.F1 = l01Var;
                    u98Var.presentFragment(u98Var2, true);
                    break;
                } else {
                    ((u98) l01Var2.e).X1(ki6.M0(2131747140, null), tL_error8.text);
                    if (jf4Var != null) {
                        jf4Var.Q(tL_error8.text, str13);
                        break;
                    }
                }
                break;
            case 16:
                y5a y5aVar = (y5a) obj7;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj6;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj5;
                TLRPC.Message message = (TLRPC.Message) obj4;
                k3c k3cVar = (k3c) obj3;
                xa7 xa7Var3 = (xa7) obj2;
                String str14 = (String) obj;
                try {
                    TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
                    int i11 = encryptedChat.layer;
                    Typeface typeface = nm.a;
                    tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i11 & 65535), Math.max(46, nm.Z0(encryptedChat.layer)));
                    tL_decryptedMessageLayer.message = decryptedMessage;
                    byte[] bArr6 = new byte[15];
                    tL_decryptedMessageLayer.random_bytes = bArr6;
                    SecureRandom secureRandom = Utilities.b;
                    secureRandom.nextBytes(bArr6);
                    int i12 = encryptedChat.seq_in;
                    if (i12 == 0) {
                        try {
                            if (encryptedChat.seq_out == 0) {
                                if (encryptedChat.admin_id == y5aVar.getUserConfig().e()) {
                                    encryptedChat.seq_out = 1;
                                    i6 = -2;
                                    encryptedChat.seq_in = -2;
                                } else {
                                    encryptedChat.seq_in = -1;
                                }
                                i5 = message.seq_in;
                                if (i5 == 0 || message.seq_out != 0) {
                                    tL_decryptedMessageLayer.in_seq_no = i5;
                                    tL_decryptedMessageLayer.out_seq_no = message.seq_out;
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
                                        i14 = y5aVar.getConnectionsManager().getCurrentTime();
                                        encryptedChat.key_create_date = i14;
                                    }
                                    short s = (short) (encryptedChat.key_use_count_out + 1);
                                    encryptedChat.key_use_count_out = s;
                                    if ((s >= 100 || i14 < y5aVar.getConnectionsManager().getCurrentTime() - 604800) && encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                                        y5aVar.o(encryptedChat);
                                    }
                                    xl7 messagesStorage = y5aVar.getMessagesStorage();
                                    messagesStorage.a.b(new dy6(messagesStorage, encryptedChat, z2, b3));
                                    message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                                    message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                                    xl7 messagesStorage2 = y5aVar.getMessagesStorage();
                                    messagesStorage2.a.b(new bn2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                                }
                                if (y21.a) {
                                    tg4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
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
                                boolean z7 = encryptedChat.admin_id == y5aVar.getUserConfig().e();
                                byte[] bArr9 = encryptedChat.auth_key;
                                int i15 = !z7 ? 8 : 0;
                                ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
                                System.arraycopy(Utilities.q(bArr9, 88 + i15, byteBuffer, 0, byteBuffer.limit()), 8, bArr8, 0, 16);
                                nativeByteBuffer.reuse();
                                dy3 o = dy3.o(2, z7, encryptedChat.auth_key, bArr8);
                                Utilities.c(nativeByteBuffer2.buffer, (byte[]) o.b, (byte[]) o.c, true, false, 0, nativeByteBuffer2.limit());
                                NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(24 + nativeByteBuffer2.length());
                                nativeByteBuffer2.position(0);
                                nativeByteBuffer3.writeInt64(encryptedChat.key_fingerprint);
                                nativeByteBuffer3.writeBytes(bArr8);
                                nativeByteBuffer3.writeBytes(nativeByteBuffer2);
                                nativeByteBuffer2.reuse();
                                nativeByteBuffer3.position(0);
                                if (k3cVar == null) {
                                    v2e v2eVar2 = new v2e();
                                    v2eVar2.silent = message.silent;
                                    v2eVar2.data = nativeByteBuffer3;
                                    v2eVar2.random_id = decryptedMessage.random_id;
                                    j3c j3cVar = new j3c();
                                    v2eVar2.peer = j3cVar;
                                    j3cVar.chat_id = encryptedChat.id;
                                    j3cVar.access_hash = encryptedChat.access_hash;
                                    v2eVar2.file = k3cVar;
                                    v2eVar = v2eVar2;
                                } else if (decryptedMessage instanceof TLRPC.TL_decryptedMessageService) {
                                    w2e w2eVar = new w2e();
                                    w2eVar.data = nativeByteBuffer3;
                                    w2eVar.random_id = decryptedMessage.random_id;
                                    j3c j3cVar2 = new j3c();
                                    w2eVar.peer = j3cVar2;
                                    j3cVar2.chat_id = encryptedChat.id;
                                    j3cVar2.access_hash = encryptedChat.access_hash;
                                    v2eVar = w2eVar;
                                } else {
                                    u2e u2eVar = new u2e();
                                    u2eVar.silent = message.silent;
                                    u2eVar.data = nativeByteBuffer3;
                                    u2eVar.random_id = decryptedMessage.random_id;
                                    j3c j3cVar3 = new j3c();
                                    u2eVar.peer = j3cVar3;
                                    j3cVar3.chat_id = encryptedChat.id;
                                    j3cVar3.access_hash = encryptedChat.access_hash;
                                    v2eVar = u2eVar;
                                }
                                y5aVar.getConnectionsManager().sendRequest(v2eVar, new hp0(y5aVar, decryptedMessage, encryptedChat, message, xa7Var3, str14), 64);
                                break;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            z = true;
                            tg4.g(e, z);
                            return;
                        }
                    }
                    i6 = i12;
                    i5 = message.seq_in;
                    if (i5 == 0) {
                    }
                    tL_decryptedMessageLayer.in_seq_no = i5;
                    tL_decryptedMessageLayer.out_seq_no = message.seq_out;
                    if (y21.a) {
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
                    if (encryptedChat.admin_id == y5aVar.getUserConfig().e()) {
                    }
                    byte[] bArr92 = encryptedChat.auth_key;
                    if (!z7) {
                    }
                    ByteBuffer byteBuffer2 = nativeByteBuffer22.buffer;
                    System.arraycopy(Utilities.q(bArr92, 88 + i15, byteBuffer2, 0, byteBuffer2.limit()), 8, bArr82, 0, 16);
                    nativeByteBuffer4.reuse();
                    dy3 o2 = dy3.o(2, z7, encryptedChat.auth_key, bArr82);
                    Utilities.c(nativeByteBuffer22.buffer, (byte[]) o2.b, (byte[]) o2.c, true, false, 0, nativeByteBuffer22.limit());
                    NativeByteBuffer nativeByteBuffer32 = new NativeByteBuffer(24 + nativeByteBuffer22.length());
                    nativeByteBuffer22.position(0);
                    nativeByteBuffer32.writeInt64(encryptedChat.key_fingerprint);
                    nativeByteBuffer32.writeBytes(bArr82);
                    nativeByteBuffer32.writeBytes(nativeByteBuffer22);
                    nativeByteBuffer22.reuse();
                    nativeByteBuffer32.position(0);
                    if (k3cVar == null) {
                    }
                    y5aVar.getConnectionsManager().sendRequest(v2eVar, new hp0(y5aVar, decryptedMessage, encryptedChat, message, xa7Var3, str14), 64);
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                }
                break;
            case 17:
                a();
                break;
            case 18:
                ((boolean[]) obj6)[0] = true;
                ((o5b) obj7).Z((String) obj5, (dwb) obj4, new s3b((boolean[]) obj3, (w7f) obj2, (d8f) obj));
                break;
            case 19:
                b();
                break;
            case 20:
                c();
                break;
            default:
                i0f i0fVar = (i0f) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                i0fVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = yye.I0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                i0fVar.getMessagesController().S1().k.h(storyItem.dialogId, storyItem);
                i0fVar.P.remove((g0f) obj2);
                ((tu) obj).run();
                break;
        }
    }

    public /* synthetic */ xg7(yv1 yv1Var, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, zn1 zn1Var, String str, kr1 kr1Var) {
        this.a = (byte) 6;
        this.b = yv1Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = zn1Var;
        this.e = str;
        this.n = kr1Var;
    }

    public /* synthetic */ xg7(kv1 kv1Var, ze zeVar, TLObject tLObject, HashSet hashSet, j4c j4cVar, xa7 xa7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = kv1Var;
        this.c = zeVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = j4cVar;
        this.n = xa7Var;
        this.d = tL_error;
    }

    public /* synthetic */ xg7(o5b o5bVar, TLObject tLObject, xa7 xa7Var, l4c l4cVar, d8f d8fVar, u41 u41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 19;
        this.b = o5bVar;
        this.f = tLObject;
        this.h = xa7Var;
        this.c = l4cVar;
        this.e = d8fVar;
        this.n = u41Var;
        this.d = tL_error;
    }

    public /* synthetic */ xg7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ xg7(TLRPC.TL_error tL_error, d8f d8fVar, TLObject tLObject, gj7 gj7Var, p4c p4cVar, e eVar, d8f d8fVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = d8fVar;
        this.h = tLObject;
        this.b = gj7Var;
        this.c = p4cVar;
        this.e = eVar;
        this.n = d8fVar2;
    }

    public /* synthetic */ xg7(LaunchActivity launchActivity, ze zeVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, hmd hmdVar) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = zeVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = hmdVar;
    }
}
