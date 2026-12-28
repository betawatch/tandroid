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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z75 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static z75 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public hfe c;
    public hf4 d;
    public final Context e;
    public final u75 f;
    public final cj9 h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final du w;
    public final du x;
    public final gh9 y;

    public z75(Context context, Looper looper) {
        u75 u75Var = u75.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new du(0);
        this.x = new du(0);
        this.H = true;
        this.e = context;
        gh9 gh9Var = new gh9(looper, this);
        this.y = gh9Var;
        this.f = u75Var;
        this.h = new cj9(u75Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = bhh.d;
        if (bool == null) {
            bool = Boolean.valueOf(suh.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            bhh.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        gh9Var.sendMessage(gh9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            z75 z75Var = L;
            if (z75Var != null) {
                z75Var.r.incrementAndGet();
                gh9 gh9Var = z75Var.y;
                gh9Var.sendMessageAtFrontOfQueue(gh9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(tp tpVar, vu2 vu2Var) {
        String str = tpVar.b.c;
        String valueOf = String.valueOf(vu2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), vu2Var.c, vu2Var);
    }

    public static z75 e(Context context) {
        z75 z75Var;
        synchronized (K) {
            z75Var = L;
            if (z75Var == null) {
                Looper looper = kbi.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = u75.d;
                z75 z75Var2 = new z75(applicationContext, looper);
                L = z75Var2;
                z75Var = z75Var2;
            }
        }
        return z75Var;
    }

    public final e4g b(t75 t75Var) {
        tp tpVar = t75Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        e4g e4gVar = (e4g) concurrentHashMap.get(tpVar);
        if (e4gVar == null) {
            e4gVar = new e4g(this, t75Var);
            concurrentHashMap.put(tpVar, e4gVar);
        }
        if (e4gVar.b.w()) {
            this.x.add(tpVar);
        }
        e4gVar.o();
        return e4gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, t75 t75Var) {
        k4g k4gVar;
        z75 z75Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        tp tpVar = t75Var.f;
        if (f()) {
            zu9 zu9Var = (zu9) yu9.I0().b;
            boolean z = true;
            if (zu9Var != null) {
                if (zu9Var.b) {
                    boolean z2 = zu9Var.c;
                    e4g e4gVar = (e4g) this.s.get(tpVar);
                    if (e4gVar != null) {
                        p75 p75Var = e4gVar.b;
                        if (p75Var instanceof hi0) {
                            p75 p75Var2 = p75Var;
                            if (p75Var2.B != null && !p75Var2.r()) {
                                xu2 a = k4g.a(e4gVar, p75Var2, i);
                                if (a != null) {
                                    e4gVar.n++;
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
            z75Var = this;
            k4gVar = new k4g(z75Var, i, tpVar, j, j2);
            if (k4gVar == null) {
                Task task = taskCompletionSource.getTask();
                gh9 gh9Var = z75Var.y;
                Objects.requireNonNull(gh9Var);
                task.addOnCompleteListener(new bl5(gh9Var, (byte) 2), k4gVar);
                return;
            }
            return;
        }
        k4gVar = null;
        z75Var = this;
        if (k4gVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        zu9 zu9Var = (zu9) yu9.I0().b;
        if (zu9Var != null && !zu9Var.b) {
            return false;
        }
        int Q0 = this.h.Q0(203400000);
        return Q0 == -1 || Q0 == 0;
    }

    public final boolean g(vu2 vu2Var, int i) {
        PendingIntent pendingIntent;
        u75 u75Var = this.f;
        u75Var.getClass();
        Context context = this.e;
        if (!hx5.f(context)) {
            boolean b = vu2Var.b();
            int i2 = vu2Var.b;
            if (b) {
                pendingIntent = vu2Var.c;
            } else {
                pendingIntent = null;
                Intent a = u75Var.a(i2, context, null);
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
                u75Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, l5g.a | TLObject.FLAG_27));
                Integer num = vu2Var.e;
                x3g x3gVar = new x3g(num == null ? -1 : num.intValue(), vu2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                hf4 hf4Var = u75Var.c;
                if (hf4Var == null) {
                    hf4Var = new hf4(context, hf4.n, jp.g, s75.c);
                    u75Var.c = hf4Var;
                }
                xee b2 = yee.b();
                b2.c = new sc4[]{kgg.b};
                b2.b = false;
                b2.a = new afe(x3gVar, (byte) 9);
                hf4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(vu2 vu2Var, int i) {
        if (g(vu2Var, i)) {
            return;
        }
        gh9 gh9Var = this.y;
        gh9Var.sendMessage(gh9Var.obtainMessage(5, i, 0, vu2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        e4g e4gVar;
        boolean z;
        sc4[] f;
        mp mpVar = hf4.o;
        int i = message.what;
        ife ifeVar = ife.b;
        Context context = this.e;
        gh9 gh9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                gh9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    gh9Var.sendMessageDelayed(gh9Var.obtainMessage(12, (tp) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                wte.g();
                return false;
            case 3:
                for (e4g e4gVar2 : concurrentHashMap.values()) {
                    dvh.d(e4gVar2.o.y);
                    e4gVar2.m = null;
                    e4gVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                p4g p4gVar = (p4g) message.obj;
                t75 t75Var = p4gVar.c;
                h5g h5gVar = p4gVar.a;
                e4g e4gVar3 = (e4g) concurrentHashMap.get(t75Var.f);
                if (e4gVar3 == null) {
                    e4gVar3 = b(t75Var);
                }
                if (!e4gVar3.b.w() || this.r.get() == p4gVar.b) {
                    e4gVar3.m(h5gVar);
                    return true;
                }
                h5gVar.a(I);
                e4gVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                vu2 vu2Var = (vu2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        e4gVar = (e4g) it2.next();
                        if (e4gVar.i == i2) {
                        }
                    } else {
                        e4gVar = null;
                    }
                }
                if (e4gVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = vu2Var.b;
                if (i3 != 13) {
                    e4gVar.g(d(e4gVar.c, vu2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = o85.e;
                String e = vu2.e(i3);
                String str = vu2Var.d;
                StringBuilder sb2 = new StringBuilder(e.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(e);
                sb2.append(": ");
                sb2.append(str);
                e4gVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    of0.b((Application) context.getApplicationContext());
                    of0 of0Var = of0.e;
                    of0Var.a(new d4g(this));
                    AtomicBoolean atomicBoolean = of0Var.a;
                    AtomicBoolean atomicBoolean2 = of0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (sp.H()) {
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
                b((t75) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    e4g e4gVar4 = (e4g) concurrentHashMap.get(message.obj);
                    dvh.d(e4gVar4.o.y);
                    if (e4gVar4.k) {
                        e4gVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                du duVar = this.x;
                duVar.getClass();
                yt ytVar = new yt(duVar);
                while (ytVar.hasNext()) {
                    e4g e4gVar5 = (e4g) concurrentHashMap.remove((tp) ytVar.next());
                    if (e4gVar5 != null) {
                        e4gVar5.n();
                    }
                }
                duVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    e4g e4gVar6 = (e4g) concurrentHashMap.get(message.obj);
                    z75 z75Var = e4gVar6.o;
                    dvh.d(z75Var.y);
                    boolean z2 = e4gVar6.k;
                    if (z2) {
                        if (z2) {
                            z75 z75Var2 = e4gVar6.o;
                            tp tpVar = e4gVar6.c;
                            z75Var2.y.removeMessages(11, tpVar);
                            z75Var2.y.removeMessages(9, tpVar);
                            e4gVar6.k = false;
                        }
                        e4gVar6.g(z75Var.f.c(z75Var.e, v75.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        e4gVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    e4g e4gVar7 = (e4g) concurrentHashMap.get(message.obj);
                    dvh.d(e4gVar7.o.y);
                    p75 p75Var = e4gVar7.b;
                    if (p75Var.q() && e4gVar7.f.isEmpty()) {
                        cj9 cj9Var = e4gVar7.d;
                        if (((Map) cj9Var.b).isEmpty() && ((Map) cj9Var.c).isEmpty()) {
                            p75Var.d("Timing out service connection.");
                            return true;
                        }
                        e4gVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                wte.g();
                return false;
            case 15:
                f4g f4gVar = (f4g) message.obj;
                if (concurrentHashMap.containsKey(f4gVar.a)) {
                    e4g e4gVar8 = (e4g) concurrentHashMap.get(f4gVar.a);
                    if (e4gVar8.l.contains(f4gVar) && !e4gVar8.k) {
                        if (e4gVar8.b.q()) {
                            e4gVar8.d();
                            return true;
                        }
                        e4gVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                f4g f4gVar2 = (f4g) message.obj;
                if (concurrentHashMap.containsKey(f4gVar2.a)) {
                    e4g e4gVar9 = (e4g) concurrentHashMap.get(f4gVar2.a);
                    if (e4gVar9.l.remove(f4gVar2)) {
                        z75 z75Var3 = e4gVar9.o;
                        z75Var3.y.removeMessages(15, f4gVar2);
                        z75Var3.y.removeMessages(16, f4gVar2);
                        sc4 sc4Var = f4gVar2.b;
                        LinkedList<h5g> linkedList = e4gVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (h5g h5gVar2 : linkedList) {
                            if ((h5gVar2 instanceof m4g) && (f = ((m4g) h5gVar2).f(e4gVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!tth.a(f[i5], sc4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(h5gVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            h5g h5gVar3 = (h5g) arrayList.get(i6);
                            linkedList.remove(h5gVar3);
                            h5gVar3.b(new k5f(sc4Var));
                        }
                    }
                }
                return true;
            case 17:
                hfe hfeVar = this.c;
                if (hfeVar != null) {
                    if (hfeVar.a > 0 || f()) {
                        hf4 hf4Var = this.d;
                        if (hf4Var == null) {
                            hf4Var = new hf4(context, mpVar, ifeVar, s75.c);
                            this.d = hf4Var;
                        }
                        hf4Var.i(hfeVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                l4g l4gVar = (l4g) message.obj;
                long j = l4gVar.c;
                qm7 qm7Var = l4gVar.a;
                int i7 = l4gVar.b;
                if (j == 0) {
                    hfe hfeVar2 = new hfe(i7, Arrays.asList(qm7Var));
                    hf4 hf4Var2 = this.d;
                    if (hf4Var2 == null) {
                        hf4Var2 = new hf4(context, mpVar, ifeVar, s75.c);
                        this.d = hf4Var2;
                    }
                    hf4Var2.i(hfeVar2);
                    return true;
                }
                hfe hfeVar3 = this.c;
                if (hfeVar3 != null) {
                    List list = hfeVar3.b;
                    if (hfeVar3.a != i7 || (list != null && list.size() >= l4gVar.d)) {
                        gh9Var.removeMessages(17);
                        hfe hfeVar4 = this.c;
                        if (hfeVar4 != null) {
                            if (hfeVar4.a > 0 || f()) {
                                hf4 hf4Var3 = this.d;
                                if (hf4Var3 == null) {
                                    hf4Var3 = new hf4(context, mpVar, ifeVar, s75.c);
                                    this.d = hf4Var3;
                                }
                                hf4Var3.i(hfeVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        hfe hfeVar5 = this.c;
                        if (hfeVar5.b == null) {
                            hfeVar5.b = new ArrayList();
                        }
                        hfeVar5.b.add(qm7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(qm7Var);
                    this.c = new hfe(i7, arrayList2);
                    gh9Var.sendMessageDelayed(gh9Var.obtainMessage(17), j);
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
