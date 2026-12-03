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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class y35 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static y35 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public gqb c;
    public jd4 d;
    public final Context e;
    public final t35 f;
    public final qib h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final et w;
    public final et x;
    public final le9 y;

    public y35(Context context, Looper looper) {
        t35 t35Var = t35.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new et(0);
        this.x = new et(0);
        this.E = true;
        this.e = context;
        le9 le9Var = new le9(looper, this);
        this.y = le9Var;
        this.f = t35Var;
        this.h = new qib(t35Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = zoe.d;
        if (bool == null) {
            bool = Boolean.valueOf(n2f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            zoe.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        le9Var.sendMessage(le9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            y35 y35Var = I;
            if (y35Var != null) {
                y35Var.r.incrementAndGet();
                le9 le9Var = y35Var.y;
                le9Var.sendMessageAtFrontOfQueue(le9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(uo uoVar, su2 su2Var) {
        String str = uoVar.b.c;
        String valueOf = String.valueOf(su2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), su2Var.c, su2Var);
    }

    public static y35 e(Context context) {
        y35 y35Var;
        synchronized (H) {
            y35Var = I;
            if (y35Var == null) {
                Looper looper = rkf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = t35.d;
                y35 y35Var2 = new y35(applicationContext, looper);
                I = y35Var2;
                y35Var = y35Var2;
            }
        }
        return y35Var;
    }

    public final cdd b(s35 s35Var) {
        uo uoVar = s35Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        cdd cddVar = (cdd) concurrentHashMap.get(uoVar);
        if (cddVar == null) {
            cddVar = new cdd(this, s35Var);
            concurrentHashMap.put(uoVar, cddVar);
        }
        if (cddVar.b.w()) {
            this.x.add(uoVar);
        }
        cddVar.o();
        return cddVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, s35 s35Var) {
        idd iddVar;
        y35 y35Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        uo uoVar = s35Var.f;
        if (f()) {
            ms9 ms9Var = (ms9) ls9.D().b;
            boolean z = true;
            if (ms9Var != null) {
                if (ms9Var.b) {
                    boolean z2 = ms9Var.c;
                    cdd cddVar = (cdd) this.s.get(uoVar);
                    if (cddVar != null) {
                        o35 o35Var = cddVar.b;
                        if (o35Var instanceof gh0) {
                            o35 o35Var2 = o35Var;
                            if (o35Var2.B != null && !o35Var2.r()) {
                                uu2 a = idd.a(cddVar, o35Var2, i);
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
            y35Var = this;
            iddVar = new idd(y35Var, i, uoVar, j, j2);
            if (iddVar == null) {
                Task task = taskCompletionSource.getTask();
                le9 le9Var = y35Var.y;
                Objects.requireNonNull(le9Var);
                task.addOnCompleteListener(new ii5(le9Var, (byte) 2), iddVar);
                return;
            }
            return;
        }
        iddVar = null;
        y35Var = this;
        if (iddVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        ms9 ms9Var = (ms9) ls9.D().b;
        if (ms9Var != null && !ms9Var.b) {
            return false;
        }
        int w = this.h.w(203400000);
        return w == -1 || w == 0;
    }

    public final boolean g(su2 su2Var, int i) {
        PendingIntent pendingIntent;
        t35 t35Var = this.f;
        t35Var.getClass();
        Context context = this.e;
        if (!lu5.f(context)) {
            boolean b = su2Var.b();
            int i2 = su2Var.b;
            if (b) {
                pendingIntent = su2Var.c;
            } else {
                pendingIntent = null;
                Intent a = t35Var.a(i2, context, null);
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
                t35Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, jed.a | TLObject.FLAG_27));
                Integer num = su2Var.e;
                vcd vcdVar = new vcd(num == null ? -1 : num.intValue(), su2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                jd4 jd4Var = t35Var.c;
                if (jd4Var == null) {
                    jd4Var = new jd4(context, jd4.n, ko.g, r35.c);
                    t35Var.c = jd4Var;
                }
                tpb b2 = upb.b();
                b2.c = new bb4[]{kpd.b};
                b2.b = false;
                b2.a = new yc9((Object) vcdVar, (byte) 21);
                jd4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(su2 su2Var, int i) {
        if (g(su2Var, i)) {
            return;
        }
        le9 le9Var = this.y;
        le9Var.sendMessage(le9Var.obtainMessage(5, i, 0, su2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        cdd cddVar;
        boolean z;
        bb4[] f;
        no noVar = jd4.o;
        int i = message.what;
        hqb hqbVar = hqb.b;
        Context context = this.e;
        le9 le9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                le9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    le9Var.sendMessageDelayed(le9Var.obtainMessage(12, (uo) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                rkc.c();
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
                s35 s35Var = nddVar.c;
                fed fedVar = nddVar.a;
                cdd cddVar3 = (cdd) concurrentHashMap.get(s35Var.f);
                if (cddVar3 == null) {
                    cddVar3 = b(s35Var);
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
                su2 su2Var = (su2) message.obj;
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
                int i3 = su2Var.b;
                if (i3 != 13) {
                    cddVar.g(d(cddVar.c, su2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = n45.e;
                String d = su2.d(i3);
                String str = su2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                cddVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    oe0.b((Application) context.getApplicationContext());
                    oe0 oe0Var = oe0.e;
                    oe0Var.a(new bdd(this));
                    AtomicBoolean atomicBoolean = oe0Var.a;
                    AtomicBoolean atomicBoolean2 = oe0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (to.H()) {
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
                b((s35) message.obj);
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
                et etVar = this.x;
                etVar.getClass();
                zs zsVar = new zs(etVar);
                while (zsVar.hasNext()) {
                    cdd cddVar5 = (cdd) concurrentHashMap.remove((uo) zsVar.next());
                    if (cddVar5 != null) {
                        cddVar5.n();
                    }
                }
                etVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    cdd cddVar6 = (cdd) concurrentHashMap.get(message.obj);
                    y35 y35Var = cddVar6.o;
                    u2f.d(y35Var.y);
                    boolean z2 = cddVar6.k;
                    if (z2) {
                        if (z2) {
                            y35 y35Var2 = cddVar6.o;
                            uo uoVar = cddVar6.c;
                            y35Var2.y.removeMessages(11, uoVar);
                            y35Var2.y.removeMessages(9, uoVar);
                            cddVar6.k = false;
                        }
                        cddVar6.g(y35Var.f.c(y35Var.e, u35.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        cddVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    cdd cddVar7 = (cdd) concurrentHashMap.get(message.obj);
                    u2f.d(cddVar7.o.y);
                    o35 o35Var = cddVar7.b;
                    if (o35Var.q() && cddVar7.f.isEmpty()) {
                        qib qibVar = cddVar7.d;
                        if (((Map) qibVar.b).isEmpty() && ((Map) qibVar.c).isEmpty()) {
                            o35Var.d("Timing out service connection.");
                            return true;
                        }
                        cddVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                rkc.c();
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
                        y35 y35Var3 = cddVar9.o;
                        y35Var3.y.removeMessages(15, dddVar2);
                        y35Var3.y.removeMessages(16, dddVar2);
                        bb4 bb4Var = dddVar2.b;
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
                                    if (!p1f.a(f[i5], bb4Var)) {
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
                            fedVar3.b(new egc(bb4Var));
                        }
                    }
                }
                return true;
            case 17:
                gqb gqbVar = this.c;
                if (gqbVar != null) {
                    if (gqbVar.a > 0 || f()) {
                        jd4 jd4Var = this.d;
                        if (jd4Var == null) {
                            jd4Var = new jd4(context, noVar, hqbVar, r35.c);
                            this.d = jd4Var;
                        }
                        jd4Var.i(gqbVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                jdd jddVar = (jdd) message.obj;
                long j = jddVar.c;
                hk7 hk7Var = jddVar.a;
                int i7 = jddVar.b;
                if (j == 0) {
                    gqb gqbVar2 = new gqb(i7, Arrays.asList(hk7Var));
                    jd4 jd4Var2 = this.d;
                    if (jd4Var2 == null) {
                        jd4Var2 = new jd4(context, noVar, hqbVar, r35.c);
                        this.d = jd4Var2;
                    }
                    jd4Var2.i(gqbVar2);
                    return true;
                }
                gqb gqbVar3 = this.c;
                if (gqbVar3 != null) {
                    List list = gqbVar3.b;
                    if (gqbVar3.a != i7 || (list != null && list.size() >= jddVar.d)) {
                        le9Var.removeMessages(17);
                        gqb gqbVar4 = this.c;
                        if (gqbVar4 != null) {
                            if (gqbVar4.a > 0 || f()) {
                                jd4 jd4Var3 = this.d;
                                if (jd4Var3 == null) {
                                    jd4Var3 = new jd4(context, noVar, hqbVar, r35.c);
                                    this.d = jd4Var3;
                                }
                                jd4Var3.i(gqbVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        gqb gqbVar5 = this.c;
                        if (gqbVar5.b == null) {
                            gqbVar5.b = new ArrayList();
                        }
                        gqbVar5.b.add(hk7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(hk7Var);
                    this.c = new gqb(i7, arrayList2);
                    le9Var.sendMessageDelayed(le9Var.obtainMessage(17), j);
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
