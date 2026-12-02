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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class x35 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static x35 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public gqb c;
    public jd4 d;
    public final Context e;
    public final s35 f;
    public final qib h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final dt w;
    public final dt x;
    public final le9 y;

    public x35(Context context, Looper looper) {
        s35 s35Var = s35.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new dt(0);
        this.x = new dt(0);
        this.E = true;
        this.e = context;
        le9 le9Var = new le9(looper, this);
        this.y = le9Var;
        this.f = s35Var;
        this.h = new qib(s35Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = ape.d;
        if (bool == null) {
            bool = Boolean.valueOf(o2f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            ape.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        le9Var.sendMessage(le9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            x35 x35Var = I;
            if (x35Var != null) {
                x35Var.r.incrementAndGet();
                le9 le9Var = x35Var.y;
                le9Var.sendMessageAtFrontOfQueue(le9Var.obtainMessage(10));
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

    public static x35 e(Context context) {
        x35 x35Var;
        synchronized (H) {
            x35Var = I;
            if (x35Var == null) {
                Looper looper = skf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = s35.d;
                x35 x35Var2 = new x35(applicationContext, looper);
                I = x35Var2;
                x35Var = x35Var2;
            }
        }
        return x35Var;
    }

    public final ddd b(r35 r35Var) {
        to toVar = r35Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        ddd dddVar = (ddd) concurrentHashMap.get(toVar);
        if (dddVar == null) {
            dddVar = new ddd(this, r35Var);
            concurrentHashMap.put(toVar, dddVar);
        }
        if (dddVar.b.w()) {
            this.x.add(toVar);
        }
        dddVar.o();
        return dddVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, r35 r35Var) {
        jdd jddVar;
        x35 x35Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        to toVar = r35Var.f;
        if (f()) {
            ms9 ms9Var = (ms9) ls9.D().b;
            boolean z = true;
            if (ms9Var != null) {
                if (ms9Var.b) {
                    boolean z2 = ms9Var.c;
                    ddd dddVar = (ddd) this.s.get(toVar);
                    if (dddVar != null) {
                        n35 n35Var = dddVar.b;
                        if (n35Var instanceof fh0) {
                            n35 n35Var2 = n35Var;
                            if (n35Var2.B != null && !n35Var2.r()) {
                                tu2 a = jdd.a(dddVar, n35Var2, i);
                                if (a != null) {
                                    dddVar.n++;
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
            x35Var = this;
            jddVar = new jdd(x35Var, i, toVar, j, j2);
            if (jddVar == null) {
                Task task = taskCompletionSource.getTask();
                le9 le9Var = x35Var.y;
                Objects.requireNonNull(le9Var);
                task.addOnCompleteListener(new hi5(le9Var, (byte) 2), jddVar);
                return;
            }
            return;
        }
        jddVar = null;
        x35Var = this;
        if (jddVar == null) {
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

    public final boolean g(ru2 ru2Var, int i) {
        PendingIntent pendingIntent;
        s35 s35Var = this.f;
        s35Var.getClass();
        Context context = this.e;
        if (!ku5.f(context)) {
            boolean b = ru2Var.b();
            int i2 = ru2Var.b;
            if (b) {
                pendingIntent = ru2Var.c;
            } else {
                pendingIntent = null;
                Intent a = s35Var.a(i2, context, null);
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
                s35Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, ked.a | TLObject.FLAG_27));
                Integer num = ru2Var.e;
                wcd wcdVar = new wcd(num == null ? -1 : num.intValue(), ru2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                jd4 jd4Var = s35Var.c;
                if (jd4Var == null) {
                    jd4Var = new jd4(context, jd4.n, jo.g, q35.c);
                    s35Var.c = jd4Var;
                }
                tpb b2 = upb.b();
                b2.c = new bb4[]{lpd.b};
                b2.b = false;
                b2.a = new yc9((Object) wcdVar, (byte) 21);
                jd4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(ru2 ru2Var, int i) {
        if (g(ru2Var, i)) {
            return;
        }
        le9 le9Var = this.y;
        le9Var.sendMessage(le9Var.obtainMessage(5, i, 0, ru2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        ddd dddVar;
        boolean z;
        bb4[] f;
        mo moVar = jd4.o;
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
                    le9Var.sendMessageDelayed(le9Var.obtainMessage(12, (to) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                rkc.c();
                return false;
            case 3:
                for (ddd dddVar2 : concurrentHashMap.values()) {
                    v2f.d(dddVar2.o.y);
                    dddVar2.m = null;
                    dddVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                odd oddVar = (odd) message.obj;
                r35 r35Var = oddVar.c;
                ged gedVar = oddVar.a;
                ddd dddVar3 = (ddd) concurrentHashMap.get(r35Var.f);
                if (dddVar3 == null) {
                    dddVar3 = b(r35Var);
                }
                if (!dddVar3.b.w() || this.r.get() == oddVar.b) {
                    dddVar3.m(gedVar);
                    return true;
                }
                gedVar.a(F);
                dddVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                ru2 ru2Var = (ru2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        dddVar = (ddd) it2.next();
                        if (dddVar.i == i2) {
                        }
                    } else {
                        dddVar = null;
                    }
                }
                if (dddVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = ru2Var.b;
                if (i3 != 13) {
                    dddVar.g(d(dddVar.c, ru2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = m45.e;
                String d = ru2.d(i3);
                String str = ru2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                dddVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    ne0.b((Application) context.getApplicationContext());
                    ne0 ne0Var = ne0.e;
                    ne0Var.a(new cdd(this));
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
                b((r35) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ddd dddVar4 = (ddd) concurrentHashMap.get(message.obj);
                    v2f.d(dddVar4.o.y);
                    if (dddVar4.k) {
                        dddVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                dt dtVar = this.x;
                dtVar.getClass();
                ys ysVar = new ys(dtVar);
                while (ysVar.hasNext()) {
                    ddd dddVar5 = (ddd) concurrentHashMap.remove((to) ysVar.next());
                    if (dddVar5 != null) {
                        dddVar5.n();
                    }
                }
                dtVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ddd dddVar6 = (ddd) concurrentHashMap.get(message.obj);
                    x35 x35Var = dddVar6.o;
                    v2f.d(x35Var.y);
                    boolean z2 = dddVar6.k;
                    if (z2) {
                        if (z2) {
                            x35 x35Var2 = dddVar6.o;
                            to toVar = dddVar6.c;
                            x35Var2.y.removeMessages(11, toVar);
                            x35Var2.y.removeMessages(9, toVar);
                            dddVar6.k = false;
                        }
                        dddVar6.g(x35Var.f.c(x35Var.e, t35.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        dddVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ddd dddVar7 = (ddd) concurrentHashMap.get(message.obj);
                    v2f.d(dddVar7.o.y);
                    n35 n35Var = dddVar7.b;
                    if (n35Var.q() && dddVar7.f.isEmpty()) {
                        qib qibVar = dddVar7.d;
                        if (((Map) qibVar.b).isEmpty() && ((Map) qibVar.c).isEmpty()) {
                            n35Var.d("Timing out service connection.");
                            return true;
                        }
                        dddVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                rkc.c();
                return false;
            case 15:
                edd eddVar = (edd) message.obj;
                if (concurrentHashMap.containsKey(eddVar.a)) {
                    ddd dddVar8 = (ddd) concurrentHashMap.get(eddVar.a);
                    if (dddVar8.l.contains(eddVar) && !dddVar8.k) {
                        if (dddVar8.b.q()) {
                            dddVar8.d();
                            return true;
                        }
                        dddVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                edd eddVar2 = (edd) message.obj;
                if (concurrentHashMap.containsKey(eddVar2.a)) {
                    ddd dddVar9 = (ddd) concurrentHashMap.get(eddVar2.a);
                    if (dddVar9.l.remove(eddVar2)) {
                        x35 x35Var3 = dddVar9.o;
                        x35Var3.y.removeMessages(15, eddVar2);
                        x35Var3.y.removeMessages(16, eddVar2);
                        bb4 bb4Var = eddVar2.b;
                        LinkedList<ged> linkedList = dddVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (ged gedVar2 : linkedList) {
                            if ((gedVar2 instanceof ldd) && (f = ((ldd) gedVar2).f(dddVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!q1f.a(f[i5], bb4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(gedVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            ged gedVar3 = (ged) arrayList.get(i6);
                            linkedList.remove(gedVar3);
                            gedVar3.b(new egc(bb4Var));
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
                            jd4Var = new jd4(context, moVar, hqbVar, q35.c);
                            this.d = jd4Var;
                        }
                        jd4Var.i(gqbVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                kdd kddVar = (kdd) message.obj;
                long j = kddVar.c;
                hk7 hk7Var = kddVar.a;
                int i7 = kddVar.b;
                if (j == 0) {
                    gqb gqbVar2 = new gqb(i7, Arrays.asList(hk7Var));
                    jd4 jd4Var2 = this.d;
                    if (jd4Var2 == null) {
                        jd4Var2 = new jd4(context, moVar, hqbVar, q35.c);
                        this.d = jd4Var2;
                    }
                    jd4Var2.i(gqbVar2);
                    return true;
                }
                gqb gqbVar3 = this.c;
                if (gqbVar3 != null) {
                    List list = gqbVar3.b;
                    if (gqbVar3.a != i7 || (list != null && list.size() >= kddVar.d)) {
                        le9Var.removeMessages(17);
                        gqb gqbVar4 = this.c;
                        if (gqbVar4 != null) {
                            if (gqbVar4.a > 0 || f()) {
                                jd4 jd4Var3 = this.d;
                                if (jd4Var3 == null) {
                                    jd4Var3 = new jd4(context, moVar, hqbVar, q35.c);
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
