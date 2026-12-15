// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xha implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ xha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        vj2 vj2Var;
        lp5 lp5Var = null;
        vpd vpdVar = null;
        switch (this.a) {
            case 0:
                int i = kp5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof lp5)) {
                        jp5 jp5Var = new jp5();
                        jp5Var.a = iBinder;
                        lp5Var = jp5Var;
                    } else {
                        lp5Var = (lp5) queryLocalInterface;
                    }
                }
                vj2 vj2Var2 = new vj2((Object) lp5Var, (Object) componentName, (byte) 18);
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = vj2Var2;
                    if (mj7.s1(glc.t0).U2() && (vj2Var = v11.b) != null) {
                        try {
                            ((jp5) ((lp5) vj2Var.b)).b();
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
                zed zedVar = (zed) this.b;
                zedVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                zedVar.a().post(new xed(this, iBinder));
                break;
            default:
                qwd.g("BillingClientTesting", "Billing Override Service connected.");
                fyd fydVar = (fyd) this.b;
                int i2 = hpd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    vpdVar = queryLocalInterface2 instanceof vpd ? (vpd) queryLocalInterface2 : new zod(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                fydVar.E = vpdVar;
                fydVar.D = (byte) 2;
                int i3 = syd.a;
                xxe c = syd.c(26, vze.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                sgc sgcVar = fydVar.h;
                sgcVar.getClass();
                try {
                    sgcVar.K(c, (d1f) sgcVar.b);
                    break;
                } catch (Throwable th) {
                    qwd.i("BillingLogger", "Unable to log.", th);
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
                zed zedVar = (zed) this.b;
                zedVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                zedVar.a().post(new yed(this, b));
                break;
            default:
                qwd.h("BillingClientTesting", "Billing Override Service disconnected.");
                fyd fydVar = (fyd) this.b;
                fydVar.E = null;
                fydVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ xha() {
        this.a = (byte) 0;
    }
}
