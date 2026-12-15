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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xid implements si9, qhd, OnFailureListener, qe6, u9, ija {
    public final /* synthetic */ byte a;
    public Object b;

    public xid(dze dzeVar) {
        this.a = (byte) 9;
        Charset charset = y3f.a;
        this.b = dzeVar;
        dzeVar.a = this;
    }

    @Override // ija
    public final void C(bia biaVar, String str) {
        pxf pxfVar = new pxf(new kn8(7));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, pxfVar);
        exf exfVar = (exf) mo2Var.e;
        l7f.h(exfVar);
        exfVar.a((af1) biaVar);
        exf exfVar2 = (exf) mo2Var.e;
        l7f.h(exfVar2);
        String str2 = exfVar2.k;
        if (str2 == null) {
            exfVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            exfVar2.b(4);
        }
    }

    @Override // ija
    public final void D(bia biaVar, String str) {
        pxf pxfVar = new pxf(new kn8(4));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, pxfVar);
        exf exfVar = (exf) mo2Var.e;
        l7f.h(exfVar);
        exfVar.a((af1) biaVar);
        exf exfVar2 = (exf) mo2Var.e;
        l7f.h(exfVar2);
        String str2 = exfVar2.k;
        if (str2 == null) {
            exfVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            exfVar2.b(4);
        }
    }

    @Override // qhd
    public final void a(mv2 mv2Var) {
        ejd ejdVar = (ejd) this.b;
        ReentrantLock reentrantLock = ejdVar.o;
        reentrantLock.lock();
        try {
            ejdVar.m = mv2Var;
            ejdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // si9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                qid qidVar = (qid) ((ghd) obj).k();
                fhd fhdVar = (fhd) this.b;
                Parcel c = qidVar.c();
                whd.b(c, fhdVar);
                try {
                    qidVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 2:
                oee oeeVar = new oee((TaskCompletionSource) obj2, (byte) 0);
                isf isfVar = (isf) ((hnf) obj).k();
                b79 b79Var = (b79) this.b;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(isfVar.b);
                int i = gwd.a;
                obtain.writeStrongBinder(oeeVar);
                obtain.writeInt(1);
                b79Var.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    isfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 7:
                t33 t33Var = (t33) this.b;
                cy5 cy5Var = new cy5((TaskCompletionSource) obj2, (byte) 0);
                wp5 wp5Var = (wp5) ((ms5) obj).k();
                ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = jwd.a;
                obtain3.writeStrongBinder(cy5Var);
                jwd.b(obtain3, t33Var);
                jwd.b(obtain3, ipVar);
                ((up5) wp5Var).a(obtain3, 6);
                return;
            default:
                u7f u7fVar = new u7f((TaskCompletionSource) obj2, (byte) 2);
                ind indVar = (ind) ((wkf) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R = indVar.R();
                cwd.d(R, u7fVar);
                R.writeStringArray(strArr);
                indVar.W(R, 7);
                return;
        }
    }

    @Override // qe6
    public final void b(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        zp5 zp5Var = ((n65) obj).a;
        List list = locationResult.a;
        int size = list.size();
        zp5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    @Override // qhd
    public final void c(int i) {
        ejd ejdVar = (ejd) this.b;
        ReentrantLock reentrantLock = ejdVar.o;
        reentrantLock.lock();
        try {
            if (ejdVar.n) {
                ejdVar.n = false;
                ejdVar.b.c(i);
                ejdVar.m = null;
                ejdVar.l = null;
            } else {
                ejdVar.n = true;
                ejdVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // qhd
    public final void d(Bundle bundle) {
        ejd ejdVar = (ejd) this.b;
        ReentrantLock reentrantLock = ejdVar.o;
        reentrantLock.lock();
        try {
            ejdVar.m = mv2.f;
            ejdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Object e() {
        if (eud.b == null) {
            eud.b = new e50();
        }
        synchronized (eud.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override // ija
    public final void f(bia biaVar, int i) {
        kn8 kn8Var = new kn8(9);
        kn8Var.b = Integer.valueOf(i);
        mo2 mo2Var = (mo2) this.b;
        kn8Var.c = Boolean.valueOf(((kmd) mo2Var.c).c == 2);
        mo2.L(mo2Var, new pxf(kn8Var));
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
            qwd.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", sv7.R1);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = qwd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            qwd.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            qwd.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    public final void h(int i, Object obj, pcf pcfVar) {
        dze dzeVar = (dze) this.b;
        ite iteVar = (ite) obj;
        dzeVar.c(i, 2);
        int c = iteVar.c();
        if (c == -1) {
            c = pcfVar.zzb(iteVar);
            iteVar.b(c);
        }
        dzeVar.g(c);
        pcfVar.e(iteVar, dzeVar.a);
    }

    public final void i(int i, kye kyeVar) {
        dze dzeVar = (dze) this.b;
        dzeVar.c(i, 2);
        dzeVar.g(kyeVar.i());
        dzeVar.k(kyeVar.b, kyeVar.m(), kyeVar.i());
    }

    @Override // ija
    public final void j(bia biaVar) {
        af1 af1Var = (af1) biaVar;
        kn8 kn8Var = new kn8(2);
        mo2 mo2Var = (mo2) this.b;
        kn8Var.c = Boolean.valueOf(((kmd) mo2Var.c).c == 2);
        mo2.L(mo2Var, new pxf(kn8Var));
        exf exfVar = (exf) mo2Var.e;
        l7f.h(exfVar);
        exfVar.a(af1Var);
        af1Var.l = (cjd) mo2Var.f;
    }

    public final void k(int i, Object obj, pcf pcfVar) {
        dze dzeVar = (dze) this.b;
        dzeVar.c(i, 3);
        pcfVar.e((ite) obj, dzeVar.a);
        dzeVar.c(i, 4);
    }

    @Override // ija
    public final void l(bia biaVar, int i) {
        kn8 kn8Var = new kn8(6);
        kn8Var.b = Integer.valueOf(i);
        pxf pxfVar = new pxf(kn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, pxfVar);
        exf exfVar = (exf) mo2Var.e;
        l7f.h(exfVar);
        exfVar.a((af1) biaVar);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        std stdVar = (std) this.b;
        stdVar.getClass();
        cl6 cl6Var = std.i;
        Log.w(cl6Var.a, cl6Var.d("Fail to store SessionState", new Object[0]), exc);
        stdVar.b(100);
    }

    @Override // ija
    public final /* bridge */ /* synthetic */ void r(bia biaVar) {
    }

    @Override // ija
    public final /* bridge */ /* synthetic */ void u(bia biaVar, boolean z) {
        pxf pxfVar = new pxf(new kn8(4));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, pxfVar);
        exf exfVar = (exf) mo2Var.e;
        l7f.h(exfVar);
        exfVar.a((af1) biaVar);
    }

    @Override // ija
    public final void w(bia biaVar, int i) {
        kn8 kn8Var = new kn8(8);
        kn8Var.b = Integer.valueOf(i);
        pxf pxfVar = new pxf(kn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, pxfVar);
        mo2Var.N();
    }

    @Override // ija
    public final void y(bia biaVar, int i) {
        kn8 kn8Var = new kn8(5);
        kn8Var.b = Integer.valueOf(i);
        pxf pxfVar = new pxf(kn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, pxfVar);
        mo2Var.N();
    }

    public /* synthetic */ xid(d65 d65Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ xid(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ xid() {
        this.a = (byte) 10;
    }
}
