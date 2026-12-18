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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class za5 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static za5 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public p2c c;
    public di4 d;
    public final Context e;
    public final ua5 f;
    public final iga h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final tt w;
    public final tt x;
    public final yo9 y;

    public za5(Context context, Looper looper) {
        ua5 ua5Var = ua5.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new tt(0);
        this.x = new tt(0);
        this.H = true;
        this.e = context;
        yo9 yo9Var = new yo9(looper, this);
        this.y = yo9Var;
        this.f = ua5Var;
        this.h = new iga(ua5Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = l4f.d;
        if (bool == null) {
            bool = Boolean.valueOf(iif.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            l4f.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        yo9Var.sendMessage(yo9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            za5 za5Var = L;
            if (za5Var != null) {
                za5Var.r.incrementAndGet();
                yo9 yo9Var = za5Var.y;
                yo9Var.sendMessageAtFrontOfQueue(yo9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(ip ipVar, sw2 sw2Var) {
        String str = ipVar.b.c;
        String valueOf = String.valueOf(sw2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), sw2Var.c, sw2Var);
    }

    public static za5 e(Context context) {
        za5 za5Var;
        synchronized (K) {
            za5Var = L;
            if (za5Var == null) {
                Looper looper = kzf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = ua5.d;
                za5 za5Var2 = new za5(applicationContext, looper);
                L = za5Var2;
                za5Var = za5Var2;
            }
        }
        return za5Var;
    }

    public final bsd b(ta5 ta5Var) {
        ip ipVar = ta5Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        bsd bsdVar = (bsd) concurrentHashMap.get(ipVar);
        if (bsdVar == null) {
            bsdVar = new bsd(this, ta5Var);
            concurrentHashMap.put(ipVar, bsdVar);
        }
        if (bsdVar.b.w()) {
            this.x.add(ipVar);
        }
        bsdVar.o();
        return bsdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, ta5 ta5Var) {
        hsd hsdVar;
        za5 za5Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        ip ipVar = ta5Var.f;
        if (f()) {
            z2a z2aVar = (z2a) y2a.V().b;
            boolean z = true;
            if (z2aVar != null) {
                if (z2aVar.b) {
                    boolean z2 = z2aVar.c;
                    bsd bsdVar = (bsd) this.s.get(ipVar);
                    if (bsdVar != null) {
                        oa5 oa5Var = bsdVar.b;
                        if (oa5Var instanceof di0) {
                            oa5 oa5Var2 = oa5Var;
                            if (oa5Var2.B != null && !oa5Var2.r()) {
                                uw2 a = hsd.a(bsdVar, oa5Var2, i);
                                if (a != null) {
                                    bsdVar.n++;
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
            za5Var = this;
            hsdVar = new hsd(za5Var, i, ipVar, j, j2);
            if (hsdVar == null) {
                Task task = taskCompletionSource.getTask();
                yo9 yo9Var = za5Var.y;
                Objects.requireNonNull(yo9Var);
                task.addOnCompleteListener(new rp5(yo9Var, (byte) 2), hsdVar);
                return;
            }
            return;
        }
        hsdVar = null;
        za5Var = this;
        if (hsdVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        z2a z2aVar = (z2a) y2a.V().b;
        if (z2aVar != null && !z2aVar.b) {
            return false;
        }
        int O = this.h.O(203400000);
        return O == -1 || O == 0;
    }

    public final boolean g(sw2 sw2Var, int i) {
        PendingIntent pendingIntent;
        ua5 ua5Var = this.f;
        ua5Var.getClass();
        Context context = this.e;
        if (!y16.f(context)) {
            boolean b = sw2Var.b();
            int i2 = sw2Var.b;
            if (b) {
                pendingIntent = sw2Var.c;
            } else {
                pendingIntent = null;
                Intent a = ua5Var.a(i2, context, null);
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
                ua5Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, itd.a | TLObject.FLAG_27));
                Integer num = sw2Var.e;
                urd urdVar = new urd(num == null ? -1 : num.intValue(), sw2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                di4 di4Var = ua5Var.c;
                if (di4Var == null) {
                    di4Var = new di4(context, di4.n, yo.g, sa5.c);
                    ua5Var.c = di4Var;
                }
                e2c b2 = f2c.b();
                b2.c = new lf4[]{d4e.b};
                b2.b = false;
                b2.a = new d99((Object) urdVar, (byte) 23);
                di4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(sw2 sw2Var, int i) {
        if (g(sw2Var, i)) {
            return;
        }
        yo9 yo9Var = this.y;
        yo9Var.sendMessage(yo9Var.obtainMessage(5, i, 0, sw2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        bsd bsdVar;
        boolean z;
        lf4[] f;
        bp bpVar = di4.o;
        int i = message.what;
        q2c q2cVar = q2c.b;
        Context context = this.e;
        yo9 yo9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                yo9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    yo9Var.sendMessageDelayed(yo9Var.obtainMessage(12, (ip) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                nhc.g();
                return false;
            case 3:
                for (bsd bsdVar2 : concurrentHashMap.values()) {
                    mif.d(bsdVar2.o.y);
                    bsdVar2.m = null;
                    bsdVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                msd msdVar = (msd) message.obj;
                ta5 ta5Var = msdVar.c;
                etd etdVar = msdVar.a;
                bsd bsdVar3 = (bsd) concurrentHashMap.get(ta5Var.f);
                if (bsdVar3 == null) {
                    bsdVar3 = b(ta5Var);
                }
                if (!bsdVar3.b.w() || this.r.get() == msdVar.b) {
                    bsdVar3.m(etdVar);
                    return true;
                }
                etdVar.a(I);
                bsdVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                sw2 sw2Var = (sw2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        bsdVar = (bsd) it2.next();
                        if (bsdVar.i == i2) {
                        }
                    } else {
                        bsdVar = null;
                    }
                }
                if (bsdVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = sw2Var.b;
                if (i3 != 13) {
                    bsdVar.g(d(bsdVar.c, sw2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = ob5.e;
                String d = sw2.d(i3);
                String str = sw2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                bsdVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    kf0.b((Application) context.getApplicationContext());
                    kf0 kf0Var = kf0.e;
                    kf0Var.a(new asd(this));
                    AtomicBoolean atomicBoolean = kf0Var.a;
                    AtomicBoolean atomicBoolean2 = kf0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (hp.H()) {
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
                b((ta5) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    bsd bsdVar4 = (bsd) concurrentHashMap.get(message.obj);
                    mif.d(bsdVar4.o.y);
                    if (bsdVar4.k) {
                        bsdVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                tt ttVar = this.x;
                ttVar.getClass();
                ot otVar = new ot(ttVar);
                while (otVar.hasNext()) {
                    bsd bsdVar5 = (bsd) concurrentHashMap.remove((ip) otVar.next());
                    if (bsdVar5 != null) {
                        bsdVar5.n();
                    }
                }
                ttVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    bsd bsdVar6 = (bsd) concurrentHashMap.get(message.obj);
                    za5 za5Var = bsdVar6.o;
                    mif.d(za5Var.y);
                    boolean z2 = bsdVar6.k;
                    if (z2) {
                        if (z2) {
                            za5 za5Var2 = bsdVar6.o;
                            ip ipVar = bsdVar6.c;
                            za5Var2.y.removeMessages(11, ipVar);
                            za5Var2.y.removeMessages(9, ipVar);
                            bsdVar6.k = false;
                        }
                        bsdVar6.g(za5Var.f.c(za5Var.e, va5.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        bsdVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    bsd bsdVar7 = (bsd) concurrentHashMap.get(message.obj);
                    mif.d(bsdVar7.o.y);
                    oa5 oa5Var = bsdVar7.b;
                    if (oa5Var.q() && bsdVar7.f.isEmpty()) {
                        iga igaVar = bsdVar7.d;
                        if (((Map) igaVar.b).isEmpty() && ((Map) igaVar.c).isEmpty()) {
                            oa5Var.d("Timing out service connection.");
                            return true;
                        }
                        bsdVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                nhc.g();
                return false;
            case 15:
                csd csdVar = (csd) message.obj;
                if (concurrentHashMap.containsKey(csdVar.a)) {
                    bsd bsdVar8 = (bsd) concurrentHashMap.get(csdVar.a);
                    if (bsdVar8.l.contains(csdVar) && !bsdVar8.k) {
                        if (bsdVar8.b.q()) {
                            bsdVar8.d();
                            return true;
                        }
                        bsdVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                csd csdVar2 = (csd) message.obj;
                if (concurrentHashMap.containsKey(csdVar2.a)) {
                    bsd bsdVar9 = (bsd) concurrentHashMap.get(csdVar2.a);
                    if (bsdVar9.l.remove(csdVar2)) {
                        za5 za5Var3 = bsdVar9.o;
                        za5Var3.y.removeMessages(15, csdVar2);
                        za5Var3.y.removeMessages(16, csdVar2);
                        lf4 lf4Var = csdVar2.b;
                        LinkedList<etd> linkedList = bsdVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (etd etdVar2 : linkedList) {
                            if ((etdVar2 instanceof jsd) && (f = ((jsd) etdVar2).f(bsdVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!ghf.a(f[i5], lf4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(etdVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            etd etdVar3 = (etd) arrayList.get(i6);
                            linkedList.remove(etdVar3);
                            etdVar3.b(new gtc(lf4Var));
                        }
                    }
                }
                return true;
            case 17:
                p2c p2cVar = this.c;
                if (p2cVar != null) {
                    if (p2cVar.a > 0 || f()) {
                        di4 di4Var = this.d;
                        if (di4Var == null) {
                            di4Var = new di4(context, bpVar, q2cVar, sa5.c);
                            this.d = di4Var;
                        }
                        di4Var.i(p2cVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                isd isdVar = (isd) message.obj;
                long j = isdVar.c;
                ls7 ls7Var = isdVar.a;
                int i7 = isdVar.b;
                if (j == 0) {
                    p2c p2cVar2 = new p2c(i7, Arrays.asList(ls7Var));
                    di4 di4Var2 = this.d;
                    if (di4Var2 == null) {
                        di4Var2 = new di4(context, bpVar, q2cVar, sa5.c);
                        this.d = di4Var2;
                    }
                    di4Var2.i(p2cVar2);
                    return true;
                }
                p2c p2cVar3 = this.c;
                if (p2cVar3 != null) {
                    List list = p2cVar3.b;
                    if (p2cVar3.a != i7 || (list != null && list.size() >= isdVar.d)) {
                        yo9Var.removeMessages(17);
                        p2c p2cVar4 = this.c;
                        if (p2cVar4 != null) {
                            if (p2cVar4.a > 0 || f()) {
                                di4 di4Var3 = this.d;
                                if (di4Var3 == null) {
                                    di4Var3 = new di4(context, bpVar, q2cVar, sa5.c);
                                    this.d = di4Var3;
                                }
                                di4Var3.i(p2cVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        p2c p2cVar5 = this.c;
                        if (p2cVar5.b == null) {
                            p2cVar5.b = new ArrayList();
                        }
                        p2cVar5.b.add(ls7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ls7Var);
                    this.c = new p2c(i7, arrayList2);
                    yo9Var.sendMessageDelayed(yo9Var.obtainMessage(17), j);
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
