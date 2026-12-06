// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yfa implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ yfa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        fj2 fj2Var;
        kn5 kn5Var = null;
        fnd fndVar = null;
        switch (this.a) {
            case 0:
                int i = jn5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof kn5)) {
                        in5 in5Var = new in5();
                        in5Var.a = iBinder;
                        kn5Var = in5Var;
                    } else {
                        kn5Var = (kn5) queryLocalInterface;
                    }
                }
                fj2 fj2Var2 = new fj2((Object) kn5Var, (Object) componentName, (byte) 18);
                if (((o11) ((WeakReference) this.b).get()) != null) {
                    q11.b = fj2Var2;
                    if (qh7.s1(uic.t0).U2() && (fj2Var = q11.b) != null) {
                        try {
                            ((in5) ((kn5) fj2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            if4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                kcd kcdVar = (kcd) this.b;
                kcdVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                kcdVar.a().post(new icd(this, iBinder));
                break;
            default:
                bud.g("BillingClientTesting", "Billing Override Service connected.");
                pvd pvdVar = (pvd) this.b;
                int i2 = rmd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    fndVar = queryLocalInterface2 instanceof fnd ? (fnd) queryLocalInterface2 : new jmd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                pvdVar.E = fndVar;
                pvdVar.D = (byte) 2;
                int i3 = cwd.a;
                hve c = cwd.c(26, fxe.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                bec becVar = pvdVar.h;
                becVar.getClass();
                try {
                    becVar.H(c, (nye) becVar.b);
                    break;
                } catch (Throwable th) {
                    bud.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((o11) ((WeakReference) this.b).get()) != null) {
                    q11.b = null;
                    break;
                }
                break;
            case 1:
                kcd kcdVar = (kcd) this.b;
                kcdVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                kcdVar.a().post(new jcd(this, b));
                break;
            default:
                bud.h("BillingClientTesting", "Billing Override Service disconnected.");
                pvd pvdVar = (pvd) this.b;
                pvdVar.E = null;
                pvdVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ yfa() {
        this.a = (byte) 0;
    }
}
