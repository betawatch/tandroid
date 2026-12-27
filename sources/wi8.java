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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.p;
import org.telegram.ui.s;
import org.telegram.ui.v;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wi8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:368:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0673  */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ?? r5;
        String a0;
        e T;
        q51 I;
        sj8 sj8Var;
        sj8 sj8Var2;
        kvb kvbVar;
        dwb dwbVar;
        eu1 eu1Var;
        us4 us4Var;
        us4 us4Var2;
        byte b = 21;
        Object obj = null;
        byte b2 = 0;
        int i = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                p pVar = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                String str = "";
                Object parentActivity = pVar.getParentActivity();
                Object obj2 = parentActivity;
                if (parentActivity == null) {
                    obj2 = a.b;
                }
                if (obj2 == null) {
                    obj2 = LaunchActivity.N1;
                }
                if (obj2 == null) {
                    return;
                }
                pVar.e1 = true;
                pVar.j1 = 1;
                TLRPC.InputInvoice inputInvoice = pVar.f1;
                boolean z = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                boolean z2 = z && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                boolean z3 = z && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                if (!z && (sj8Var2 = pVar.d1) != null) {
                    sj8Var2.c(1);
                }
                pVar.q0();
                if (z && (sj8Var = pVar.d1) != null) {
                    sj8Var.c(pVar.j1);
                }
                long n0 = pVar.n0();
                if (n0 > 0) {
                    str = zfe.l(pVar.getMessagesController().b2(Long.valueOf(n0)));
                } else if (n0 < 0) {
                    boolean z4 = false;
                    TLRPC.Chat O0 = pVar.getMessagesController().O0(Long.valueOf(-n0));
                    r5 = z4;
                    if (O0 != null) {
                        str = O0.title;
                        r5 = z4;
                    }
                    long m0 = pVar.m0();
                    int i2 = !z ? (z2 || z3) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M0 = z ? null : qo6.M0(z3 ? 2131744545 : z2 ? 2131744553 : 2131744612, null);
                    byte b4 = 2;
                    if (z) {
                        String str2 = pVar.V0[r5];
                        String str3 = pVar.u0;
                        Object[] objArr = new Object[2];
                        objArr[r5] = str2;
                        objArr[1] = str3;
                        a0 = qo6.a0(null, null, 2131746966, objArr);
                    } else if (z3) {
                        a0 = qo6.H(',', "StarsGiveawaySentPopupInfo", (int) m0);
                    } else {
                        String str4 = z2 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo";
                        Object[] objArr2 = new Object[1];
                        objArr2[r5] = str;
                        a0 = qo6.K(str4, (int) m0, ',', objArr2);
                    }
                    SpannableStringBuilder X2 = an.X2(a0);
                    T = LaunchActivity.T();
                    if (T == null) {
                        x51 b0 = x51.b0(T);
                        if (n0 == 0 || M0 == null || z3) {
                            String str5 = M0;
                            I = str5 != null ? b0.I(i2, str5, X2) : b0.Q(i2, 36, X2);
                        } else {
                            I = b0.L(i2, M0, X2, qo6.M0(2131742998, null), new vc7(b4, n0));
                        }
                        q51 q51Var = I;
                        q51Var.s = r5;
                        q51Var.j = 5000;
                        if (messageArr[r5] != null) {
                            bc3 bc3Var = new bc3(pVar, q51Var, z2, messageArr, (byte) 4);
                            u41 u41Var = q51Var.e;
                            if (u41Var != null) {
                                u41Var.setOnClickListener(bc3Var);
                            }
                        }
                        q51Var.k(z3);
                        return;
                    }
                    return;
                }
                r5 = 0;
                long m02 = pVar.m0();
                int i22 = !z ? (z2 || z3) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                if (z) {
                }
                byte b42 = 2;
                if (z) {
                }
                SpannableStringBuilder X22 = an.X2(a0);
                T = LaunchActivity.T();
                if (T == null) {
                }
                break;
            case 1:
                p pVar2 = (p) this.b;
                ioc iocVar = (ioc) this.c;
                qhe qheVar = pVar2.h1;
                if (qheVar != null) {
                    qheVar.a(iocVar);
                }
                pVar2.R0(false);
                pVar2.D0 = true;
                pVar2.V0(true, true);
                m13 m13Var = pVar2.r;
                if (m13Var != null) {
                    m13Var.setVisibility(0);
                }
                t7 t7Var = pVar2.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar2.n.getContentView().setVisibility(4);
                }
                pVar2.getMessagesController().h4 = new wy2(pVar2, pVar2.getParentLayout(), pVar2.getParentActivity(), b);
                WebView webView = pVar2.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar2.x;
                    String str6 = iocVar.url;
                    pVar2.y = str6;
                    webView2.loadUrl(str6);
                }
                pVar2.e1 = true;
                pVar2.j1 = 3;
                sj8 sj8Var3 = pVar2.d1;
                if (sj8Var3 != null) {
                    sj8Var3.c(3);
                    return;
                }
                return;
            case 2:
                yk8 yk8Var = (yk8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                while (b2 < size) {
                    Object obj3 = arrayList.get(b2);
                    kq7 messagesController = yk8Var.getMessagesController();
                    messagesController.D4++;
                    messagesController.E4++;
                    yk8Var.getConnectionsManager().sendRequest((zuc) obj3, new ok7(messagesController, (byte) 27));
                    b2++;
                }
                return;
            case 3:
                fn8 fn8Var = (fn8) this.b;
                ns5 ns5Var = (ns5) this.c;
                fn8Var.removeView(ns5Var);
                if (fn8Var.H1 == ns5Var) {
                    fn8Var.H1 = null;
                    return;
                }
                return;
            case 4:
                fn8 fn8Var2 = (fn8) this.b;
                lvb D = lvb.D((Activity) this.c, fn8Var2.g2);
                s50 s50Var = fn8Var2.q2;
                long j = (s50Var == null || (dwbVar = (dwb) s50Var.c) == null) ? 0L : dwbVar.currentPosition;
                File f = fn8Var2.s1.f();
                TL_stories.StoryItem storyItem = fn8Var2.s1.a;
                urb urbVar = new urb();
                urbVar.n = true;
                urbVar.t = storyItem.media;
                int i3 = urbVar.a;
                urbVar.q = kq7.w1(i3).C1(storyItem.dialogId);
                urbVar.r = storyItem.id;
                urbVar.s = storyItem.caption;
                urbVar.L = f;
                urbVar.M = false;
                urbVar.k0 = 720;
                urbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    urbVar.K = false;
                    if (f != null) {
                        urbVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    urbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i4);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    urbVar.k0 = documentAttribute.w;
                                    urbVar.l0 = documentAttribute.h;
                                    urbVar.i = documentAttribute.duration;
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                    TLRPC.Document document2 = storyItem.media.document;
                    if (document2 != null) {
                        String str7 = storyItem.firstFramePath;
                        if (str7 != null) {
                            urbVar.N = str7;
                        } else if (document2.thumbs != null) {
                            for (int i5 = 0; i5 < storyItem.media.document.thumbs.size(); i5++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i5);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    urbVar.O = nz5.B(null, photoSize.bytes);
                                } else {
                                    hk4.I(i3);
                                    File M = hk4.M(photoSize, null, true, true);
                                    if (M != null && M.exists()) {
                                        urbVar.N = M.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                urbVar.z();
                urbVar.e(storyItem);
                fvb d = hvb.d(fn8Var2.n0);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i6 = D.c;
                if (!D.d) {
                    if (kq7.w1(i6).B2()) {
                        i5.b(i6);
                    } else {
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (kvbVar = D.n) != null && kvbVar.getParent() == null) {
                            an.x3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = urbVar;
                        rtb.a(i6, urbVar);
                        urb urbVar2 = D.O1;
                        D.S1 = (urbVar2 == null || !urbVar2.K) ? 0 : 1;
                        D.w0.g = false;
                        if (d != null) {
                            D.J = d;
                            D.N = d.a;
                            rectF.set(d.c);
                            D.K = d.b;
                            D.J.e();
                        } else {
                            D.N = false;
                            float M2 = an.M(100.0f);
                            Point point = an.q;
                            rectF.set(0.0f, M2, point.x, an.M(100.0f) + point.y);
                            D.K = an.M(8.0f);
                        }
                        D.r.c();
                        zub zubVar = D.l0;
                        boolean z5 = D.N;
                        zubVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        an.i2(D.b);
                        urb urbVar3 = D.O1;
                        if (urbVar3 != null) {
                            D.g1.setText(urbVar3.C0);
                        }
                        D.K(new utb(D, (byte) 19), j);
                        D.f1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.z0 = 0L;
                        D.A0 = "";
                    }
                }
                D.U = new ml8(fn8Var2, (byte) 12);
                D.V = new zd5(fn8Var2, D, b3);
                return;
            case 5:
                ((vvb) ((an8) this.b).x.u1).h(new w19(((ewb) this.c).f, 14, false));
                return;
            case 6:
                ((nq8) this.b).s((Bitmap) this.c);
                return;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                ua3 ua3Var = (ua3) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                zp5.V0(photoViewer.I, photoViewer.o4, ua3Var, null);
                return;
            case 8:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                ms8 ms8Var = (ms8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (ms8Var.getWindow() != null) {
                    ms8Var.s0(true);
                    rx1 rx1Var = photoViewer2.n4;
                    if (rx1Var == null || (eu1Var = rx1Var.e0) == null) {
                        return;
                    }
                    eu1Var.Q0(false);
                    return;
                }
                return;
            case 9:
                b9e b9eVar = (b9e) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.i9;
                b9eVar.a(bitmap);
                return;
            case 10:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                at8 at8Var = (at8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                at8Var.e.h();
                at8Var.c.postRunnable(new xt3((byte) 29));
                photoViewer3.i0.removeView(photoViewer3.R1);
                return;
            case 11:
                fo foVar = (fo) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                ArrayList arrayList2 = foVar.h;
                bo boVar = foVar.n;
                if (boVar != null) {
                    arrayList2.add(boVar);
                }
                bo boVar2 = foVar.r;
                if (boVar2 != null) {
                    arrayList2.add(boVar2);
                }
                bo boVar3 = foVar.s;
                if (boVar3 != null) {
                    arrayList2.add(boVar3);
                }
                foVar.n = new bo(bitmap2);
                foVar.r = null;
                foVar.s = null;
                foVar.t();
                return;
            case 12:
                os8 os8Var = (os8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = os8Var.c;
                ImageView imageView = photoViewer4.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                tt8 tt8Var = photoViewer4.I2;
                if (tt8Var != null) {
                    tt8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 13:
                ws8 ws8Var = (ws8) this.b;
                rle rleVar = (rle) this.c;
                if (rleVar.U() <= 0 || rleVar.S() < rleVar.U() - 590) {
                    return;
                }
                ws8Var.a.i0.invalidate();
                return;
            case 14:
                s sVar = (s) this.b;
                at8 at8Var2 = (at8) this.c;
                at8Var2.e.h();
                at8Var2.c.postRunnable(new xt3((byte) 29));
                try {
                    sVar.b.i0.removeView(at8Var2);
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 15:
                v vVar = (v) this.b;
                AnimatorSet animatorSet = (AnimatorSet) this.c;
                vVar.r.u7.d();
                animatorSet.start();
                return;
            case 16:
                v vVar2 = (v) this.b;
                zt8 zt8Var = (zt8) this.c;
                vVar2.r.u4 = false;
                if (zt8Var.s) {
                    return;
                }
                zt8Var.a.u0(false, true);
                return;
            case 17:
                ps8 ps8Var = (ps8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (ps8Var.b.r4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                iv8 iv8Var = (iv8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (iv8Var.a == surfaceTexture && iv8Var.getSurfaceTexture() == null) {
                    iv8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 19:
                ((nme) this.b).b((rme) this.c);
                return;
            case 20:
                fz8 fz8Var = (fz8) this.b;
                an.g((String) this.c);
                fz8Var.b(true);
                return;
            case 21:
                fz8 fz8Var2 = (fz8) this.b;
                an.g(vh7.i0(((TLRPC.PollAnswer) this.c).text, false));
                fz8Var2.b(true);
                return;
            case 22:
                fz8 fz8Var3 = (fz8) this.b;
                byte[] bArr = (byte[]) this.c;
                wpa B = wpa.B(fz8Var3.L.K1);
                vh7 vh7Var = fz8Var3.L;
                if (vh7Var != null && (vh7.q1(vh7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long E0 = vh7.E0(vh7Var.k);
                    int i1 = vh7Var.i1();
                    j4d j4dVar = new j4d();
                    j4dVar.peer = B.getMessagesController().n1(E0);
                    j4dVar.msg_id = i1;
                    j4dVar.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    jv3 jv3Var = Utilities.d;
                    Objects.requireNonNull(jv3Var);
                    connectionsManager.sendRequestTyped(j4dVar, new ui2(jv3Var, b2), new hz8(B, (byte) 22));
                }
                fz8Var3.b(true);
                return;
            case 23:
                e09 e09Var = (e09) this.b;
                ef2 ef2Var = (ef2) this.c;
                e09Var.getClass();
                ef2Var.run();
                e09Var.a.remove(ef2Var);
                return;
            case 24:
                k09 k09Var = (k09) this.b;
                TLObject tLObject = (TLObject) this.c;
                k09Var.Q = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    k09Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        k09Var.a(false);
                        return;
                    } else {
                        k09Var.d();
                        k09Var.c.j3.O(true);
                        return;
                    }
                }
                return;
            case 25:
                ((qhe) this.b).a((Bitmap) this.c);
                return;
            case 26:
                ((n39) this.b).k((urb) this.c);
                return;
            case 27:
                sh8 sh8Var = (sh8) this.b;
                urb urbVar4 = (urb) this.c;
                n39 n39Var = (n39) sh8Var.d;
                Bitmap bitmap3 = n39Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (urbVar4.M0 == n39Var.a) {
                        urbVar4.M0 = null;
                    }
                    n39Var.a = null;
                    n39Var.invalidate();
                    return;
                }
                return;
            case 28:
                x39 x39Var = (x39) this.b;
                v39 v39Var = (v39) this.c;
                synchronized (x39Var.a) {
                    if (x39Var.f) {
                        return;
                    }
                    ArrayList arrayList3 = (ArrayList) x39Var.d.get(v39Var);
                    if (arrayList3 != null) {
                        int size2 = arrayList3.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj4 = arrayList3.get(i7);
                            i7++;
                            if (((w39) obj4).a != null) {
                                t39 t39Var = (t39) x39Var.c.get(v39Var);
                                if (t39Var != null) {
                                    us4Var2 = t39Var.a;
                                } else {
                                    if (x39Var.a()) {
                                        try {
                                            gf6 d2 = x39Var.h.a.d(v39Var.a, v39Var.b);
                                            d2.b();
                                            us4Var = new us4(d2, obj, b);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                mk4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            us4Var = new us4(obj, e2, b);
                                        }
                                        synchronized (x39Var.a) {
                                            if (x39Var.f) {
                                                return;
                                            }
                                            if (t39Var == null && ((Throwable) us4Var.c) == null) {
                                                x39Var.d(v39Var, us4Var);
                                            }
                                            ArrayList arrayList4 = (ArrayList) x39Var.d.remove(v39Var);
                                            if (arrayList4 != null) {
                                                int size3 = arrayList4.size();
                                                while (i < size3) {
                                                    Object obj5 = arrayList4.get(i);
                                                    i++;
                                                    w39 w39Var = (w39) obj5;
                                                    try {
                                                        u39 u39Var = w39Var.a;
                                                        w39Var.a = null;
                                                        if (u39Var != null) {
                                                            u39Var.i(us4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e3) {
                                                        try {
                                                            mk4.g(e3, true);
                                                        } catch (LinkageError | RuntimeException unused2) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    us4Var2 = new us4(obj, x39Var.n, b);
                                }
                                us4Var = us4Var2;
                                synchronized (x39Var.a) {
                                }
                            }
                        }
                    }
                    x39Var.d.remove(v39Var);
                    return;
                }
            default:
                ((PrivacyControlActivity) this.b).Q0((TLObject) this.c);
                return;
        }
    }
}
