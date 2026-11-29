// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wkd implements ServiceConnection {
    public final wi0 a;
    public final ild b;
    public final ild c;
    public final /* synthetic */ vi0 d;

    public wkd(vi0 vi0Var, wi0 wi0Var) {
        this.d = vi0Var;
        oid oidVar = vi0Var.B;
        this.b = new ild(oidVar);
        this.c = new ild(oidVar);
        this.a = wi0Var;
    }

    public final Long a(boolean z) {
        if (z) {
            ild ildVar = this.b;
            if (ildVar.b) {
                long a = ildVar.a.a();
                if (!ildVar.b) {
                    okb.g("This stopwatch is already stopped.");
                    return null;
                }
                ildVar.b = false;
                long j = (a - ildVar.d) + ildVar.c;
                ildVar.c = j;
                return Long.valueOf(j / 1000000);
            }
        } else {
            ild ildVar2 = this.c;
            if (ildVar2.b) {
                long a2 = ildVar2.a.a();
                if (ildVar2.b) {
                    ildVar2.b = false;
                    long j2 = (a2 - ildVar2.d) + ildVar2.c;
                    ildVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                okb.g("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(gj0 gj0Var, int i, String str, boolean z) {
        try {
            mqe s = fre.s();
            int i2 = gj0Var.a;
            s.b();
            fre.r((fre) s.b, i2);
            String str2 = gj0Var.c;
            s.b();
            fre.o((fre) s.b, str2);
            s.b();
            fre.q((fre) s.b, i);
            if (str != null) {
                s.b();
                fre.n((fre) s.b, str);
            }
            Long a = a(z);
            vi0 vi0Var = this.d;
            if (!z) {
                oxe p = zxe.p();
                p.b();
                zxe.n((zxe) p.b, (fre) s.a());
                if (a != null) {
                    long longValue = a.longValue();
                    p.b();
                    zxe.o((zxe) p.b, longValue);
                }
                vi0Var.h.y((zxe) p.a());
                return;
            }
            vye r = dze.r();
            r.c(false);
            r.d();
            if (a != null) {
                long longValue2 = a.longValue();
                r.b();
                dze.p((dze) r.b, longValue2);
            }
            toe u = fpe.u();
            u.c(s);
            u.b();
            fpe.t((fpe) u.b, 6);
            u.d(r);
            vi0Var.h((fpe) u.a());
        } catch (Throwable th) {
            xod.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(gj0 gj0Var) {
        vi0 vi0Var = this.d;
        synchronized (vi0Var.a) {
            if (vi0Var.b == 3) {
                return;
            }
            try {
                this.a.a(gj0Var);
            } catch (Throwable th) {
                xod.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        xod.h("BillingClient", "Billing service died.");
        try {
            vi0 vi0Var = this.d;
            boolean q = vi0.q(vi0Var);
            nmb nmbVar = vi0Var.h;
            if (q) {
                toe u = fpe.u();
                u.b();
                fpe.t((fpe) u.b, 6);
                mqe s = fre.s();
                s.b();
                fre.q((fre) s.b, op7.u1);
                u.c(s);
                vye r = dze.r();
                r.c(false);
                r.d();
                u.d(r);
                nmbVar.r((fpe) u.a());
            } else {
                nmbVar.x(vre.n());
            }
        } catch (Throwable th) {
            xod.i("BillingClient", "Unable to log.", th);
        }
        vi0 vi0Var2 = this.d;
        synchronized (vi0Var2.a) {
            if (vi0Var2.b == 3 || vi0Var2.b == 0) {
                return;
            }
            vi0Var2.k(0);
            vi0Var2.m();
            try {
                this.a.b();
            } catch (Throwable th2) {
                xod.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ggd vfdVar;
        xod.g("BillingClient", "Billing service connected.");
        vi0 vi0Var = this.d;
        synchronized (vi0Var.a) {
            if (vi0Var.b == 3) {
                return;
            }
            int i = fgd.b;
            if (iBinder == null) {
                vfdVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                vfdVar = queryLocalInterface instanceof ggd ? (ggd) queryLocalInterface : new vfd(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
            }
            vi0Var.i = vfdVar;
            if (vi0.f(new xi7(this, (byte) 3), 30000L, new mpa(this, (byte) 28), vi0Var.r(), vi0Var.e()) == null) {
                gj0 u = vi0Var.u();
                vi0Var.j(25, u);
                c(u);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        xod.h("BillingClient", "Billing service disconnected.");
        try {
            vi0 vi0Var = this.d;
            boolean q = vi0.q(vi0Var);
            nmb nmbVar = vi0Var.h;
            if (q) {
                toe u = fpe.u();
                u.b();
                fpe.t((fpe) u.b, 6);
                mqe s = fre.s();
                s.b();
                fre.q((fre) s.b, op7.t1);
                u.c(s);
                vye r = dze.r();
                r.c(false);
                r.d();
                u.d(r);
                nmbVar.r((fpe) u.a());
            } else {
                nmbVar.C(oye.n());
            }
        } catch (Throwable th) {
            xod.i("BillingClient", "Unable to log.", th);
        }
        ild ildVar = this.c;
        ildVar.c = 0L;
        ildVar.b = false;
        ildVar.a();
        vi0 vi0Var2 = this.d;
        synchronized (vi0Var2.a) {
            if (vi0Var2.b == 3) {
                return;
            }
            vi0Var2.k(0);
            try {
                this.a.b();
            } catch (Throwable th2) {
                xod.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }
}
