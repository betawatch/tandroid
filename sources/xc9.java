// default package

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class xc9 implements oj, hr5, d29, slc, c29, rna, yl0, oja, d28, jq6, d4a, u2a, uc8, bf9, gdd, OnFailureListener, wb6, r9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public xc9(snc sncVar, rnc rncVar, b43 b43Var) {
        this.a = (byte) 17;
        sncVar.getClass();
        rncVar.getClass();
        b43Var.getClass();
        this.b = new xs9(sncVar, rncVar, b43Var);
    }

    @Override // uc8
    public final void B() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((rn2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // yl0
    public final float B0() {
        jra jraVar = (jra) this.b;
        yl0 e = e();
        yl0 l = l();
        float B0 = e != null ? e.B0() : -1.0f;
        float B02 = l != null ? l.B0() : B0;
        return (B02 < 0.0f || B0 < 0.0f) ? jraVar.a < 0.5f ? B02 : B0 : ol.S1(B02, B0, jraVar.a);
    }

    @Override // oja
    public final boolean D() {
        t31 k = ((p0b) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override // rna
    public final void I() {
        ((toa) this.b).J.a(-1);
    }

    @Override // rna
    public final a8 J(String str) {
        hra hraVar = ((toa) this.b).J;
        return hraVar.d(0, 0, null, str, true, true, hraVar.n0);
    }

    @Override // d28
    public final void M(float f) {
        ((e9b) this.b).setOutlineWidth(f);
    }

    @Override // yl0
    public final int Q1() {
        l67 l67Var;
        jra jraVar = (jra) this.b;
        yl0 e = e();
        int Q1 = e != null ? e.Q1() : 0;
        return (jraVar.a >= 1.0f || (l67Var = jraVar.d) == null) ? Q1 : lo2.f(jraVar.a, l67Var.getButtonsGlassBackgroundColor(), Q1);
    }

    @Override // wb6
    public final void R(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        jn5 jn5Var = ((a45) obj).a;
        List list = locationResult.a;
        int size = list.size();
        jn5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    @Override // yl0
    public final int V() {
        jra jraVar = (jra) this.b;
        yl0 e = e();
        int V = (e == null || !jraVar.d.g()) ? 0 : e.V();
        yl0 l = l();
        if (l != null) {
            return lo2.f(jraVar.a, l.V(), V);
        }
        return V;
    }

    @Override // rna
    public final a8 X(int i, Runnable runnable, String str, boolean z, boolean z2) {
        toa toaVar = (toa) this.b;
        a8 e = toaVar.J.e(0, i, str);
        if (z) {
            int i2 = wtb.p7;
            e.d(toaVar.c0(i2), toaVar.c0(i2));
        }
        e.setOnClickListener(new ey2(this, z2, runnable));
        return e;
    }

    @Override // jq6
    public final void a(int i, f63 f63Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, f63Var.i, j, i2);
    }

    @Override // bf9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 21:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                ged gedVar = (ged) ((wcd) obj).k();
                Parcel c = gedVar.c();
                mdd.b(c, (vcd) obj3);
                try {
                    gedVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 23:
                dae daeVar = new dae((TaskCompletionSource) obj2, (byte) 0);
                xnf xnfVar = (xnf) ((xif) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(xnfVar.b);
                int i = wrd.a;
                obtain.writeStrongBinder(daeVar);
                obtain.writeInt(1);
                ((f39) obj3).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    xnfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 27:
                mv5 mv5Var = new mv5((TaskCompletionSource) obj2, (byte) 0);
                gn5 gn5Var = (gn5) ((vp5) obj).k();
                uo uoVar = new uo(new sr2(-1, -1, 0, true), false);
                uoVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = zrd.a;
                obtain3.writeStrongBinder(mv5Var);
                zrd.b(obtain3, (x23) obj3);
                zrd.b(obtain3, uoVar);
                ((en5) gn5Var).a(obtain3, 6);
                return;
            default:
                j3f j3fVar = new j3f((TaskCompletionSource) obj2, (byte) 2);
                xid xidVar = (xid) ((mgf) obj).k();
                Parcel R = xidVar.R();
                srd.d(R, j3fVar);
                R.writeStringArray((String[]) obj3);
                xidVar.W(R, 7);
                return;
        }
    }

    @Override // jq6
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // uc8
    public final void d(ArrayList arrayList) {
        rn2 rn2Var = (rn2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            bda bdaVar = (bda) arrayList.get(0);
            if (bdaVar.c != null) {
                rn2Var.f = new File(pe4.A(4), Utilities.b.nextInt() + ".jpg");
                Point c1 = ol.c1();
                Bitmap H = br5.H(bdaVar.c, null, (float) c1.x, (float) c1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) rn2Var.f));
                ((f2d) rn2Var.e).b((File) rn2Var.f, H, true);
            }
        } catch (Throwable th) {
            ue4.g(th, true);
        }
    }

    public final yl0 e() {
        l67 l67Var = ((jra) this.b).d;
        if (l67Var != null) {
            return l67Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // gdd
    public final void f(ru2 ru2Var) {
        sed sedVar = (sed) this.b;
        ReentrantLock reentrantLock = sedVar.o;
        reentrantLock.lock();
        try {
            sedVar.m = ru2Var;
            sedVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // u2a
    public final void finish() {
        Point point = ol.q;
        if (point.x > point.y) {
            ((m5c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override // slc
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ch8 ch8Var = secretMediaViewer.E;
        if (ch8Var != null) {
            long U = ch8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override // gdd
    public final void g1(Bundle bundle) {
        sed sedVar = (sed) this.b;
        ReentrantLock reentrantLock = sedVar.o;
        reentrantLock.lock();
        try {
            sedVar.m = ru2.f;
            sedVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // d29
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                return new qz9(qz9.d, (Context) ((nz3) obj).b, "com.google.android.datatransport.events");
            default:
                return new lga((mpa) ((c29) obj).get());
        }
    }

    @Override // d4a
    public final CharSequence getContentDescription() {
        nub nubVar = (nub) this.b;
        return String.valueOf(Math.round((nubVar.b.getProgress() * (nubVar.e - r0)) + nubVar.d));
    }

    @Override // r9
    public final void h(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = q9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            gsd.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = gsd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            gsd.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            gsd.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // slc
    public final void i(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ch8 ch8Var = secretMediaViewer.E;
        if (ch8Var != null) {
            ch8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
        }
    }

    @Override // d4a
    public final int i0() {
        nub nubVar = (nub) this.b;
        return nubVar.e - nubVar.d;
    }

    @Override // u2a
    public final void j(float f) {
        Point point = ol.q;
        if (point.x > point.y) {
            ((m5c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override // u2a
    public final void k(mh3 mh3Var) {
        q5c q5cVar = ((m5c) this.b).w0;
        HashSet hashSet = q5c.s1;
        q5cVar.Q0(mh3Var);
    }

    public final yl0 l() {
        l67 l67Var;
        jra jraVar = (jra) this.b;
        if (jraVar.a >= 1.0f || (l67Var = jraVar.d) == null) {
            return null;
        }
        return l67Var.getButtonsGlassColorProvider();
    }

    public final onc m(Class cls) {
        String str;
        String a;
        zj2 a2 = be9.a(cls);
        xs9 xs9Var = (xs9) this.b;
        Map map = zj2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = s2e.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = s2e.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return xs9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        nf6.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // yl0
    public final int m0() {
        yl0 e = e();
        yl0 l = l();
        int m0 = e != null ? e.m0() : 0;
        if (l != null) {
            return lo2.f(((jra) this.b).a, l.m0(), m0);
        }
        return m0;
    }

    @Override // yl0
    public final float m1() {
        yl0 e = e();
        yl0 l = l();
        float m1 = e != null ? e.m1() : 0.0f;
        return l != null ? ol.S1(l.m1(), m1, ((jra) this.b).a) : m1;
    }

    @Override // d4a
    public final void n(boolean z, float f) {
        nub nubVar = (nub) this.b;
        nubVar.r.D0(Math.round(((nubVar.e - r0) * f) + nubVar.d));
    }

    public void o() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ipd ipdVar = (ipd) this.b;
        ipdVar.getClass();
        ii6 ii6Var = ipd.i;
        Log.w(ii6Var.a, ii6Var.d("Fail to store SessionState", new Object[0]), exc);
        ipdVar.b(100);
    }

    public final boolean p() {
        hdd hddVar = ((ucd) this.b).d;
        return hddVar != null && hddVar.g();
    }

    @Override // yl0
    public final int p1() {
        yl0 e = e();
        yl0 l = l();
        int p1 = e != null ? e.p1() : 0;
        if (l != null) {
            return lo2.f(((jra) this.b).a, l.p1(), p1);
        }
        return p1;
    }

    public void q() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
                view2.requestFocus();
                view = view2;
            } else {
                view = view2.getRootView().findFocus();
            }
            if (view == null) {
                view = view2.getRootView().findViewById(R.id.content);
            }
            if (view == null || !view.hasWindowFocus()) {
                return;
            }
            view.post(new cd(view, (byte) 7));
        }
    }

    public final void r(int i, Object obj, e8f e8fVar) {
        sue sueVar = (sue) this.b;
        xoe xoeVar = (xoe) obj;
        sueVar.c(i, 2);
        int c = xoeVar.c();
        if (c == -1) {
            c = e8fVar.zzb(xoeVar);
            xoeVar.b(c);
        }
        sueVar.g(c);
        e8fVar.d(xoeVar, sueVar.a);
    }

    public final void s(int i, zte zteVar) {
        sue sueVar = (sue) this.b;
        sueVar.c(i, 2);
        sueVar.g(zteVar.i());
        sueVar.k(zteVar.b, zteVar.m(), zteVar.i());
    }

    @Override // jq6
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    public final void t(int i, Object obj, e8f e8fVar) {
        sue sueVar = (sue) this.b;
        sueVar.c(i, 3);
        e8fVar.d((xoe) obj, sueVar.a);
        sueVar.c(i, 4);
    }

    @Override // yl0
    public final int v0() {
        jra jraVar = (jra) this.b;
        yl0 e = e();
        int v0 = (e == null || !jraVar.d.g()) ? 0 : e.v0();
        yl0 l = l();
        if (l != null) {
            return lo2.f(jraVar.a, l.v0(), v0);
        }
        return v0;
    }

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
        ((yp9) this.b).u0(true);
    }

    @Override // yl0
    public final float x0() {
        jra jraVar = (jra) this.b;
        yl0 e = e();
        yl0 l = l();
        float x0 = e != null ? e.x0() : -1.0f;
        float x02 = l != null ? l.x0() : x0;
        return (x02 < 0.0f || x0 < 0.0f) ? jraVar.a < 0.5f ? x02 : x0 : ol.S1(x02, x0, jraVar.a);
    }

    @Override // yl0
    public final int x1() {
        yl0 e = e();
        yl0 l = l();
        int x1 = e != null ? e.x1() : 0;
        if (l != null) {
            return lo2.f(((jra) this.b).a, l.x1(), x1);
        }
        return x1;
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        ((gm9) this.b).w0(i, i2, z);
    }

    @Override // gdd
    public final void z0(int i) {
        sed sedVar = (sed) this.b;
        ReentrantLock reentrantLock = sedVar.o;
        reentrantLock.lock();
        try {
            if (sedVar.n) {
                sedVar.n = false;
                sedVar.b.z0(i);
                sedVar.m = null;
                sedVar.l = null;
            } else {
                sedVar.n = true;
                sedVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // jq6
    public final void c() {
    }

    @Override // jq6
    public final void flush() {
    }

    @Override // jq6
    public final void shutdown() {
    }

    @Override // jq6
    public final void start() {
    }

    @Override // oja
    public final void u() {
    }

    @Override // d4a
    public final void x() {
    }

    public /* synthetic */ xc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public xc9(sue sueVar) {
        this.a = (byte) 29;
        Charset charset = nze.a;
        this.b = sueVar;
        sueVar.a = this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xc9(snc sncVar, rnc rncVar) {
        this(sncVar, rncVar, z33.b);
        this.a = (byte) 17;
        sncVar.getClass();
    }

    public /* synthetic */ xc9(q35 q35Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xc9(bs4 bs4Var) {
        this(bs4Var.f(), bs4Var.c(), bs4Var.d());
        this.a = (byte) 17;
        bs4Var.getClass();
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
    }

    @Override // d28
    public final float get() {
        return ((e9b) this.b).G;
    }

    @Override // hr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
