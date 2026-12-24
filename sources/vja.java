// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class vja implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ vja(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a57 a57Var;
        boolean z = false;
        yp5 yp5Var = null;
        ftd ftdVar = null;
        switch (this.a) {
            case 0:
                int i = xp5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof yp5)) {
                        wp5 wp5Var = new wp5();
                        wp5Var.a = iBinder;
                        yp5Var = wp5Var;
                    } else {
                        yp5Var = (yp5) queryLocalInterface;
                    }
                }
                a57 a57Var2 = new a57(yp5Var, componentName, z, (byte) 17);
                if (((q11) ((WeakReference) this.b).get()) != null) {
                    s11.b = a57Var2;
                    if (pk7.u1(znc.t0).V2() && (a57Var = s11.b) != null) {
                        try {
                            ((wp5) ((yp5) a57Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                lid lidVar = (lid) this.b;
                lidVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                lidVar.a().post(new jid(this, iBinder));
                break;
            default:
                d0e.g("BillingClientTesting", "Billing Override Service connected.");
                r1e r1eVar = (r1e) this.b;
                int i2 = rsd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    ftdVar = queryLocalInterface2 instanceof ftd ? (ftd) queryLocalInterface2 : new jsd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                r1eVar.E = ftdVar;
                r1eVar.D = (byte) 2;
                int i3 = e2e.a;
                h1f c = e2e.c(26, f3f.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                zob zobVar = r1eVar.h;
                zobVar.getClass();
                try {
                    zobVar.L(c, (n4f) zobVar.b);
                    break;
                } catch (Throwable th) {
                    d0e.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((q11) ((WeakReference) this.b).get()) != null) {
                    s11.b = null;
                    break;
                }
                break;
            case 1:
                lid lidVar = (lid) this.b;
                lidVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                lidVar.a().post(new kid(this, b));
                break;
            default:
                d0e.h("BillingClientTesting", "Billing Override Service disconnected.");
                r1e r1eVar = (r1e) this.b;
                r1eVar.E = null;
                r1eVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ vja() {
        this.a = (byte) 0;
    }
}
