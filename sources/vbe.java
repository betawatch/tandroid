// default package

import android.content.Intent;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vbe implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ vbe(qj0 qj0Var, jx2 jx2Var, ix2 ix2Var) {
        this.a = (byte) 15;
        this.b = qj0Var;
        this.c = jx2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        lxf lxfVar = (lxf) this.b;
        synchronized (lxfVar) {
            if (iBinder == null) {
                lxfVar.b("Null service connection");
                return;
            }
            try {
                lxfVar.c = new jzf(iBinder);
                lxfVar.a = (byte) 2;
                ((ScheduledExecutorService) lxfVar.f.c).execute(new ucf(lxfVar, (byte) 1));
            } catch (RemoteException e) {
                lxfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        e1g e1gVar = (e1g) this.c;
        lxf lxfVar = (lxf) this.b;
        int i = e1gVar.a;
        synchronized (lxfVar) {
            SparseArray sparseArray = lxfVar.e;
            e1g e1gVar2 = (e1g) sparseArray.get(i);
            if (e1gVar2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                e1gVar2.c(new p50("Timed out waiting for response", null));
                lxfVar.d();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0049, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        ((java.lang.Runnable) r10.b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
    
        r10.b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        npa.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        boolean z = false;
        boolean z2 = false;
        while (true) {
            try {
                synchronized (((npa) this.c).b) {
                    if (!z) {
                        npa npaVar = (npa) this.c;
                        if (npaVar.c != 4) {
                            npaVar.d++;
                            npaVar.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((npa) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((npa) this.c).c = 1;
                    }
                }
                if (!z2) {
                    return;
                }
                this.b = null;
            } finally {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable d;
        boolean z;
        byte b = 16;
        Object[] objArr = null;
        int i = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                zc8 zc8Var = (zc8) this.c;
                zce zceVar = (zce) this.b;
                if ((zceVar instanceof cae) && (d = ((cae) zceVar).d()) != null) {
                    zc8Var.b(d);
                    return;
                }
                try {
                    if (!zceVar.isDone()) {
                        throw new IllegalStateException(drf.a("Future was expected to be done: %s", zceVar));
                    }
                    while (true) {
                        try {
                            Object obj = zceVar.get();
                            if (objArr != null) {
                                Thread.currentThread().interrupt();
                            }
                            Integer num = (Integer) obj;
                            int intValue = num.intValue();
                            n8e n8eVar = (n8e) zc8Var.e;
                            if (intValue <= 0) {
                                ((Runnable) zc8Var.d).run();
                                return;
                            }
                            byte b2 = zc8Var.b;
                            bk0 a = s9e.a(num.intValue(), "Billing override value was set by a license tester.");
                            n8eVar.E(93, b2, a);
                            ((lx2) zc8Var.c).accept(a);
                            return;
                        } catch (InterruptedException unused) {
                            objArr = 1;
                        } catch (Throwable th) {
                            if (objArr != null) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                } catch (ExecutionException e) {
                    zc8Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    zc8Var.b(th2);
                    return;
                }
                break;
            case 1:
                ((r9) this.b).a = this.c;
                return;
            case 2:
                Object obj2 = this.c;
                Object obj3 = this.b;
                try {
                    Method method = s9.d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        s9.e.invoke(obj3, obj2, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e2) {
                    if (e2.getClass() == RuntimeException.class && e2.getMessage() != null && e2.getMessage().startsWith("Unable to stop")) {
                        throw e2;
                    }
                    return;
                } catch (Throwable th3) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th3);
                    return;
                }
            case 3:
                ((jr) ((pf9) this.b).b).l((Typeface) this.c);
                return;
            case 4:
                fe2 fe2Var = (fe2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    fe2Var.B((ng3) obj4);
                }
                arrayList.clear();
                fe2Var.v.remove(arrayList);
                return;
            case 5:
                ((ad1) this.b).C((pp5) this.c);
                return;
            case 6:
                jg6 jg6Var = (jg6) this.c;
                l13 l13Var = jg6Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        c1f.a(o84.a, th4);
                    }
                    Runnable h = jg6Var.h();
                    if (h == null) {
                        return;
                    }
                    this.b = h;
                    i++;
                    if (i >= 16 && l13Var.d(jg6Var)) {
                        l13Var.c(jg6Var, this);
                        return;
                    }
                }
                break;
            case 7:
                qy qyVar = (qy) this.c;
                Object obj5 = this.b;
                boolean z2 = qyVar.c.get();
                fud fudVar = qyVar.e;
                if (z2) {
                    if (fudVar.h == qyVar) {
                        SystemClock.uptimeMillis();
                        fudVar.h = null;
                        fudVar.a();
                    }
                } else if (fudVar.g != qyVar) {
                    if (fudVar.h == qyVar) {
                        SystemClock.uptimeMillis();
                        fudVar.h = null;
                        fudVar.a();
                    }
                } else if (!fudVar.c) {
                    SystemClock.uptimeMillis();
                    fudVar.g = null;
                    rm6 rm6Var = fudVar.a;
                    if (rm6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            rm6Var.i(obj5);
                        } else {
                            rm6Var.g(obj5);
                        }
                    }
                }
                qyVar.b = 3;
                return;
            case 8:
                ((ad1) this.c).C((lb4) this.b);
                return;
            case 9:
                try {
                    c();
                    return;
                } catch (Error e3) {
                    synchronized (((npa) this.c).b) {
                        ((npa) this.c).c = 1;
                        throw e3;
                    }
                }
            case 10:
                nt9 nt9Var = (nt9) this.c;
                try {
                    ((nt9) this.b).get();
                    nt9Var.k(null);
                    return;
                } catch (Exception e4) {
                    nt9Var.l(e4);
                    return;
                }
            case 11:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                rt rtVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((kt) rtVar.values()).iterator();
                while (it.hasNext()) {
                    ((uj6) it.next()).cancel(false);
                }
                rtVar.clear();
                shortcutInfoCompatSaverImpl.h((nt9) this.b);
                return;
            case 12:
                if (((nt9) this.b).a instanceof u3) {
                    return;
                }
                try {
                    ((Runnable) this.c).run();
                    ((nt9) this.b).k(null);
                    return;
                } catch (Exception e5) {
                    ((nt9) this.b).l(e5);
                    return;
                }
            case 13:
                xj6 xj6Var = (xj6) this.b;
                wj6 wj6Var = (wj6) this.c;
                vj6 vj6Var = xj6Var.b;
                if (vj6Var != null) {
                    wj6Var.f(vj6Var.a);
                    return;
                }
                return;
            case 14:
                qj0 qj0Var = (qj0) this.b;
                bk0 bk0Var = (bk0) this.c;
                yj0 yj0Var = (yj0) qj0Var.f.c;
                ak0 ak0Var = qj0Var.f;
                if (yj0Var != null) {
                    ((yj0) ak0Var.c).m(bk0Var, null, null);
                    return;
                } else {
                    z6e.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 15:
                qj0 qj0Var2 = (qj0) this.b;
                jx2 jx2Var = (jx2) this.c;
                bk0 bk0Var2 = s9e.i;
                qj0Var2.x(24, 4, bk0Var2);
                jx2Var.d(bk0Var2);
                return;
            case 16:
                qj0 qj0Var3 = (qj0) this.b;
                ge9 ge9Var = (ge9) this.c;
                bk0 bk0Var3 = s9e.i;
                qj0Var3.x(24, 9, bk0Var3);
                u4e u4eVar = g5e.b;
                ge9Var.a(bk0Var3, p7e.e);
                return;
            case 17:
                ((s2e) this.b).V((b87) this.c);
                return;
            case 18:
                c5e c5eVar = ((v4e) this.b).c;
                kvd kvdVar = (kvd) this.c;
                jq6 jq6Var = c5e.H;
                String str = kvdVar.a;
                if (vf1.d(str, c5eVar.v)) {
                    z = false;
                } else {
                    c5eVar.v = str;
                    z = true;
                }
                c5e.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(c5eVar.o));
                u7g u7gVar = c5eVar.E;
                if (u7gVar != null && (z || c5eVar.o)) {
                    u7gVar.d();
                }
                c5eVar.o = false;
                return;
            case 19:
                a();
                return;
            case 20:
                b();
                return;
            case 21:
                WearAuthListenerService wearAuthListenerService = ((ovd) this.c).c;
                jve jveVar = (jve) this.b;
                String str2 = jveVar.b;
                String str3 = jveVar.d;
                byte[] bArr = jveVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, (Class<?>) LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e6) {
                        pj4.e("wear-auth: failed to pop LaunchActivity", e6);
                    }
                }
                cm.f3(new i4d(str2, str3, bArr, b));
                return;
            case 22:
                pp4 pp4Var = (pp4) this.b;
                AtomicReference atomicReference = (AtomicReference) pp4Var.d;
                mif.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    pp4Var.L();
                    return;
                } catch (Throwable th5) {
                    try {
                        atomicReference.set(null);
                        pp4Var.L();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            default:
                x2e x2eVar = (x2e) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((ovd) this.c).c;
                x2eVar.b(wearAuthListenerService2);
                x2eVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                e29 e29Var = new e29(vbe.class.getSimpleName());
                hsa hsaVar = new hsa((byte) 17, false);
                ((hsa) e29Var.d).c = hsaVar;
                e29Var.d = hsaVar;
                hsaVar.b = (zc8) obj;
                return e29Var.toString();
            case 9:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((npa) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ vbe(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ vbe(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public vbe(npa npaVar) {
        this.a = (byte) 9;
        this.c = npaVar;
    }
}
