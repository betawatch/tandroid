// default package

import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zzb implements b2b, mfa, zda, pm2, hca, skd, wrd, fsd, qp9, lzd, wj6, OnCompleteListener, hra {
    public final /* synthetic */ byte a;
    public final Object b;

    public zzb() {
        this.a = (byte) 2;
        this.b = new SparseArray();
    }

    @Override // wrd
    public final boolean A() {
        return true;
    }

    @Override // hca
    public final cu6 A0() {
        return null;
    }

    @Override // hca
    public final boolean B1(int i) {
        return true;
    }

    @Override // hra
    public final /* bridge */ /* synthetic */ void C(aqa aqaVar, int i) {
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        fif.a(fifVar, i);
    }

    @Override // pm2
    public final boolean D() {
        return true;
    }

    @Override // wrd
    public final void E() {
        yrd yrdVar = (yrd) this.b;
        Iterator it = ((kt) yrdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((oa5) it.next()).c();
        }
        yrdVar.o.J = Collections.EMPTY_SET;
    }

    @Override // hra
    public final /* bridge */ /* synthetic */ void F(aqa aqaVar, int i) {
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        fif.a(fifVar, i);
    }

    @Override // b2b
    public final float H() {
        return y40.d(9.66f, zh0.h(((c0c) this.b).f0), 0);
    }

    @Override // b2b
    public final int I() {
        return ((c0c) this.b).g0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // hra
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L(aqa aqaVar, String str) {
        nmf nmfVar;
        jq6 jq6Var = fif.j;
        boolean z = false;
        jq6Var.b("onSessionResuming with sessionId = %s", str);
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        SharedPreferences sharedPreferences = fifVar.f;
        boolean g = fifVar.g(str);
        wwd wwdVar = fifVar.b;
        if (g) {
            jq6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            mif.h(fifVar.g);
        } else {
            if (sharedPreferences == null) {
                jq6 jq6Var2 = nmf.k;
            } else {
                nmfVar = new nmf(wwdVar);
                nmfVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    nmfVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        nmfVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            nmfVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                nmfVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    nmfVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    nmfVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    nmfVar.h = sharedPreferences.getString("device_model_name", "");
                                    nmfVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    fifVar.g = nmfVar;
                                    if (fifVar.g(str)) {
                                        jq6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        nmf nmfVar2 = new nmf(wwdVar);
                                        nmf.l++;
                                        fifVar.g = nmfVar2;
                                        rf1 rf1Var = fifVar.h;
                                        if (rf1Var != null && rf1Var.g.f) {
                                            z = true;
                                        }
                                        nmfVar2.i = z;
                                        jq6 jq6Var3 = nf1.l;
                                        mif.e("Must be called from the main thread.");
                                        nf1 nf1Var = nf1.n;
                                        mif.h(nf1Var);
                                        mif.e("Must be called from the main thread.");
                                        nmfVar2.b = nf1Var.e.a;
                                        nmf nmfVar3 = fifVar.g;
                                        mif.h(nmfVar3);
                                        nmfVar3.f = str;
                                    } else {
                                        jq6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        mif.h(fifVar.g);
                                        nmf.l = fifVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            nmfVar = null;
            fifVar.g = nmfVar;
            if (fifVar.g(str)) {
            }
        }
        mif.h(fifVar.g);
        xtf b = fifVar.c.b(fifVar.g);
        ltf m = mtf.m(b.d());
        m.c();
        mtf.r((mtf) m.b, 10);
        b.e((mtf) m.a());
        ltf m2 = mtf.m(b.d());
        m2.c();
        mtf.p((mtf) m2.b, true);
        b.c();
        ztf.p((ztf) b.b, (mtf) m2.a());
        fifVar.a.a((ztf) b.a(), v18.C3);
    }

    @Override // pm2
    public final void N() {
        ((htc) this.b).h.c(true);
    }

    @Override // hra
    public final void P(aqa aqaVar, String str) {
        fif.j.b("onSessionStarted with sessionId = %s", str);
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        fifVar.c();
        nmf nmfVar = fifVar.g;
        nmfVar.f = str;
        fifVar.a.a((ztf) fifVar.c.b(nmfVar).a(), v18.y3);
        fif.b(fifVar);
        fifVar.e();
    }

    @Override // pm2
    public final void R() {
        ((htc) this.b).h.c(false);
    }

    @Override // wrd
    public final void a() {
        yrd yrdVar = (yrd) this.b;
        ReentrantLock reentrantLock = yrdVar.a;
        reentrantLock.lock();
        try {
            yrdVar.m = new qrd(yrdVar, yrdVar.j, yrdVar.k, yrdVar.d, yrdVar.l, reentrantLock, yrdVar.c);
            yrdVar.m.E();
            yrdVar.b.signalAll();
        } finally {
            yrdVar.a.unlock();
        }
    }

    @Override // qp9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 11:
                fh8 fh8Var = (fh8) obj3;
                ewd ewdVar = (ewd) obj;
                Bundle B = ewdVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                vvd vvdVar = new vvd((TaskCompletionSource) obj2, b2);
                try {
                    w2g w2gVar = (w2g) ewdVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = c7e.a;
                    obtain.writeInt(1);
                    fh8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(vvdVar);
                    try {
                        w2gVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    vvdVar.R(Status.h, null);
                    return;
                }
            case 12:
            case 14:
            case 15:
            default:
                h36 h36Var = new h36((TaskCompletionSource) obj2, (byte) 1);
                qu5 qu5Var = (qu5) ((gx5) obj).k();
                jp jpVar = new jp(new st2(-1, -1, 0, true), false);
                jpVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = s6e.a;
                obtain2.writeStrongBinder(h36Var);
                s6e.b(obtain2, (GetCredentialRequest) obj3);
                s6e.b(obtain2, jpVar);
                ((ou5) qu5Var).a(obtain2, 1);
                return;
            case 13:
                zsf zsfVar = (zsf) ((rde) obj).k();
                jae jaeVar = new jae((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = zsfVar.R();
                int i3 = t6e.a;
                R.writeInt(1);
                ((op6) obj3).writeToParcel(R, 0);
                t6e.c(R, jaeVar);
                R.writeString(null);
                zsfVar.V(R, 63);
                return;
            case 16:
                dif difVar = new dif((TaskCompletionSource) obj2, b2);
                uxd uxdVar = (uxd) ((fvf) obj).k();
                Parcel R2 = uxdVar.R();
                l6e.d(R2, difVar);
                R2.writeStringArray((String[]) obj3);
                uxdVar.W(R2, 5);
                return;
            case 17:
                tcf tcfVar = new tcf((TaskCompletionSource) obj2, b3);
                qoe qoeVar = (qoe) ((zpf) obj).k();
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = a7e.a;
                obtain3.writeStrongBinder(tcfVar);
                obtain3.writeInt(1);
                ((w06) obj3).writeToParcel(obtain3, 0);
                qoeVar.a(obtain3, 1);
                return;
        }
    }

    @Override // wrd
    public final fi0 b(fi0 fi0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // pm2
    public final boolean b0(float f, float f2) {
        int M = cm.M(9.0f);
        RectF rectF = ((htc) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override // hra
    public final /* bridge */ /* synthetic */ void c(aqa aqaVar, int i) {
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        fif.a(fifVar, i);
    }

    @Override // hca
    public final cu6 c1() {
        return null;
    }

    @Override // skd
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) m01.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // pm2
    public final boolean d0(View view, float f, float f2) {
        return false;
    }

    @Override // fsd
    public final void e(sw2 sw2Var) {
        ttd ttdVar = (ttd) this.b;
        ReentrantLock reentrantLock = ttdVar.o;
        reentrantLock.lock();
        try {
            ttdVar.l = sw2Var;
            ttdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // wj6
    public final void f(Object obj) {
        vj6 vj6Var;
        ty tyVar = ((fce) this.b).b;
        synchronized (tyVar) {
            tyVar.b = false;
            vj6Var = ((xj6) tyVar.c).b;
        }
        if (vj6Var != null) {
            ((di4) tyVar.d).c(vj6Var, 2441);
        }
    }

    @Override // zda
    public final void finish() {
        Point point = cm.q;
        if (point.x > point.y) {
            ((hic) this.b).z0.finishPreviewFragment();
        }
    }

    @Override // fsd
    public final void g(int i) {
        sw2 sw2Var;
        ttd ttdVar = (ttd) this.b;
        ReentrantLock reentrantLock = ttdVar.o;
        reentrantLock.lock();
        try {
            if (ttdVar.n || (sw2Var = ttdVar.m) == null || !sw2Var.c()) {
                ttdVar.n = false;
                ttdVar.b.g(i);
                ttdVar.m = null;
                ttdVar.l = null;
            } else {
                ttdVar.n = true;
                ttdVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // mfa
    public final int g0() {
        return 0;
    }

    @Override // mfa
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // pm2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // skd
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) m01.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // hra
    public final void i(aqa aqaVar) {
        jq6 jq6Var = fif.j;
        jq6Var.b("onSessionStarting", new Object[0]);
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        if (fifVar.g != null) {
            Log.w(jq6Var.a, jq6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        fifVar.d();
        eqf eqfVar = fifVar.c;
        nmf nmfVar = fifVar.g;
        xtf b = eqfVar.b(nmfVar);
        if (nmfVar.j == 1) {
            ltf m = mtf.m(b.d());
            m.c();
            mtf.r((mtf) m.b, 17);
            b.e((mtf) m.a());
        }
        fifVar.a.a((ztf) b.a(), v18.x3);
    }

    @Override // lzd
    public final void j(String str, long j, long j2, long j3) {
        q3e q3eVar = (q3e) this.b;
        try {
            q3eVar.a(new z2e(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            jq6 jq6Var = tp9.k;
            Log.e(jq6Var.a, jq6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = q3eVar.q.i.iterator();
        while (it.hasNext()) {
            ((sp9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // hra
    public final void k(aqa aqaVar, int i) {
        fif.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        fifVar.c();
        mif.h(fifVar.g);
        fifVar.a.a(fifVar.c.a(fifVar.g, i), v18.B3);
        fif.b(fifVar);
        fifVar.e.removeCallbacks(fifVar.d);
    }

    @Override // zda
    public final void l(float f) {
        Point point = cm.q;
        if (point.x > point.y) {
            ((hic) this.b).z0.movePreviewFragment(f);
        }
    }

    @Override // mfa
    public final void n(boolean z, float f) {
        f9c f9cVar = (f9c) this.b;
        f9cVar.q1 = f;
        f9cVar.x1();
    }

    @Override // hca
    public final void o(int i) {
        nfd nfdVar = (nfd) this.b;
        if (nfdVar.r || i != nfdVar.N) {
            return;
        }
        nfdVar.q0(nfdVar.R.getText().toString().trim());
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((CountDownLatch) obj).countDown();
                break;
            default:
                rf1.h((rf1) ((bwd) obj).c, "joinApplication", task);
                break;
        }
    }

    @Override // b2b
    public final void p(boolean z) {
        c0c c0cVar = (c0c) this.b;
        fo0 fo0Var = c0cVar.c0;
        if (fo0Var != null) {
            fo0Var.a(z, true);
        }
        xb5 xb5Var = c0cVar.s;
        if (xb5Var != null) {
            xb5Var.invalidate();
        }
    }

    @Override // pm2
    public final boolean r0() {
        return false;
    }

    @Override // skd
    public final String[] s() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // hra
    public final /* synthetic */ void t(aqa aqaVar) {
        ((fif) this.b).h = (rf1) aqaVar;
    }

    @Override // zda
    public final void u(yk3 yk3Var) {
        lic licVar = ((hic) this.b).z0;
        HashSet hashSet = lic.v1;
        licVar.Y0(yk3Var);
    }

    @Override // pm2
    public final void v(float f, float f2) {
        Runnable runnable = ((htc) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // lzd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(String str, long j, int i, ymd ymdVar, long j2, long j3) {
        int i2;
        Iterator it;
        q3e q3eVar = (q3e) this.b;
        try {
            i2 = i;
            try {
                q3eVar.a(new z2e(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                jq6 jq6Var = tp9.k;
                Log.e(jq6Var.a, jq6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = q3eVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = q3eVar.q.i.iterator();
        while (it.hasNext()) {
            ((sp9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // fsd
    public final void y(Bundle bundle) {
        ttd ttdVar = (ttd) this.b;
        ReentrantLock reentrantLock = ttdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = ttdVar.k;
            if (bundle2 == null) {
                ttdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            ttdVar.l = sw2.f;
            ttdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hra
    public final void z(aqa aqaVar, boolean z) {
        fif.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        fif fifVar = (fif) this.b;
        fifVar.h = (rf1) aqaVar;
        fifVar.c();
        mif.h(fifVar.g);
        xtf b = fifVar.c.b(fifVar.g);
        ltf m = mtf.m(b.d());
        m.c();
        mtf.p((mtf) m.b, z);
        b.c();
        ztf.p((ztf) b.b, (mtf) m.a());
        fifVar.a.a((ztf) b.a(), v18.D3);
        fif.b(fifVar);
        fifVar.e();
    }

    public /* synthetic */ zzb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ zzb(di4 di4Var, String[] strArr) {
        this.a = (byte) 16;
        this.b = strArr;
    }

    @Override // mfa
    public final void w() {
    }

    @Override // hca
    public final void V1(ArrayList arrayList) {
    }

    @Override // wrd
    public final void d(Bundle bundle) {
    }

    @Override // wrd
    public final void q(int i) {
    }

    @Override // pm2
    public final void m(float f, float f2) {
    }

    @Override // wrd
    public final void B(sw2 sw2Var, bp bpVar, boolean z) {
    }

    @Override // pm2
    public final void h(View view, float f, float f2) {
    }

    @Override // pm2
    public final void j0(View view, float f, float f2) {
    }

    @Override // pm2
    public final void r(View view, float f, float f2) {
    }
}
