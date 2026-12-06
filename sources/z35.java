// default package

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class z35 {
    public static final /* synthetic */ int F = 0;
    public uz6 A;
    public int B;
    public uo3 C;
    public f27 D;
    public final pm4 E;
    public final ch3 c;
    public x07 d;
    public o07 e;
    public bpd f;
    public v07 g;
    public final Context h;
    public final qw4 n;
    public final kt4 o;
    public final boolean p;
    public final boolean q;
    public yy6 r;
    public final em8 s;
    public final ug2 t;
    public b17 u;
    public x07 v;
    public x07 w;
    public x07 x;
    public n07 y;
    public uz6 z;
    public final w35 a = new w35(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z35(Context context) {
        boolean z;
        p07 p07Var;
        ch3 ch3Var;
        qw4 qw4Var = new qw4();
        qw4Var.c = 0;
        qw4Var.d = 3;
        this.n = qw4Var;
        this.o = new kt4((Object) this, (byte) 2);
        this.E = new pm4(this);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = c57.b;
            Intent intent = new Intent(context, (Class<?>) c57.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = uob.b;
                Intent intent2 = new Intent(context, (Class<?>) uob.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new yy6(context, new ad3((Object) this, (byte) 11));
                em8 am8Var = i < 24 ? new am8(context, this) : new em8(context, this);
                this.s = am8Var;
                sk4 sk4Var = new sk4(this, (byte) 23);
                ug2 ug2Var = new ug2();
                ug2Var.d = new Handler(Looper.getMainLooper());
                ug2Var.e = sk4Var;
                this.t = ug2Var;
                a(am8Var, true);
                p07Var = this.r;
                if (p07Var != null) {
                    a(p07Var, true);
                }
                ch3Var = new ch3(context, this);
                this.c = ch3Var;
                Handler handler = (Handler) ch3Var.d;
                if (ch3Var.a) {
                    ch3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) ch3Var.b).registerReceiver((ok) ch3Var.g, intentFilter, null, handler);
                    handler.post((q97) ch3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = uob.b;
        Intent intent22 = new Intent(context, (Class<?>) uob.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new yy6(context, new ad3((Object) this, (byte) 11));
        if (i < 24) {
        }
        this.s = am8Var;
        sk4 sk4Var2 = new sk4(this, (byte) 23);
        ug2 ug2Var2 = new ug2();
        ug2Var2.d = new Handler(Looper.getMainLooper());
        ug2Var2.e = sk4Var2;
        this.t = ug2Var2;
        a(am8Var, true);
        p07Var = this.r;
        if (p07Var != null) {
        }
        ch3Var = new ch3(context, this);
        this.c = ch3Var;
        Handler handler2 = (Handler) ch3Var.d;
        if (ch3Var.a) {
        }
    }

    public final void a(p07 p07Var, boolean z) {
        if (d(p07Var) == null) {
            w07 w07Var = new w07(p07Var, z);
            this.l.add(w07Var);
            this.a.b(513, w07Var);
            m(w07Var, (jr4) p07Var.n);
            z07.b();
            p07Var.f = this.o;
            p07Var.h(this.z);
        }
    }

    public final String b(w07 w07Var, String str) {
        String flattenToShortString = ((ComponentName) w07Var.d.b).flattenToShortString();
        boolean z = w07Var.c;
        String p = z ? str : xg4.p(flattenToShortString, ":", str);
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                }
                if (((x07) arrayList.get(i)).c.equals(p)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", f10.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = p + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            i3 = -1;
                            break;
                        }
                        if (((x07) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new f48(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new f48(flattenToShortString, str), p);
        return p;
    }

    public final x07 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            x07 x07Var = (x07) obj;
            if (x07Var != this.v && x07Var.c() == this.s && x07Var.m("android.media.intent.category.LIVE_AUDIO") && !x07Var.m("android.media.intent.category.LIVE_VIDEO") && x07Var.f()) {
                return x07Var;
            }
        }
        return this.v;
    }

    public final w07 d(p07 p07Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w07 w07Var = (w07) obj;
            if (w07Var.a == p07Var) {
                return w07Var;
            }
        }
        return null;
    }

    public final x07 e() {
        x07 x07Var = this.d;
        if (x07Var != null) {
            return x07Var;
        }
        fpb.c("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        b17 b17Var = this.u;
        return b17Var == null || b17Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<x07> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((x07) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    o07 o07Var = (o07) entry.getValue();
                    o07Var.h(0);
                    o07Var.d();
                    it2.remove();
                }
            }
            for (x07 x07Var : unmodifiableList) {
                if (!hashMap.containsKey(x07Var.c)) {
                    o07 e = x07Var.c().e(x07Var.b, this.d.b);
                    e.e();
                    hashMap.put(x07Var.c, e);
                }
            }
        }
    }

    public final void h(z35 z35Var, x07 x07Var, o07 o07Var, int i, x07 x07Var2, ArrayList arrayList) {
        bpd bpdVar;
        v07 v07Var = this.g;
        if (v07Var != null) {
            v07Var.f();
            this.g = null;
        }
        v07 v07Var2 = new v07(z35Var, x07Var, o07Var, i, x07Var2, arrayList);
        this.g = v07Var2;
        if (v07Var2.b != 3 || (bpdVar = this.f) == null) {
            v07Var2.m();
            return;
        }
        x07 x07Var3 = this.d;
        x07 x07Var4 = (x07) v07Var2.h;
        byte b = 2;
        bpd.c.b("Prepare transfer from Route(%s) to Route(%s)", x07Var3, x07Var4);
        za1 za1Var = new za1();
        za1Var.c = new uk9();
        bb1 bb1Var = new bb1(za1Var);
        ab1 ab1Var = bb1Var.b;
        za1Var.b = bb1Var;
        za1Var.a = cod.class;
        try {
            za1Var.a = Boolean.valueOf(bpdVar.b.post(new je1(bpdVar, x07Var3, x07Var4, za1Var, (byte) 2)));
        } catch (Exception e) {
            ab1Var.l(e);
        }
        v07 v07Var3 = this.g;
        z35 z35Var2 = (z35) ((WeakReference) v07Var3.s).get();
        if (z35Var2 == null || z35Var2.g != v07Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            v07Var3.f();
        } else {
            if (((bb1) v07Var3.w) != null) {
                fpb.c("future is already set");
                return;
            }
            v07Var3.w = bb1Var;
            u07 u07Var = new u07(v07Var3, (byte) 0);
            w35 w35Var = z35Var2.a;
            Objects.requireNonNull(w35Var);
            ab1Var.b(u07Var, new kg2(w35Var, b));
        }
    }

    public final void i(x07 x07Var, int i) {
        if (!this.j.contains(x07Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + x07Var);
        } else {
            if (!x07Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + x07Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                p07 c = x07Var.c();
                yy6 yy6Var = this.r;
                if (c == yy6Var && this.d != x07Var) {
                    yy6Var.s(x07Var.b);
                    return;
                }
            }
            j(x07Var, i);
        }
    }

    public final void j(x07 x07Var, int i) {
        jr4 jr4Var;
        if (this.d == x07Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            n07 n07Var = this.y;
            if (n07Var != null) {
                n07Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (jr4Var = x07Var.a.e) != null && jr4Var.c) {
            n07 c = x07Var.c().c(x07Var.b);
            if (c != null) {
                Executor g = js.g(this.h);
                pm4 pm4Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (pm4Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = pm4Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        sz6 sz6Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new l07(c, pm4Var, sz6Var, arrayList2, (byte) 0));
                    }
                }
                this.x = x07Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + x07Var);
        }
        o07 d = x07Var.c().d(x07Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, x07Var, d, i, null, null);
            return;
        }
        this.d = x07Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(yt7.k4, new f48(null, x07Var));
        obtainMessage.arg1 = i;
        obtainMessage.sendToTarget();
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0102, code lost:
    
        if (r24.A.b() == r2) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        uz6 uz6Var;
        int i;
        boolean z;
        int i2;
        q07 q07Var = new q07();
        ug2 ug2Var = this.t;
        long j = 0;
        ug2Var.a = 0L;
        int i3 = 0;
        ug2Var.c = false;
        ug2Var.b = SystemClock.elapsedRealtime();
        ((Handler) ug2Var.d).removeCallbacks((sk4) ug2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (ug2Var.c) {
                    long j3 = ug2Var.a;
                    if (j3 > j2) {
                        ((Handler) ug2Var.d).postDelayed((sk4) ug2Var.e, j3);
                    }
                }
                boolean z4 = ug2Var.c;
                this.B = i4;
                r07 b = z2 ? q07Var.b() : r07.c;
                r07 b2 = q07Var.b();
                if (f()) {
                    uz6 uz6Var2 = this.A;
                    if (uz6Var2 != null) {
                        uz6Var2.a();
                        if (uz6Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        uz6Var = new uz6(b2, z4);
                        this.A = uz6Var;
                    } else if (this.A != null) {
                        this.A = null;
                        uz6Var = null;
                    }
                    this.r.h(uz6Var);
                }
                uz6 uz6Var3 = this.z;
                if (uz6Var3 != null) {
                    uz6Var3.a();
                    if (uz6Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new uz6(b, z4);
                } else if (this.z == null) {
                    return;
                } else {
                    this.z = null;
                }
                if (z2 && !z4 && z3) {
                    Log.i("GlobalMediaRouter", "Forcing passive route discovery on a low-RAM device, system performance may be affected.  Please consider using CALLBACK_FLAG_REQUEST_DISCOVERY instead of CALLBACK_FLAG_FORCE_DISCOVERY.");
                }
                ArrayList arrayList2 = this.l;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj = arrayList2.get(i5);
                    i5++;
                    p07 p07Var = ((w07) obj).a;
                    if (p07Var != this.r) {
                        p07Var.h(this.z);
                    }
                }
                return;
            }
            z07 z07Var = (z07) ((WeakReference) arrayList.get(size)).get();
            if (z07Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = z07Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    t07 t07Var = (t07) arrayList3.get(i6);
                    r07 r07Var = t07Var.c;
                    if (r07Var == null) {
                        eg6.i("selector must not be null");
                        return;
                    }
                    q07Var.a(r07Var.c());
                    long j4 = j;
                    int i7 = (t07Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = t07Var.e;
                    if (i7 == 0) {
                        ug2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = ug2Var.b;
                        if (j6 - j5 < 30000) {
                            ug2Var.a = Math.max(ug2Var.a, (j5 + 30000) - j6);
                            z = true;
                            ug2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = t07Var.d;
                            if ((i2 & 4) != 0 && !z3) {
                                z2 = z;
                            }
                            if ((i2 & 8) == 0) {
                                z2 = z;
                            }
                            i6++;
                            j = j4;
                            arrayList = arrayList4;
                            i3 = 0;
                        }
                    }
                    z = true;
                    if (i != 0) {
                    }
                    i2 = t07Var.d;
                    if ((i2 & 4) != 0) {
                        z2 = z;
                    }
                    if ((i2 & 8) == 0) {
                    }
                    i6++;
                    j = j4;
                    arrayList = arrayList4;
                    i3 = 0;
                }
            }
            j = j;
            arrayList = arrayList;
            i3 = 0;
        }
    }

    public final void l() {
        x07 x07Var = this.d;
        if (x07Var == null) {
            uo3 uo3Var = this.C;
            if (uo3Var != null) {
                uo3Var.o();
                return;
            }
            return;
        }
        int i = x07Var.p;
        qw4 qw4Var = this.n;
        qw4Var.a = i;
        qw4Var.b = x07Var.q;
        qw4Var.c = (!x07Var.e() || z07.g()) ? x07Var.o : 0;
        qw4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            qw4Var.e = yy6.p(this.e);
        } else {
            qw4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((y35) arrayList.get(0)).getClass();
            throw null;
        }
        uo3 uo3Var2 = this.C;
        if (uo3Var2 != null) {
            x07 x07Var2 = this.d;
            x07 x07Var3 = this.v;
            if (x07Var3 == null) {
                fpb.c("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (x07Var2 == x07Var3 || x07Var2 == this.w) {
                uo3Var2.o();
                return;
            }
            int i2 = qw4Var.c == 1 ? 2 : 0;
            int i3 = qw4Var.b;
            int i4 = qw4Var.a;
            String str = (String) qw4Var.e;
            f27 f27Var = (f27) uo3Var2.b;
            if (f27Var != null) {
                w04 w04Var = (w04) uo3Var2.c;
                if (w04Var != null && i2 == 0 && i3 == 0) {
                    w04Var.c = i4;
                    iwc.a(w04Var.b(), i4);
                } else {
                    w04 w04Var2 = new w04(uo3Var2, i2, i3, i4, str);
                    uo3Var2.c = w04Var2;
                    ((s17) f27Var.b).a.setPlaybackToRemote(w04Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((jr4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(w07 w07Var, jr4 jr4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        jr4 jr4Var2 = w07Var.e;
        ArrayList arrayList = w07Var.b;
        if (jr4Var2 != jr4Var) {
            w07Var.e = jr4Var;
            ArrayList arrayList2 = this.j;
            w35 w35Var = this.a;
            if (jr4Var != null) {
                List list = jr4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    sz6 sz6Var = (sz6) list.get(i2);
                    if (sz6Var != null && sz6Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    sz6 sz6Var2 = (sz6) it2.next();
                    if (sz6Var2 == null || !sz6Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + sz6Var2);
                    } else {
                        String d = sz6Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((x07) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            x07 x07Var = new x07(w07Var, d, b(w07Var, d), sz6Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, x07Var);
                            arrayList2.add(x07Var);
                            if (sz6Var2.c().isEmpty()) {
                                x07Var.i(sz6Var2);
                                w35Var.b(yt7.f4, x07Var);
                            } else {
                                arrayList3.add(new f48(x07Var, sz6Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + sz6Var2);
                            } else {
                                x07 x07Var2 = (x07) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!sz6Var2.c().isEmpty()) {
                                    arrayList4.add(new f48(x07Var2, sz6Var2));
                                } else if (n(x07Var2, sz6Var2) != 0 && x07Var2 == this.d) {
                                    i3 = i6;
                                    z2 = true;
                                }
                                i3 = i6;
                            }
                        }
                    }
                    it2 = it;
                    z3 = z2;
                }
                boolean z4 = z3;
                int i7 = 0;
                int size5 = arrayList3.size();
                int i8 = 0;
                while (i8 < size5) {
                    Object obj = arrayList3.get(i8);
                    i8++;
                    f48 f48Var = (f48) obj;
                    x07 x07Var3 = (x07) f48Var.a;
                    x07Var3.i((sz6) f48Var.b);
                    w35Var.b(yt7.f4, x07Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    f48 f48Var2 = (f48) obj2;
                    x07 x07Var4 = (x07) f48Var2.a;
                    if (n(x07Var4, (sz6) f48Var2.b) != 0 && x07Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    x07 x07Var5 = (x07) arrayList.get(size);
                    x07Var5.i(null);
                    arrayList2.remove(x07Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    w35Var.b(yt7.g4, (x07) arrayList.remove(size2));
                }
                w35Var.b(515, w07Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + jr4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            w35Var.b(515, w07Var);
        }
    }

    public final int n(x07 x07Var, sz6 sz6Var) {
        int i = x07Var.i(sz6Var);
        if (i != 0) {
            int i2 = i & 1;
            w35 w35Var = this.a;
            if (i2 != 0) {
                w35Var.b(yt7.h4, x07Var);
            }
            if ((i & 2) != 0) {
                w35Var.b(yt7.i4, x07Var);
            }
            if ((i & 4) != 0) {
                w35Var.b(yt7.j4, x07Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        x07 x07Var = this.v;
        if (x07Var != null && !x07Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        x07 x07Var2 = this.v;
        em8 em8Var = this.s;
        ArrayList arrayList = this.j;
        if (x07Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                x07 x07Var3 = (x07) obj;
                if (x07Var3.c() == em8Var && x07Var3.b.equals("DEFAULT_ROUTE") && x07Var3.f()) {
                    this.v = x07Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        x07 x07Var4 = this.w;
        if (x07Var4 != null && !x07Var4.f()) {
            Log.i("GlobalMediaRouter", "Clearing the bluetooth route because it is no longer selectable: " + this.w);
            this.w = null;
        }
        if (this.w == null) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    break;
                }
                Object obj2 = arrayList.get(i2);
                i2++;
                x07 x07Var5 = (x07) obj2;
                if (x07Var5.c() == em8Var && x07Var5.m("android.media.intent.category.LIVE_AUDIO") && !x07Var5.m("android.media.intent.category.LIVE_VIDEO") && x07Var5.f()) {
                    this.w = x07Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        x07 x07Var6 = this.d;
        if (x07Var6 == null || !x07Var6.g) {
            Log.i("GlobalMediaRouter", "Unselecting the current route because it is no longer selectable: " + this.d);
            j(c(), 0);
            return;
        }
        if (z) {
            g();
            l();
        }
    }
}
