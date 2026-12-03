// default package

import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class v59 implements sk9, sk2, gp4, d29, me6, ayb, e4a, gd2, c67, b1a, w5d, xcd, gdd, cf9, qkd, yb6, OnCompleteListener {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ v59(gw8 gw8Var) {
        this.a = (byte) 0;
        this.b = (oqd) gw8Var.b;
    }

    @Override // gd2
    public final boolean A1(pm pmVar) {
        return false;
    }

    @Override // c67
    public final boolean B(e67 e67Var, MenuItem menuItem) {
        return false;
    }

    @Override // sk9
    public final void B1() {
        sn9 sn9Var = ((hl9) this.b).T;
        if (sn9Var != null) {
            xn9 xn9Var = sn9Var.a;
            lm9 lm9Var = xn9Var.R3;
            if (lm9Var != null) {
                lm9Var.g();
            }
            xn9Var.p3.onContentChanged();
        }
    }

    @Override // b1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // b1a
    public final bm6 D0() {
        return null;
    }

    @Override // sk2
    public final void D1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // gd2
    public final boolean E(md2 md2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // sk9
    public final zrb E0() {
        sn9 sn9Var = ((hl9) this.b).T;
        if (sn9Var == null) {
            return null;
        }
        return sn9Var.a.getTextSelectionHelper();
    }

    @Override // gd2
    public final boolean G0(md2 md2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // gd2
    public final void H(md2 md2Var, int i, float f, float f2, boolean z) {
        pwb pwbVar = (pwb) this.b;
        jcb jcbVar = pwbVar.E;
        if (pwbVar.a()) {
            pwbVar.y = 0;
            md2Var.invalidate();
            pl.r(jcbVar);
            pl.f3(jcbVar, 5000L);
        }
    }

    @Override // xcd
    public final void H1() {
        zcd zcdVar = (zcd) this.b;
        Iterator it = ((ws) zcdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((o35) it.next()).c();
        }
        zcdVar.o.G = Collections.EMPTY_SET;
    }

    @Override // sk2
    public final void I(float f, float f2) {
        rq9 rq9Var;
        gd2 gd2Var;
        switch (this.a) {
            case 5:
                pp9 pp9Var = (pp9) this.b;
                op9 op9Var = pp9Var.d0;
                if (op9Var != null && (gd2Var = (rq9Var = pp9Var.a).F) != null) {
                    gd2Var.I0(rq9Var.E, op9Var.c);
                    break;
                }
                break;
            default:
                Runnable runnable = ((fgc) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // gd2
    public final ij8 J1() {
        return null;
    }

    @Override // gd2
    public final boolean K() {
        return false;
    }

    @Override // sk9
    public final void L0(CharSequence charSequence) {
        sn9 sn9Var = ((hl9) this.b).T;
        if (sn9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        sn9Var.a.B4(charSequence.toString());
    }

    @Override // gd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // gd2
    public final boolean M() {
        return false;
    }

    @Override // gd2
    public final String M0(md2 md2Var) {
        return null;
    }

    @Override // gd2
    public final int N() {
        return 0;
    }

    @Override // w5d
    public final String[] O0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // gd2
    public final int P(md2 md2Var) {
        return 0;
    }

    @Override // gd2
    public final boolean P0(md2 md2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // c67
    public final void Q1(e67 e67Var) {
        Toolbar toolbar = (Toolbar) this.b;
        b9 b9Var = toolbar.a.K;
        if (b9Var == null || !b9Var.h()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
            while (it.hasNext()) {
                ((ws4) it.next()).a.t();
            }
        }
    }

    @Override // yb6
    public final void R(Object obj) {
        xb6 xb6Var;
        ey eyVar = ((nxd) this.b).b;
        synchronized (eyVar) {
            eyVar.b = false;
            xb6Var = ((zb6) eyVar.c).b;
        }
        if (xb6Var != null) {
            ((jd4) eyVar.d).c(xb6Var, 2441);
        }
    }

    @Override // me6
    public final void R0(pe6 pe6Var, long j, long j2, int i) {
        switch (this.a) {
            case 11:
                break;
            default:
                i38 i38Var = (i38) pe6Var;
                e8b e8bVar = (e8b) this.b;
                if (e8bVar.j) {
                    ke6 a = e8b.a(i38Var, j, j2);
                    xp xpVar = e8bVar.f;
                    xpVar.getClass();
                    xpVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // gd2
    public final boolean R1(u87 u87Var) {
        return true;
    }

    @Override // gd2
    public final lw1 S() {
        return null;
    }

    @Override // sk9
    public final yrb S0() {
        return (hl9) this.b;
    }

    @Override // sk2
    public final boolean V0(float f, float f2) {
        switch (this.a) {
            case 5:
                pp9 pp9Var = (pp9) this.b;
                op9 j0 = pp9Var.j0(f, f2);
                if (j0 == null || j0.b) {
                    j0 = null;
                }
                pp9Var.d0 = j0;
                return j0 != null;
            default:
                int M = pl.M(9.0f);
                RectF rectF = ((fgc) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override // gd2
    public final boolean V1(md2 md2Var, TLRPC.User user) {
        return false;
    }

    @Override // sk2
    public final boolean W0(View view, float f, float f2) {
        switch (this.a) {
            case 5:
                pp9 pp9Var = (pp9) this.b;
                if (pp9Var.d0 != null) {
                    op9 j0 = pp9Var.j0(f, f2);
                    op9 op9Var = pp9Var.d0;
                    if (j0 == op9Var) {
                        rq9 rq9Var = pp9Var.a;
                        gd2 gd2Var = rq9Var.F;
                        if (gd2Var != null) {
                            gd2Var.l0(rq9Var.E, op9Var.c);
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    @Override // gd2
    public final boolean W1(md2 md2Var) {
        return false;
    }

    @Override // ayb
    public final void X(boolean z, float f) {
        ((aab) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // sk9
    public final kl0 Y0() {
        return ((hl9) this.b).a;
    }

    @Override // sk2
    public final boolean Y1() {
        switch (this.a) {
            case 5:
                return true;
            default:
                return false;
        }
    }

    @Override // gd2
    public final boolean Z() {
        return false;
    }

    @Override // xcd
    public final void a() {
        zcd zcdVar = (zcd) this.b;
        ReentrantLock reentrantLock = zcdVar.a;
        reentrantLock.lock();
        try {
            zcdVar.m = new rcd(zcdVar, zcdVar.j, zcdVar.k, zcdVar.d, zcdVar.l, reentrantLock, zcdVar.c);
            zcdVar.m.H1();
            zcdVar.b.signalAll();
        } finally {
            zcdVar.a.unlock();
        }
    }

    @Override // gd2
    public final CharacterStyle a0(md2 md2Var) {
        return null;
    }

    @Override // b1a
    public final bm6 a1() {
        return null;
    }

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        byte b2 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 25:
                v68 v68Var = (v68) obj3;
                ehd ehdVar = (ehd) obj;
                Bundle B = ehdVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                vgd vgdVar = new vgd((TaskCompletionSource) obj2, b2);
                try {
                    dof dofVar = (dof) ehdVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = jsd.a;
                    obtain.writeInt(1);
                    v68Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(vgdVar);
                    try {
                        dofVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    vgdVar.R(Status.h, null);
                    return;
                }
            default:
                hef hefVar = (hef) ((azd) obj).k();
                qvd qvdVar = new qvd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = hefVar.R();
                int i2 = asd.a;
                R.writeInt(1);
                ((ph6) obj3).writeToParcel(R, 0);
                asd.c(R, qvdVar);
                R.writeString(null);
                hefVar.V(R, 63);
                return;
        }
    }

    @Override // gd2
    public final boolean b() {
        return ((pwb) this.b).a();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // qkd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(String str, long j, int i, bkd bkdVar, long j2, long j3) {
        int i2;
        Iterator it;
        yod yodVar = (yod) this.b;
        try {
            i2 = i;
            try {
                yodVar.a(new hod(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                ki6 ki6Var = ff9.k;
                Log.e(ki6Var.a, ki6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = yodVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = yodVar.q.i.iterator();
        while (it.hasNext()) {
            ((ef9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // xcd
    public final ih0 c(ih0 ih0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // gd2
    public final boolean c0() {
        return ((pwb) this.b).a();
    }

    @Override // me6
    public final ne6 c2(pe6 pe6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 11:
                ((f83) this.b).a.y(iOException);
                return p17.y;
            default:
                i38 i38Var = (i38) pe6Var;
                ne6 ne6Var = p17.y;
                e8b e8bVar = (e8b) this.b;
                if (e8bVar.j) {
                    int i2 = iOException instanceof jm5 ? ((jm5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        p17 p17Var = e8bVar.i;
                        p17Var.getClass();
                        p17Var.h0(null);
                        tmb tmbVar = e8bVar.h;
                        tmbVar.getClass();
                        tmbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) i38Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    amd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            c8b c8bVar = e8bVar.g;
                            if (c8bVar != null) {
                                long j4 = c8bVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b = 1;
                    if (j3 != -9223372036854775807L) {
                        tmb tmbVar2 = e8bVar.h;
                        tmbVar2.getClass();
                        tmbVar2.a.postDelayed(new d8b(e8bVar, b), j3);
                    } else {
                        z = true;
                    }
                    e8bVar.c.e(new r88(this, iOException, z));
                    ke6 a = e8b.a(i38Var, j, j2);
                    xp xpVar = e8bVar.f;
                    xpVar.getClass();
                    xpVar.s(a, 8, iOException, z);
                }
                return ne6Var;
        }
    }

    @Override // w5d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) oz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // sk9
    public final boolean d1() {
        sn9 sn9Var = ((hl9) this.b).T;
        return sn9Var != null && sn9Var.a.c5();
    }

    @Override // sk9, ml9
    public final void e(nl9 nl9Var) {
        sn9 sn9Var = ((hl9) this.b).T;
        if (sn9Var != null) {
            xn9 xn9Var = sn9Var.a;
            xn9Var.p4(nl9Var);
            xn9Var.p3.g(nl9Var, true);
        }
    }

    @Override // sk2
    public final boolean e0() {
        byte b = this.a;
        return true;
    }

    @Override // gdd
    public final void f(su2 su2Var) {
        sed sedVar = (sed) this.b;
        ReentrantLock reentrantLock = sedVar.o;
        reentrantLock.lock();
        try {
            sedVar.l = su2Var;
            sedVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // me6
    public final void f0(pe6 pe6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 11:
                f83 f83Var = (f83) this.b;
                synchronized (pod.b) {
                    z = pod.c;
                }
                if (z) {
                    f83Var.a();
                    return;
                } else {
                    f83Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                i38 i38Var = (i38) pe6Var;
                if (((e8b) this.b).j) {
                    c8b c8bVar = (c8b) i38Var.f;
                    c8bVar.getClass();
                    e8b e8bVar = (e8b) this.b;
                    e8bVar.g = c8bVar;
                    e8bVar.c.e(new p2b((Object) this, (Object) c8bVar, (byte) 4));
                    e8b e8bVar2 = (e8b) this.b;
                    Uri uri = e8bVar2.d;
                    uri.getClass();
                    Uri uri2 = c8bVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || z8f.a(uri3)[0] == -1) ? z8f.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    e8bVar2.d = uri;
                    long j3 = c8bVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    tmb tmbVar = ((e8b) this.b).h;
                    tmbVar.getClass();
                    tmbVar.a.postDelayed(new d8b((e8b) this.b, b), j3);
                    ke6 a = e8b.a(i38Var, j, j2);
                    xp xpVar = ((e8b) this.b).f;
                    xpVar.getClass();
                    xpVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // sk9
    public final void f2() {
        sn9 sn9Var = ((hl9) this.b).T;
        if (sn9Var != null) {
            sn9Var.a.d4();
        }
    }

    @Override // gd2
    public final boolean g() {
        return true;
    }

    @Override // gdd
    public final void g1(Bundle bundle) {
        sed sedVar = (sed) this.b;
        ReentrantLock reentrantLock = sedVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = sedVar.k;
            if (bundle2 == null) {
                sedVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            sedVar.l = su2.f;
            sedVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // e29
    public final Object get() {
        return new cfa((mfa) ((d29) this.b).get());
    }

    @Override // e4a
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((hub) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // sk2
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // w5d
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) oz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // sk2
    public final void i(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // e4a
    public final int i0() {
        return ((hub) this.b).b;
    }

    @Override // gd2
    public final boolean i1() {
        return false;
    }

    @Override // gd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // gd2
    public final /* synthetic */ boolean j1(u87 u87Var) {
        return dq1.a(u87Var);
    }

    @Override // gd2
    public final boolean j2(md2 md2Var, u87 u87Var) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // gp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(hp4 hp4Var, xy2 xy2Var) {
        g2 g2Var;
        int i;
        qx9 qx9Var;
        if (xy2Var instanceof g2) {
            g2Var = (g2) xy2Var;
            int i2 = g2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                g2Var.d = i2 - TLObject.FLAG_31;
                Object obj = g2Var.b;
                i = g2Var.d;
                gfc gfcVar = gfc.a;
                if (i != 0) {
                    j4f.b(obj);
                    qx9 qx9Var2 = new qx9(hp4Var, g2Var.getContext());
                    try {
                        g2Var.a = qx9Var2;
                        g2Var.d = 1;
                        try {
                            Object invoke = ((bv4) this.b).invoke(qx9Var2, g2Var);
                            tz2 tz2Var = tz2.a;
                            if (invoke != tz2Var) {
                                invoke = gfcVar;
                            }
                            if (invoke == tz2Var) {
                                return tz2Var;
                            }
                            qx9Var = qx9Var2;
                        } catch (Throwable th) {
                            th = th;
                            qx9Var = qx9Var2;
                            qx9Var.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qx9Var = g2Var.a;
                    try {
                        j4f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        qx9Var.releaseIntercepted();
                        throw th;
                    }
                }
                qx9Var.releaseIntercepted();
                return gfcVar;
            }
        }
        g2Var = new g2(this, xy2Var);
        Object obj2 = g2Var.b;
        i = g2Var.d;
        gfc gfcVar2 = gfc.a;
        if (i != 0) {
        }
        qx9Var.releaseIntercepted();
        return gfcVar2;
    }

    @Override // gd2
    public final boolean k0(md2 md2Var, boolean z) {
        return false;
    }

    @Override // gd2
    public final boolean k1(md2 md2Var, int i) {
        return i == ((pwb) this.b).y;
    }

    @Override // gd2
    public final asb l2() {
        return null;
    }

    @Override // sk2
    public final void m(float f, float f2) {
        switch (this.a) {
            case 5:
                pp9 pp9Var = (pp9) this.b;
                op9 j0 = pp9Var.j0(f, f2);
                op9 op9Var = pp9Var.d0;
                if (j0 != op9Var) {
                    op9Var = null;
                }
                pp9Var.m0(op9Var);
                break;
        }
    }

    @Override // xcd
    public final boolean m1() {
        return true;
    }

    @Override // e4a
    public final void n(boolean z, float f) {
        ((hub) this.b).e.C0(Math.round((r0.b * f) + 0.0f), false);
    }

    public final int n2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        vx4 vx4Var = (vx4) this.b;
        if (iArr.length == 0) {
            zf8.d();
            return 0;
        }
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            iArr2 = iArr;
        } else {
            int i4 = 1;
            while (i4 < length && iArr[i4] == 0) {
                i4++;
            }
            if (i4 == length) {
                iArr2 = new int[]{0};
            } else {
                int i5 = length - i4;
                int[] iArr4 = new int[i5];
                System.arraycopy(iArr, i4, iArr4, 0, i5);
                iArr2 = iArr4;
            }
        }
        int[] iArr5 = new int[i];
        int i6 = 0;
        boolean z = true;
        while (i6 < i) {
            int i7 = vx4Var.a[(vx4Var.g ? 1 : 0) + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                if (i7 == 1) {
                    i2 = 0;
                    for (int i8 : iArr2) {
                        vx4 vx4Var2 = vx4.h;
                        i2 ^= i8;
                    }
                } else {
                    i2 = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i9 = 1; i9 < length2; i9++) {
                        i2 = vx4Var.c(i7, i2) ^ iArr2[i9];
                    }
                }
                i3 = i2;
            }
            iArr5[(i - 1) - i6] = i3;
            if (i3 != 0) {
                z = false;
            }
            i6++;
            z = z;
        }
        if (z) {
            return 0;
        }
        wx4 wx4Var = new wx4(vx4Var, iArr5);
        wx4 a = vx4Var.a(i, 1);
        wx4 wx4Var2 = vx4Var.c;
        if (a.d() >= wx4Var.d()) {
            a = wx4Var;
            wx4Var = a;
        }
        wx4 wx4Var3 = vx4Var.d;
        wx4 wx4Var4 = a;
        wx4 wx4Var5 = wx4Var;
        wx4 wx4Var6 = wx4Var4;
        wx4 wx4Var7 = wx4Var2;
        while ((wx4Var6.d() << 1) >= i) {
            if (wx4Var6.e()) {
                throw new vd9("r_{i-1} was zero");
            }
            int b = vx4Var.b(wx4Var6.c(wx4Var6.d()));
            wx4 wx4Var8 = wx4Var2;
            while (wx4Var5.d() >= wx4Var6.d() && !wx4Var5.e()) {
                int d = wx4Var5.d() - wx4Var6.d();
                int c = vx4Var.c(wx4Var5.c(wx4Var5.d()), b);
                wx4Var8 = wx4Var8.a(vx4Var.a(d, c));
                wx4Var5 = wx4Var5.a(wx4Var6.h(d, c));
            }
            wx4 a2 = wx4Var8.g(wx4Var3).a(wx4Var7);
            if (wx4Var5.d() >= wx4Var6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + wx4Var5 + ", rLast: " + wx4Var6);
            }
            wx4 wx4Var9 = wx4Var5;
            wx4Var5 = wx4Var6;
            wx4Var6 = wx4Var9;
            wx4Var7 = wx4Var3;
            wx4Var3 = a2;
        }
        int c2 = wx4Var3.c(0);
        if (c2 == 0) {
            throw new vd9("sigmaTilde(0) was zero");
        }
        int b2 = vx4Var.b(c2);
        wx4[] wx4VarArr = {wx4Var3.f(b2), wx4Var6.f(b2)};
        wx4 wx4Var10 = wx4VarArr[0];
        wx4 wx4Var11 = wx4VarArr[1];
        int d2 = wx4Var10.d();
        if (d2 == 1) {
            iArr3 = new int[]{wx4Var10.c(1)};
        } else {
            int[] iArr6 = new int[d2];
            int i10 = 0;
            for (int i11 = 1; i11 < vx4Var.e && i10 < d2; i11++) {
                if (wx4Var10.b(i11) == 0) {
                    iArr6[i10] = vx4Var.b(i11);
                    i10++;
                }
            }
            if (i10 != d2) {
                throw new vd9("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int b3 = vx4Var.b(iArr3[i12]);
            int i13 = 1;
            for (int i14 = 0; i14 < length3; i14++) {
                if (i12 != i14) {
                    int c3 = vx4Var.c(iArr3[i14], b3);
                    i13 = vx4Var.c(i13, (c3 & 1) == 0 ? c3 | 1 : c3 & (-2));
                }
            }
            int c4 = vx4Var.c(wx4Var11.b(b3), vx4Var.b(i13));
            iArr7[i12] = c4;
            if (vx4Var.g) {
                iArr7[i12] = vx4Var.c(c4, b3);
            }
        }
        for (int i15 = 0; i15 < iArr3.length; i15++) {
            int length4 = iArr.length - 1;
            int i16 = iArr3[i15];
            if (i16 == 0) {
                zf8.d();
                return 0;
            }
            int i17 = length4 - vx4Var.b[i16];
            if (i17 < 0) {
                throw new vd9("Bad error location");
            }
            iArr[i17] = iArr[i17] ^ iArr7[i15];
        }
        return iArr3.length;
    }

    @Override // b1a
    public final void o(int i) {
        s0d s0dVar = (s0d) this.b;
        if (s0dVar.r || i != s0dVar.K) {
            return;
        }
        s0dVar.j0(s0dVar.O.getText().toString().trim());
    }

    @Override // gd2
    public final boolean o0(md2 md2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sk9
    public final void o1(int i, int i2) {
        lm9 lm9Var;
        sn9 sn9Var = ((hl9) this.b).T;
        if (sn9Var == null || (lm9Var = sn9Var.a.R3) == null) {
            return;
        }
        lm9Var.f(i, i2);
    }

    public final void o2(ha haVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = haVar.a;
        if (b == 1) {
            recyclerView.y.U(recyclerView, haVar.b, haVar.d);
            return;
        }
        if (b == 2) {
            recyclerView.y.X(recyclerView, haVar.b, haVar.d);
        } else if (b == 4) {
            recyclerView.y.Z(recyclerView, haVar.b, haVar.d, haVar.c);
        } else {
            if (b != 8) {
                return;
            }
            recyclerView.y.W(recyclerView, haVar.b, haVar.d);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final /* synthetic */ void onComplete(Task task) {
        ((CountDownLatch) this.b).countDown();
    }

    @Override // sk2
    public final void p0() {
        switch (this.a) {
            case 5:
                pp9 pp9Var = (pp9) this.b;
                pp9Var.m0(pp9Var.d0);
                break;
            default:
                ((fgc) this.b).h.c(true);
                break;
        }
    }

    public final void p2(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < U; i6++) {
            View T = recyclerView.e.T(i6);
            pd9 V = RecyclerView.V(T);
            if (V != null && !V.r() && (i4 = V.c) >= i && i4 < i5) {
                V.a(2);
                if (obj == null) {
                    V.a(1024);
                } else if ((V.l & 1024) == 0) {
                    if (V.m == null) {
                        ArrayList arrayList = new ArrayList();
                        V.m = arrayList;
                        V.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    V.m.add(obj);
                }
                ((bd9) T.getLayoutParams()).c = true;
            }
        }
        ej2 ej2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) ej2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            pd9 pd9Var = (pd9) arrayList2.get(size);
            if (pd9Var != null && (i3 = pd9Var.c) >= i && i3 < i5) {
                pd9Var.a(2);
                ej2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override // sk9
    public final void q() {
        hl9 hl9Var = (hl9) this.b;
        sn9 sn9Var = hl9Var.T;
        if (sn9Var != null) {
            sn9Var.a.a4(hl9Var.a);
        }
    }

    @Override // gd2
    public final void q1(md2 md2Var, int i) {
        pwb pwbVar = (pwb) this.b;
        jcb jcbVar = pwbVar.E;
        if (pwbVar.a()) {
            pwbVar.y = 2;
            md2Var.invalidate();
            pl.r(jcbVar);
            pl.f3(jcbVar, 5000L);
        }
    }

    public final void q2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        for (int i3 = 0; i3 < U; i3++) {
            pd9 V = RecyclerView.V(recyclerView.e.T(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            pd9 pd9Var = (pd9) arrayList.get(i4);
            if (pd9Var != null && pd9Var.c >= i) {
                pd9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    public final void r2(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < U; i11++) {
            pd9 V = RecyclerView.V(recyclerView.e.T(i11));
            if (V != null && (i9 = V.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    V.n(i2 - i, false);
                } else {
                    V.n(i5, false);
                }
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            pd9 pd9Var = (pd9) arrayList.get(i12);
            if (pd9Var != null && (i8 = pd9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    pd9Var.n(i2 - i, false);
                } else {
                    pd9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // sk2
    public final void s(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // gd2
    public final boolean s0(md2 md2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // qkd
    public final void t0(String str, long j, long j2, long j3) {
        yod yodVar = (yod) this.b;
        try {
            yodVar.a(new hod(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            ki6 ki6Var = ff9.k;
            Log.e(ki6Var.a, ki6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = yodVar.q.i.iterator();
        while (it.hasNext()) {
            ((ef9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // gd2
    public final void t1(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
        pwb pwbVar = (pwb) this.b;
        jcb jcbVar = pwbVar.E;
        if (pwbVar.a()) {
            pwbVar.y = 2;
            pl.r(jcbVar);
            pl.f3(jcbVar, 5000L);
        }
    }

    @Override // gd2
    public final String u(long j) {
        return null;
    }

    @Override // gd2
    public final void u1(md2 md2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(md2Var.getContext(), str);
    }

    @Override // me6
    public final void w(pe6 pe6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 11:
                break;
            default:
                i38 i38Var = (i38) pe6Var;
                e8b e8bVar = (e8b) this.b;
                if (e8bVar.j) {
                    ke6 a = e8b.a(i38Var, j, j2);
                    xp xpVar = e8bVar.f;
                    xpVar.getClass();
                    xpVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // gd2
    public final boolean w0(md2 md2Var) {
        return false;
    }

    @Override // gd2
    public final boolean w1() {
        return false;
    }

    @Override // sk2
    public final void x0() {
        switch (this.a) {
            case 5:
                pp9 pp9Var = (pp9) this.b;
                pp9Var.m0(null);
                pp9Var.d0 = null;
                break;
            default:
                ((fgc) this.b).h.c(false);
                break;
        }
    }

    @Override // gd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // gdd
    public final void z0(int i) {
        su2 su2Var;
        sed sedVar = (sed) this.b;
        ReentrantLock reentrantLock = sedVar.o;
        reentrantLock.lock();
        try {
            if (sedVar.n || (su2Var = sedVar.m) == null || !su2Var.c()) {
                sedVar.n = false;
                sedVar.b.z0(i);
                sedVar.m = null;
                sedVar.l = null;
            } else {
                sedVar.n = true;
                sedVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public /* synthetic */ v59(byte b) {
        this.a = b;
    }

    public /* synthetic */ v59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gd2
    public final void Q0() {
    }

    @Override // ayb
    public final void S1() {
    }

    @Override // ayb
    public final void V() {
    }

    @Override // gd2
    public final void d() {
    }

    @Override // gd2
    public final void d2() {
    }

    @Override // gd2
    public final void h() {
    }

    @Override // gd2
    public final void k2() {
    }

    @Override // gd2
    public final void r() {
    }

    @Override // gd2
    public final void r0() {
    }

    @Override // e4a
    public final void x() {
    }

    @Override // gd2
    public final void z1() {
    }

    @Override // gd2
    public final void A(md2 md2Var) {
    }

    @Override // gd2
    public final void C0(md2 md2Var) {
    }

    @Override // ayb
    public final void E1(float f) {
    }

    @Override // xcd
    public final void F0(int i) {
    }

    @Override // gd2
    public final void G(md2 md2Var) {
    }

    @Override // gd2
    public final void G1(md2 md2Var) {
    }

    @Override // ayb
    public final void H0(float f) {
    }

    @Override // gd2
    public final void I1(md2 md2Var) {
    }

    @Override // xcd
    public final void J(Bundle bundle) {
    }

    @Override // gd2
    public final void J0(md2 md2Var) {
    }

    @Override // gd2
    public final void N0(md2 md2Var) {
    }

    @Override // gd2
    public final void N1(md2 md2Var) {
    }

    @Override // gd2
    public final void O(md2 md2Var) {
    }

    @Override // ayb
    public final void P1(float f) {
    }

    @Override // gd2
    public final void Q(md2 md2Var) {
    }

    @Override // gd2
    public final void T(u87 u87Var) {
    }

    @Override // gd2
    public final void T0(md2 md2Var) {
    }

    @Override // gd2
    public final void X0(md2 md2Var) {
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
    }

    @Override // gd2
    public final void Y(int i) {
    }

    @Override // gd2
    public final void Z0(md2 md2Var) {
    }

    @Override // ayb
    public final void Z1(float f) {
    }

    @Override // ayb
    public final void c1(long j) {
    }

    @Override // gd2
    public final void d0(u87 u87Var) {
    }

    @Override // ayb
    public final void e1(boolean z) {
    }

    @Override // gd2
    public final void e2(md2 md2Var) {
    }

    @Override // gd2
    public final void g0(String str) {
    }

    @Override // ayb
    public final void g2(long j) {
    }

    @Override // gd2
    public final void h1(md2 md2Var) {
    }

    @Override // ayb
    public final void j(int i) {
    }

    @Override // gd2
    public final void j0(md2 md2Var) {
    }

    @Override // gd2
    public final void l(md2 md2Var) {
    }

    @Override // ayb
    public final void m0(float f) {
    }

    @Override // gd2
    public final void m2(md2 md2Var) {
    }

    @Override // gd2
    public final void n1(r87 r87Var) {
    }

    @Override // ayb
    public final void s1(float f) {
    }

    @Override // ayb
    public final void t(float f) {
    }

    @Override // ayb
    public final void v0(boolean z) {
    }

    @Override // gd2
    public final void v1(md2 md2Var) {
    }

    @Override // ayb
    public final void y(float f) {
    }

    private final void s2(float f, float f2) {
    }

    @Override // gd2
    public final void A0(md2 md2Var, boolean z) {
    }

    @Override // ayb
    public final void B0(float f, int i) {
    }

    @Override // ayb
    public final void C(long j, boolean z) {
    }

    @Override // gd2
    public final void I0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gd2
    public final void K1(String str, String str2) {
    }

    @Override // gd2
    public final void M1(md2 md2Var, r88 r88Var) {
    }

    @Override // ayb
    public final void O1(float f, int i) {
    }

    @Override // gd2
    public final void U(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // gd2
    public final void U1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // ayb
    public final void b2(int i, long j) {
    }

    @Override // gd2
    public final void h0(md2 md2Var, int i) {
    }

    @Override // gd2
    public final void l0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gd2
    public final void l1(md2 md2Var, boolean z) {
    }

    @Override // ayb
    public final void p1(float f, int i) {
    }

    @Override // gd2
    public final void u0(md2 md2Var, long j) {
    }

    @Override // gd2
    public final void y1(md2 md2Var, gr0 gr0Var) {
    }

    private final void A2(View view, float f, float f2) {
    }

    private final void v2(View view, float f, float f2) {
    }

    private final void w2(View view, float f, float f2) {
    }

    private final void x2(View view, float f, float f2) {
    }

    private final void y2(View view, float f, float f2) {
    }

    private final void z2(View view, float f, float f2) {
    }

    @Override // gd2
    public final void F(md2 md2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // gd2
    public final void F1(md2 md2Var, TLObject tLObject, boolean z) {
    }

    @Override // gd2
    public final void K0(md2 md2Var, float f, float f2) {
    }

    @Override // gd2
    public final void L(md2 md2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // gd2
    public final void a2(md2 md2Var, float f, float f2) {
    }

    @Override // gd2
    public final void f1(md2 md2Var, float f, float f2) {
    }

    @Override // gd2
    public final void h2(md2 md2Var, boolean z, boolean z2) {
    }

    @Override // gd2
    public final void n0(md2 md2Var, int i, int i2) {
    }

    @Override // gd2
    public final void r1(md2 md2Var, boolean z, boolean z2) {
    }

    @Override // gd2
    public final void v(md2 md2Var, float f, float f2) {
    }

    @Override // xcd
    public final void x1(su2 su2Var, no noVar, boolean z) {
    }

    private final void t2(pe6 pe6Var, long j, long j2, boolean z) {
    }

    private final void u2(pe6 pe6Var, long j, long j2, int i) {
    }

    @Override // gd2
    public final void W(md2 md2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // gd2
    public final void p(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // gd2
    public final void q0(md2 md2Var, float f, float f2, boolean z) {
    }

    @Override // gd2
    public final void z(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // gd2
    public final void U0(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // gd2
    public final void b1(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // gd2
    public final void T1(md2 md2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
