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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class yc9 implements oj, ir5, e29, tlc, d29, sna, yl0, pja, e28, kq6, e4a, v2a, vc8, cf9, hdd, OnFailureListener, xb6, r9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public yc9(tnc tncVar, snc sncVar, b43 b43Var) {
        this.a = (byte) 17;
        tncVar.getClass();
        sncVar.getClass();
        b43Var.getClass();
        this.b = new ys9(tncVar, sncVar, b43Var);
    }

    @Override // vc8
    public final void B() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((rn2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // yl0
    public final float B0() {
        kra kraVar = (kra) this.b;
        yl0 e = e();
        yl0 l = l();
        float B0 = e != null ? e.B0() : -1.0f;
        float B02 = l != null ? l.B0() : B0;
        return (B02 < 0.0f || B0 < 0.0f) ? kraVar.a < 0.5f ? B02 : B0 : ol.S1(B02, B0, kraVar.a);
    }

    @Override // pja
    public final boolean D() {
        t31 k = ((q0b) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override // sna
    public final void I() {
        ((uoa) this.b).J.a(-1);
    }

    @Override // sna
    public final a8 J(String str) {
        ira iraVar = ((uoa) this.b).J;
        return iraVar.d(0, 0, null, str, true, true, iraVar.n0);
    }

    @Override // e28
    public final void M(float f) {
        ((f9b) this.b).setOutlineWidth(f);
    }

    @Override // yl0
    public final int Q1() {
        m67 m67Var;
        kra kraVar = (kra) this.b;
        yl0 e = e();
        int Q1 = e != null ? e.Q1() : 0;
        return (kraVar.a >= 1.0f || (m67Var = kraVar.d) == null) ? Q1 : lo2.f(kraVar.a, m67Var.getButtonsGlassBackgroundColor(), Q1);
    }

    @Override // xb6
    public final void R(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        kn5 kn5Var = ((b45) obj).a;
        List list = locationResult.a;
        int size = list.size();
        kn5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    @Override // yl0
    public final int V() {
        kra kraVar = (kra) this.b;
        yl0 e = e();
        int V = (e == null || !kraVar.d.g()) ? 0 : e.V();
        yl0 l = l();
        if (l != null) {
            return lo2.f(kraVar.a, l.V(), V);
        }
        return V;
    }

    @Override // sna
    public final a8 X(int i, Runnable runnable, String str, boolean z, boolean z2) {
        uoa uoaVar = (uoa) this.b;
        a8 e = uoaVar.J.e(0, i, str);
        if (z) {
            int i2 = xtb.p7;
            e.d(uoaVar.c0(i2), uoaVar.c0(i2));
        }
        e.setOnClickListener(new ey2(this, z2, runnable));
        return e;
    }

    @Override // kq6
    public final void a(int i, f63 f63Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, f63Var.i, j, i2);
    }

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 21:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                hed hedVar = (hed) ((xcd) obj).k();
                Parcel c = hedVar.c();
                ndd.b(c, (wcd) obj3);
                try {
                    hedVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 23:
                eae eaeVar = new eae((TaskCompletionSource) obj2, (byte) 0);
                ynf ynfVar = (ynf) ((yif) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(ynfVar.b);
                int i = xrd.a;
                obtain.writeStrongBinder(eaeVar);
                obtain.writeInt(1);
                ((g39) obj3).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    ynfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 27:
                nv5 nv5Var = new nv5((TaskCompletionSource) obj2, (byte) 0);
                hn5 hn5Var = (hn5) ((wp5) obj).k();
                uo uoVar = new uo(new sr2(-1, -1, 0, true), false);
                uoVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = asd.a;
                obtain3.writeStrongBinder(nv5Var);
                asd.b(obtain3, (x23) obj3);
                asd.b(obtain3, uoVar);
                ((fn5) hn5Var).a(obtain3, 6);
                return;
            default:
                k3f k3fVar = new k3f((TaskCompletionSource) obj2, (byte) 2);
                yid yidVar = (yid) ((ngf) obj).k();
                Parcel R = yidVar.R();
                trd.d(R, k3fVar);
                R.writeStringArray((String[]) obj3);
                yidVar.W(R, 7);
                return;
        }
    }

    @Override // kq6
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // vc8
    public final void d(ArrayList arrayList) {
        rn2 rn2Var = (rn2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            cda cdaVar = (cda) arrayList.get(0);
            if (cdaVar.c != null) {
                rn2Var.f = new File(qe4.A(4), Utilities.b.nextInt() + ".jpg");
                Point c1 = ol.c1();
                Bitmap H = cr5.H(cdaVar.c, null, (float) c1.x, (float) c1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) rn2Var.f));
                ((g2d) rn2Var.e).b((File) rn2Var.f, H, true);
            }
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    public final yl0 e() {
        m67 m67Var = ((kra) this.b).d;
        if (m67Var != null) {
            return m67Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // hdd
    public final void f(ru2 ru2Var) {
        ted tedVar = (ted) this.b;
        ReentrantLock reentrantLock = tedVar.o;
        reentrantLock.lock();
        try {
            tedVar.m = ru2Var;
            tedVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // v2a
    public final void finish() {
        Point point = ol.q;
        if (point.x > point.y) {
            ((n5c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override // tlc
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        dh8 dh8Var = secretMediaViewer.E;
        if (dh8Var != null) {
            long U = dh8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override // hdd
    public final void g1(Bundle bundle) {
        ted tedVar = (ted) this.b;
        ReentrantLock reentrantLock = tedVar.o;
        reentrantLock.lock();
        try {
            tedVar.m = ru2.f;
            tedVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // e29
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                return new rz9(rz9.d, (Context) ((nz3) obj).b, "com.google.android.datatransport.events");
            default:
                return new mga((npa) ((d29) obj).get());
        }
    }

    @Override // e4a
    public final CharSequence getContentDescription() {
        oub oubVar = (oub) this.b;
        return String.valueOf(Math.round((oubVar.b.getProgress() * (oubVar.e - r0)) + oubVar.d));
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
            hsd.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = hsd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            hsd.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            hsd.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // tlc
    public final void i(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        dh8 dh8Var = secretMediaViewer.E;
        if (dh8Var != null) {
            dh8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
        }
    }

    @Override // e4a
    public final int i0() {
        oub oubVar = (oub) this.b;
        return oubVar.e - oubVar.d;
    }

    @Override // v2a
    public final void j(float f) {
        Point point = ol.q;
        if (point.x > point.y) {
            ((n5c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override // v2a
    public final void k(mh3 mh3Var) {
        r5c r5cVar = ((n5c) this.b).w0;
        HashSet hashSet = r5c.s1;
        r5cVar.Q0(mh3Var);
    }

    public final yl0 l() {
        m67 m67Var;
        kra kraVar = (kra) this.b;
        if (kraVar.a >= 1.0f || (m67Var = kraVar.d) == null) {
            return null;
        }
        return m67Var.getButtonsGlassColorProvider();
    }

    public final pnc m(Class cls) {
        String str;
        String a;
        zj2 a2 = ce9.a(cls);
        ys9 ys9Var = (ys9) this.b;
        Map map = zj2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = t2e.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = t2e.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return ys9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        of6.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // yl0
    public final int m0() {
        yl0 e = e();
        yl0 l = l();
        int m0 = e != null ? e.m0() : 0;
        if (l != null) {
            return lo2.f(((kra) this.b).a, l.m0(), m0);
        }
        return m0;
    }

    @Override // yl0
    public final float m1() {
        yl0 e = e();
        yl0 l = l();
        float m1 = e != null ? e.m1() : 0.0f;
        return l != null ? ol.S1(l.m1(), m1, ((kra) this.b).a) : m1;
    }

    @Override // e4a
    public final void n(boolean z, float f) {
        oub oubVar = (oub) this.b;
        oubVar.r.D0(Math.round(((oubVar.e - r0) * f) + oubVar.d));
    }

    public void o() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        jpd jpdVar = (jpd) this.b;
        jpdVar.getClass();
        ji6 ji6Var = jpd.i;
        Log.w(ji6Var.a, ji6Var.d("Fail to store SessionState", new Object[0]), exc);
        jpdVar.b(100);
    }

    public final boolean p() {
        idd iddVar = ((vcd) this.b).d;
        return iddVar != null && iddVar.g();
    }

    @Override // yl0
    public final int p1() {
        yl0 e = e();
        yl0 l = l();
        int p1 = e != null ? e.p1() : 0;
        if (l != null) {
            return lo2.f(((kra) this.b).a, l.p1(), p1);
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

    public final void r(int i, Object obj, f8f f8fVar) {
        tue tueVar = (tue) this.b;
        yoe yoeVar = (yoe) obj;
        tueVar.c(i, 2);
        int c = yoeVar.c();
        if (c == -1) {
            c = f8fVar.zzb(yoeVar);
            yoeVar.b(c);
        }
        tueVar.g(c);
        f8fVar.d(yoeVar, tueVar.a);
    }

    public final void s(int i, aue aueVar) {
        tue tueVar = (tue) this.b;
        tueVar.c(i, 2);
        tueVar.g(aueVar.i());
        tueVar.k(aueVar.b, aueVar.m(), aueVar.i());
    }

    @Override // kq6
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    public final void t(int i, Object obj, f8f f8fVar) {
        tue tueVar = (tue) this.b;
        tueVar.c(i, 3);
        f8fVar.d((yoe) obj, tueVar.a);
        tueVar.c(i, 4);
    }

    @Override // yl0
    public final int v0() {
        kra kraVar = (kra) this.b;
        yl0 e = e();
        int v0 = (e == null || !kraVar.d.g()) ? 0 : e.v0();
        yl0 l = l();
        if (l != null) {
            return lo2.f(kraVar.a, l.v0(), v0);
        }
        return v0;
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
        ((zp9) this.b).u0(true);
    }

    @Override // yl0
    public final float x0() {
        kra kraVar = (kra) this.b;
        yl0 e = e();
        yl0 l = l();
        float x0 = e != null ? e.x0() : -1.0f;
        float x02 = l != null ? l.x0() : x0;
        return (x02 < 0.0f || x0 < 0.0f) ? kraVar.a < 0.5f ? x02 : x0 : ol.S1(x02, x0, kraVar.a);
    }

    @Override // yl0
    public final int x1() {
        yl0 e = e();
        yl0 l = l();
        int x1 = e != null ? e.x1() : 0;
        if (l != null) {
            return lo2.f(((kra) this.b).a, l.x1(), x1);
        }
        return x1;
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        ((hm9) this.b).w0(i, i2, z);
    }

    @Override // hdd
    public final void z0(int i) {
        ted tedVar = (ted) this.b;
        ReentrantLock reentrantLock = tedVar.o;
        reentrantLock.lock();
        try {
            if (tedVar.n) {
                tedVar.n = false;
                tedVar.b.z0(i);
                tedVar.m = null;
                tedVar.l = null;
            } else {
                tedVar.n = true;
                tedVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kq6
    public final void c() {
    }

    @Override // kq6
    public final void flush() {
    }

    @Override // kq6
    public final void shutdown() {
    }

    @Override // kq6
    public final void start() {
    }

    @Override // pja
    public final void u() {
    }

    @Override // e4a
    public final void x() {
    }

    public /* synthetic */ yc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yc9(tue tueVar) {
        this.a = (byte) 29;
        Charset charset = oze.a;
        this.b = tueVar;
        tueVar.a = this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yc9(tnc tncVar, snc sncVar) {
        this(tncVar, sncVar, z33.b);
        this.a = (byte) 17;
        tncVar.getClass();
    }

    public /* synthetic */ yc9(r35 r35Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yc9(cs4 cs4Var) {
        this(cs4Var.f(), cs4Var.c(), cs4Var.d());
        this.a = (byte) 17;
        cs4Var.getClass();
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
    }

    @Override // e28
    public final float get() {
        return ((f9b) this.b).G;
    }

    @Override // ir5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
