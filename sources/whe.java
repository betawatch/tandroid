// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.Scroller;
import androidx.appcompat.widget.Toolbar;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class whe implements OnCompleteListener, j05, n97, n4, fxf, pj9, c8g, OnFailureListener, ye6, s9, cka {
    public final /* synthetic */ byte a;
    public Object b;

    public whe(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                break;
            default:
                this.b = new SparseArray();
                break;
        }
    }

    @Override // cka
    public final /* bridge */ /* synthetic */ void B(aja ajaVar) {
    }

    @Override // cka
    public final /* bridge */ /* synthetic */ void C(aja ajaVar, boolean z) {
        rni rniVar = new rni(new so8(4));
        vn2 vn2Var = (vn2) this.b;
        vn2.O(vn2Var, rniVar);
        gni gniVar = (gni) vn2Var.e;
        ryh.h(gniVar);
        gniVar.a((df1) ajaVar);
    }

    @Override // cka
    public final void D(aja ajaVar, int i) {
        so8 so8Var = new so8(8);
        so8Var.b = Integer.valueOf(i);
        rni rniVar = new rni(so8Var);
        vn2 vn2Var = (vn2) this.b;
        vn2.O(vn2Var, rniVar);
        vn2Var.Q();
    }

    @Override // c8g
    public final void I(int i) {
        q9g q9gVar = (q9g) this.b;
        ReentrantLock reentrantLock = q9gVar.o;
        reentrantLock.lock();
        try {
            if (q9gVar.n) {
                q9gVar.n = false;
                q9gVar.b.I(i);
                q9gVar.m = null;
                q9gVar.l = null;
            } else {
                q9gVar.n = true;
                q9gVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // cka
    public final void T(aja ajaVar, int i) {
        so8 so8Var = new so8(5);
        so8Var.b = Integer.valueOf(i);
        rni rniVar = new rni(so8Var);
        vn2 vn2Var = (vn2) this.b;
        vn2.O(vn2Var, rniVar);
        vn2Var.Q();
    }

    @Override // c8g
    public final void V(Bundle bundle) {
        q9g q9gVar = (q9g) this.b;
        ReentrantLock reentrantLock = q9gVar.o;
        reentrantLock.lock();
        try {
            q9gVar.m = wu2.f;
            q9gVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // pj9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 9:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                c9g c9gVar = (c9g) ((s7g) obj).k();
                r7g r7gVar = (r7g) this.b;
                Parcel c = c9gVar.c();
                i8g.b(c, r7gVar);
                try {
                    c9gVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 11:
                t4h t4hVar = new t4h((TaskCompletionSource) obj2, (byte) 0);
                kii kiiVar = (kii) ((jdi) obj).k();
                d89 d89Var = (d89) this.b;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(kiiVar.b);
                int i = nmg.a;
                obtain.writeStrongBinder(t4hVar);
                obtain.writeInt(1);
                d89Var.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    kiiVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 15:
                x23 x23Var = (x23) this.b;
                ty5 ty5Var = new ty5((TaskCompletionSource) obj2, (byte) 0);
                bq5 bq5Var = (bq5) ((rs5) obj).k();
                up upVar = new up(new zr2(-1, -1, 0, true), false);
                upVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = qmg.a;
                obtain3.writeStrongBinder(ty5Var);
                qmg.b(obtain3, x23Var);
                qmg.b(obtain3, upVar);
                ((zp5) bq5Var).a(obtain3, 6);
                return;
            default:
                xxh xxhVar = new xxh((TaskCompletionSource) obj2, (byte) 2);
                qdg qdgVar = (qdg) ((zai) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R = qdgVar.R();
                jmg.d(R, xxhVar);
                R.writeStringArray(strArr);
                qdgVar.W(R, 7);
                return;
        }
    }

    @Override // fxf
    public final void b(File file, Bitmap bitmap, boolean z) {
        ooe ooeVar = new ooe(new nxf(file, file, ""), bitmap, false);
        WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
        ooeVar.p1(0L);
        wallpapersListActivity.presentFragment(ooeVar, z);
    }

    public final boolean c() {
        d8g d8gVar = ((q7g) this.b).d;
        return d8gVar != null && d8gVar.g();
    }

    public final void d() {
        jlf jlfVar = (jlf) this.b;
        if (jlfVar.s0 != 17) {
            if (jlfVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                jlfVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    jlfVar.i(new zff(this, (byte) 10));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(jlfVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", jlfVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", jlfVar.X0);
        intent.putExtra("can_video_call", jlfVar.X0);
        intent.putExtra("account", jlfVar.a);
        try {
            jlfVar.b.startService(intent);
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    public final void e() {
        jlf jlfVar = (jlf) this.b;
        if (jlfVar.s0 == 17) {
            jlfVar.x0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            jlfVar.x0.b();
        }
    }

    public final void f(int i, Object obj, s2i s2iVar) {
        gph gphVar = (gph) this.b;
        ljh ljhVar = (ljh) obj;
        gphVar.c(i, 2);
        int c = ljhVar.c();
        if (c == -1) {
            c = s2iVar.zzb(ljhVar);
            ljhVar.b(c);
        }
        gphVar.g(c);
        s2iVar.d(ljhVar, gphVar.a);
    }

    @Override // cka
    public final void g(aja ajaVar, int i) {
        so8 so8Var = new so8(9);
        so8Var.b = Integer.valueOf(i);
        vn2 vn2Var = (vn2) this.b;
        so8Var.c = Boolean.valueOf(((scg) vn2Var.c).c == 2);
        vn2.O(vn2Var, new rni(so8Var));
        vn2Var.Q();
    }

    @Override // c8g
    public final void h(wu2 wu2Var) {
        q9g q9gVar = (q9g) this.b;
        ReentrantLock reentrantLock = q9gVar.o;
        reentrantLock.lock();
        try {
            q9gVar.m = wu2Var;
            q9gVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void i(int i, noh nohVar) {
        gph gphVar = (gph) this.b;
        gphVar.c(i, 2);
        gphVar.g(nohVar.g());
        gphVar.k(nohVar.b, nohVar.m(), nohVar.g());
    }

    @Override // n97
    public final boolean j(p97 p97Var, MenuItem menuItem) {
        return false;
    }

    @Override // cka
    public final void k(aja ajaVar) {
        df1 df1Var = (df1) ajaVar;
        so8 so8Var = new so8(2);
        vn2 vn2Var = (vn2) this.b;
        so8Var.c = Boolean.valueOf(((scg) vn2Var.c).c == 2);
        vn2.O(vn2Var, new rni(so8Var));
        gni gniVar = (gni) vn2Var.e;
        ryh.h(gniVar);
        gniVar.a(df1Var);
        df1Var.l = (q8b) vn2Var.f;
    }

    public final void l(int i, Object obj, s2i s2iVar) {
        gph gphVar = (gph) this.b;
        gphVar.c(i, 3);
        s2iVar.d((ljh) obj, gphVar.a);
        gphVar.c(i, 4);
    }

    @Override // n97
    public final void n(p97 p97Var) {
        Toolbar toolbar = (Toolbar) this.b;
        c9 c9Var = toolbar.a.N;
        if (c9Var == null || !c9Var.g()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.d0.c).iterator();
            while (it.hasNext()) {
                ((vu4) it.next()).a.t();
            }
        }
    }

    @Override // cka
    public final void n0(aja ajaVar, String str) {
        rni rniVar = new rni(new so8(7));
        vn2 vn2Var = (vn2) this.b;
        vn2.O(vn2Var, rniVar);
        gni gniVar = (gni) vn2Var.e;
        ryh.h(gniVar);
        gniVar.a((df1) ajaVar);
        gni gniVar2 = (gni) vn2Var.e;
        ryh.h(gniVar2);
        String str2 = gniVar2.k;
        if (str2 == null) {
            gniVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            gniVar2.b(4);
        }
    }

    @Override // cka
    public final void o0(aja ajaVar, String str) {
        rni rniVar = new rni(new so8(4));
        vn2 vn2Var = (vn2) this.b;
        vn2.O(vn2Var, rniVar);
        gni gniVar = (gni) vn2Var.e;
        ryh.h(gniVar);
        gniVar.a((df1) ajaVar);
        gni gniVar2 = (gni) vn2Var.e;
        ryh.h(gniVar2);
        String str2 = gniVar2.k;
        if (str2 == null) {
            gniVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            gniVar2.b(4);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        mc1 mc1Var = (mc1) this.b;
        Exception exception = task.getException();
        if (exception != null) {
            mc1Var.resumeWith(new bo9(exception));
        } else if (task.isCanceled()) {
            mc1Var.m(null);
        } else {
            mc1Var.resumeWith(task.getResult());
        }
    }

    @Override // j05
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((ooe) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        xjg xjgVar = (xjg) this.b;
        xjgVar.getClass();
        zl6 zl6Var = xjg.i;
        Log.w(zl6Var.a, zl6Var.d("Fail to store SessionState", new Object[0]), exc);
        xjgVar.b(100);
    }

    @Override // j05
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ooe ooeVar = (ooe) this.b;
        Scroller scroller = ooeVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        ooeVar.c.fling((int) ooeVar.c2, 0, Math.round(-f), Math.round(f2), 0, (int) ooeVar.b2, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ooeVar.C0.postInvalidate();
        return true;
    }

    @Override // j05
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ooe ooeVar = (ooe) this.b;
        Scroller scroller = ooeVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        ooeVar.c2 = Utilities.i(ooeVar.c2 + f, ooeVar.b2, 0.0f);
        ooeVar.f1();
        ooeVar.C0.invalidate();
        return true;
    }

    @Override // j05
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // ye6
    public final void q(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        eq5 eq5Var = ((e85) obj).a;
        List list = locationResult.a;
        int size = list.size();
        eq5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    @Override // cka
    public final void s(aja ajaVar, int i) {
        so8 so8Var = new so8(6);
        so8Var.b = Integer.valueOf(i);
        rni rniVar = new rni(so8Var);
        vn2 vn2Var = (vn2) this.b;
        vn2.O(vn2Var, rniVar);
        gni gniVar = (gni) vn2Var.e;
        ryh.h(gniVar);
        gniVar.a((df1) ajaVar);
    }

    @Override // s9
    public final void v(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        r9 r9Var = (r9) obj;
        Intent intent = r9Var.b;
        int i = r9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            xmg.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", ex7.R1);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = xmg.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.S;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            xmg.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            xmg.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    public /* synthetic */ whe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public whe(gph gphVar) {
        this.a = (byte) 17;
        Charset charset = buh.a;
        this.b = gphVar;
        gphVar.a = this;
    }

    @Override // fxf
    public final void a() {
    }

    @Override // j05
    public final void f0() {
    }

    public /* synthetic */ whe(u75 u75Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // j05
    public final void onLongPress(MotionEvent motionEvent) {
    }
}
