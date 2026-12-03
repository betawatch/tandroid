// default package

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class w35 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static w35 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public fqb c;
    public id4 d;
    public final Context e;
    public final r35 f;
    public final pib h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final dt w;
    public final dt x;
    public final ke9 y;

    public w35(Context context, Looper looper) {
        r35 r35Var = r35.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new dt(0);
        this.x = new dt(0);
        this.E = true;
        this.e = context;
        ke9 ke9Var = new ke9(looper, this);
        this.y = ke9Var;
        this.f = r35Var;
        this.h = new pib(r35Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = zoe.d;
        if (bool == null) {
            bool = Boolean.valueOf(n2f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            zoe.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        ke9Var.sendMessage(ke9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            w35 w35Var = I;
            if (w35Var != null) {
                w35Var.r.incrementAndGet();
                ke9 ke9Var = w35Var.y;
                ke9Var.sendMessageAtFrontOfQueue(ke9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(to toVar, ru2 ru2Var) {
        String str = toVar.b.c;
        String valueOf = String.valueOf(ru2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), ru2Var.c, ru2Var);
    }

    public static w35 e(Context context) {
        w35 w35Var;
        synchronized (H) {
            w35Var = I;
            if (w35Var == null) {
                Looper looper = rkf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = r35.d;
                w35 w35Var2 = new w35(applicationContext, looper);
                I = w35Var2;
                w35Var = w35Var2;
            }
        }
        return w35Var;
    }

    public final cdd b(q35 q35Var) {
        to toVar = q35Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        cdd cddVar = (cdd) concurrentHashMap.get(toVar);
        if (cddVar == null) {
            cddVar = new cdd(this, q35Var);
            concurrentHashMap.put(toVar, cddVar);
        }
        if (cddVar.b.w()) {
            this.x.add(toVar);
        }
        cddVar.o();
        return cddVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, q35 q35Var) {
        idd iddVar;
        w35 w35Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        to toVar = q35Var.f;
        if (f()) {
            ls9 ls9Var = (ls9) ks9.D().b;
            boolean z = true;
            if (ls9Var != null) {
                if (ls9Var.b) {
                    boolean z2 = ls9Var.c;
                    cdd cddVar = (cdd) this.s.get(toVar);
                    if (cddVar != null) {
                        m35 m35Var = cddVar.b;
                        if (m35Var instanceof fh0) {
                            m35 m35Var2 = m35Var;
                            if (m35Var2.B != null && !m35Var2.r()) {
                                tu2 a = idd.a(cddVar, m35Var2, i);
                                if (a != null) {
                                    cddVar.n++;
                                    z = a.c;
                                }
                            }
                        }
                    }
                    z = z2;
                }
            }
            if (z) {
                long currentTimeMillis = System.currentTimeMillis();
                j2 = SystemClock.elapsedRealtime();
                j = currentTimeMillis;
            } else {
                j = 0;
                j2 = 0;
            }
            w35Var = this;
            iddVar = new idd(w35Var, i, toVar, j, j2);
            if (iddVar == null) {
                Task task = taskCompletionSource.getTask();
                ke9 ke9Var = w35Var.y;
                Objects.requireNonNull(ke9Var);
                task.addOnCompleteListener(new gi5(ke9Var, (byte) 2), iddVar);
                return;
            }
            return;
        }
        iddVar = null;
        w35Var = this;
        if (iddVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        ls9 ls9Var = (ls9) ks9.D().b;
        if (ls9Var != null && !ls9Var.b) {
            return false;
        }
        int w = this.h.w(203400000);
        return w == -1 || w == 0;
    }

    public final boolean g(ru2 ru2Var, int i) {
        PendingIntent pendingIntent;
        r35 r35Var = this.f;
        r35Var.getClass();
        Context context = this.e;
        if (!ju5.f(context)) {
            boolean b = ru2Var.b();
            int i2 = ru2Var.b;
            if (b) {
                pendingIntent = ru2Var.c;
            } else {
                pendingIntent = null;
                Intent a = r35Var.a(i2, context, null);
                if (a != null) {
                    pendingIntent = PendingIntent.getActivity(context, 0, a, 201326592);
                }
            }
            if (pendingIntent != null) {
                int i3 = GoogleApiActivity.b;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                r35Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, jed.a | TLObject.FLAG_27));
                Integer num = ru2Var.e;
                vcd vcdVar = new vcd(num == null ? -1 : num.intValue(), ru2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                id4 id4Var = r35Var.c;
                if (id4Var == null) {
                    id4Var = new id4(context, id4.n, jo.g, p35.c);
                    r35Var.c = id4Var;
                }
                spb b2 = tpb.b();
                b2.c = new ab4[]{kpd.b};
                b2.b = false;
                b2.a = new xc9((Object) vcdVar, (byte) 21);
                id4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(ru2 ru2Var, int i) {
        if (g(ru2Var, i)) {
            return;
        }
        ke9 ke9Var = this.y;
        ke9Var.sendMessage(ke9Var.obtainMessage(5, i, 0, ru2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        cdd cddVar;
        boolean z;
        ab4[] f;
        mo moVar = id4.o;
        int i = message.what;
        gqb gqbVar = gqb.b;
        Context context = this.e;
        ke9 ke9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                ke9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ke9Var.sendMessageDelayed(ke9Var.obtainMessage(12, (to) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                qkc.c();
                return false;
            case 3:
                for (cdd cddVar2 : concurrentHashMap.values()) {
                    u2f.d(cddVar2.o.y);
                    cddVar2.m = null;
                    cddVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                ndd nddVar = (ndd) message.obj;
                q35 q35Var = nddVar.c;
                fed fedVar = nddVar.a;
                cdd cddVar3 = (cdd) concurrentHashMap.get(q35Var.f);
                if (cddVar3 == null) {
                    cddVar3 = b(q35Var);
                }
                if (!cddVar3.b.w() || this.r.get() == nddVar.b) {
                    cddVar3.m(fedVar);
                    return true;
                }
                fedVar.a(F);
                cddVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                ru2 ru2Var = (ru2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        cddVar = (cdd) it2.next();
                        if (cddVar.i == i2) {
                        }
                    } else {
                        cddVar = null;
                    }
                }
                if (cddVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = ru2Var.b;
                if (i3 != 13) {
                    cddVar.g(d(cddVar.c, ru2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = l45.e;
                String d = ru2.d(i3);
                String str = ru2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                cddVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    ne0.b((Application) context.getApplicationContext());
                    ne0 ne0Var = ne0.e;
                    ne0Var.a(new bdd(this));
                    AtomicBoolean atomicBoolean = ne0Var.a;
                    AtomicBoolean atomicBoolean2 = ne0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (so.H()) {
                            z = true;
                            if (!z) {
                                this.a = 300000;
                                return true;
                            }
                        } else {
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            if (!atomicBoolean2.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                                atomicBoolean.set(true);
                            }
                        }
                    }
                    z = atomicBoolean.get();
                    if (!z) {
                    }
                }
                return true;
            case 7:
                b((q35) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    cdd cddVar4 = (cdd) concurrentHashMap.get(message.obj);
                    u2f.d(cddVar4.o.y);
                    if (cddVar4.k) {
                        cddVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                dt dtVar = this.x;
                dtVar.getClass();
                ys ysVar = new ys(dtVar);
                while (ysVar.hasNext()) {
                    cdd cddVar5 = (cdd) concurrentHashMap.remove((to) ysVar.next());
                    if (cddVar5 != null) {
                        cddVar5.n();
                    }
                }
                dtVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    cdd cddVar6 = (cdd) concurrentHashMap.get(message.obj);
                    w35 w35Var = cddVar6.o;
                    u2f.d(w35Var.y);
                    boolean z2 = cddVar6.k;
                    if (z2) {
                        if (z2) {
                            w35 w35Var2 = cddVar6.o;
                            to toVar = cddVar6.c;
                            w35Var2.y.removeMessages(11, toVar);
                            w35Var2.y.removeMessages(9, toVar);
                            cddVar6.k = false;
                        }
                        cddVar6.g(w35Var.f.c(w35Var.e, s35.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        cddVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    cdd cddVar7 = (cdd) concurrentHashMap.get(message.obj);
                    u2f.d(cddVar7.o.y);
                    m35 m35Var = cddVar7.b;
                    if (m35Var.q() && cddVar7.f.isEmpty()) {
                        pib pibVar = cddVar7.d;
                        if (((Map) pibVar.b).isEmpty() && ((Map) pibVar.c).isEmpty()) {
                            m35Var.d("Timing out service connection.");
                            return true;
                        }
                        cddVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                qkc.c();
                return false;
            case 15:
                ddd dddVar = (ddd) message.obj;
                if (concurrentHashMap.containsKey(dddVar.a)) {
                    cdd cddVar8 = (cdd) concurrentHashMap.get(dddVar.a);
                    if (cddVar8.l.contains(dddVar) && !cddVar8.k) {
                        if (cddVar8.b.q()) {
                            cddVar8.d();
                            return true;
                        }
                        cddVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                ddd dddVar2 = (ddd) message.obj;
                if (concurrentHashMap.containsKey(dddVar2.a)) {
                    cdd cddVar9 = (cdd) concurrentHashMap.get(dddVar2.a);
                    if (cddVar9.l.remove(dddVar2)) {
                        w35 w35Var3 = cddVar9.o;
                        w35Var3.y.removeMessages(15, dddVar2);
                        w35Var3.y.removeMessages(16, dddVar2);
                        ab4 ab4Var = dddVar2.b;
                        LinkedList<fed> linkedList = cddVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (fed fedVar2 : linkedList) {
                            if ((fedVar2 instanceof kdd) && (f = ((kdd) fedVar2).f(cddVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!p1f.a(f[i5], ab4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(fedVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            fed fedVar3 = (fed) arrayList.get(i6);
                            linkedList.remove(fedVar3);
                            fedVar3.b(new dgc(ab4Var));
                        }
                    }
                }
                return true;
            case 17:
                fqb fqbVar = this.c;
                if (fqbVar != null) {
                    if (fqbVar.a > 0 || f()) {
                        id4 id4Var = this.d;
                        if (id4Var == null) {
                            id4Var = new id4(context, moVar, gqbVar, p35.c);
                            this.d = id4Var;
                        }
                        id4Var.i(fqbVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                jdd jddVar = (jdd) message.obj;
                long j = jddVar.c;
                gk7 gk7Var = jddVar.a;
                int i7 = jddVar.b;
                if (j == 0) {
                    fqb fqbVar2 = new fqb(i7, Arrays.asList(gk7Var));
                    id4 id4Var2 = this.d;
                    if (id4Var2 == null) {
                        id4Var2 = new id4(context, moVar, gqbVar, p35.c);
                        this.d = id4Var2;
                    }
                    id4Var2.i(fqbVar2);
                    return true;
                }
                fqb fqbVar3 = this.c;
                if (fqbVar3 != null) {
                    List list = fqbVar3.b;
                    if (fqbVar3.a != i7 || (list != null && list.size() >= jddVar.d)) {
                        ke9Var.removeMessages(17);
                        fqb fqbVar4 = this.c;
                        if (fqbVar4 != null) {
                            if (fqbVar4.a > 0 || f()) {
                                id4 id4Var3 = this.d;
                                if (id4Var3 == null) {
                                    id4Var3 = new id4(context, moVar, gqbVar, p35.c);
                                    this.d = id4Var3;
                                }
                                id4Var3.i(fqbVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        fqb fqbVar5 = this.c;
                        if (fqbVar5.b == null) {
                            fqbVar5.b = new ArrayList();
                        }
                        fqbVar5.b.add(gk7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(gk7Var);
                    this.c = new fqb(i7, arrayList2);
                    ke9Var.sendMessageDelayed(ke9Var.obtainMessage(17), j);
                    return true;
                }
                return true;
            case 19:
                this.b = false;
                return true;
            default:
                StringBuilder sb3 = new StringBuilder(String.valueOf(i).length() + 20);
                sb3.append("Unknown message id: ");
                sb3.append(i);
                Log.w("GoogleApiManager", sb3.toString());
                return false;
        }
    }
}
