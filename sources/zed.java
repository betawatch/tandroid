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
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class zed implements me9, OnFailureListener, db6, r9, afa {
    public final /* synthetic */ byte a;
    public Object b;

    public zed(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    @Override // afa
    public final /* bridge */ /* synthetic */ void C(tda tdaVar) {
    }

    @Override // afa
    public final /* bridge */ /* synthetic */ void E(tda tdaVar, boolean z) {
        fsf fsfVar = new fsf(new fj8(4));
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, fsfVar);
        urf urfVar = (urf) dn2Var.e;
        x1f.h(urfVar);
        urfVar.a((ae1) tdaVar);
    }

    @Override // afa
    public final void F(tda tdaVar, int i) {
        fj8 fj8Var = new fj8(8);
        fj8Var.b = Integer.valueOf(i);
        fsf fsfVar = new fsf(fj8Var);
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, fsfVar);
        dn2Var.N();
    }

    @Override // afa
    public final void L(tda tdaVar, int i) {
        fj8 fj8Var = new fj8(5);
        fj8Var.b = Integer.valueOf(i);
        fsf fsfVar = new fsf(fj8Var);
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, fsfVar);
        dn2Var.N();
    }

    @Override // afa
    public final void Q(tda tdaVar, String str) {
        fsf fsfVar = new fsf(new fj8(7));
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, fsfVar);
        urf urfVar = (urf) dn2Var.e;
        x1f.h(urfVar);
        urfVar.a((ae1) tdaVar);
        urf urfVar2 = (urf) dn2Var.e;
        x1f.h(urfVar2);
        String str2 = urfVar2.k;
        if (str2 == null) {
            urfVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            urfVar2.b(4);
        }
    }

    @Override // afa
    public final void S(tda tdaVar, String str) {
        fsf fsfVar = new fsf(new fj8(4));
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, fsfVar);
        urf urfVar = (urf) dn2Var.e;
        x1f.h(urfVar);
        urfVar.a((ae1) tdaVar);
        urf urfVar2 = (urf) dn2Var.e;
        x1f.h(urfVar2);
        String str2 = urfVar2.k;
        if (str2 == null) {
            urfVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            urfVar2.b(4);
        }
    }

    @Override // db6
    public final void a(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        pm5 pm5Var = ((g35) obj).a;
        List list = locationResult.a;
        int size = list.size();
        pm5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    @Override // me9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                f9e f9eVar = new f9e((TaskCompletionSource) obj2, (byte) 0);
                ymf ymfVar = (ymf) ((yhf) obj).k();
                p29 p29Var = (p29) this.b;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(ymfVar.b);
                int i = xqd.a;
                obtain.writeStrongBinder(f9eVar);
                obtain.writeInt(1);
                p29Var.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    ymfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 5:
                e23 e23Var = (e23) this.b;
                su5 su5Var = new su5((TaskCompletionSource) obj2, (byte) 0);
                mm5 mm5Var = (mm5) ((bp5) obj).k();
                ho hoVar = new ho(new fr2(-1, -1, 0, true), false);
                hoVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = ard.a;
                obtain3.writeStrongBinder(su5Var);
                ard.b(obtain3, e23Var);
                ard.b(obtain3, hoVar);
                ((km5) mm5Var).a(obtain3, 6);
                return;
            default:
                m2f m2fVar = new m2f((TaskCompletionSource) obj2, (byte) 2);
                zhd zhdVar = (zhd) ((nff) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R = zhdVar.R();
                tqd.d(R, m2fVar);
                R.writeStringArray(strArr);
                zhdVar.W(R, 7);
                return;
        }
    }

    public final void b(int i, Object obj, g7f g7fVar) {
        vte vteVar = (vte) this.b;
        zne zneVar = (zne) obj;
        vteVar.c(i, 2);
        int c = zneVar.c();
        if (c == -1) {
            c = g7fVar.zzb(zneVar);
            zneVar.b(c);
        }
        vteVar.g(c);
        g7fVar.e(zneVar, vteVar.a);
    }

    public final void c(int i, bte bteVar) {
        vte vteVar = (vte) this.b;
        vteVar.c(i, 2);
        vteVar.g(bteVar.i());
        vteVar.k(bteVar.b, bteVar.m(), bteVar.i());
    }

    public final void d(int i, Object obj, g7f g7fVar) {
        vte vteVar = (vte) this.b;
        vteVar.c(i, 3);
        g7fVar.e((zne) obj, vteVar.a);
        vteVar.c(i, 4);
    }

    public final void e(IBinder iBinder) {
        synchronized (((HashMap) this.b)) {
            if (iBinder != null) {
                iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
            }
            new pse();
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
            hrd.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = hrd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            hrd.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            hrd.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // afa
    public final void o(tda tdaVar, int i) {
        fj8 fj8Var = new fj8(9);
        fj8Var.b = Integer.valueOf(i);
        dn2 dn2Var = (dn2) this.b;
        fj8Var.c = Boolean.valueOf(((bhd) dn2Var.c).c == 2);
        dn2.L(dn2Var, new fsf(fj8Var));
        dn2Var.N();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        jod jodVar = (jod) this.b;
        jodVar.getClass();
        oh6 oh6Var = jod.i;
        Log.w(oh6Var.a, oh6Var.d("Fail to store SessionState", new Object[0]), exc);
        jodVar.b(100);
    }

    @Override // afa
    public final void q(tda tdaVar) {
        ae1 ae1Var = (ae1) tdaVar;
        fj8 fj8Var = new fj8(2);
        dn2 dn2Var = (dn2) this.b;
        fj8Var.c = Boolean.valueOf(((bhd) dn2Var.c).c == 2);
        dn2.L(dn2Var, new fsf(fj8Var));
        urf urfVar = (urf) dn2Var.e;
        x1f.h(urfVar);
        urfVar.a(ae1Var);
        ae1Var.l = (osd) dn2Var.f;
    }

    @Override // afa
    public final void r(tda tdaVar, int i) {
        fj8 fj8Var = new fj8(6);
        fj8Var.b = Integer.valueOf(i);
        fsf fsfVar = new fsf(fj8Var);
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, fsfVar);
        urf urfVar = (urf) dn2Var.e;
        x1f.h(urfVar);
        urfVar.a((ae1) tdaVar);
    }

    public /* synthetic */ zed(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ zed(w25 w25Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zed(vte vteVar) {
        this.a = (byte) 7;
        Charset charset = qye.a;
        this.b = vteVar;
        vteVar.a = this;
    }
}
