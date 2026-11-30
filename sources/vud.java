// default package

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.charset.Charset;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vud implements fa6, r9, hd9, vda {
    public final /* synthetic */ byte a;
    public Object b;

    public vud(sse sseVar) {
        this.a = (byte) 4;
        Charset charset = nxe.a;
        this.b = sseVar;
        sseVar.a = this;
    }

    @Override // fa6
    public final void R(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        sl5 sl5Var = ((i25) obj).a;
        List list = locationResult.a;
        int size = list.size();
        sl5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    public final void a(int i, Object obj, d6f d6fVar) {
        sse sseVar = (sse) this.b;
        wme wmeVar = (wme) obj;
        sseVar.c(i, 2);
        int c = wmeVar.c();
        if (c == -1) {
            c = d6fVar.zzb(wmeVar);
            wmeVar.b(c);
        }
        sseVar.g(c);
        d6fVar.d(wmeVar, sseVar.a);
    }

    @Override // hd9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 2:
                k13 k13Var = (k13) this.b;
                vt5 vt5Var = new vt5((TaskCompletionSource) obj2, (byte) 0);
                pl5 pl5Var = (pl5) ((fo5) obj).k();
                io ioVar = new io(new mq2(-1, -1, 0, true), false);
                ioVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i = wpd.a;
                obtain.writeStrongBinder(vt5Var);
                wpd.b(obtain, k13Var);
                wpd.b(obtain, ioVar);
                ((nl5) pl5Var).a(obtain, 6);
                break;
            default:
                j1f j1fVar = new j1f((TaskCompletionSource) obj2, (byte) 2);
                vgd vgdVar = (vgd) ((kef) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R = vgdVar.R();
                ppd.d(R, j1fVar);
                R.writeStringArray(strArr);
                vgdVar.W(R, 7);
                break;
        }
    }

    public final void b(int i, yre yreVar) {
        sse sseVar = (sse) this.b;
        sseVar.c(i, 2);
        sseVar.g(yreVar.i());
        sseVar.k(yreVar.b, yreVar.m(), yreVar.i());
    }

    @Override // vda
    public final void c(oca ocaVar, int i) {
        zh8 zh8Var = new zh8(9);
        zh8Var.b = Integer.valueOf(i);
        km2 km2Var = (km2) this.b;
        zh8Var.c = Boolean.valueOf(((xfd) km2Var.c).c == 2);
        km2.K(km2Var, new crf(zh8Var));
        km2Var.M();
    }

    @Override // vda
    public final void d(oca ocaVar) {
        od1 od1Var = (od1) ocaVar;
        zh8 zh8Var = new zh8(2);
        km2 km2Var = (km2) this.b;
        zh8Var.c = Boolean.valueOf(((xfd) km2Var.c).c == 2);
        km2.K(km2Var, new crf(zh8Var));
        rqf rqfVar = (rqf) km2Var.e;
        r0f.h(rqfVar);
        rqfVar.a(od1Var);
        od1Var.l = (a8e) km2Var.f;
    }

    @Override // vda
    public final void e(oca ocaVar, int i) {
        zh8 zh8Var = new zh8(6);
        zh8Var.b = Integer.valueOf(i);
        crf crfVar = new crf(zh8Var);
        km2 km2Var = (km2) this.b;
        km2.K(km2Var, crfVar);
        rqf rqfVar = (rqf) km2Var.e;
        r0f.h(rqfVar);
        rqfVar.a((od1) ocaVar);
    }

    public final void f(int i, Object obj, d6f d6fVar) {
        sse sseVar = (sse) this.b;
        sseVar.c(i, 3);
        d6fVar.d((wme) obj, sseVar.a);
        sseVar.c(i, 4);
    }

    @Override // vda
    public final /* bridge */ /* synthetic */ void h(oca ocaVar) {
    }

    @Override // vda
    public final /* bridge */ /* synthetic */ void j(oca ocaVar, boolean z) {
        crf crfVar = new crf(new zh8(4));
        km2 km2Var = (km2) this.b;
        km2.K(km2Var, crfVar);
        rqf rqfVar = (rqf) km2Var.e;
        r0f.h(rqfVar);
        rqfVar.a((od1) ocaVar);
    }

    @Override // r9
    public final void k(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = q9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            dqd.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = dqd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            dqd.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            dqd.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // vda
    public final void l(oca ocaVar, int i) {
        zh8 zh8Var = new zh8(8);
        zh8Var.b = Integer.valueOf(i);
        crf crfVar = new crf(zh8Var);
        km2 km2Var = (km2) this.b;
        km2.K(km2Var, crfVar);
        km2Var.M();
    }

    @Override // vda
    public final void m(oca ocaVar, int i) {
        zh8 zh8Var = new zh8(5);
        zh8Var.b = Integer.valueOf(i);
        crf crfVar = new crf(zh8Var);
        km2 km2Var = (km2) this.b;
        km2.K(km2Var, crfVar);
        km2Var.M();
    }

    @Override // vda
    public final void p(oca ocaVar, String str) {
        crf crfVar = new crf(new zh8(7));
        km2 km2Var = (km2) this.b;
        km2.K(km2Var, crfVar);
        rqf rqfVar = (rqf) km2Var.e;
        r0f.h(rqfVar);
        rqfVar.a((od1) ocaVar);
        rqf rqfVar2 = (rqf) km2Var.e;
        r0f.h(rqfVar2);
        String str2 = rqfVar2.k;
        if (str2 == null) {
            rqfVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            rqfVar2.b(4);
        }
    }

    @Override // vda
    public final void q(oca ocaVar, String str) {
        crf crfVar = new crf(new zh8(4));
        km2 km2Var = (km2) this.b;
        km2.K(km2Var, crfVar);
        rqf rqfVar = (rqf) km2Var.e;
        r0f.h(rqfVar);
        rqfVar.a((od1) ocaVar);
        rqf rqfVar2 = (rqf) km2Var.e;
        r0f.h(rqfVar2);
        String str2 = rqfVar2.k;
        if (str2 == null) {
            rqfVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            rqfVar2.b(4);
        }
    }

    public /* synthetic */ vud(sb4 sb4Var, String[] strArr) {
        this.a = (byte) 3;
        this.b = strArr;
    }

    public /* synthetic */ vud(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ vud() {
        this.a = (byte) 5;
    }
}
