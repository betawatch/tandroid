// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wha implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ wha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        vj2 vj2Var;
        kp5 kp5Var = null;
        tpd tpdVar = null;
        switch (this.a) {
            case 0:
                int i = jp5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof kp5)) {
                        ip5 ip5Var = new ip5();
                        ip5Var.a = iBinder;
                        kp5Var = ip5Var;
                    } else {
                        kp5Var = (kp5) queryLocalInterface;
                    }
                }
                vj2 vj2Var2 = new vj2((Object) kp5Var, (Object) componentName, (byte) 18);
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = vj2Var2;
                    if (lj7.s1(dlc.t0).U2() && (vj2Var = v11.b) != null) {
                        try {
                            ((ip5) ((kp5) vj2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            bg4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                xed xedVar = (xed) this.b;
                xedVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                xedVar.a().post(new ved(this, iBinder));
                break;
            default:
                owd.g("BillingClientTesting", "Billing Override Service connected.");
                dyd dydVar = (dyd) this.b;
                int i2 = fpd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    tpdVar = queryLocalInterface2 instanceof tpd ? (tpd) queryLocalInterface2 : new xod(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                dydVar.E = tpdVar;
                dydVar.D = (byte) 2;
                int i3 = qyd.a;
                vxe c = qyd.c(26, tze.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qgc qgcVar = dydVar.h;
                qgcVar.getClass();
                try {
                    qgcVar.K(c, (b1f) qgcVar.b);
                    break;
                } catch (Throwable th) {
                    owd.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = null;
                    break;
                }
                break;
            case 1:
                xed xedVar = (xed) this.b;
                xedVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                xedVar.a().post(new wed(this, b));
                break;
            default:
                owd.h("BillingClientTesting", "Billing Override Service disconnected.");
                dyd dydVar = (dyd) this.b;
                dydVar.E = null;
                dydVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ wha() {
        this.a = (byte) 0;
    }
}
