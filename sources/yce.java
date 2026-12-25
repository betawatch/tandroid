// default package

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yce implements dl6, u9, iq9, yra {
    public final /* synthetic */ byte a;
    public Object b;

    public yce(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    @Override // yra
    public final void a(rqa rqaVar, int i) {
        ou8 ou8Var = new ou8(9);
        ou8Var.b = Integer.valueOf(i);
        pq2 pq2Var = (pq2) this.b;
        ou8Var.c = Boolean.valueOf(((byd) pq2Var.c).c == 2);
        pq2.L(pq2Var, new a9g(ou8Var));
        pq2Var.N();
    }

    @Override // iq9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 3:
                y53 y53Var = (y53) this.b;
                l46 l46Var = new l46((TaskCompletionSource) obj2, (byte) 0);
                tv5 tv5Var = (tv5) ((jy5) obj).k();
                jq jqVar = new jq(new tu2(-1, -1, 0, true), false);
                jqVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i = y7e.a;
                obtain.writeStrongBinder(l46Var);
                y7e.b(obtain, y53Var);
                y7e.b(obtain, jqVar);
                ((rv5) tv5Var).a(obtain, 6);
                break;
            default:
                hjf hjfVar = new hjf((TaskCompletionSource) obj2, (byte) 2);
                zyd zydVar = (zyd) ((jwf) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R = zydVar.R();
                r7e.d(R, hjfVar);
                R.writeStringArray(strArr);
                zydVar.W(R, 7);
                break;
        }
    }

    @Override // yra
    public final void b(rqa rqaVar) {
        pg1 pg1Var = (pg1) rqaVar;
        ou8 ou8Var = new ou8(2);
        pq2 pq2Var = (pq2) this.b;
        ou8Var.c = Boolean.valueOf(((byd) pq2Var.c).c == 2);
        pq2.L(pq2Var, new a9g(ou8Var));
        p8g p8gVar = (p8g) pq2Var.e;
        rjf.h(p8gVar);
        p8gVar.a(pg1Var);
        pg1Var.l = (awd) pq2Var.f;
    }

    @Override // dl6
    public final void c(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        wv5 wv5Var = ((ic5) obj).a;
        List list = locationResult.a;
        int size = list.size();
        wv5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    @Override // yra
    public final void d(rqa rqaVar, int i) {
        ou8 ou8Var = new ou8(6);
        ou8Var.b = Integer.valueOf(i);
        a9g a9gVar = new a9g(ou8Var);
        pq2 pq2Var = (pq2) this.b;
        pq2.L(pq2Var, a9gVar);
        p8g p8gVar = (p8g) pq2Var.e;
        rjf.h(p8gVar);
        p8gVar.a((pg1) rqaVar);
    }

    @Override // yra
    public final /* bridge */ /* synthetic */ void e(rqa rqaVar) {
    }

    @Override // yra
    public final /* bridge */ /* synthetic */ void f(rqa rqaVar, boolean z) {
        a9g a9gVar = new a9g(new ou8(4));
        pq2 pq2Var = (pq2) this.b;
        pq2.L(pq2Var, a9gVar);
        p8g p8gVar = (p8g) pq2Var.e;
        rjf.h(p8gVar);
        p8gVar.a((pg1) rqaVar);
    }

    public final void g(int i, Object obj, bof bofVar) {
        qaf qafVar = (qaf) this.b;
        v4f v4fVar = (v4f) obj;
        qafVar.c(i, 2);
        int c = v4fVar.c();
        if (c == -1) {
            c = bofVar.zzb(v4fVar);
            v4fVar.b(c);
        }
        qafVar.g(c);
        bofVar.d(v4fVar, qafVar.a);
    }

    public final void h(int i, x9f x9fVar) {
        qaf qafVar = (qaf) this.b;
        qafVar.c(i, 2);
        qafVar.g(x9fVar.g());
        qafVar.k(x9fVar.b, x9fVar.m(), x9fVar.g());
    }

    public final void i(int i, Object obj, bof bofVar) {
        qaf qafVar = (qaf) this.b;
        qafVar.c(i, 3);
        bofVar.d((v4f) obj, qafVar.a);
        qafVar.c(i, 4);
    }

    @Override // yra
    public final void j(rqa rqaVar, int i) {
        ou8 ou8Var = new ou8(8);
        ou8Var.b = Integer.valueOf(i);
        a9g a9gVar = new a9g(ou8Var);
        pq2 pq2Var = (pq2) this.b;
        pq2.L(pq2Var, a9gVar);
        pq2Var.N();
    }

    @Override // yra
    public final void k(rqa rqaVar, int i) {
        ou8 ou8Var = new ou8(5);
        ou8Var.b = Integer.valueOf(i);
        a9g a9gVar = new a9g(ou8Var);
        pq2 pq2Var = (pq2) this.b;
        pq2.L(pq2Var, a9gVar);
        pq2Var.N();
    }

    public final void l(IBinder iBinder) {
        synchronized (((HashMap) this.b)) {
            if (iBinder != null) {
                iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
            }
            new l9f();
            for (Map.Entry entry : ((HashMap) this.b).entrySet()) {
                if (entry.getValue() != null) {
                    throw new ClassCastException();
                }
                try {
                    throw null;
                } catch (RemoteException unused) {
                    Log.w("WearableClient", "onPostInitHandler: Didn't add: " + String.valueOf(entry.getKey()) + "/null");
                }
            }
        }
    }

    @Override // u9
    public final void q(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = t9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            f8e.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", v28.R1);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = f8e.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.S;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            f8e.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            f8e.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // yra
    public final void w(rqa rqaVar, String str) {
        a9g a9gVar = new a9g(new ou8(7));
        pq2 pq2Var = (pq2) this.b;
        pq2.L(pq2Var, a9gVar);
        p8g p8gVar = (p8g) pq2Var.e;
        rjf.h(p8gVar);
        p8gVar.a((pg1) rqaVar);
        p8g p8gVar2 = (p8g) pq2Var.e;
        rjf.h(p8gVar2);
        String str2 = p8gVar2.k;
        if (str2 == null) {
            p8gVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            p8gVar2.b(4);
        }
    }

    @Override // yra
    public final void z(rqa rqaVar, String str) {
        a9g a9gVar = new a9g(new ou8(4));
        pq2 pq2Var = (pq2) this.b;
        pq2.L(pq2Var, a9gVar);
        p8g p8gVar = (p8g) pq2Var.e;
        rjf.h(p8gVar);
        p8gVar.a((pg1) rqaVar);
        p8g p8gVar2 = (p8g) pq2Var.e;
        rjf.h(p8gVar2);
        String str2 = p8gVar2.k;
        if (str2 == null) {
            p8gVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            p8gVar2.b(4);
        }
    }

    public /* synthetic */ yce(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ yce(fj4 fj4Var, String[] strArr) {
        this.a = (byte) 4;
        this.b = strArr;
    }

    public yce(qaf qafVar) {
        this.a = (byte) 5;
        Charset charset = lff.a;
        this.b = qafVar;
        qafVar.a = this;
    }
}
