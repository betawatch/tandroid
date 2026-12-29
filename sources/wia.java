// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wia implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ wia(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c57 c57Var;
        qp5 qp5Var = null;
        cgg cggVar = null;
        switch (this.a) {
            case 0:
                int i = pp5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof qp5)) {
                        op5 op5Var = new op5();
                        op5Var.a = iBinder;
                        qp5Var = op5Var;
                    } else {
                        qp5Var = (qp5) queryLocalInterface;
                    }
                }
                c57 c57Var2 = new c57(qp5Var, componentName, (byte) 20);
                if (((d21) ((WeakReference) this.b).get()) != null) {
                    f21.b = c57Var2;
                    if (mk7.w1(t9f.w0).W2() && (c57Var = f21.b) != null) {
                        try {
                            ((op5) ((qp5) c57Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            ug4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                l5g l5gVar = (l5g) this.b;
                l5gVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                l5gVar.a().post(new j5g(this, iBinder));
                break;
            default:
                xmg.g("BillingClientTesting", "Billing Override Service connected.");
                log logVar = (log) this.b;
                int i2 = ofg.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    cggVar = queryLocalInterface2 instanceof cgg ? (cgg) queryLocalInterface2 : new gfg(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                logVar.E = cggVar;
                logVar.D = (byte) 2;
                int i3 = yog.a;
                aoh c = yog.c(26, yph.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                uk9 uk9Var = logVar.h;
                uk9Var.getClass();
                try {
                    uk9Var.w1(c, (grh) uk9Var.b);
                    break;
                } catch (Throwable th) {
                    xmg.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((d21) ((WeakReference) this.b).get()) != null) {
                    f21.b = null;
                    break;
                }
                break;
            case 1:
                l5g l5gVar = (l5g) this.b;
                l5gVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                l5gVar.a().post(new k5g(this, b));
                break;
            default:
                xmg.h("BillingClientTesting", "Billing Override Service disconnected.");
                log logVar = (log) this.b;
                logVar.E = null;
                logVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ wia() {
        this.a = (byte) 0;
    }
}
