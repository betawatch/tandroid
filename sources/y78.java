// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;
import org.telegram.ui.p;
import org.telegram.ui.s;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class y78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y78(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        iqb O0;
        String a0;
        c41 I;
        r88 r88Var;
        r88 r88Var2;
        meb mebVar;
        dfb dfbVar;
        xr1 xr1Var;
        String str = "";
        byte b = 3;
        int i = 0;
        boolean z = false;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                m mVar = (m) this.b;
                jxb jxbVar = (jxb) this.c;
                mVar.V0(true, false);
                if (jxbVar == null) {
                    if (mVar.getParentActivity() != null) {
                        r78 r78Var = mVar.h0;
                        if (r78Var != null) {
                            pm.r(r78Var);
                            mVar.h0 = null;
                        }
                        mVar.p0();
                        break;
                    }
                } else if (jxbVar.text.startsWith("CODE_INVALID")) {
                    lw3 lw3Var = mVar.W;
                    try {
                        lw3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    pm.F3(2.5f, lw3Var, null);
                    lw3 lw3Var2 = mVar.W;
                    lw3Var2.a.setText("");
                    lw3Var2.setWillNotDraw(true);
                    break;
                } else if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.A(jxbVar.text).intValue();
                    mVar.T0(rf6.M0(R.string.AppName, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? rf6.G(intValue, "Seconds", new Object[0]) : rf6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    mVar.T0(rf6.M0(R.string.AppName, null), jxbVar.text);
                    break;
                }
                break;
            case 1:
                ((m) this.b).C0((asd) this.c);
                break;
            case 2:
                m mVar2 = (m) this.b;
                fac[] facVarArr = (fac[]) this.c;
                Object parentActivity = mVar2.getParentActivity();
                Object obj = parentActivity;
                if (parentActivity == null) {
                    obj = a.b;
                }
                if (obj == null) {
                    obj = LaunchActivity.N1;
                }
                if (obj != null) {
                    mVar2.e1 = true;
                    mVar2.j1 = 1;
                    g2c g2cVar = mVar2.f1;
                    boolean z2 = g2cVar instanceof u2c;
                    boolean z3 = z2 && (((u2c) g2cVar).purpose instanceof n7c);
                    boolean z4 = z2 && (((u2c) g2cVar).purpose instanceof o7c);
                    if (!z2 && (r88Var2 = mVar2.d1) != null) {
                        r88Var2.d(1);
                    }
                    mVar2.p0();
                    if (z2 && (r88Var = mVar2.d1) != null) {
                        r88Var.d(mVar2.j1);
                    }
                    long m0 = mVar2.m0();
                    if (m0 > 0) {
                        str = iif.l(mVar2.getMessagesController().b2(Long.valueOf(m0)));
                    } else if (m0 < 0 && (O0 = mVar2.getMessagesController().O0(Long.valueOf(-m0))) != null) {
                        str = O0.title;
                    }
                    long l0 = mVar2.l0();
                    int i2 = z2 ? (z3 || z4) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M0 = z2 ? rf6.M0(z4 ? 2131744510 : z3 ? 2131744518 : 2131744577, null) : null;
                    if (!z2) {
                        a0 = rf6.a0(null, null, 2131746933, mVar2.V0[0], mVar2.u0);
                    } else if (z4) {
                        a0 = rf6.H(',', "StarsGiveawaySentPopupInfo", (int) l0);
                    } else {
                        a0 = rf6.K(z3 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) l0, ',', str);
                    }
                    SpannableStringBuilder X2 = pm.X2(a0);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        j41 b0 = j41.b0(T);
                        if (m0 == 0 || M0 == null || z4) {
                            String str2 = M0;
                            I = str2 != null ? b0.I(i2, str2, X2) : b0.Q(i2, 36, X2);
                        } else {
                            I = b0.L(i2, M0, X2, rf6.M0(2131742961, null), new ze6(b, m0));
                        }
                        I.s = false;
                        I.j = 5000;
                        if (facVarArr[0] != null) {
                            q73 q73Var = new q73(mVar2, I, z3, facVarArr, (byte) 4);
                            h31 h31Var = I.e;
                            if (h31Var != null) {
                                h31Var.setOnClickListener(q73Var);
                            }
                        }
                        I.k(z4);
                        break;
                    }
                }
                break;
            case 3:
                m mVar3 = (m) this.b;
                qqd qqdVar = (qqd) this.c;
                yjf yjfVar = mVar3.h1;
                if (yjfVar != null) {
                    yjfVar.a(qqdVar);
                }
                mVar3.R0(false);
                mVar3.D0 = true;
                mVar3.V0(true, true);
                ex2 ex2Var = mVar3.r;
                if (ex2Var != null) {
                    ex2Var.setVisibility(0);
                }
                t7 t7Var = mVar3.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    mVar3.n.getContentView().setVisibility(4);
                }
                mVar3.getMessagesController().h4 = new qu2((Object) mVar3, (Object) mVar3.getParentLayout(), (Object) mVar3.getParentActivity(), (byte) 21);
                WebView webView = mVar3.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = mVar3.x;
                    String str3 = qqdVar.url;
                    mVar3.y = str3;
                    webView2.loadUrl(str3);
                }
                mVar3.e1 = true;
                mVar3.j1 = 3;
                r88 r88Var3 = mVar3.d1;
                if (r88Var3 != null) {
                    r88Var3.d(3);
                    break;
                }
                break;
            case 4:
                w98 w98Var = (w98) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    gg7 messagesController = w98Var.getMessagesController();
                    messagesController.D4++;
                    messagesController.E4++;
                    w98Var.getConnectionsManager().sendRequest((bzd) obj2, new ja7(messagesController, (byte) 27));
                }
                break;
            case 5:
                xb8 xb8Var = (xb8) this.b;
                wj5 wj5Var = (wj5) this.c;
                xb8Var.removeView(wj5Var);
                if (xb8Var.H1 == wj5Var) {
                    xb8Var.H1 = null;
                    break;
                }
                break;
            case 6:
                xb8 xb8Var2 = (xb8) this.b;
                neb D = neb.D((Activity) this.c, xb8Var2.g2);
                y40 y40Var = xb8Var2.q2;
                long j = (y40Var == null || (dfbVar = (dfb) y40Var.c) == null) ? 0L : dfbVar.currentPosition;
                File f = xb8Var2.s1.f();
                e0d e0dVar = xb8Var2.s1.a;
                bbb bbbVar = new bbb();
                bbbVar.n = true;
                bbbVar.t = e0dVar.media;
                int i3 = bbbVar.a;
                bbbVar.q = gg7.w1(i3).C1(e0dVar.dialogId);
                bbbVar.r = e0dVar.id;
                bbbVar.s = e0dVar.caption;
                bbbVar.L = f;
                bbbVar.M = false;
                bbbVar.k0 = 720;
                bbbVar.l0 = 1280;
                mfc mfcVar = e0dVar.media;
                if (mfcVar instanceof fgc) {
                    bbbVar.K = false;
                    if (f != null) {
                        bbbVar.h(f.getAbsolutePath());
                    }
                } else if (mfcVar instanceof rfc) {
                    bbbVar.K = true;
                    TLRPC.Document document = mfcVar.document;
                    if (document != null && document.attributes != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 < e0dVar.media.document.attributes.size()) {
                                jvb jvbVar = e0dVar.media.document.attributes.get(i4);
                                if (jvbVar instanceof qvb) {
                                    bbbVar.k0 = jvbVar.w;
                                    bbbVar.l0 = jvbVar.h;
                                    bbbVar.i = jvbVar.duration;
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                    TLRPC.Document document2 = e0dVar.media.document;
                    if (document2 != null) {
                        String str4 = e0dVar.firstFramePath;
                        if (str4 != null) {
                            bbbVar.N = str4;
                        } else if (document2.thumbs != null) {
                            for (int i5 = 0; i5 < e0dVar.media.document.thumbs.size(); i5++) {
                                TLRPC.PhotoSize photoSize = e0dVar.media.document.thumbs.get(i5);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    bbbVar.O = sq5.B(null, photoSize.bytes);
                                } else {
                                    le4.I(i3);
                                    File M = le4.M(photoSize, null, true, true);
                                    if (M != null && M.exists()) {
                                        bbbVar.N = M.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                bbbVar.z();
                bbbVar.e(e0dVar);
                heb d = jeb.d(xb8Var2.n0);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i6 = D.c;
                if (!D.d) {
                    if (gg7.w1(i6).B2()) {
                        rzg.b(i6);
                    } else {
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (mebVar = D.n) != null && mebVar.getParent() == null) {
                            pm.x3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = bbbVar;
                        ra1.a(i6, bbbVar);
                        bbb bbbVar2 = D.O1;
                        D.S1 = (bbbVar2 == null || !bbbVar2.K) ? 0 : 1;
                        D.w0.g = false;
                        if (d != null) {
                            D.J = d;
                            D.N = d.a;
                            rectF.set(d.c);
                            D.K = d.b;
                            D.J.e();
                        } else {
                            D.N = false;
                            float M2 = pm.M(100.0f);
                            Point point = pm.q;
                            rectF.set(0.0f, M2, point.x, pm.M(100.0f) + point.y);
                            D.K = pm.M(8.0f);
                        }
                        D.r.c();
                        beb bebVar = D.l0;
                        boolean z5 = D.N;
                        bebVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        pm.i2(D.b);
                        bbb bbbVar3 = D.O1;
                        if (bbbVar3 != null) {
                            D.g1.setText(bbbVar3.C0);
                        }
                        D.K(new xcb(D, (byte) 19), j);
                        D.f1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.z0 = 0L;
                        D.A0 = "";
                    }
                }
                D.U = new ka8(xb8Var2, (byte) 12);
                D.V = new b75(xb8Var2, D, b2);
                break;
            case 7:
                ((web) ((sb8) this.b).x.u1).h(new gq8(((efb) this.c).f, 14, false));
                break;
            case 8:
                ((bf8) this.b).s((Bitmap) this.c);
                break;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                j63 j63Var = (j63) this.c;
                Drawable[] drawableArr = PhotoViewer.m9;
                lh5.V0(photoViewer.I, photoViewer.o4, j63Var, null);
                break;
            case 10:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                ah8 ah8Var = (ah8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (ah8Var.getWindow() != null) {
                    ah8Var.r0(true);
                    wu1 wu1Var = photoViewer2.n4;
                    if (wu1Var != null && (xr1Var = wu1Var.e0) != null) {
                        xr1Var.R0(false);
                        break;
                    }
                }
                break;
            case 11:
                sbf sbfVar = (sbf) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.m9;
                sbfVar.a(bitmap);
                break;
            case 12:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                nh8 nh8Var = (nh8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.m9;
                nh8Var.e.h();
                nh8Var.c.postRunnable(new uj6(b));
                photoViewer3.i0.removeView(photoViewer3.R1);
                break;
            case 13:
                tn tnVar = (tn) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.m9;
                ArrayList arrayList2 = tnVar.h;
                qn qnVar = tnVar.n;
                if (qnVar != null) {
                    arrayList2.add(qnVar);
                }
                qn qnVar2 = tnVar.r;
                if (qnVar2 != null) {
                    arrayList2.add(qnVar2);
                }
                qn qnVar3 = tnVar.s;
                if (qnVar3 != null) {
                    arrayList2.add(qnVar3);
                }
                tnVar.n = new qn(bitmap2);
                tnVar.r = null;
                tnVar.s = null;
                tnVar.t();
                break;
            case 14:
                ch8 ch8Var = (ch8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = ch8Var.c;
                ImageView imageView = photoViewer4.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                fi8 fi8Var = photoViewer4.I2;
                if (fi8Var != null) {
                    fi8Var.setOutlineProvider(null);
                    break;
                }
                break;
            case 15:
                jh8 jh8Var = (jh8) this.b;
                bof bofVar = (bof) this.c;
                if (bofVar.U() > 0 && bofVar.S() >= bofVar.U() - 590) {
                    jh8Var.a.i0.invalidate();
                    break;
                }
                break;
            case 16:
                p pVar = (p) this.b;
                nh8 nh8Var2 = (nh8) this.c;
                nh8Var2.e.h();
                nh8Var2.c.postRunnable(new uj6(b));
                try {
                    pVar.b.i0.removeView(nh8Var2);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 17:
                s sVar = (s) this.b;
                AnimatorSet animatorSet = (AnimatorSet) this.c;
                sVar.r.y7.d();
                animatorSet.start();
                break;
            case 18:
                s sVar2 = (s) this.b;
                li8 li8Var = (li8) this.c;
                sVar2.r.u4 = false;
                if (!li8Var.s) {
                    li8Var.a.t0(false, true);
                    break;
                }
                break;
            case 19:
                dh8 dh8Var = (dh8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (dh8Var.b.r4 == runnable) {
                    runnable.run();
                    break;
                }
                break;
            case 20:
                wj8 wj8Var = (wj8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (wj8Var.a == surfaceTexture && wj8Var.getSurfaceTexture() == null) {
                    wj8Var.setSurfaceTexture(surfaceTexture);
                    break;
                }
                break;
            case 21:
                ((zof) this.b).e((dpf) this.c);
                break;
            case 22:
                sn8 sn8Var = (sn8) this.b;
                pm.g((String) this.c);
                sn8Var.b(true);
                break;
            case 23:
                sn8 sn8Var2 = (sn8) this.b;
                pm.g(z77.i0(((toc) this.c).text, false));
                sn8Var2.b(true);
                break;
            case 24:
                sn8 sn8Var3 = (sn8) this.b;
                byte[] bArr = (byte[]) this.c;
                hba B = hba.B(sn8Var3.L.K1);
                z77 z77Var = sn8Var3.L;
                if (z77Var != null && (z77.r1(z77Var) instanceof hgc)) {
                    long E0 = z77.E0(z77Var.k);
                    int j1 = z77Var.j1();
                    h8e h8eVar = new h8e();
                    h8eVar.peer = B.getMessagesController().n1(E0);
                    h8eVar.msg_id = j1;
                    h8eVar.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    tq3 tq3Var = Utilities.d;
                    Objects.requireNonNull(tq3Var);
                    connectionsManager.sendRequestTyped(h8eVar, new xe2(tq3Var, z ? 1 : 0), new un8(B, (byte) 22));
                }
                sn8Var3.b(true);
                break;
            case 25:
                le9 le9Var = (le9) this.b;
                pb2 pb2Var = (pb2) this.c;
                le9Var.getClass();
                pb2Var.run();
                le9Var.a.remove(pb2Var);
                break;
            case 26:
                uo8 uo8Var = (uo8) this.b;
                TLObject tLObject = (TLObject) this.c;
                uo8Var.Q = false;
                if (tLObject instanceof mtc) {
                    mtc mtcVar = (mtc) tLObject;
                    uo8Var.d = mtcVar;
                    if (mtcVar.query_is_free) {
                        uo8Var.a(false);
                        break;
                    } else {
                        uo8Var.d();
                        uo8Var.c.j3.O(true);
                        break;
                    }
                }
                break;
            case 27:
                ((yjf) this.b).a((Bitmap) this.c);
                break;
            case 28:
                ((ur8) this.b).k((bbb) this.c);
                break;
            default:
                c27 c27Var = (c27) this.b;
                bbb bbbVar4 = (bbb) this.c;
                ur8 ur8Var = (ur8) c27Var.d;
                Bitmap bitmap3 = ur8Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (bbbVar4.M0 == ur8Var.a) {
                        bbbVar4.M0 = null;
                    }
                    ur8Var.a = null;
                    ur8Var.invalidate();
                    break;
                }
                break;
        }
    }
}
