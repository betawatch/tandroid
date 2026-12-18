// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wpa implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ wpa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        o97 o97Var;
        boolean z = false;
        fu5 fu5Var = null;
        f0e f0eVar = null;
        switch (this.a) {
            case 0:
                int i = eu5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof fu5)) {
                        du5 du5Var = new du5();
                        du5Var.a = iBinder;
                        fu5Var = du5Var;
                    } else {
                        fu5Var = (fu5) queryLocalInterface;
                    }
                }
                o97 o97Var2 = new o97(fu5Var, componentName, z);
                if (((j21) ((WeakReference) this.b).get()) != null) {
                    l21.b = o97Var2;
                    if (ep7.s1(ztc.w0).U2() && (o97Var = l21.b) != null) {
                        try {
                            ((du5) ((fu5) o97Var.a)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                npd npdVar = (npd) this.b;
                npdVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                npdVar.a().post(new lpd(this, iBinder));
                break;
            default:
                z6e.g("BillingClientTesting", "Billing Override Service connected.");
                n8e n8eVar = (n8e) this.b;
                int i2 = rzd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    f0eVar = queryLocalInterface2 instanceof f0e ? (f0e) queryLocalInterface2 : new jzd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                n8eVar.E = f0eVar;
                n8eVar.D = (byte) 2;
                int i3 = a9e.a;
                g8f c = a9e.c(26, eaf.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                iga igaVar = n8eVar.h;
                igaVar.getClass();
                try {
                    igaVar.Y(c, (mbf) igaVar.b);
                    break;
                } catch (Throwable th) {
                    z6e.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((j21) ((WeakReference) this.b).get()) != null) {
                    l21.b = null;
                    break;
                }
                break;
            case 1:
                npd npdVar = (npd) this.b;
                npdVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                npdVar.a().post(new mpd(this, b));
                break;
            default:
                z6e.h("BillingClientTesting", "Billing Override Service disconnected.");
                n8e n8eVar = (n8e) this.b;
                n8eVar.E = null;
                n8eVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ wpa() {
        this.a = (byte) 0;
    }
}
