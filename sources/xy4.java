// default package

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Base64;
import android.util.SparseArray;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xy4(vb5 vb5Var, bf bfVar, TLObject tLObject, dke dkeVar, bvb bvbVar) {
        this.a = (byte) 6;
        this.c = vb5Var;
        this.e = bfVar;
        this.d = tLObject;
        this.f = dkeVar;
        this.b = bvbVar;
    }

    private final void a() {
        rd7 rd7Var = (rd7) this.c;
        wnd wndVar = (wnd) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        zb7 zb7Var = (zb7) this.b;
        rd7Var.o4(wndVar.users, true);
        rd7Var.h4(wndVar.chats, true);
        int i = ((n57) arrayList.get(arrayList.size() - 1)).k.date;
        int i2 = 0;
        int i3 = 0;
        while (i2 < arrayList2.size()) {
            n57 n57Var = (n57) arrayList2.get(i2);
            if (n57Var.k.date < i) {
                break;
            }
            while (i3 < arrayList.size() && ((n57) arrayList.get(i3)).k.date > n57Var.k.date) {
                i3++;
            }
            arrayList.add(i3, n57Var);
            i2++;
            i3++;
        }
        zb7Var.run();
    }

    private final void b() {
        rd7 rd7Var = (rd7) this.c;
        tnd tndVar = (tnd) this.d;
        xj6 xj6Var = (xj6) this.e;
        xj6 xj6Var2 = (xj6) this.f;
        xj6 xj6Var3 = (xj6) this.b;
        rd7Var.o4(tndVar.users, false);
        rd7Var.h4(tndVar.chats, false);
        rd7Var.getNotificationCenter().k(jq7.Q0, xj6Var, xj6Var2, xj6Var3, Boolean.FALSE);
    }

    private final void c() {
        ((ujf) this.c).a((ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f, (ArrayList) this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:300:0x0736, code lost:
    
        if ("THEME_FORMAT_INVALID".equals(r0.text) != false) goto L239;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:350:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:352:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        p65 p65Var;
        String h;
        byte[] bArr;
        lwb lwbVar;
        byte b;
        byte b2;
        byte b3;
        tn tnVar;
        qbd qbdVar;
        m mVar;
        d41 d;
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        byte b4 = 2;
        String str2 = null;
        final byte b5 = 0;
        r12 = 0;
        byte b6 = 0;
        final byte b7 = 1;
        switch (this.a) {
            case 0:
                bz4 bz4Var = (bz4) this.c;
                o11 o11Var = (o11) this.d;
                bf bfVar = (bf) this.e;
                k8d k8dVar = (k8d) this.f;
                bvb bvbVar = (bvb) this.b;
                opa opaVar = bz4Var.C1;
                if (opaVar != null) {
                    opaVar.run();
                }
                o11Var.c(false);
                bfVar.dismiss();
                bz4Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (k8dVar == null) {
                        d41.b0(T).f0(bvbVar, false);
                        return;
                    }
                    w31 I = d41.b0(T).I(R.raw.forward, md6.M0(2131749548, null), pm.X2(md6.a0(null, null, 2131749549, bz4Var.m1, pth.s(bz4Var.n1))));
                    I.u = true;
                    I.j();
                    return;
                }
                return;
            case 1:
                mz4 mz4Var = (mz4) this.c;
                TLObject tLObject = (TLObject) this.d;
                x8d x8dVar = (x8d) this.e;
                wfb wfbVar = (wfb) this.f;
                bvb bvbVar2 = (bvb) this.b;
                ey0 ey0Var = mz4Var.c;
                if (dja.b(xfb.b, tLObject)) {
                    w31 Q = new d41(ey0Var, mz4Var.K0).Q(R.raw.contact_check, 36, md6.M0(2131746389, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                }
                if (x8dVar != null) {
                    int i5 = x8dVar.flags2;
                    if (wfbVar == null) {
                        x8dVar.flags2 = i5 & (-33);
                    } else {
                        x8dVar.flags2 = i5 | 32;
                    }
                    x8dVar.birthday = wfbVar;
                    hg7.c0(mz4Var.a).r2(x8dVar, false);
                }
                if (bvbVar2 == null || (str = bvbVar2.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    sr2.u(null, 2131743230, new d41(ey0Var, mz4Var.K0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mz4Var.K0, mz4Var.getContext());
                    alertDialog$Builder.a.V = md6.M0(2131746385, null);
                    alertDialog$Builder.a.X = md6.M0(2131746386, null);
                    b50.v(null, 2131747363, alertDialog$Builder, null);
                }
                mz4Var.h2.O(true);
                return;
            case 2:
                c cVar = (c) this.c;
                z55 z55Var = (z55) this.d;
                bf bfVar2 = (bf) this.e;
                j55 j55Var = (j55) this.f;
                String str3 = (String) this.b;
                try {
                    bfVar2.dismiss();
                    if (z55Var != null && !z55Var.e()) {
                        ecd ecdVar = cVar.e;
                        if ((ecdVar instanceof fcd) && (p65Var = cVar.c) != null && !p65Var.f(((fcd) ecdVar).public_key)) {
                            cVar.c.q(yhf.h(cVar.a).e(), ((fcd) cVar.e).public_key, z55Var, null);
                        }
                    }
                    j55Var.a(z55Var, str3);
                    if (z55Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (z55Var != null) {
                        z55Var.close();
                    }
                }
            case 3:
                e85 e85Var = (e85) this.c;
                joe joeVar = (joe) this.d;
                b85 b85Var = (b85) this.e;
                xjf xjfVar = (xjf) this.f;
                z55 z55Var2 = (z55) this.b;
                try {
                    if (!rd7.w1(e85Var.a).d4.edit().putString(e85.k(b85Var.a.id, b85Var.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(joeVar.data_normal, 2)).put("randomId", joeVar.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e) {
                    str2 = e85.h("save transfer", e);
                }
                pm.h3(new h97((Object) e85Var, str2, (Object) xjfVar, (Object) b85Var, (Object) z55Var2, (Object) joeVar, (byte) 14));
                return;
            case 4:
                e85 e85Var2 = (e85) this.c;
                JSONObject jSONObject = (JSONObject) this.d;
                xjf xjfVar2 = (xjf) this.e;
                String str4 = (String) this.f;
                b85 b85Var2 = (b85) this.b;
                if (jSONObject == null) {
                    xjfVar2.a(str4);
                    return;
                } else {
                    e85Var2.E(b85Var2.a.id, b85Var2.b, jSONObject, xjfVar2);
                    return;
                }
            case 5:
                z55 z55Var3 = (z55) this.c;
                b85 b85Var3 = (b85) this.d;
                jvd jvdVar = (jvd) this.e;
                m55 m55Var = (m55) this.f;
                w75 w75Var = (w75) this.b;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(z55Var3, b85Var3.a, b85Var3.h, b85Var3.g, new JSONObject().put("challenge", Base64.encodeToString(jvdVar.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e2) {
                    h = e85.h("decrypt challenge", e2);
                    bArr = null;
                }
                pm.h3(new po1(bArr, m55Var, h, w75Var, (byte) 24));
                return;
            case 6:
                vb5 vb5Var = (vb5) this.c;
                bf bfVar3 = (bf) this.e;
                TLObject tLObject2 = (TLObject) this.d;
                dke dkeVar = (dke) this.f;
                bvb bvbVar3 = (bvb) this.b;
                bfVar3.dismiss();
                if (!(tLObject2 instanceof gsd)) {
                    if (bvbVar3 != null) {
                        new d41(vb5Var.H, new d53()).f0(bvbVar3, false);
                        return;
                    }
                    return;
                }
                Context context = vb5Var.getContext();
                int i6 = vb5Var.a;
                j0c j0cVar = dkeVar.call;
                String str5 = ((gsd) tLObject2).link;
                ave aveVar = vb5Var.K0;
                jc2 jc2Var = vb5Var.S2;
                fa1.u0(context, i6, j0cVar, str5, aveVar, false, (jc2Var == null || (lwbVar = jc2Var.b) == null || !lwbVar.creator) ? false : true);
                return;
            case 7:
                vb5 vb5Var2 = (vb5) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                String str6 = (String) this.b;
                vb5Var2.getClass();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    u56 u56Var = new u56(34, vb5Var2.a, new d53(), T2.getContext(), T2);
                    u56Var.p1(null, arrayList, arrayList2, arrayList3, str6);
                    u56Var.show();
                    return;
                }
                return;
            case 8:
                yc5 yc5Var = (yc5) this.c;
                ke keVar = (ke) this.d;
                WindowManager windowManager = (WindowManager) this.e;
                FrameLayout frameLayout = (FrameLayout) this.f;
                b91 b91Var = (b91) this.b;
                yc5Var.setVisibility(8);
                keVar.setVisibility(8);
                windowManager.removeView(yc5Var);
                windowManager.removeView(keVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(b91Var);
                return;
            case 9:
                io5 io5Var = (io5) this.c;
                Drawable drawable = (Drawable) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = (ArrayList) this.f;
                String str7 = (String) this.b;
                if (drawable instanceof tn) {
                    tn tnVar2 = (tn) drawable;
                    if (!tnVar2.r0) {
                        int i7 = 0;
                        byte b8 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                tnVar = tnVar2;
                                b = b8;
                                b2 = b5;
                                b3 = b7;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = tnVar2.w0;
                                if (animatedFileDrawableStream != null) {
                                    File file = tnVar2.K;
                                    long j2 = tnVar2.L;
                                    boolean z = tnVar2.M;
                                    b3 = b7;
                                    dsb dsbVar = animatedFileDrawableStream.c;
                                    vo5 vo5Var = animatedFileDrawableStream.d;
                                    b2 = b5;
                                    long j3 = tnVar2.Q;
                                    b = b8;
                                    int i8 = tnVar2.N;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = tnVar2.w0;
                                    tnVar = new tn(file, false, j2, z ? 1 : 0, dsbVar, vo5Var, dsbVar, j3, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
                                } else {
                                    b = b8;
                                    b2 = b5;
                                    b3 = b7;
                                    tnVar = new tn(tnVar2.K, false, tnVar2.L, tnVar2.M ? 1 : 0, tnVar2.s0, null, null, tnVar2.Q, tnVar2.N, false);
                                }
                                int[] iArr = tnVar.d;
                                int[] iArr2 = tnVar2.d;
                                iArr[b2] = iArr2[b2];
                                iArr[b3] = iArr2[b3];
                            }
                            if (imageReceiver.f0(tnVar, io5Var.d, io5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (tnVar == tnVar2) {
                                    b8 = b3;
                                    i7++;
                                    b7 = b3;
                                    b5 = b2;
                                }
                            } else if (tnVar != tnVar2) {
                                tnVar.u();
                            }
                            b8 = b;
                            i7++;
                            b7 = b3;
                            b5 = b2;
                        }
                        if (b8 == 0) {
                            tnVar2.u();
                        }
                        if (str7 == null) {
                            io5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).f0(drawable, io5Var.d, ((Integer) io5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 10:
                to5 to5Var = (to5) this.c;
                String str8 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.f;
                ArrayList arrayList7 = (ArrayList) this.b;
                to5Var.a();
                so5 so5Var = to5Var.c;
                if (so5Var.b != null) {
                    StringBuilder l = b50.l(str8, "@");
                    l.append(so5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).f0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                to5Var.d.c.q(str9, bitmapDrawable);
                return;
            case 11:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                bf bfVar4 = (bf) this.e;
                y06 y06Var = (y06) this.f;
                bvb bvbVar4 = (bvb) this.b;
                String str10 = LaunchActivity.I1;
                if (tLObject3 instanceof i1d) {
                    i1d i1dVar = (i1d) tLObject3;
                    j1d j1dVar = i1dVar.settings.size() > 0 ? i1dVar.settings.get(0) : null;
                    if (j1dVar != null) {
                        dve Q0 = eve.Q0(eve.p0(j1dVar));
                        if (Q0 != null) {
                            mbd mbdVar = j1dVar.wallpaper;
                            if (mbdVar instanceof qbd) {
                                qbd qbdVar2 = (qbd) mbdVar;
                                sc4.I(launchActivity.S);
                                if (!sc4.M(qbdVar2.document, null, true, true).exists()) {
                                    launchActivity.Y0 = bfVar4;
                                    launchActivity.X0 = true;
                                    launchActivity.V0 = Q0;
                                    launchActivity.W0 = i1dVar;
                                    launchActivity.U0 = qbdVar2;
                                    launchActivity.T0 = sc4.t(null, qbdVar2.document);
                                    sc4.I(launchActivity.S).a0(qbdVar2.document, qbdVar2, 1, 1);
                                    return;
                                }
                                qbdVar = qbdVar2;
                            } else {
                                qbdVar = null;
                            }
                            try {
                                y06Var.run();
                            } catch (Exception e3) {
                                xc4.g(e3, true);
                            }
                            launchActivity.s0(i1dVar, qbdVar, Q0);
                        } else {
                            b6 = 1;
                        }
                    } else {
                        dsb dsbVar2 = i1dVar.document;
                        if (dsbVar2 != null) {
                            launchActivity.X0 = false;
                            launchActivity.W0 = i1dVar;
                            launchActivity.S0 = sc4.t(null, dsbVar2);
                            launchActivity.Y0 = bfVar4;
                            sc4.I(launchActivity.S).a0(launchActivity.W0.document, i1dVar, 1, 1);
                        }
                        b4 = 1;
                    }
                    b4 = b6;
                } else if (bvbVar4 != null) {
                    break;
                }
                if (b4 != 0) {
                    try {
                        y06Var.run();
                    } catch (Exception e4) {
                        xc4.g(e4, true);
                    }
                    if (b4 == 1) {
                        launchActivity.G0(sk.K(launchActivity, md6.M0(2131743541, null), md6.M0(2131743524, null)));
                        return;
                    } else {
                        launchActivity.G0(sk.K(launchActivity, md6.M0(2131743541, null), md6.M0(2131743525, null)));
                        return;
                    }
                }
                return;
            case 12:
                LaunchActivity launchActivity2 = (LaunchActivity) this.c;
                y06 y06Var2 = (y06) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                qbd qbdVar3 = (qbd) this.f;
                bvb bvbVar5 = (bvb) this.b;
                String str11 = LaunchActivity.I1;
                try {
                    y06Var2.run();
                } catch (Exception e5) {
                    xc4.g(e5, true);
                }
                if (!(tLObject4 instanceof qbd)) {
                    launchActivity2.G0(sk.K(launchActivity2, null, md6.M0(2131751028, null) + "\n" + bvbVar5.text));
                    return;
                }
                qbd qbdVar4 = (qbd) tLObject4;
                if (qbdVar4.pattern) {
                    String str12 = qbdVar4.slug;
                    nbd nbdVar = qbdVar3.settings;
                    b5g b5gVar = new b5g(str12, nbdVar.background_color, nbdVar.second_background_color, nbdVar.third_background_color, nbdVar.fourth_background_color, pm.u1(nbdVar.rotation, false), r0.intensity / 100.0f, qbdVar3.settings.motion);
                    b5gVar.g = qbdVar4;
                    qbdVar4 = b5gVar;
                }
                oxe oxeVar = new oxe(qbdVar4, null, true);
                nbd nbdVar2 = qbdVar3.settings;
                oxeVar.q1(nbdVar2.blur, nbdVar2.motion, nbdVar2.intensity / 100.0f);
                launchActivity2.u0(oxeVar);
                return;
            case 13:
                LaunchActivity launchActivity3 = (LaunchActivity) this.c;
                dk3 dk3Var = (dk3) this.d;
                e eVar = (e) this.e;
                w8d w8dVar = (w8d) this.f;
                String str13 = (String) this.b;
                String str14 = LaunchActivity.I1;
                ArrayList arrayList8 = launchActivity3.G0;
                if (dk3Var == null) {
                    if (eVar instanceof ku1) {
                        ((ku1) eVar).wa(w8dVar.id, str13, true);
                        return;
                    }
                    return;
                }
                if (eVar != null) {
                    eVar.dismissCurrentDialog();
                }
                for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                    if (((Dialog) arrayList8.get(i11)).isShowing()) {
                        ((Dialog) arrayList8.get(i11)).dismiss();
                    }
                }
                arrayList8.clear();
                launchActivity3.u0(dk3Var);
                return;
            case 14:
                LaunchActivity launchActivity4 = (LaunchActivity) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                lee leeVar = (lee) this.e;
                String str15 = (String) this.f;
                bvb bvbVar6 = (bvb) this.b;
                e T3 = LaunchActivity.T();
                if (tLObject5 == null) {
                    if (bvbVar6 != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(bvbVar6.text)) {
                            q5i.a().I(R.raw.error, md6.M0(2131753083, null), md6.M0(2131753084, null)).j();
                            return;
                        } else {
                            q5i.a().f0(bvbVar6, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject5 instanceof v8d) {
                    q5i.b(false, launchActivity4.S, leeVar, (v8d) tLObject5, null, null, null, false, null);
                    return;
                } else if (tLObject5 instanceof t8d) {
                    q5i.b(false, launchActivity4.S, leeVar, (t8d) tLObject5, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject5 instanceof u8d) {
                        sk.n0(T3, str15, false, true);
                        return;
                    }
                    return;
                }
            case 15:
                m76 m76Var = (m76) this.c;
                bvb bvbVar7 = (bvb) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                t0c t0cVar = (t0c) this.e;
                String str16 = (String) this.f;
                int i12 = m76Var.b;
                LaunchActivity launchActivity5 = m76Var.a;
                if (bvbVar7 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(bvbVar7.text)) {
                        d = m76.d();
                        i = 2131746927;
                    } else {
                        d = m76.d();
                        i = 2131746928;
                    }
                    dja.u(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof pqd) {
                        a4a a4aVar = launchActivity5.b1;
                        launchActivity5.b1 = null;
                        nva.v(i12, false).X(null, t0cVar, (pqd) tLObject6, new j76(m76Var, b4), new r16(a4aVar, b7));
                        return;
                    }
                    if (tLObject6 instanceof mqd) {
                        mqd mqdVar = (mqd) tLObject6;
                        rd7.w1(i12).o4(mqdVar.users, false);
                        mVar = new m(mqdVar, null, str16, LaunchActivity.T());
                    } else {
                        mVar = tLObject6 instanceof qqd ? new m((qqd) tLObject6) : null;
                    }
                    if (mVar != null) {
                        a4a a4aVar2 = launchActivity5.b1;
                        if (a4aVar2 != null) {
                            launchActivity5.b1 = null;
                            mVar.d1 = new s16(a4aVar2, b7);
                        }
                        m76Var.v(mVar, false);
                    }
                }
                m76Var.c();
                return;
            case 16:
                ((pj6) this.c).L1((bvb) this.b, (String) this.d, (String) this.e, (String) this.f);
                return;
            case 17:
                zg6 zg6Var = (zg6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                Bundle bundle = (Bundle) this.e;
                bvb bvbVar8 = (bvb) this.b;
                y0e y0eVar = (y0e) this.f;
                pj6 pj6Var = zg6Var.d0;
                if (tLObject7 instanceof dhd) {
                    pj6Var.F1(bundle, (dhd) tLObject7, true);
                    return;
                } else {
                    if (bvbVar8 == null || bvbVar8.text == null) {
                        return;
                    }
                    i2 = ((e) pj6Var).currentAccount;
                    sk.c0(i2, bvbVar8, pj6Var, y0eVar, new Object[0]);
                    return;
                }
            case 18:
                gi6 gi6Var = (gi6) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                Bundle bundle2 = (Bundle) this.e;
                bvb bvbVar9 = (bvb) this.b;
                kyd kydVar = (kyd) this.f;
                pj6 pj6Var2 = gi6Var.I;
                pj6Var2.O1(false, true);
                gi6Var.r = false;
                if (tLObject8 instanceof ifd) {
                    ifd ifdVar = (ifd) tLObject8;
                    bundle2.putString("emailPattern", ifdVar.email_pattern);
                    bundle2.putInt("length", ifdVar.length);
                    pj6Var2.a2(13, true, bundle2, false);
                    return;
                }
                String str17 = bvbVar9.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        gi6Var.n();
                        return;
                    }
                    if (bvbVar9.text.contains("EMAIL_NOT_ALLOWED")) {
                        pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131751123, null));
                        return;
                    }
                    if (bvbVar9.text.contains("PHONE_PASSWORD_FLOOD")) {
                        pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131750605, "FloodWait"));
                        return;
                    }
                    if (bvbVar9.text.contains("PHONE_NUMBER_FLOOD")) {
                        pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131746818, "PhoneNumberFlood"));
                        return;
                    }
                    if (bvbVar9.text.contains("PHONE_CODE_EMPTY") || bvbVar9.text.contains("PHONE_CODE_INVALID")) {
                        pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131748825, "InvalidCode"));
                        return;
                    }
                    if (bvbVar9.text.contains("PHONE_CODE_EXPIRED")) {
                        pj6Var2.a2(0, true, null, true);
                        pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131751944, "CodeExpired"));
                        return;
                    } else if (bvbVar9.text.startsWith("FLOOD_WAIT")) {
                        pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131750605, "FloodWait"));
                        return;
                    } else {
                        if (bvbVar9.code != -1000) {
                            i3 = ((e) pj6Var2).currentAccount;
                            sk.c0(i3, bvbVar9, pj6Var2, kydVar, gi6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 19:
                gi6 gi6Var2 = (gi6) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                Bundle bundle3 = (Bundle) this.e;
                bvb bvbVar10 = (bvb) this.b;
                uzd uzdVar = (uzd) this.f;
                pj6 pj6Var3 = gi6Var2.I;
                if ((tLObject9 instanceof ged) && pj6Var3.J == 3) {
                    pj6Var3.finishFragment();
                    pj6Var3.j0.run();
                    return;
                }
                if (tLObject9 instanceof hed) {
                    hed hedVar = (hed) tLObject9;
                    bundle3.putString("email", hedVar.email);
                    pj6Var3.F1(bundle3, hedVar.sent_code, true);
                    return;
                } else {
                    if (bvbVar10 != null) {
                        if (bvbVar10.text.contains("EMAIL_NOT_ALLOWED")) {
                            pj6Var3.P1(md6.M0(2131745599, null), md6.M0(2131751123, null));
                            return;
                        }
                        if (bvbVar10.text.contains("EMAIL_TOKEN_INVALID")) {
                            pj6Var3.P1(md6.M0(2131745599, null), md6.M0(2131751120, null));
                            return;
                        } else {
                            if (bvbVar10.code != -1000) {
                                i4 = ((e) pj6Var3).currentAccount;
                                sk.c0(i4, bvbVar10, pj6Var3, uzdVar, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 20:
                ((ui6) this.c).w((String) this.d, (t4c) this.e, (v4c) this.f, (String) this.b, false);
                return;
            case 21:
                final zi6 zi6Var = (zi6) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                q0c q0cVar = (q0c) this.e;
                final s5c s5cVar = (s5c) this.f;
                bvb bvbVar11 = (bvb) this.b;
                pj6 pj6Var4 = zi6Var.w;
                zi6Var.b.setLoading(false);
                if (tLObject10 instanceof mqd) {
                    final mqd mqdVar2 = (mqd) tLObject10;
                    pj6Var4.getMessagesController().o4(mqdVar2.users, false);
                    m mVar2 = new m(q0cVar, mqdVar2, null, null, 4, null, null, null, null, null, null, false, null, pj6Var4, true);
                    mVar2.Z0 = true;
                    mVar2.g1 = new xjf() { // from class: wi6
                        @Override // xjf
                        public final void a(Object obj) {
                            byte b9 = b5;
                            final mqd mqdVar3 = mqdVar2;
                            final s5c s5cVar2 = s5cVar;
                            final zi6 zi6Var2 = zi6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 1;
                                    pm.h3(new Runnable() { // from class: xi6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            mqd mqdVar4 = mqdVar3;
                                            s5c s5cVar3 = s5cVar2;
                                            zi6 zi6Var3 = zi6Var2;
                                            switch (b11) {
                                                case 0:
                                                    String str18 = s5cVar3.phone_number;
                                                    String str19 = s5cVar3.phone_code_hash;
                                                    long j4 = mqdVar4.form_id;
                                                    if (!zi6Var3.f) {
                                                        zi6Var3.f = true;
                                                        zi6Var3.h = str18;
                                                        zi6Var3.n = str19;
                                                        zi6Var3.r = j4;
                                                        zi6Var3.b.setLoading(true);
                                                        zi6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = s5cVar3.phone_number;
                                                    String str21 = s5cVar3.phone_code_hash;
                                                    long j5 = mqdVar4.form_id;
                                                    if (!zi6Var3.f) {
                                                        zi6Var3.f = true;
                                                        zi6Var3.h = str20;
                                                        zi6Var3.n = str21;
                                                        zi6Var3.r = j5;
                                                        zi6Var3.b.setLoading(true);
                                                        zi6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 0;
                                    pm.h3(new Runnable() { // from class: xi6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            mqd mqdVar4 = mqdVar3;
                                            s5c s5cVar3 = s5cVar2;
                                            zi6 zi6Var3 = zi6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = s5cVar3.phone_number;
                                                    String str19 = s5cVar3.phone_code_hash;
                                                    long j4 = mqdVar4.form_id;
                                                    if (!zi6Var3.f) {
                                                        zi6Var3.f = true;
                                                        zi6Var3.h = str18;
                                                        zi6Var3.n = str19;
                                                        zi6Var3.r = j4;
                                                        zi6Var3.b.setLoading(true);
                                                        zi6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = s5cVar3.phone_number;
                                                    String str21 = s5cVar3.phone_code_hash;
                                                    long j5 = mqdVar4.form_id;
                                                    if (!zi6Var3.f) {
                                                        zi6Var3.f = true;
                                                        zi6Var3.h = str20;
                                                        zi6Var3.n = str21;
                                                        zi6Var3.r = j5;
                                                        zi6Var3.b.setLoading(true);
                                                        zi6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                            }
                        }
                    };
                    mVar2.h1 = new xjf() { // from class: wi6
                        @Override // xjf
                        public final void a(Object obj) {
                            byte b9 = b7;
                            final mqd mqdVar3 = mqdVar2;
                            final s5c s5cVar2 = s5cVar;
                            final zi6 zi6Var2 = zi6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 1;
                                    pm.h3(new Runnable() { // from class: xi6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b10;
                                            mqd mqdVar4 = mqdVar3;
                                            s5c s5cVar3 = s5cVar2;
                                            zi6 zi6Var3 = zi6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = s5cVar3.phone_number;
                                                    String str19 = s5cVar3.phone_code_hash;
                                                    long j4 = mqdVar4.form_id;
                                                    if (!zi6Var3.f) {
                                                        zi6Var3.f = true;
                                                        zi6Var3.h = str18;
                                                        zi6Var3.n = str19;
                                                        zi6Var3.r = j4;
                                                        zi6Var3.b.setLoading(true);
                                                        zi6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = s5cVar3.phone_number;
                                                    String str21 = s5cVar3.phone_code_hash;
                                                    long j5 = mqdVar4.form_id;
                                                    if (!zi6Var3.f) {
                                                        zi6Var3.f = true;
                                                        zi6Var3.h = str20;
                                                        zi6Var3.n = str21;
                                                        zi6Var3.r = j5;
                                                        zi6Var3.b.setLoading(true);
                                                        zi6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 0;
                                    pm.h3(new Runnable() { // from class: xi6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            mqd mqdVar4 = mqdVar3;
                                            s5c s5cVar3 = s5cVar2;
                                            zi6 zi6Var3 = zi6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = s5cVar3.phone_number;
                                                    String str19 = s5cVar3.phone_code_hash;
                                                    long j4 = mqdVar4.form_id;
                                                    if (!zi6Var3.f) {
                                                        zi6Var3.f = true;
                                                        zi6Var3.h = str18;
                                                        zi6Var3.n = str19;
                                                        zi6Var3.r = j4;
                                                        zi6Var3.b.setLoading(true);
                                                        zi6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = s5cVar3.phone_number;
                                                    String str21 = s5cVar3.phone_code_hash;
                                                    long j5 = mqdVar4.form_id;
                                                    if (!zi6Var3.f) {
                                                        zi6Var3.f = true;
                                                        zi6Var3.h = str20;
                                                        zi6Var3.n = str21;
                                                        zi6Var3.r = j5;
                                                        zi6Var3.b.setLoading(true);
                                                        zi6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                            }
                        }
                    };
                    mVar2.i1 = new h12(zi6Var, (byte) 5);
                    pj6Var4.presentFragment(mVar2);
                    return;
                }
                if (bvbVar11 == null) {
                    new d41(pj6Var4.d0, null).H(R.raw.error, md6.M0(2131743230, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(bvbVar11.text)) {
                        pm.h3(new vi6(zi6Var, b4));
                        return;
                    }
                    String str18 = bvbVar11.text;
                    zi6Var.e = str18;
                    new d41(pj6Var4.d0, null).H(R.raw.error, md6.a0(null, null, 2131743229, str18));
                    return;
                }
            case 22:
                o77 o77Var = (o77) this.c;
                bvb bvbVar12 = (bvb) this.b;
                el1 el1Var = (el1) this.d;
                String str19 = (String) this.e;
                vle vleVar = (vle) this.f;
                o77Var.H = true;
                if (bvbVar12 != null || el1Var == null) {
                    o77Var.u0();
                    return;
                }
                o77Var.w.q(str19, el1Var);
                hza hzaVar = o77Var.r;
                hzaVar.e = el1Var;
                hzaVar.c = vleVar.x;
                o77Var.u0();
                return;
            case 23:
                rd7 rd7Var = (rd7) this.c;
                ztd ztdVar = (ztd) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                xj6 xj6Var = (xj6) this.f;
                xj6 xj6Var2 = (xj6) this.b;
                rd7Var.getMessagesStorage().s1(ztdVar.users, ztdVar.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        z4d z4dVar = (z4d) arrayList9.get(i13);
                        long[] h2 = rd7Var.getMessagesStorage().h2(z4dVar.random_id, 0L, null, z4dVar.id, 0, -1, 0);
                        if (h2 != null) {
                            sparseArray.put(z4dVar.id, h2);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        pm.h3(new u97(rd7Var, sparseArray, b5));
                    }
                }
                Utilities.d.b(new v97(rd7Var, ztdVar, xj6Var, xj6Var2, (byte) 0));
                return;
            case 24:
                rd7 rd7Var2 = (rd7) this.c;
                String str20 = (String) this.d;
                String str21 = (String) this.e;
                cve cveVar = (cve) this.f;
                dve dveVar = (dve) this.b;
                HashMap hashMap = rd7Var2.N2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, cveVar != null ? cveVar : dveVar);
                if (cveVar == null) {
                    dveVar.M = str21;
                    dveVar.L = str20;
                } else {
                    cveVar.v = str21;
                    cveVar.u = str20;
                }
                rd7Var2.getFileLoader().k0(false, 67108864, str21, true);
                rd7Var2.getFileLoader().k0(false, 16777216, str20, true);
                return;
            case 25:
                rd7 rd7Var3 = (rd7) this.c;
                bvb bvbVar13 = (bvb) this.b;
                Object obj = (TLObject) this.d;
                Long l2 = (Long) this.e;
                mz3 mz3Var = (mz3) this.f;
                if (bvbVar13 == null) {
                    mhd mhdVar = (mhd) obj;
                    rd7Var3.o4(mhdVar.users, false);
                    rd7Var3.h4(mhdVar.chats, false);
                    rd7Var3.getMessagesStorage().s1(mhdVar.users, mhdVar.chats, true, true);
                    hg7 messagesStorage = rd7Var3.getMessagesStorage();
                    messagesStorage.a.b(new of7(messagesStorage, l2.longValue(), (ArrayList) mhdVar.participants, (byte) 6));
                    rd7Var3.t1.add(l2);
                }
                rd7Var3.s1.remove(l2);
                if (mz3Var != null) {
                    mz3Var.a(obj instanceof mhd ? (mhd) obj : null);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                hg7 hg7Var = (hg7) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                ArrayList arrayList12 = (ArrayList) this.f;
                xj6 xj6Var3 = (xj6) this.b;
                hg7Var.getMessagesController().o4(arrayList10, true);
                hg7Var.getMessagesController().h4(arrayList11, true);
                hg7Var.getMessagesController().l4(arrayList12);
                for (int i14 = 0; i14 < xj6Var3.m(); i14++) {
                    long j4 = xj6Var3.j(i14);
                    dg7 dg7Var = (dg7) xj6Var3.n(i14);
                    if (hg7Var.getMessagesController().z2(j4) || hg7Var.w0(8, j4) || hg7Var.getMessagesController().G2(j4)) {
                        rd7 messagesController = hg7Var.getMessagesController();
                        hg7 messagesStorage2 = messagesController.getMessagesStorage();
                        j = j4;
                        messagesStorage2.a.b(new ge2((Object) messagesStorage2, j, (Object) new va7(messagesController, j4), (byte) 5));
                    } else {
                        j = j4;
                    }
                    rd7 messagesController2 = hg7Var.getMessagesController();
                    int i15 = dg7Var.a;
                    messagesController2.u3(j, i15, i15, dg7Var.b, false, 0L, dg7Var.c, true, 0);
                }
                return;
        }
    }

    public /* synthetic */ xy4(mla mlaVar, TLObject tLObject, Bundle bundle, bvb bvbVar, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = mlaVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = bvbVar;
        this.f = tLMethod;
    }

    public /* synthetic */ xy4(Object obj, bvb bvbVar, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = bvbVar;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ xy4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }
}
