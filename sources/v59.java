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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class v59 implements sk9, rk2, fp4, d29, le6, byb, e4a, fd2, b67, b1a, w5d, ycd, hdd, cf9, rkd, xb6, OnCompleteListener {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ v59(gw8 gw8Var) {
        this.a = (byte) 0;
        this.b = (pqd) gw8Var.b;
    }

    @Override // fd2
    public final boolean A1(om omVar) {
        return false;
    }

    @Override // b67
    public final boolean B(d67 d67Var, MenuItem menuItem) {
        return false;
    }

    @Override // sk9
    public final void B1() {
        tn9 tn9Var = ((hl9) this.b).T;
        if (tn9Var != null) {
            yn9 yn9Var = tn9Var.a;
            lm9 lm9Var = yn9Var.R3;
            if (lm9Var != null) {
                lm9Var.g();
            }
            yn9Var.p3.onContentChanged();
        }
    }

    @Override // b1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // b1a
    public final am6 D0() {
        return null;
    }

    @Override // rk2
    public final void D1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // fd2
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // sk9
    public final zrb E0() {
        tn9 tn9Var = ((hl9) this.b).T;
        if (tn9Var == null) {
            return null;
        }
        return tn9Var.a.getTextSelectionHelper();
    }

    @Override // fd2
    public final boolean G0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // fd2
    public final void H(ld2 ld2Var, int i, float f, float f2, boolean z) {
        qwb qwbVar = (qwb) this.b;
        ocb ocbVar = qwbVar.E;
        if (qwbVar.a()) {
            qwbVar.y = 0;
            ld2Var.invalidate();
            ol.r(ocbVar);
            ol.e3(ocbVar, 5000L);
        }
    }

    @Override // ycd
    public final void H1() {
        add addVar = (add) this.b;
        Iterator it = ((vs) addVar.f.values()).iterator();
        while (it.hasNext()) {
            ((n35) it.next()).c();
        }
        addVar.o.G = Collections.EMPTY_SET;
    }

    @Override // rk2
    public final void I(float f, float f2) {
        rq9 rq9Var;
        fd2 fd2Var;
        switch (this.a) {
            case 5:
                pp9 pp9Var = (pp9) this.b;
                op9 op9Var = pp9Var.d0;
                if (op9Var != null && (fd2Var = (rq9Var = pp9Var.a).F) != null) {
                    fd2Var.I0(rq9Var.E, op9Var.c);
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

    @Override // fd2
    public final ij8 J1() {
        return null;
    }

    @Override // fd2
    public final boolean K() {
        return false;
    }

    @Override // sk9
    public final void L0(CharSequence charSequence) {
        tn9 tn9Var = ((hl9) this.b).T;
        if (tn9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        tn9Var.a.B4(charSequence.toString());
    }

    @Override // fd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // fd2
    public final boolean M() {
        return false;
    }

    @Override // fd2
    public final String M0(ld2 ld2Var) {
        return null;
    }

    @Override // fd2
    public final int N() {
        return 0;
    }

    @Override // w5d
    public final String[] O0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // fd2
    public final int P(ld2 ld2Var) {
        return 0;
    }

    @Override // fd2
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // b67
    public final void Q1(d67 d67Var) {
        Toolbar toolbar = (Toolbar) this.b;
        b9 b9Var = toolbar.a.K;
        if (b9Var == null || !b9Var.h()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
            while (it.hasNext()) {
                ((vs4) it.next()).a.t();
            }
        }
    }

    @Override // xb6
    public final void R(Object obj) {
        wb6 wb6Var;
        dy dyVar = ((oxd) this.b).b;
        synchronized (dyVar) {
            dyVar.b = false;
            wb6Var = ((yb6) dyVar.c).b;
        }
        if (wb6Var != null) {
            ((jd4) dyVar.d).c(wb6Var, 2441);
        }
    }

    @Override // le6
    public final void R0(oe6 oe6Var, long j, long j2, int i) {
        switch (this.a) {
            case 11:
                break;
            default:
                i38 i38Var = (i38) oe6Var;
                e8b e8bVar = (e8b) this.b;
                if (e8bVar.j) {
                    je6 a = e8b.a(i38Var, j, j2);
                    wp wpVar = e8bVar.f;
                    wpVar.getClass();
                    wpVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // fd2
    public final boolean R1(t87 t87Var) {
        return true;
    }

    @Override // fd2
    public final kw1 S() {
        return null;
    }

    @Override // sk9
    public final yrb S0() {
        return (hl9) this.b;
    }

    @Override // rk2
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
                int M = ol.M(9.0f);
                RectF rectF = ((fgc) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override // fd2
    public final boolean V1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override // rk2
    public final boolean W0(View view, float f, float f2) {
        switch (this.a) {
            case 5:
                pp9 pp9Var = (pp9) this.b;
                if (pp9Var.d0 != null) {
                    op9 j0 = pp9Var.j0(f, f2);
                    op9 op9Var = pp9Var.d0;
                    if (j0 == op9Var) {
                        rq9 rq9Var = pp9Var.a;
                        fd2 fd2Var = rq9Var.F;
                        if (fd2Var != null) {
                            fd2Var.l0(rq9Var.E, op9Var.c);
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var) {
        return false;
    }

    @Override // byb
    public final void X(boolean z, float f) {
        ((aab) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // sk9
    public final jl0 Y0() {
        return ((hl9) this.b).a;
    }

    @Override // rk2
    public final boolean Y1() {
        switch (this.a) {
            case 5:
                return true;
            default:
                return false;
        }
    }

    @Override // fd2
    public final boolean Z() {
        return false;
    }

    @Override // ycd
    public final void a() {
        add addVar = (add) this.b;
        ReentrantLock reentrantLock = addVar.a;
        reentrantLock.lock();
        try {
            addVar.m = new scd(addVar, addVar.j, addVar.k, addVar.d, addVar.l, reentrantLock, addVar.c);
            addVar.m.H1();
            addVar.b.signalAll();
        } finally {
            addVar.a.unlock();
        }
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override // b1a
    public final am6 a1() {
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
                fhd fhdVar = (fhd) obj;
                Bundle B = fhdVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                wgd wgdVar = new wgd((TaskCompletionSource) obj2, b2);
                try {
                    eof eofVar = (eof) fhdVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = ksd.a;
                    obtain.writeInt(1);
                    v68Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(wgdVar);
                    try {
                        eofVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    wgdVar.R(Status.h, null);
                    return;
                }
            default:
                ief iefVar = (ief) ((bzd) obj).k();
                rvd rvdVar = new rvd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = iefVar.R();
                int i2 = bsd.a;
                R.writeInt(1);
                ((oh6) obj3).writeToParcel(R, 0);
                bsd.c(R, rvdVar);
                R.writeString(null);
                iefVar.V(R, 63);
                return;
        }
    }

    @Override // fd2
    public final boolean b() {
        return ((qwb) this.b).a();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // rkd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(String str, long j, int i, ckd ckdVar, long j2, long j3) {
        int i2;
        Iterator it;
        zod zodVar = (zod) this.b;
        try {
            i2 = i;
            try {
                zodVar.a(new iod(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                ji6 ji6Var = ff9.k;
                Log.e(ji6Var.a, ji6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = zodVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = zodVar.q.i.iterator();
        while (it.hasNext()) {
            ((ef9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // ycd
    public final hh0 c(hh0 hh0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // fd2
    public final boolean c0() {
        return ((qwb) this.b).a();
    }

    @Override // le6
    public final me6 c2(oe6 oe6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 11:
                ((e83) this.b).a.y(iOException);
                return o17.y;
            default:
                i38 i38Var = (i38) oe6Var;
                me6 me6Var = o17.y;
                e8b e8bVar = (e8b) this.b;
                if (e8bVar.j) {
                    int i2 = iOException instanceof im5 ? ((im5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        o17 o17Var = e8bVar.i;
                        o17Var.getClass();
                        o17Var.h0(null);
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
                                    bmd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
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
                    je6 a = e8b.a(i38Var, j, j2);
                    wp wpVar = e8bVar.f;
                    wpVar.getClass();
                    wpVar.s(a, 8, iOException, z);
                }
                return me6Var;
        }
    }

    @Override // w5d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) nz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // sk9
    public final boolean d1() {
        tn9 tn9Var = ((hl9) this.b).T;
        return tn9Var != null && tn9Var.a.c5();
    }

    @Override // sk9, ml9
    public final void e(nl9 nl9Var) {
        tn9 tn9Var = ((hl9) this.b).T;
        if (tn9Var != null) {
            yn9 yn9Var = tn9Var.a;
            yn9Var.p4(nl9Var);
            yn9Var.p3.g(nl9Var, true);
        }
    }

    @Override // rk2
    public final boolean e0() {
        byte b = this.a;
        return true;
    }

    @Override // hdd
    public final void f(ru2 ru2Var) {
        ted tedVar = (ted) this.b;
        ReentrantLock reentrantLock = tedVar.o;
        reentrantLock.lock();
        try {
            tedVar.l = ru2Var;
            tedVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // le6
    public final void f0(oe6 oe6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 11:
                e83 e83Var = (e83) this.b;
                synchronized (qod.b) {
                    z = qod.c;
                }
                if (z) {
                    e83Var.a();
                    return;
                } else {
                    e83Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                i38 i38Var = (i38) oe6Var;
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
                        uri = (uri3 == null || a9f.a(uri3)[0] == -1) ? a9f.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    e8bVar2.d = uri;
                    long j3 = c8bVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    tmb tmbVar = ((e8b) this.b).h;
                    tmbVar.getClass();
                    tmbVar.a.postDelayed(new d8b((e8b) this.b, b), j3);
                    je6 a = e8b.a(i38Var, j, j2);
                    wp wpVar = ((e8b) this.b).f;
                    wpVar.getClass();
                    wpVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // sk9
    public final void f2() {
        tn9 tn9Var = ((hl9) this.b).T;
        if (tn9Var != null) {
            tn9Var.a.d4();
        }
    }

    @Override // fd2
    public final boolean g() {
        return true;
    }

    @Override // hdd
    public final void g1(Bundle bundle) {
        ted tedVar = (ted) this.b;
        ReentrantLock reentrantLock = tedVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = tedVar.k;
            if (bundle2 == null) {
                tedVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            tedVar.l = ru2.f;
            tedVar.j();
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
        return String.valueOf(Math.round((((iub) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // rk2
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // w5d
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) nz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // rk2
    public final void i(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // e4a
    public final int i0() {
        return ((iub) this.b).b;
    }

    @Override // fd2
    public final boolean i1() {
        return false;
    }

    @Override // fd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // fd2
    public final /* synthetic */ boolean j1(t87 t87Var) {
        return cq1.a(t87Var);
    }

    @Override // fd2
    public final boolean j2(ld2 ld2Var, t87 t87Var) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // fp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(gp4 gp4Var, wy2 wy2Var) {
        g2 g2Var;
        int i;
        qx9 qx9Var;
        if (wy2Var instanceof g2) {
            g2Var = (g2) wy2Var;
            int i2 = g2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                g2Var.d = i2 - TLObject.FLAG_31;
                Object obj = g2Var.b;
                i = g2Var.d;
                gfc gfcVar = gfc.a;
                if (i != 0) {
                    k4f.b(obj);
                    qx9 qx9Var2 = new qx9(gp4Var, g2Var.getContext());
                    try {
                        g2Var.a = qx9Var2;
                        g2Var.d = 1;
                        try {
                            Object invoke = ((av4) this.b).invoke(qx9Var2, g2Var);
                            sz2 sz2Var = sz2.a;
                            if (invoke != sz2Var) {
                                invoke = gfcVar;
                            }
                            if (invoke == sz2Var) {
                                return sz2Var;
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
                        k4f.b(obj);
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
        g2Var = new g2(this, wy2Var);
        Object obj2 = g2Var.b;
        i = g2Var.d;
        gfc gfcVar2 = gfc.a;
        if (i != 0) {
        }
        qx9Var.releaseIntercepted();
        return gfcVar2;
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override // fd2
    public final boolean k1(ld2 ld2Var, int i) {
        return i == ((qwb) this.b).y;
    }

    @Override // fd2
    public final asb l2() {
        return null;
    }

    @Override // rk2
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

    @Override // ycd
    public final boolean m1() {
        return true;
    }

    @Override // e4a
    public final void n(boolean z, float f) {
        ((iub) this.b).e.C0(Math.round((r0.b * f) + 0.0f), false);
    }

    public final int n2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        ux4 ux4Var = (ux4) this.b;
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
            int i7 = ux4Var.a[(ux4Var.g ? 1 : 0) + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                if (i7 == 1) {
                    i2 = 0;
                    for (int i8 : iArr2) {
                        ux4 ux4Var2 = ux4.h;
                        i2 ^= i8;
                    }
                } else {
                    i2 = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i9 = 1; i9 < length2; i9++) {
                        i2 = ux4Var.c(i7, i2) ^ iArr2[i9];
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
        vx4 vx4Var = new vx4(ux4Var, iArr5);
        vx4 a = ux4Var.a(i, 1);
        vx4 vx4Var2 = ux4Var.c;
        if (a.d() >= vx4Var.d()) {
            a = vx4Var;
            vx4Var = a;
        }
        vx4 vx4Var3 = ux4Var.d;
        vx4 vx4Var4 = a;
        vx4 vx4Var5 = vx4Var;
        vx4 vx4Var6 = vx4Var4;
        vx4 vx4Var7 = vx4Var2;
        while ((vx4Var6.d() << 1) >= i) {
            if (vx4Var6.e()) {
                throw new vd9("r_{i-1} was zero");
            }
            int b = ux4Var.b(vx4Var6.c(vx4Var6.d()));
            vx4 vx4Var8 = vx4Var2;
            while (vx4Var5.d() >= vx4Var6.d() && !vx4Var5.e()) {
                int d = vx4Var5.d() - vx4Var6.d();
                int c = ux4Var.c(vx4Var5.c(vx4Var5.d()), b);
                vx4Var8 = vx4Var8.a(ux4Var.a(d, c));
                vx4Var5 = vx4Var5.a(vx4Var6.h(d, c));
            }
            vx4 a2 = vx4Var8.g(vx4Var3).a(vx4Var7);
            if (vx4Var5.d() >= vx4Var6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + vx4Var5 + ", rLast: " + vx4Var6);
            }
            vx4 vx4Var9 = vx4Var5;
            vx4Var5 = vx4Var6;
            vx4Var6 = vx4Var9;
            vx4Var7 = vx4Var3;
            vx4Var3 = a2;
        }
        int c2 = vx4Var3.c(0);
        if (c2 == 0) {
            throw new vd9("sigmaTilde(0) was zero");
        }
        int b2 = ux4Var.b(c2);
        vx4[] vx4VarArr = {vx4Var3.f(b2), vx4Var6.f(b2)};
        vx4 vx4Var10 = vx4VarArr[0];
        vx4 vx4Var11 = vx4VarArr[1];
        int d2 = vx4Var10.d();
        if (d2 == 1) {
            iArr3 = new int[]{vx4Var10.c(1)};
        } else {
            int[] iArr6 = new int[d2];
            int i10 = 0;
            for (int i11 = 1; i11 < ux4Var.e && i10 < d2; i11++) {
                if (vx4Var10.b(i11) == 0) {
                    iArr6[i10] = ux4Var.b(i11);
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
            int b3 = ux4Var.b(iArr3[i12]);
            int i13 = 1;
            for (int i14 = 0; i14 < length3; i14++) {
                if (i12 != i14) {
                    int c3 = ux4Var.c(iArr3[i14], b3);
                    i13 = ux4Var.c(i13, (c3 & 1) == 0 ? c3 | 1 : c3 & (-2));
                }
            }
            int c4 = ux4Var.c(vx4Var11.b(b3), ux4Var.b(i13));
            iArr7[i12] = c4;
            if (ux4Var.g) {
                iArr7[i12] = ux4Var.c(c4, b3);
            }
        }
        for (int i15 = 0; i15 < iArr3.length; i15++) {
            int length4 = iArr.length - 1;
            int i16 = iArr3[i15];
            if (i16 == 0) {
                zf8.d();
                return 0;
            }
            int i17 = length4 - ux4Var.b[i16];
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

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sk9
    public final void o1(int i, int i2) {
        lm9 lm9Var;
        tn9 tn9Var = ((hl9) this.b).T;
        if (tn9Var == null || (lm9Var = tn9Var.a.R3) == null) {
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

    @Override // rk2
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
        dj2 dj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) dj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            pd9 pd9Var = (pd9) arrayList2.get(size);
            if (pd9Var != null && (i3 = pd9Var.c) >= i && i3 < i5) {
                pd9Var.a(2);
                dj2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override // sk9
    public final void q() {
        hl9 hl9Var = (hl9) this.b;
        tn9 tn9Var = hl9Var.T;
        if (tn9Var != null) {
            tn9Var.a.a4(hl9Var.a);
        }
    }

    @Override // fd2
    public final void q1(ld2 ld2Var, int i) {
        qwb qwbVar = (qwb) this.b;
        ocb ocbVar = qwbVar.E;
        if (qwbVar.a()) {
            qwbVar.y = 2;
            ld2Var.invalidate();
            ol.r(ocbVar);
            ol.e3(ocbVar, 5000L);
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

    @Override // rk2
    public final void s(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // fd2
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // rkd
    public final void t0(String str, long j, long j2, long j3) {
        zod zodVar = (zod) this.b;
        try {
            zodVar.a(new iod(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            ji6 ji6Var = ff9.k;
            Log.e(ji6Var.a, ji6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = zodVar.q.i.iterator();
        while (it.hasNext()) {
            ((ef9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // fd2
    public final void t1(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
        qwb qwbVar = (qwb) this.b;
        ocb ocbVar = qwbVar.E;
        if (qwbVar.a()) {
            qwbVar.y = 2;
            ol.r(ocbVar);
            ol.e3(ocbVar, 5000L);
        }
    }

    @Override // fd2
    public final String u(long j) {
        return null;
    }

    @Override // fd2
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k11.u(ld2Var.getContext(), str);
    }

    @Override // le6
    public final void w(oe6 oe6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 11:
                break;
            default:
                i38 i38Var = (i38) oe6Var;
                e8b e8bVar = (e8b) this.b;
                if (e8bVar.j) {
                    je6 a = e8b.a(i38Var, j, j2);
                    wp wpVar = e8bVar.f;
                    wpVar.getClass();
                    wpVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // fd2
    public final boolean w0(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final boolean w1() {
        return false;
    }

    @Override // rk2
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

    @Override // fd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // hdd
    public final void z0(int i) {
        ru2 ru2Var;
        ted tedVar = (ted) this.b;
        ReentrantLock reentrantLock = tedVar.o;
        reentrantLock.lock();
        try {
            if (tedVar.n || (ru2Var = tedVar.m) == null || !ru2Var.c()) {
                tedVar.n = false;
                tedVar.b.z0(i);
                tedVar.m = null;
                tedVar.l = null;
            } else {
                tedVar.n = true;
                tedVar.e.onConnectionSuspended(i);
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

    @Override // fd2
    public final void Q0() {
    }

    @Override // byb
    public final void S1() {
    }

    @Override // byb
    public final void V() {
    }

    @Override // fd2
    public final void d() {
    }

    @Override // fd2
    public final void d2() {
    }

    @Override // fd2
    public final void h() {
    }

    @Override // fd2
    public final void k2() {
    }

    @Override // fd2
    public final void r() {
    }

    @Override // fd2
    public final void r0() {
    }

    @Override // e4a
    public final void x() {
    }

    @Override // fd2
    public final void z1() {
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
    }

    @Override // fd2
    public final void C0(ld2 ld2Var) {
    }

    @Override // byb
    public final void E1(float f) {
    }

    @Override // ycd
    public final void F0(int i) {
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G1(ld2 ld2Var) {
    }

    @Override // byb
    public final void H0(float f) {
    }

    @Override // fd2
    public final void I1(ld2 ld2Var) {
    }

    @Override // ycd
    public final void J(Bundle bundle) {
    }

    @Override // fd2
    public final void J0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void N0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void N1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O(ld2 ld2Var) {
    }

    @Override // byb
    public final void P1(float f) {
    }

    @Override // fd2
    public final void Q(ld2 ld2Var) {
    }

    @Override // fd2
    public final void T(t87 t87Var) {
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
    }

    @Override // fd2
    public final void Y(int i) {
    }

    @Override // fd2
    public final void Z0(ld2 ld2Var) {
    }

    @Override // byb
    public final void Z1(float f) {
    }

    @Override // byb
    public final void c1(long j) {
    }

    @Override // fd2
    public final void d0(t87 t87Var) {
    }

    @Override // byb
    public final void e1(boolean z) {
    }

    @Override // fd2
    public final void e2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void g0(String str) {
    }

    @Override // byb
    public final void g2(long j) {
    }

    @Override // fd2
    public final void h1(ld2 ld2Var) {
    }

    @Override // byb
    public final void j(int i) {
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
    }

    @Override // byb
    public final void m0(float f) {
    }

    @Override // fd2
    public final void m2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void n1(q87 q87Var) {
    }

    @Override // byb
    public final void s1(float f) {
    }

    @Override // byb
    public final void t(float f) {
    }

    @Override // byb
    public final void v0(boolean z) {
    }

    @Override // fd2
    public final void v1(ld2 ld2Var) {
    }

    @Override // byb
    public final void y(float f) {
    }

    private final void s2(float f, float f2) {
    }

    @Override // fd2
    public final void A0(ld2 ld2Var, boolean z) {
    }

    @Override // byb
    public final void B0(float f, int i) {
    }

    @Override // byb
    public final void C(long j, boolean z) {
    }

    @Override // fd2
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void K1(String str, String str2) {
    }

    @Override // fd2
    public final void M1(ld2 ld2Var, r88 r88Var) {
    }

    @Override // byb
    public final void O1(float f, int i) {
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // byb
    public final void b2(int i, long j) {
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void l1(ld2 ld2Var, boolean z) {
    }

    @Override // byb
    public final void p1(float f, int i) {
    }

    @Override // fd2
    public final void u0(ld2 ld2Var, long j) {
    }

    @Override // fd2
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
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

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // fd2
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override // fd2
    public final void K0(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // fd2
    public final void a2(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void f1(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void v(ld2 ld2Var, float f, float f2) {
    }

    @Override // ycd
    public final void x1(ru2 ru2Var, mo moVar, boolean z) {
    }

    private final void t2(oe6 oe6Var, long j, long j2, boolean z) {
    }

    private final void u2(oe6 oe6Var, long j, long j2, int i) {
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // fd2
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // fd2
    public final void q0(ld2 ld2Var, float f, float f2, boolean z) {
    }

    @Override // fd2
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // fd2
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // fd2
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // fd2
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
