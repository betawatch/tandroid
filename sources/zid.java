// default package

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class zid implements ui9, shd, OnFailureListener, se6, u9, kja {
    public final /* synthetic */ byte a;
    public Object b;

    public zid(fze fzeVar) {
        this.a = (byte) 9;
        Charset charset = a4f.a;
        this.b = fzeVar;
        fzeVar.a = this;
    }

    @Override // kja
    public final void C(dia diaVar, String str) {
        rxf rxfVar = new rxf(new mn8(7));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, rxfVar);
        gxf gxfVar = (gxf) mo2Var.e;
        n7f.h(gxfVar);
        gxfVar.a((af1) diaVar);
        gxf gxfVar2 = (gxf) mo2Var.e;
        n7f.h(gxfVar2);
        String str2 = gxfVar2.k;
        if (str2 == null) {
            gxfVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            gxfVar2.b(4);
        }
    }

    @Override // kja
    public final void D(dia diaVar, String str) {
        rxf rxfVar = new rxf(new mn8(4));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, rxfVar);
        gxf gxfVar = (gxf) mo2Var.e;
        n7f.h(gxfVar);
        gxfVar.a((af1) diaVar);
        gxf gxfVar2 = (gxf) mo2Var.e;
        n7f.h(gxfVar2);
        String str2 = gxfVar2.k;
        if (str2 == null) {
            gxfVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            gxfVar2.b(4);
        }
    }

    @Override // shd
    public final void a(mv2 mv2Var) {
        gjd gjdVar = (gjd) this.b;
        ReentrantLock reentrantLock = gjdVar.o;
        reentrantLock.lock();
        try {
            gjdVar.m = mv2Var;
            gjdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ui9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                sid sidVar = (sid) ((ihd) obj).k();
                hhd hhdVar = (hhd) this.b;
                Parcel c = sidVar.c();
                yhd.b(c, hhdVar);
                try {
                    sidVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 2:
                qee qeeVar = new qee((TaskCompletionSource) obj2, (byte) 0);
                ksf ksfVar = (ksf) ((jnf) obj).k();
                d79 d79Var = (d79) this.b;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(ksfVar.b);
                int i = iwd.a;
                obtain.writeStrongBinder(qeeVar);
                obtain.writeInt(1);
                d79Var.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    ksfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 7:
                t33 t33Var = (t33) this.b;
                ey5 ey5Var = new ey5((TaskCompletionSource) obj2, (byte) 0);
                yp5 yp5Var = (yp5) ((os5) obj).k();
                ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = lwd.a;
                obtain3.writeStrongBinder(ey5Var);
                lwd.b(obtain3, t33Var);
                lwd.b(obtain3, ipVar);
                ((wp5) yp5Var).a(obtain3, 6);
                return;
            default:
                w7f w7fVar = new w7f((TaskCompletionSource) obj2, (byte) 2);
                knd kndVar = (knd) ((ykf) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R = kndVar.R();
                ewd.d(R, w7fVar);
                R.writeStringArray(strArr);
                kndVar.W(R, 7);
                return;
        }
    }

    @Override // se6
    public final void b(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        bq5 bq5Var = ((p65) obj).a;
        List list = locationResult.a;
        int size = list.size();
        bq5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    @Override // shd
    public final void c(int i) {
        gjd gjdVar = (gjd) this.b;
        ReentrantLock reentrantLock = gjdVar.o;
        reentrantLock.lock();
        try {
            if (gjdVar.n) {
                gjdVar.n = false;
                gjdVar.b.c(i);
                gjdVar.m = null;
                gjdVar.l = null;
            } else {
                gjdVar.n = true;
                gjdVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // shd
    public final void d(Bundle bundle) {
        gjd gjdVar = (gjd) this.b;
        ReentrantLock reentrantLock = gjdVar.o;
        reentrantLock.lock();
        try {
            gjdVar.m = mv2.f;
            gjdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Object e() {
        if (gud.b == null) {
            gud.b = new e50();
        }
        synchronized (gud.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override // kja
    public final void f(dia diaVar, int i) {
        mn8 mn8Var = new mn8(9);
        mn8Var.b = Integer.valueOf(i);
        mo2 mo2Var = (mo2) this.b;
        mn8Var.c = Boolean.valueOf(((mmd) mo2Var.c).c == 2);
        mo2.L(mo2Var, new rxf(mn8Var));
        mo2Var.N();
    }

    @Override // u9
    public final void g(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = t9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            swd.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", uv7.R1);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = swd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            swd.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            swd.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    public final void h(int i, Object obj, rcf rcfVar) {
        fze fzeVar = (fze) this.b;
        kte kteVar = (kte) obj;
        fzeVar.c(i, 2);
        int c = kteVar.c();
        if (c == -1) {
            c = rcfVar.zzb(kteVar);
            kteVar.b(c);
        }
        fzeVar.g(c);
        rcfVar.e(kteVar, fzeVar.a);
    }

    public final void i(int i, mye myeVar) {
        fze fzeVar = (fze) this.b;
        fzeVar.c(i, 2);
        fzeVar.g(myeVar.i());
        fzeVar.k(myeVar.b, myeVar.m(), myeVar.i());
    }

    @Override // kja
    public final void j(dia diaVar) {
        af1 af1Var = (af1) diaVar;
        mn8 mn8Var = new mn8(2);
        mo2 mo2Var = (mo2) this.b;
        mn8Var.c = Boolean.valueOf(((mmd) mo2Var.c).c == 2);
        mo2.L(mo2Var, new rxf(mn8Var));
        gxf gxfVar = (gxf) mo2Var.e;
        n7f.h(gxfVar);
        gxfVar.a(af1Var);
        af1Var.l = (ejd) mo2Var.f;
    }

    public final void k(int i, Object obj, rcf rcfVar) {
        fze fzeVar = (fze) this.b;
        fzeVar.c(i, 3);
        rcfVar.e((kte) obj, fzeVar.a);
        fzeVar.c(i, 4);
    }

    @Override // kja
    public final void l(dia diaVar, int i) {
        mn8 mn8Var = new mn8(6);
        mn8Var.b = Integer.valueOf(i);
        rxf rxfVar = new rxf(mn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, rxfVar);
        gxf gxfVar = (gxf) mo2Var.e;
        n7f.h(gxfVar);
        gxfVar.a((af1) diaVar);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        utd utdVar = (utd) this.b;
        utdVar.getClass();
        el6 el6Var = utd.i;
        Log.w(el6Var.a, el6Var.d("Fail to store SessionState", new Object[0]), exc);
        utdVar.b(100);
    }

    @Override // kja
    public final /* bridge */ /* synthetic */ void r(dia diaVar) {
    }

    @Override // kja
    public final /* bridge */ /* synthetic */ void u(dia diaVar, boolean z) {
        rxf rxfVar = new rxf(new mn8(4));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, rxfVar);
        gxf gxfVar = (gxf) mo2Var.e;
        n7f.h(gxfVar);
        gxfVar.a((af1) diaVar);
    }

    @Override // kja
    public final void w(dia diaVar, int i) {
        mn8 mn8Var = new mn8(8);
        mn8Var.b = Integer.valueOf(i);
        rxf rxfVar = new rxf(mn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, rxfVar);
        mo2Var.N();
    }

    @Override // kja
    public final void y(dia diaVar, int i) {
        mn8 mn8Var = new mn8(5);
        mn8Var.b = Integer.valueOf(i);
        rxf rxfVar = new rxf(mn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, rxfVar);
        mo2Var.N();
    }

    public /* synthetic */ zid(f65 f65Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ zid(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ zid() {
        this.a = (byte) 10;
    }
}
