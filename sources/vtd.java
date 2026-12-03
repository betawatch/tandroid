// default package

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vtd extends si0 {
    public final Context C;
    public volatile byte D;
    public volatile lld E;
    public volatile gea F;
    public volatile ScheduledExecutorService G;

    public vtd(lhe lheVar, Context context, ak akVar) {
        super(lheVar, context, akVar);
        this.D = (byte) 0;
        this.C = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final iyd E(int i) {
        if (!J()) {
            hsd.h("BillingClientTesting", "Billing Override Service is not ready.");
            F(94, 28, avd.a(-1, "Billing Override Service connection is disconnected."));
            return new xxd(0);
        }
        cj0 cj0Var = new cj0();
        cj0Var.b = this;
        cj0Var.a = i;
        qif qifVar = new qif();
        qifVar.c = new nrf();
        qpf qpfVar = new qpf(qifVar);
        qifVar.b = qpfVar;
        qifVar.a = cj0Var.getClass();
        try {
            qifVar.a = cj0Var.a(qifVar);
        } catch (Exception e) {
            ihe iheVar = new ihe(e);
            scf scfVar = hgf.f;
            cof cofVar = qpfVar.b;
            if (scfVar.d(cofVar, null, iheVar)) {
                hgf.d(cofVar);
            }
        }
        return qpfVar;
    }

    public final void F(int i, int i2, ej0 ej0Var) {
        int i3 = iud.a;
        nse b = iud.b(i, i2, ej0Var, null, lve.b);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.y(b);
    }

    public final void G(int i, lv2 lv2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        iyd E = E(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!E.isDone()) {
            c0e c0eVar = new c0e();
            c0eVar.n = E;
            aod aodVar = new aod();
            aodVar.b = c0eVar;
            c0eVar.r = scheduledExecutorService.schedule(aodVar, 28500L, timeUnit);
            E.c(aodVar, kwd.a);
            E = c0eVar;
        }
        t28 t28Var = new t28(this, i, lv2Var, runnable);
        E.c(new dxd(E, t28Var, (byte) 0), e());
    }

    public final synchronized boolean J() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override // si0
    public final void a(iv2 iv2Var, jv2 jv2Var) {
        G(4, new rq4(iv2Var, jv2Var), new wz1(this, iv2Var, jv2Var, false, (byte) 7));
    }

    @Override // si0
    public final ej0 b(Activity activity, dj0 dj0Var) {
        int i = 0;
        try {
            i = ((Integer) E(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            F(es7.m1, 28, avd.p);
            hsd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            F(95, 28, avd.p);
            hsd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            ej0 a = avd.a(i, "Billing override value was set by a license tester.");
            F(93, 2, a);
            D(a);
            return a;
        }
        try {
            return super.b(activity, dj0Var);
        } catch (Exception e3) {
            ej0 ej0Var = avd.f;
            F(es7.n1, 2, ej0Var);
            hsd.i("BillingClientTesting", "An internal error occurred.", e3);
            return ej0Var;
        }
    }

    @Override // si0
    public final void c(v59 v59Var, ah0 ah0Var) {
        G(7, new rq4((Object) ah0Var, (byte) 2), new wz1(this, v59Var, ah0Var, false, (byte) 6));
    }

    @Override // si0
    public final void d(aj0 aj0Var) {
        synchronized (this) {
            if (J()) {
                hsd.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = iud.a;
                nte c = iud.c(26, lve.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qib qibVar = this.h;
                qibVar.getClass();
                try {
                    qibVar.J(c, (twe) qibVar.b);
                } catch (Throwable th) {
                    hsd.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    hsd.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    hsd.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    F(38, 26, avd.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    hsd.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new gea(this, (byte) 2);
                    Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                    intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                    Context context = this.C;
                    List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                        i2 = 41;
                    } else {
                        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                                hsd.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    hsd.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    hsd.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.D = (byte) 0;
                    hsd.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    F(i2, 26, avd.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(aj0Var, 0);
    }

    public vtd(lhe lheVar, Context context, aj0 aj0Var, ak akVar) {
        super(lheVar, context, aj0Var, akVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
