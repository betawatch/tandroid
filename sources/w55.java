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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class w55 {
    public static final /* synthetic */ int F = 0;
    public l17 A;
    public int B;
    public lp3 C;
    public w37 D;
    public final w64 E;
    public final sh3 c;
    public n27 d;
    public f27 e;
    public rrd f;
    public l27 g;
    public final Context h;
    public final jx4 n;
    public final xl4 o;
    public final boolean p;
    public final boolean q;
    public q07 r;
    public final fo8 s;
    public final gh2 t;
    public r27 u;
    public n27 v;
    public n27 w;
    public n27 x;
    public e27 y;
    public l17 z;
    public final t55 a = new t55(this);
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
    /* JADX WARN: Removed duplicated region for block: B:15:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w55(Context context) {
        boolean z;
        g27 g27Var;
        sh3 sh3Var;
        jx4 jx4Var = new jx4();
        jx4Var.c = 0;
        jx4Var.d = 3;
        this.n = jx4Var;
        this.o = new xl4((Object) this, (byte) 6);
        this.E = new w64(this);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = t67.b;
            Intent intent = new Intent(context, (Class<?>) t67.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = irb.b;
                Intent intent2 = new Intent(context, (Class<?>) irb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new q07(context, new pd3(this, (byte) 11));
                byte b = 24;
                fo8 bo8Var = i < 24 ? new bo8(context, this) : new fo8(context, this);
                this.s = bo8Var;
                ll4 ll4Var = new ll4(this, b);
                gh2 gh2Var = new gh2();
                gh2Var.d = new Handler(Looper.getMainLooper());
                gh2Var.e = ll4Var;
                this.t = gh2Var;
                a(bo8Var, true);
                g27Var = this.r;
                if (g27Var != null) {
                    a(g27Var, true);
                }
                sh3Var = new sh3(context, this);
                this.c = sh3Var;
                Handler handler = (Handler) sh3Var.d;
                if (sh3Var.a) {
                    sh3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) sh3Var.b).registerReceiver((uk) sh3Var.g, intentFilter, null, handler);
                    handler.post((hd7) sh3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = irb.b;
        Intent intent22 = new Intent(context, (Class<?>) irb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new q07(context, new pd3(this, (byte) 11));
        byte b2 = 24;
        if (i < 24) {
        }
        this.s = bo8Var;
        ll4 ll4Var2 = new ll4(this, b2);
        gh2 gh2Var2 = new gh2();
        gh2Var2.d = new Handler(Looper.getMainLooper());
        gh2Var2.e = ll4Var2;
        this.t = gh2Var2;
        a(bo8Var, true);
        g27Var = this.r;
        if (g27Var != null) {
        }
        sh3Var = new sh3(context, this);
        this.c = sh3Var;
        Handler handler2 = (Handler) sh3Var.d;
        if (sh3Var.a) {
        }
    }

    public final void a(g27 g27Var, boolean z) {
        if (d(g27Var) == null) {
            m27 m27Var = new m27(g27Var, z);
            this.l.add(m27Var);
            this.a.b(513, m27Var);
            m(m27Var, (ds4) g27Var.n);
            p27.b();
            g27Var.f = this.o;
            g27Var.h(this.z);
        }
    }

    public final String b(m27 m27Var, String str) {
        String flattenToShortString = ((ComponentName) m27Var.d.b).flattenToShortString();
        boolean z = m27Var.c;
        String p = z ? str : jo4.p(flattenToShortString, ":", str);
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
                if (((n27) arrayList.get(i)).c.equals(p)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", o40.k("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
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
                        if (((n27) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new h68(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new h68(flattenToShortString, str), p);
        return p;
    }

    public final n27 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            n27 n27Var = (n27) obj;
            if (n27Var != this.v && n27Var.c() == this.s && n27Var.m("android.media.intent.category.LIVE_AUDIO") && !n27Var.m("android.media.intent.category.LIVE_VIDEO") && n27Var.f()) {
                return n27Var;
            }
        }
        return this.v;
    }

    public final m27 d(g27 g27Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m27 m27Var = (m27) obj;
            if (m27Var.a == g27Var) {
                return m27Var;
            }
        }
        return null;
    }

    public final n27 e() {
        n27 n27Var = this.d;
        if (n27Var != null) {
            return n27Var;
        }
        trb.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        r27 r27Var = this.u;
        return r27Var == null || r27Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<n27> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((n27) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    f27 f27Var = (f27) entry.getValue();
                    f27Var.h(0);
                    f27Var.d();
                    it2.remove();
                }
            }
            for (n27 n27Var : unmodifiableList) {
                if (!hashMap.containsKey(n27Var.c)) {
                    f27 e = n27Var.c().e(n27Var.b, this.d.b);
                    e.e();
                    hashMap.put(n27Var.c, e);
                }
            }
        }
    }

    public final void h(w55 w55Var, n27 n27Var, f27 f27Var, int i, n27 n27Var2, ArrayList arrayList) {
        rrd rrdVar;
        l27 l27Var = this.g;
        if (l27Var != null) {
            l27Var.a();
            this.g = null;
        }
        l27 l27Var2 = new l27(w55Var, n27Var, f27Var, i, n27Var2, arrayList);
        this.g = l27Var2;
        if (l27Var2.b != 3 || (rrdVar = this.f) == null) {
            l27Var2.b();
            return;
        }
        n27 n27Var3 = this.d;
        n27 n27Var4 = (n27) l27Var2.g;
        byte b = 2;
        rrd.c.b("Prepare transfer from Route(%s) to Route(%s)", n27Var3, n27Var4);
        hb1 hb1Var = new hb1();
        hb1Var.c = new nm9();
        jb1 jb1Var = new jb1(hb1Var);
        ib1 ib1Var = jb1Var.b;
        hb1Var.b = jb1Var;
        hb1Var.a = sqd.class;
        try {
            hb1Var.a = Boolean.valueOf(rrdVar.b.post(new re1(rrdVar, n27Var3, n27Var4, hb1Var, (byte) 2)));
        } catch (Exception e) {
            ib1Var.l(e);
        }
        l27 l27Var3 = this.g;
        w55 w55Var2 = (w55) ((WeakReference) l27Var3.j).get();
        if (w55Var2 == null || w55Var2.g != l27Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            l27Var3.a();
        } else {
            if (((jb1) l27Var3.k) != null) {
                trb.b("future is already set");
                return;
            }
            l27Var3.k = jb1Var;
            k27 k27Var = new k27(l27Var3, (byte) 0);
            t55 t55Var = w55Var2.a;
            Objects.requireNonNull(t55Var);
            ib1Var.b(k27Var, new wg2(t55Var, b));
        }
    }

    public final void i(n27 n27Var, int i) {
        if (!this.j.contains(n27Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + n27Var);
        } else {
            if (!n27Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + n27Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                g27 c = n27Var.c();
                q07 q07Var = this.r;
                if (c == q07Var && this.d != n27Var) {
                    q07Var.s(n27Var.b);
                    return;
                }
            }
            j(n27Var, i);
        }
    }

    public final void j(n27 n27Var, int i) {
        ds4 ds4Var;
        if (this.d == n27Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            e27 e27Var = this.y;
            if (e27Var != null) {
                e27Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (ds4Var = n27Var.a.e) != null && ds4Var.c) {
            e27 c = n27Var.c().c(n27Var.b);
            if (c != null) {
                Executor g = td.g(this.h);
                w64 w64Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (w64Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = w64Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        j17 j17Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new c27(c, w64Var, j17Var, arrayList2, (byte) 0));
                    }
                }
                this.x = n27Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + n27Var);
        }
        f27 d = n27Var.c().d(n27Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, n27Var, d, i, null, null);
            return;
        }
        this.d = n27Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(sv7.k4, new h68(null, n27Var));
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
        l17 l17Var;
        int i;
        boolean z;
        int i2;
        ak2 ak2Var = new ak2();
        gh2 gh2Var = this.t;
        long j = 0;
        gh2Var.a = 0L;
        int i3 = 0;
        gh2Var.c = false;
        gh2Var.b = SystemClock.elapsedRealtime();
        ((Handler) gh2Var.d).removeCallbacks((ll4) gh2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (gh2Var.c) {
                    long j3 = gh2Var.a;
                    if (j3 > j2) {
                        ((Handler) gh2Var.d).postDelayed((ll4) gh2Var.e, j3);
                    }
                }
                boolean z4 = gh2Var.c;
                this.B = i4;
                h27 b = z2 ? ak2Var.b() : h27.c;
                h27 b2 = ak2Var.b();
                if (f()) {
                    l17 l17Var2 = this.A;
                    if (l17Var2 != null) {
                        l17Var2.a();
                        if (l17Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        l17Var = new l17(b2, z4);
                        this.A = l17Var;
                    } else if (this.A != null) {
                        this.A = null;
                        l17Var = null;
                    }
                    this.r.h(l17Var);
                }
                l17 l17Var3 = this.z;
                if (l17Var3 != null) {
                    l17Var3.a();
                    if (l17Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new l17(b, z4);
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
                    g27 g27Var = ((m27) obj).a;
                    if (g27Var != this.r) {
                        g27Var.h(this.z);
                    }
                }
                return;
            }
            p27 p27Var = (p27) ((WeakReference) arrayList.get(size)).get();
            if (p27Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = p27Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    j27 j27Var = (j27) arrayList3.get(i6);
                    h27 h27Var = j27Var.c;
                    if (h27Var == null) {
                        hi6.j("selector must not be null");
                        return;
                    }
                    ak2Var.a(h27Var.c());
                    long j4 = j;
                    int i7 = (j27Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = j27Var.e;
                    if (i7 == 0) {
                        gh2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = gh2Var.b;
                        if (j6 - j5 < 30000) {
                            gh2Var.a = Math.max(gh2Var.a, (j5 + 30000) - j6);
                            z = true;
                            gh2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = j27Var.d;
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
                    i2 = j27Var.d;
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
        n27 n27Var = this.d;
        if (n27Var == null) {
            lp3 lp3Var = this.C;
            if (lp3Var != null) {
                lp3Var.o();
                return;
            }
            return;
        }
        int i = n27Var.p;
        jx4 jx4Var = this.n;
        jx4Var.a = i;
        jx4Var.b = n27Var.q;
        jx4Var.c = (!n27Var.e() || p27.g()) ? n27Var.o : 0;
        jx4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            jx4Var.e = q07.p(this.e);
        } else {
            jx4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((v55) arrayList.get(0)).getClass();
            throw null;
        }
        lp3 lp3Var2 = this.C;
        if (lp3Var2 != null) {
            n27 n27Var2 = this.d;
            n27 n27Var3 = this.v;
            if (n27Var3 == null) {
                trb.b("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (n27Var2 == n27Var3 || n27Var2 == this.w) {
                lp3Var2.o();
                return;
            }
            int i2 = jx4Var.c == 1 ? 2 : 0;
            int i3 = jx4Var.b;
            int i4 = jx4Var.a;
            String str = (String) jx4Var.e;
            w37 w37Var = (w37) lp3Var2.b;
            if (w37Var != null) {
                p14 p14Var = (p14) lp3Var2.c;
                if (p14Var != null && i2 == 0 && i3 == 0) {
                    p14Var.c = i4;
                    xyc.a(p14Var.b(), i4);
                } else {
                    p14 p14Var2 = new p14(lp3Var2, i2, i3, i4, str);
                    lp3Var2.c = p14Var2;
                    ((j37) w37Var.b).a.setPlaybackToRemote(p14Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((ds4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(m27 m27Var, ds4 ds4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        ds4 ds4Var2 = m27Var.e;
        ArrayList arrayList = m27Var.b;
        if (ds4Var2 != ds4Var) {
            m27Var.e = ds4Var;
            ArrayList arrayList2 = this.j;
            t55 t55Var = this.a;
            if (ds4Var != null) {
                List list = ds4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    j17 j17Var = (j17) list.get(i2);
                    if (j17Var != null && j17Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    j17 j17Var2 = (j17) it2.next();
                    if (j17Var2 == null || !j17Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + j17Var2);
                    } else {
                        String d = j17Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((n27) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            n27 n27Var = new n27(m27Var, d, b(m27Var, d), j17Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, n27Var);
                            arrayList2.add(n27Var);
                            if (j17Var2.c().isEmpty()) {
                                n27Var.i(j17Var2);
                                t55Var.b(sv7.f4, n27Var);
                            } else {
                                arrayList3.add(new h68(n27Var, j17Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + j17Var2);
                            } else {
                                n27 n27Var2 = (n27) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!j17Var2.c().isEmpty()) {
                                    arrayList4.add(new h68(n27Var2, j17Var2));
                                } else if (n(n27Var2, j17Var2) != 0 && n27Var2 == this.d) {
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
                    h68 h68Var = (h68) obj;
                    n27 n27Var3 = (n27) h68Var.a;
                    n27Var3.i((j17) h68Var.b);
                    t55Var.b(sv7.f4, n27Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    h68 h68Var2 = (h68) obj2;
                    n27 n27Var4 = (n27) h68Var2.a;
                    if (n(n27Var4, (j17) h68Var2.b) != 0 && n27Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    n27 n27Var5 = (n27) arrayList.get(size);
                    n27Var5.i(null);
                    arrayList2.remove(n27Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    t55Var.b(sv7.g4, (n27) arrayList.remove(size2));
                }
                t55Var.b(515, m27Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + ds4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            t55Var.b(515, m27Var);
        }
    }

    public final int n(n27 n27Var, j17 j17Var) {
        int i = n27Var.i(j17Var);
        if (i != 0) {
            int i2 = i & 1;
            t55 t55Var = this.a;
            if (i2 != 0) {
                t55Var.b(sv7.h4, n27Var);
            }
            if ((i & 2) != 0) {
                t55Var.b(sv7.i4, n27Var);
            }
            if ((i & 4) != 0) {
                t55Var.b(sv7.j4, n27Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        n27 n27Var = this.v;
        if (n27Var != null && !n27Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        n27 n27Var2 = this.v;
        fo8 fo8Var = this.s;
        ArrayList arrayList = this.j;
        if (n27Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                n27 n27Var3 = (n27) obj;
                if (n27Var3.c() == fo8Var && n27Var3.b.equals("DEFAULT_ROUTE") && n27Var3.f()) {
                    this.v = n27Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        n27 n27Var4 = this.w;
        if (n27Var4 != null && !n27Var4.f()) {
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
                n27 n27Var5 = (n27) obj2;
                if (n27Var5.c() == fo8Var && n27Var5.m("android.media.intent.category.LIVE_AUDIO") && !n27Var5.m("android.media.intent.category.LIVE_VIDEO") && n27Var5.f()) {
                    this.w = n27Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        n27 n27Var6 = this.d;
        if (n27Var6 == null || !n27Var6.g) {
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
