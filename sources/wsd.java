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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class wsd extends fi0 {
    public final Context C;
    public volatile byte D;
    public volatile lkd E;
    public volatile rda F;
    public volatile ScheduledExecutorService G;

    public wsd(nge ngeVar, Context context, sj sjVar) {
        super(ngeVar, context, sjVar);
        this.D = (byte) 0;
        this.C = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ixd E(int i) {
        if (!J()) {
            hrd.h("BillingClientTesting", "Billing Override Service is not ready.");
            F(94, 28, bud.a(-1, "Billing Override Service connection is disconnected."));
            return new xwd(0);
        }
        pi0 pi0Var = new pi0();
        pi0Var.b = this;
        pi0Var.a = i;
        qhf qhfVar = new qhf();
        qhfVar.c = new nqf();
        qof qofVar = new qof(qhfVar);
        qhfVar.b = qofVar;
        qhfVar.a = pi0Var.getClass();
        try {
            qhfVar.a = pi0Var.a(qhfVar);
        } catch (Exception e) {
            jge jgeVar = new jge(e);
            sbf sbfVar = hff.f;
            cnf cnfVar = qofVar.b;
            if (sbfVar.d(cnfVar, null, jgeVar)) {
                hff.d(cnfVar);
            }
        }
        return qofVar;
    }

    public final void F(int i, int i2, ri0 ri0Var) {
        int i3 = jtd.a;
        ore b = jtd.b(i, i2, ri0Var, null, nue.b);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.p(b);
    }

    public final void G(int i, su2 su2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        ixd E = E(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!E.isDone()) {
            czd czdVar = new czd();
            czdVar.n = E;
            and andVar = new and();
            andVar.b = czdVar;
            czdVar.r = scheduledExecutorService.schedule(andVar, 28500L, timeUnit);
            E.c(andVar, lvd.a);
            E = czdVar;
        }
        d28 d28Var = new d28(this, i, su2Var, runnable);
        E.c(new ewd(E, d28Var, (byte) 0), e());
    }

    public final synchronized boolean J() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override // fi0
    public final void a(pu2 pu2Var, qu2 qu2Var) {
        G(4, new xp4(pu2Var, qu2Var), new jz1(this, pu2Var, qu2Var, false, (byte) 7));
    }

    @Override // fi0
    public final ri0 b(Activity activity, qi0 qi0Var) {
        int i = 0;
        try {
            i = ((Integer) E(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            F(or7.m1, 28, bud.p);
            hrd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            F(95, 28, bud.p);
            hrd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            ri0 a = bud.a(i, "Billing override value was set by a license tester.");
            F(93, 2, a);
            D(a);
            return a;
        }
        try {
            return super.b(activity, qi0Var);
        } catch (Exception e3) {
            ri0 ri0Var = bud.f;
            F(or7.n1, 2, ri0Var);
            hrd.i("BillingClientTesting", "An internal error occurred.", e3);
            return ri0Var;
        }
    }

    @Override // fi0
    public final void c(ru8 ru8Var, ng0 ng0Var) {
        G(7, new xp4((Object) ng0Var, (byte) 2), new jz1(this, ru8Var, ng0Var, false, (byte) 6));
    }

    @Override // fi0
    public final void d(ni0 ni0Var) {
        synchronized (this) {
            if (J()) {
                hrd.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = jtd.a;
                ose c = jtd.c(26, nue.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qob qobVar = this.h;
                qobVar.getClass();
                try {
                    qobVar.V(c, (vve) qobVar.b);
                } catch (Throwable th) {
                    hrd.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    hrd.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    hrd.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    F(38, 26, bud.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    hrd.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new rda(this, (byte) 2);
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
                                hrd.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    hrd.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    hrd.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.D = (byte) 0;
                    hrd.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    F(i2, 26, bud.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(ni0Var, 0);
    }

    public wsd(nge ngeVar, Context context, ni0 ni0Var, sj sjVar) {
        super(ngeVar, context, ni0Var, sjVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
