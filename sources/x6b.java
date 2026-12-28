// default package

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class x6b implements jsa, hma, qmb, z6a, hd2, f9, rff, dg8, ywf, z3g, i4g, xh9, obg, ue6, OnCompleteListener, iia {
    public final /* synthetic */ byte a;
    public Object b;

    public x6b(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                break;
            default:
                this.b = new egi((byte) 18);
                break;
        }
    }

    @Override // jsa
    public final float A0() {
        int h;
        switch (this.a) {
            case 0:
                h = di0.h(((s7b) this.b).f0);
                break;
            default:
                h = di0.h(((ade) this.b).f0);
                break;
        }
        return h50.d(9.66f, h, 0);
    }

    @Override // hd2
    public final boolean A1(od2 od2Var, tub tubVar) {
        return false;
    }

    @Override // iia
    public final /* synthetic */ void B(gha ghaVar) {
        ((fuh) this.b).h = (cf1) ghaVar;
    }

    @Override // hd2
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        ule uleVar = (ule) this.b;
        ghb ghbVar = uleVar.I;
        if (uleVar.a()) {
            uleVar.H = 2;
            nm.r(ghbVar);
            nm.i3(ghbVar, 5000L);
        }
    }

    @Override // iia
    public final void C(gha ghaVar, boolean z) {
        fuh.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        fuhVar.c();
        dvh.h(fuhVar.g);
        z5i b = fuhVar.c.b(fuhVar.g);
        n5i m = o5i.m(b.d());
        m.c();
        o5i.p((o5i) m.b, z);
        b.c();
        b6i.p((b6i) b.b, (o5i) m.a());
        fuhVar.a.a((b6i) b.a(), yv7.D3);
        fuh.b(fuhVar);
        fuhVar.e();
    }

    @Override // hd2
    public final boolean C0(long j) {
        return false;
    }

    @Override // iia
    public final /* bridge */ /* synthetic */ void D(gha ghaVar, int i) {
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        fuh.a(fuhVar, i);
    }

    @Override // hd2
    public final boolean E1() {
        return false;
    }

    @Override // jsa
    public final int F0() {
        switch (this.a) {
            case 0:
                return ((s7b) this.b).g0;
            default:
                return ((ade) this.b).g0;
        }
    }

    @Override // hma
    public final void G() {
        ((StickersActivity) this.b).m0();
    }

    @Override // hd2
    public final void H(od2 od2Var, int i, float f, float f2, boolean z) {
        ule uleVar = (ule) this.b;
        ghb ghbVar = uleVar.I;
        if (uleVar.a()) {
            uleVar.H = 0;
            od2Var.invalidate();
            nm.r(ghbVar);
            nm.i3(ghbVar, 5000L);
        }
    }

    @Override // i4g
    public final void I(int i) {
        vu2 vu2Var;
        w5g w5gVar = (w5g) this.b;
        ReentrantLock reentrantLock = w5gVar.o;
        reentrantLock.lock();
        try {
            if (w5gVar.n || (vu2Var = w5gVar.m) == null || !vu2Var.d()) {
                w5gVar.n = false;
                w5gVar.b.I(i);
                w5gVar.m = null;
                w5gVar.l = null;
            } else {
                w5gVar.n = true;
                w5gVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hd2
    public final boolean J() {
        return false;
    }

    @Override // hd2
    public final boolean J1(nn nnVar) {
        return false;
    }

    @Override // hd2
    public final boolean L() {
        return false;
    }

    @Override // hd2
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        return false;
    }

    @Override // hd2
    public final int N() {
        return 0;
    }

    @Override // hd2
    public final int P(od2 od2Var) {
        return 0;
    }

    @Override // hd2
    public final om8 Q1() {
        return null;
    }

    @Override // hd2
    public final hw1 R() {
        return null;
    }

    @Override // iia
    public final /* bridge */ /* synthetic */ void S(gha ghaVar, int i) {
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        fuh.a(fuhVar, i);
    }

    @Override // hd2
    public final boolean S1(long j) {
        return false;
    }

    @Override // ywf
    public final String[] U() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // hd2
    public final boolean U0(od2 od2Var, nsc nscVar) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // obg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V(String str, long j, int i, czf czfVar, long j2, long j3) {
        int i2;
        Iterator it;
        sfg sfgVar = (sfg) this.b;
        try {
            i2 = i;
            try {
                sfgVar.a(new bfg(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                el6 el6Var = ai9.k;
                Log.e(el6Var.a, el6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = sfgVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = sfgVar.q.i.iterator();
        while (it.hasNext()) {
            ((zh9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // rff
    public final void W(ArrayList arrayList) {
        lff lffVar = ((tff) this.b).P;
        if (lffVar == null) {
            return;
        }
        lffVar.a(arrayList);
    }

    @Override // hd2
    public final String W0(od2 od2Var) {
        return null;
    }

    @Override // hd2
    public final boolean X1(xa7 xa7Var) {
        return true;
    }

    @Override // hd2
    public final boolean Y() {
        return false;
    }

    @Override // hd2
    public final CharacterStyle Z(od2 od2Var) {
        return null;
    }

    @Override // hd2
    public final boolean Z1(od2 od2Var) {
        return false;
    }

    @Override // rff
    public final void a(float f) {
        tff tffVar = (tff) this.b;
        View[] viewArr = tffVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                tffVar.G();
                tffVar.h.put(tffVar.f[1], viewArr[1]);
                tffVar.removeView(viewArr[1]);
                tffVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            tffVar.A(tffVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (tffVar.H) {
            tffVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            tffVar.F(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            tffVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            tffVar.F(viewArr[0], r0.getMeasuredWidth() * f);
        }
        tffVar.x(false);
    }

    @Override // i4g
    public final void a0(Bundle bundle) {
        w5g w5gVar = (w5g) this.b;
        ReentrantLock reentrantLock = w5gVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = w5gVar.k;
            if (bundle2 == null) {
                w5gVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            w5gVar.l = vu2.f;
            w5gVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hd2
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // xh9
    public final void accept(Object obj, Object obj2) {
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 15:
                oa8 oa8Var = (oa8) this.b;
                g8g g8gVar = (g8g) obj;
                Bundle B = g8gVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                w7g w7gVar = new w7g((TaskCompletionSource) obj2, b);
                try {
                    wei weiVar = (wei) g8gVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = gjg.a;
                    obtain.writeInt(1);
                    oa8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(w7gVar);
                    try {
                        weiVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    w7gVar.R(Status.h, null);
                    return;
                }
            case 16:
            case 18:
            case 19:
            default:
                GetCredentialRequest getCredentialRequest = (GetCredentialRequest) this.b;
                sy5 sy5Var = new sy5((TaskCompletionSource) obj2, (byte) 1);
                zp5 zp5Var = (zp5) ((ps5) obj).k();
                up upVar = new up(new yr2(-1, -1, 0, true), false);
                upVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = wig.a;
                obtain2.writeStrongBinder(sy5Var);
                wig.b(obtain2, getCredentialRequest);
                wig.b(obtain2, upVar);
                ((xp5) zp5Var).a(obtain2, 1);
                return;
            case 17:
                jk6 jk6Var = (jk6) this.b;
                b5i b5iVar = (b5i) ((vpg) obj).k();
                nmg nmgVar = new nmg((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = b5iVar.R();
                int i3 = xig.a;
                R.writeInt(1);
                jk6Var.writeToParcel(R, 0);
                xig.c(R, nmgVar);
                R.writeString(null);
                b5iVar.V(R, 63);
                return;
            case 20:
                duh duhVar = new duh((TaskCompletionSource) obj2, (byte) 0);
                w9g w9gVar = (w9g) ((g7i) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R2 = w9gVar.R();
                pig.d(R2, duhVar);
                R2.writeStringArray(strArr);
                w9gVar.W(R2, 5);
                return;
            case 21:
                fw5 fw5Var = (fw5) this.b;
                toh tohVar = new toh((TaskCompletionSource) obj2, b2);
                t0h t0hVar = (t0h) ((a2i) obj).k();
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = ejg.a;
                obtain3.writeStrongBinder(tohVar);
                obtain3.writeInt(1);
                fw5Var.writeToParcel(obtain3, 0);
                t0hVar.a(obtain3, 1);
                return;
        }
    }

    @Override // rff
    public final void b(int i, boolean z) {
        tff tffVar = (tff) this.b;
        tffVar.H = z;
        tffVar.d = i;
        tffVar.K(1);
        tffVar.z(i, z);
        View[] viewArr = tffVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                tffVar.F(view2, measuredWidth);
            } else {
                tffVar.F(view2, -measuredWidth);
            }
        }
    }

    @Override // hd2
    public final boolean b0() {
        return ((ule) this.b).a();
    }

    @Override // hd2
    public final boolean c() {
        switch (this.a) {
            case 5:
                return ((ule) this.b).a();
            default:
                tff tffVar = (tff) this.b;
                return (tffVar.y || tffVar.L) ? false : true;
        }
    }

    @Override // ywf
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) f01.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // z3g
    public final void d() {
        b4g b4gVar = (b4g) this.b;
        ReentrantLock reentrantLock = b4gVar.a;
        reentrantLock.lock();
        try {
            b4gVar.m = new t3g(b4gVar, b4gVar.j, b4gVar.k, b4gVar.d, b4gVar.l, reentrantLock, b4gVar.c);
            b4gVar.m.q0();
            b4gVar.b.signalAll();
        } finally {
            b4gVar.a.unlock();
        }
    }

    @Override // z3g
    public final ji0 e(ji0 ji0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // rff
    public final void f() {
        ((tff) this.b).r();
    }

    @Override // iia
    public final /* bridge */ /* synthetic */ void g(gha ghaVar, int i) {
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        fuh.a(fuhVar, i);
    }

    @Override // z6a
    public final int g0() {
        return 0;
    }

    @Override // hd2
    public final boolean g2(int i) {
        return false;
    }

    @Override // z6a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // ywf
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) f01.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // i4g
    public final void h(vu2 vu2Var) {
        w5g w5gVar = (w5g) this.b;
        ReentrantLock reentrantLock = w5gVar.o;
        reentrantLock.lock();
        try {
            w5gVar.l = vu2Var;
            w5gVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hd2
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        return false;
    }

    @Override // hd2
    public final boolean i0(od2 od2Var, boolean z) {
        return false;
    }

    @Override // hd2
    public final boolean j() {
        return true;
    }

    @Override // z3g
    public final boolean j0() {
        return true;
    }

    @Override // iia
    public final void k(gha ghaVar) {
        el6 el6Var = fuh.j;
        el6Var.b("onSessionStarting", new Object[0]);
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        if (fuhVar.g != null) {
            Log.w(el6Var.a, el6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        fuhVar.d();
        f2i f2iVar = fuhVar.c;
        oyh oyhVar = fuhVar.g;
        z5i b = f2iVar.b(oyhVar);
        if (oyhVar.j == 1) {
            n5i m = o5i.m(b.d());
            m.c();
            o5i.r((o5i) m.b, 17);
            b.e((o5i) m.a());
        }
        fuhVar.a.a((b6i) b.a(), yv7.x3);
    }

    @Override // hd2
    public final dhe k2() {
        return null;
    }

    @Override // rff
    public final boolean l(int i) {
        lff lffVar = ((tff) this.b).P;
        if (lffVar == null) {
            return false;
        }
        return lffVar.c(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // iia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(gha ghaVar, String str) {
        oyh oyhVar;
        el6 el6Var = fuh.j;
        boolean z = false;
        el6Var.b("onSessionResuming with sessionId = %s", str);
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        SharedPreferences sharedPreferences = fuhVar.f;
        boolean g = fuhVar.g(str);
        y8g y8gVar = fuhVar.b;
        if (g) {
            el6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            dvh.h(fuhVar.g);
        } else {
            if (sharedPreferences == null) {
                el6 el6Var2 = oyh.k;
            } else {
                oyhVar = new oyh(y8gVar);
                oyhVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    oyhVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        oyhVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            oyhVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                oyhVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    oyhVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    oyhVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    oyhVar.h = sharedPreferences.getString("device_model_name", "");
                                    oyhVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    fuhVar.g = oyhVar;
                                    if (fuhVar.g(str)) {
                                        el6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        oyh oyhVar2 = new oyh(y8gVar);
                                        oyh.l++;
                                        fuhVar.g = oyhVar2;
                                        cf1 cf1Var = fuhVar.h;
                                        if (cf1Var != null && cf1Var.g.f) {
                                            z = true;
                                        }
                                        oyhVar2.i = z;
                                        el6 el6Var3 = ye1.l;
                                        dvh.e("Must be called from the main thread.");
                                        ye1 ye1Var = ye1.n;
                                        dvh.h(ye1Var);
                                        dvh.e("Must be called from the main thread.");
                                        oyhVar2.b = ye1Var.e.a;
                                        oyh oyhVar3 = fuhVar.g;
                                        dvh.h(oyhVar3);
                                        oyhVar3.f = str;
                                    } else {
                                        el6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        dvh.h(fuhVar.g);
                                        oyh.l = fuhVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            oyhVar = null;
            fuhVar.g = oyhVar;
            if (fuhVar.g(str)) {
            }
        }
        dvh.h(fuhVar.g);
        z5i b = fuhVar.c.b(fuhVar.g);
        n5i m = o5i.m(b.d());
        m.c();
        o5i.r((o5i) m.b, 10);
        b.e((o5i) m.a());
        n5i m2 = o5i.m(b.d());
        m2.c();
        o5i.p((o5i) m2.b, true);
        b.c();
        b6i.p((b6i) b.b, (o5i) m2.a());
        fuhVar.a.a((b6i) b.a(), yv7.C3);
    }

    @Override // dg8
    public final void m(ArrayList arrayList) {
        un2 un2Var = (un2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            ufa ufaVar = (ufa) arrayList.get(0);
            if (ufaVar.c != null) {
                un2Var.f = new File(og4.B(4), Utilities.b.nextInt() + ".jpg");
                Point f1 = nm.f1();
                Bitmap H = xt5.H(ufaVar.c, null, (float) f1.x, (float) f1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) un2Var.f));
                ((ktf) un2Var.e).b((File) un2Var.f, H, true);
            }
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override // hd2
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        return false;
    }

    @Override // hma
    public final boolean n0() {
        ((StickersActivity) this.b).m0();
        return true;
    }

    @Override // hd2
    public final boolean n1() {
        return false;
    }

    @Override // z6a
    public final void o(boolean z, float f) {
        ple pleVar = (ple) this.b;
        pleVar.q1 = f;
        pleVar.x1();
    }

    @Override // iia
    public final void o0(gha ghaVar, String str) {
        fuh.j.b("onSessionStarted with sessionId = %s", str);
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        fuhVar.c();
        oyh oyhVar = fuhVar.g;
        oyhVar.f = str;
        fuhVar.a.a((b6i) fuhVar.c.b(oyhVar).a(), yv7.y3);
        fuh.b(fuhVar);
        fuhVar.e();
    }

    @Override // hd2
    public final /* synthetic */ boolean o1(xa7 xa7Var) {
        return mq1.a(xa7Var);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.a) {
            case 19:
                ((CountDownLatch) this.b).countDown();
                break;
            default:
                cf1.h((cf1) ((d8g) this.b).c, "joinApplication", task);
                break;
        }
    }

    @Override // hd2
    public final boolean p1(od2 od2Var, int i) {
        return i == ((ule) this.b).H;
    }

    @Override // ue6
    public final void q(Object obj) {
        te6 te6Var;
        cz czVar = ((log) this.b).b;
        synchronized (czVar) {
            czVar.b = false;
            te6Var = ((ve6) czVar.c).b;
        }
        if (te6Var != null) {
            ((hf4) czVar.d).c(te6Var, 2441);
        }
    }

    @Override // z3g
    public final void q0() {
        b4g b4gVar = (b4g) this.b;
        Iterator it = ((ut) b4gVar.f.values()).iterator();
        while (it.hasNext()) {
            ((p75) it.next()).c();
        }
        b4gVar.o.J = Collections.EMPTY_SET;
    }

    @Override // dg8
    public final void r0() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((un2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // iia
    public final void s(gha ghaVar, int i) {
        fuh.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        fuh fuhVar = (fuh) this.b;
        fuhVar.h = (cf1) ghaVar;
        fuhVar.c();
        dvh.h(fuhVar.g);
        fuhVar.a.a(fuhVar.c.a(fuhVar.g, i), yv7.B3);
        fuh.b(fuhVar);
        fuhVar.e.removeCallbacks(fuhVar.d);
    }

    @Override // obg
    public final void v(String str, long j, long j2, long j3) {
        sfg sfgVar = (sfg) this.b;
        try {
            sfgVar.a(new bfg(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            el6 el6Var = ai9.k;
            Log.e(el6Var.a, el6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = sfgVar.q.i.iterator();
        while (it.hasNext()) {
            ((zh9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // hd2
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // hd2
    public final String w(long j) {
        return null;
    }

    @Override // jsa
    public final void x(boolean z) {
        switch (this.a) {
            case 0:
                s7b s7bVar = (s7b) this.b;
                fo0 fo0Var = s7bVar.c0;
                if (fo0Var != null) {
                    fo0Var.a(z, true);
                }
                x85 x85Var = s7bVar.s;
                if (x85Var != null) {
                    x85Var.invalidate();
                    break;
                }
                break;
            default:
                ade adeVar = (ade) this.b;
                fo0 fo0Var2 = adeVar.c0;
                if (fo0Var2 != null) {
                    fo0Var2.a(z, true);
                }
                x85 x85Var2 = adeVar.s;
                if (x85Var2 != null) {
                    x85Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // hd2
    public final boolean x0(od2 od2Var) {
        return false;
    }

    @Override // hd2
    public final void x1(od2 od2Var, int i) {
        ule uleVar = (ule) this.b;
        ghb ghbVar = uleVar.I;
        if (uleVar.a()) {
            uleVar.H = 2;
            od2Var.invalidate();
            nm.r(ghbVar);
            nm.i3(ghbVar, 5000L);
        }
    }

    @Override // hd2
    public final int y0() {
        return 0;
    }

    @Override // hd2
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        e21.u(od2Var.getContext(), str);
    }

    @Override // hd2
    public final void I1() {
    }

    @Override // hd2
    public final void b1() {
    }

    @Override // hd2
    public final void d2() {
    }

    @Override // hd2
    public final void i2() {
    }

    @Override // hd2
    public final void n() {
    }

    @Override // hd2
    public final void t() {
    }

    @Override // hd2
    public final void t0() {
    }

    @Override // rff
    public final void u0() {
    }

    @Override // z6a
    public final void y() {
    }

    public /* synthetic */ x6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ x6b(hf4 hf4Var, String[] strArr) {
        this.a = (byte) 20;
        this.b = strArr;
    }

    @Override // hd2
    public final void A(od2 od2Var) {
    }

    @Override // hd2
    public final void D1(od2 od2Var) {
    }

    @Override // hd2
    public final void F(od2 od2Var) {
    }

    @Override // hd2
    public final void H0(od2 od2Var) {
    }

    @Override // z3g
    public final void M(int i) {
    }

    @Override // hd2
    public final void O(od2 od2Var) {
    }

    @Override // hd2
    public final void O1(od2 od2Var) {
    }

    @Override // hd2
    public final void P1(od2 od2Var) {
    }

    @Override // hd2
    public final void Q(od2 od2Var) {
    }

    @Override // hd2
    public final void S0(od2 od2Var) {
    }

    @Override // hd2
    public final void T(xa7 xa7Var) {
    }

    @Override // hd2
    public final void V1(od2 od2Var) {
    }

    @Override // hd2
    public final void X(int i) {
    }

    @Override // hd2
    public final void Y0(od2 od2Var) {
    }

    @Override // hd2
    public final void c1(od2 od2Var) {
    }

    @Override // hd2
    public final void d0(xa7 xa7Var) {
    }

    @Override // hd2
    public final void e0(String str) {
    }

    @Override // hd2
    public final void e1(od2 od2Var) {
    }

    @Override // hd2
    public final void e2(od2 od2Var) {
    }

    @Override // hd2
    public final void f1(od2 od2Var) {
    }

    @Override // hd2
    public final void h0(od2 od2Var) {
    }

    @Override // z3g
    public final void i(Bundle bundle) {
    }

    @Override // hd2
    public final void k1(od2 od2Var) {
    }

    @Override // hd2
    public final void l2(od2 od2Var) {
    }

    @Override // hd2
    public final void p(od2 od2Var) {
    }

    @Override // hd2
    public final void t1(ta7 ta7Var) {
    }

    @Override // hd2
    public final void G0(od2 od2Var, boolean z) {
    }

    @Override // hd2
    public final void G1(od2 od2Var, es0 es0Var) {
    }

    @Override // hd2
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // hd2
    public final void R1(String str, String str2) {
    }

    @Override // hd2
    public final void U1(od2 od2Var, dc8 dc8Var) {
    }

    @Override // hd2
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // hd2
    public final void f0(od2 od2Var, int i) {
    }

    @Override // hd2
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // hd2
    public final void s1(od2 od2Var, boolean z) {
    }

    @Override // hd2
    public final void u(od2 od2Var, efc efcVar) {
    }

    @Override // hd2
    public final void w0(od2 od2Var, long j) {
    }

    @Override // hd2
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // hd2
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // hd2
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
    }

    @Override // hd2
    public final void T0(od2 od2Var, float f, float f2) {
    }

    @Override // hd2
    public final void b2(od2 od2Var, float f, float f2) {
    }

    @Override // hd2
    public final void f2(od2 od2Var, boolean z, boolean z2) {
    }

    @Override // hd2
    public final void j1(od2 od2Var, float f, float f2) {
    }

    @Override // hd2
    public final void m0(od2 od2Var, int i, int i2) {
    }

    @Override // z3g
    public final void p0(vu2 vu2Var, mp mpVar, boolean z) {
    }

    @Override // hd2
    public final void y1(od2 od2Var, boolean z, boolean z2) {
    }

    @Override // hd2
    public final void z(od2 od2Var, float f, float f2) {
    }

    @Override // hd2
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    @Override // hd2
    public final void W1(od2 od2Var, qzc qzcVar, float f, float f2) {
    }

    @Override // hd2
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // hd2
    public final void s0(od2 od2Var, float f, float f2, boolean z) {
    }

    @Override // hd2
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // hd2
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // hd2
    public final void c0(od2 od2Var, tub tubVar, int i, float f, float f2, boolean z) {
    }
}
