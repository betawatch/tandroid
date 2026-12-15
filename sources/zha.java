// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zha implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ zha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        vj2 vj2Var;
        np5 np5Var = null;
        xpd xpdVar = null;
        switch (this.a) {
            case 0:
                int i = mp5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof np5)) {
                        lp5 lp5Var = new lp5();
                        lp5Var.a = iBinder;
                        np5Var = lp5Var;
                    } else {
                        np5Var = (np5) queryLocalInterface;
                    }
                }
                vj2 vj2Var2 = new vj2((Object) np5Var, (Object) componentName, (byte) 18);
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = vj2Var2;
                    if (oj7.s1(ilc.t0).U2() && (vj2Var = v11.b) != null) {
                        try {
                            ((lp5) ((np5) vj2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                bfd bfdVar = (bfd) this.b;
                bfdVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                bfdVar.a().post(new zed(this, iBinder));
                break;
            default:
                swd.g("BillingClientTesting", "Billing Override Service connected.");
                hyd hydVar = (hyd) this.b;
                int i2 = jpd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    xpdVar = queryLocalInterface2 instanceof xpd ? (xpd) queryLocalInterface2 : new bpd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                hydVar.E = xpdVar;
                hydVar.D = (byte) 2;
                int i3 = uyd.a;
                zxe c = uyd.c(26, xze.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                ugc ugcVar = hydVar.h;
                ugcVar.getClass();
                try {
                    ugcVar.K(c, (f1f) ugcVar.b);
                    break;
                } catch (Throwable th) {
                    swd.i("BillingLogger", "Unable to log.", th);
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
                bfd bfdVar = (bfd) this.b;
                bfdVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                bfdVar.a().post(new afd(this, b));
                break;
            default:
                swd.h("BillingClientTesting", "Billing Override Service disconnected.");
                hyd hydVar = (hyd) this.b;
                hydVar.E = null;
                hydVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ zha() {
        this.a = (byte) 0;
    }
}
