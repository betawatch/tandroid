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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class v55 {
    public static final /* synthetic */ int F = 0;
    public k17 A;
    public int B;
    public lp3 C;
    public v37 D;
    public final v64 E;
    public final sh3 c;
    public m27 d;
    public e27 e;
    public prd f;
    public k27 g;
    public final Context h;
    public final ix4 n;
    public final wl4 o;
    public final boolean p;
    public final boolean q;
    public p07 r;
    public final eo8 s;
    public final gh2 t;
    public q27 u;
    public m27 v;
    public m27 w;
    public m27 x;
    public d27 y;
    public k17 z;
    public final s55 a = new s55(this);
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
    public v55(Context context) {
        boolean z;
        f27 f27Var;
        sh3 sh3Var;
        ix4 ix4Var = new ix4();
        ix4Var.c = 0;
        ix4Var.d = 3;
        this.n = ix4Var;
        this.o = new wl4((Object) this, (byte) 6);
        this.E = new v64(this);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = s67.b;
            Intent intent = new Intent(context, (Class<?>) s67.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = erb.b;
                Intent intent2 = new Intent(context, (Class<?>) erb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new p07(context, new pd3(this, (byte) 11));
                byte b = 24;
                eo8 ao8Var = i < 24 ? new ao8(context, this) : new eo8(context, this);
                this.s = ao8Var;
                kl4 kl4Var = new kl4(this, b);
                gh2 gh2Var = new gh2();
                gh2Var.d = new Handler(Looper.getMainLooper());
                gh2Var.e = kl4Var;
                this.t = gh2Var;
                a(ao8Var, true);
                f27Var = this.r;
                if (f27Var != null) {
                    a(f27Var, true);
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
                    handler.post((gd7) sh3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = erb.b;
        Intent intent22 = new Intent(context, (Class<?>) erb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new p07(context, new pd3(this, (byte) 11));
        byte b2 = 24;
        if (i < 24) {
        }
        this.s = ao8Var;
        kl4 kl4Var2 = new kl4(this, b2);
        gh2 gh2Var2 = new gh2();
        gh2Var2.d = new Handler(Looper.getMainLooper());
        gh2Var2.e = kl4Var2;
        this.t = gh2Var2;
        a(ao8Var, true);
        f27Var = this.r;
        if (f27Var != null) {
        }
        sh3Var = new sh3(context, this);
        this.c = sh3Var;
        Handler handler2 = (Handler) sh3Var.d;
        if (sh3Var.a) {
        }
    }

    public final void a(f27 f27Var, boolean z) {
        if (d(f27Var) == null) {
            l27 l27Var = new l27(f27Var, z);
            this.l.add(l27Var);
            this.a.b(513, l27Var);
            m(l27Var, (cs4) f27Var.n);
            o27.b();
            f27Var.f = this.o;
            f27Var.h(this.z);
        }
    }

    public final String b(l27 l27Var, String str) {
        String flattenToShortString = ((ComponentName) l27Var.d.b).flattenToShortString();
        boolean z = l27Var.c;
        String p = z ? str : io4.p(flattenToShortString, ":", str);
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
                if (((m27) arrayList.get(i)).c.equals(p)) {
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
                        if (((m27) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new g68(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new g68(flattenToShortString, str), p);
        return p;
    }

    public final m27 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m27 m27Var = (m27) obj;
            if (m27Var != this.v && m27Var.c() == this.s && m27Var.m("android.media.intent.category.LIVE_AUDIO") && !m27Var.m("android.media.intent.category.LIVE_VIDEO") && m27Var.f()) {
                return m27Var;
            }
        }
        return this.v;
    }

    public final l27 d(f27 f27Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l27 l27Var = (l27) obj;
            if (l27Var.a == f27Var) {
                return l27Var;
            }
        }
        return null;
    }

    public final m27 e() {
        m27 m27Var = this.d;
        if (m27Var != null) {
            return m27Var;
        }
        prb.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        q27 q27Var = this.u;
        return q27Var == null || q27Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<m27> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((m27) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    e27 e27Var = (e27) entry.getValue();
                    e27Var.h(0);
                    e27Var.d();
                    it2.remove();
                }
            }
            for (m27 m27Var : unmodifiableList) {
                if (!hashMap.containsKey(m27Var.c)) {
                    e27 e = m27Var.c().e(m27Var.b, this.d.b);
                    e.e();
                    hashMap.put(m27Var.c, e);
                }
            }
        }
    }

    public final void h(v55 v55Var, m27 m27Var, e27 e27Var, int i, m27 m27Var2, ArrayList arrayList) {
        prd prdVar;
        k27 k27Var = this.g;
        if (k27Var != null) {
            k27Var.a();
            this.g = null;
        }
        k27 k27Var2 = new k27(v55Var, m27Var, e27Var, i, m27Var2, arrayList);
        this.g = k27Var2;
        if (k27Var2.b != 3 || (prdVar = this.f) == null) {
            k27Var2.b();
            return;
        }
        m27 m27Var3 = this.d;
        m27 m27Var4 = (m27) k27Var2.g;
        byte b = 2;
        prd.c.b("Prepare transfer from Route(%s) to Route(%s)", m27Var3, m27Var4);
        hb1 hb1Var = new hb1();
        hb1Var.c = new mm9();
        jb1 jb1Var = new jb1(hb1Var);
        ib1 ib1Var = jb1Var.b;
        hb1Var.b = jb1Var;
        hb1Var.a = qqd.class;
        try {
            hb1Var.a = Boolean.valueOf(prdVar.b.post(new re1(prdVar, m27Var3, m27Var4, hb1Var, (byte) 2)));
        } catch (Exception e) {
            ib1Var.l(e);
        }
        k27 k27Var3 = this.g;
        v55 v55Var2 = (v55) ((WeakReference) k27Var3.j).get();
        if (v55Var2 == null || v55Var2.g != k27Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            k27Var3.a();
        } else {
            if (((jb1) k27Var3.k) != null) {
                prb.b("future is already set");
                return;
            }
            k27Var3.k = jb1Var;
            j27 j27Var = new j27(k27Var3, (byte) 0);
            s55 s55Var = v55Var2.a;
            Objects.requireNonNull(s55Var);
            ib1Var.b(j27Var, new wg2(s55Var, b));
        }
    }

    public final void i(m27 m27Var, int i) {
        if (!this.j.contains(m27Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + m27Var);
        } else {
            if (!m27Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + m27Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                f27 c = m27Var.c();
                p07 p07Var = this.r;
                if (c == p07Var && this.d != m27Var) {
                    p07Var.s(m27Var.b);
                    return;
                }
            }
            j(m27Var, i);
        }
    }

    public final void j(m27 m27Var, int i) {
        cs4 cs4Var;
        if (this.d == m27Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            d27 d27Var = this.y;
            if (d27Var != null) {
                d27Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (cs4Var = m27Var.a.e) != null && cs4Var.c) {
            d27 c = m27Var.c().c(m27Var.b);
            if (c != null) {
                Executor g = td.g(this.h);
                v64 v64Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (v64Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = v64Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        i17 i17Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new b27(c, v64Var, i17Var, arrayList2, (byte) 0));
                    }
                }
                this.x = m27Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + m27Var);
        }
        e27 d = m27Var.c().d(m27Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, m27Var, d, i, null, null);
            return;
        }
        this.d = m27Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(rv7.k4, new g68(null, m27Var));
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
        k17 k17Var;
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
        ((Handler) gh2Var.d).removeCallbacks((kl4) gh2Var.e);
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
                        ((Handler) gh2Var.d).postDelayed((kl4) gh2Var.e, j3);
                    }
                }
                boolean z4 = gh2Var.c;
                this.B = i4;
                g27 b = z2 ? ak2Var.b() : g27.c;
                g27 b2 = ak2Var.b();
                if (f()) {
                    k17 k17Var2 = this.A;
                    if (k17Var2 != null) {
                        k17Var2.a();
                        if (k17Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        k17Var = new k17(b2, z4);
                        this.A = k17Var;
                    } else if (this.A != null) {
                        this.A = null;
                        k17Var = null;
                    }
                    this.r.h(k17Var);
                }
                k17 k17Var3 = this.z;
                if (k17Var3 != null) {
                    k17Var3.a();
                    if (k17Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new k17(b, z4);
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
                    f27 f27Var = ((l27) obj).a;
                    if (f27Var != this.r) {
                        f27Var.h(this.z);
                    }
                }
                return;
            }
            o27 o27Var = (o27) ((WeakReference) arrayList.get(size)).get();
            if (o27Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = o27Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    i27 i27Var = (i27) arrayList3.get(i6);
                    g27 g27Var = i27Var.c;
                    if (g27Var == null) {
                        gi6.j("selector must not be null");
                        return;
                    }
                    ak2Var.a(g27Var.c());
                    long j4 = j;
                    int i7 = (i27Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = i27Var.e;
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
                            i2 = i27Var.d;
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
                    i2 = i27Var.d;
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
        m27 m27Var = this.d;
        if (m27Var == null) {
            lp3 lp3Var = this.C;
            if (lp3Var != null) {
                lp3Var.o();
                return;
            }
            return;
        }
        int i = m27Var.p;
        ix4 ix4Var = this.n;
        ix4Var.a = i;
        ix4Var.b = m27Var.q;
        ix4Var.c = (!m27Var.e() || o27.g()) ? m27Var.o : 0;
        ix4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            ix4Var.e = p07.p(this.e);
        } else {
            ix4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((u55) arrayList.get(0)).getClass();
            throw null;
        }
        lp3 lp3Var2 = this.C;
        if (lp3Var2 != null) {
            m27 m27Var2 = this.d;
            m27 m27Var3 = this.v;
            if (m27Var3 == null) {
                prb.b("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (m27Var2 == m27Var3 || m27Var2 == this.w) {
                lp3Var2.o();
                return;
            }
            int i2 = ix4Var.c == 1 ? 2 : 0;
            int i3 = ix4Var.b;
            int i4 = ix4Var.a;
            String str = (String) ix4Var.e;
            v37 v37Var = (v37) lp3Var2.b;
            if (v37Var != null) {
                o14 o14Var = (o14) lp3Var2.c;
                if (o14Var != null && i2 == 0 && i3 == 0) {
                    o14Var.c = i4;
                    vyc.a(o14Var.b(), i4);
                } else {
                    o14 o14Var2 = new o14(lp3Var2, i2, i3, i4, str);
                    lp3Var2.c = o14Var2;
                    ((i37) v37Var.b).a.setPlaybackToRemote(o14Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((cs4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(l27 l27Var, cs4 cs4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        cs4 cs4Var2 = l27Var.e;
        ArrayList arrayList = l27Var.b;
        if (cs4Var2 != cs4Var) {
            l27Var.e = cs4Var;
            ArrayList arrayList2 = this.j;
            s55 s55Var = this.a;
            if (cs4Var != null) {
                List list = cs4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    i17 i17Var = (i17) list.get(i2);
                    if (i17Var != null && i17Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    i17 i17Var2 = (i17) it2.next();
                    if (i17Var2 == null || !i17Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + i17Var2);
                    } else {
                        String d = i17Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((m27) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            m27 m27Var = new m27(l27Var, d, b(l27Var, d), i17Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, m27Var);
                            arrayList2.add(m27Var);
                            if (i17Var2.c().isEmpty()) {
                                m27Var.i(i17Var2);
                                s55Var.b(rv7.f4, m27Var);
                            } else {
                                arrayList3.add(new g68(m27Var, i17Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + i17Var2);
                            } else {
                                m27 m27Var2 = (m27) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!i17Var2.c().isEmpty()) {
                                    arrayList4.add(new g68(m27Var2, i17Var2));
                                } else if (n(m27Var2, i17Var2) != 0 && m27Var2 == this.d) {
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
                    g68 g68Var = (g68) obj;
                    m27 m27Var3 = (m27) g68Var.a;
                    m27Var3.i((i17) g68Var.b);
                    s55Var.b(rv7.f4, m27Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    g68 g68Var2 = (g68) obj2;
                    m27 m27Var4 = (m27) g68Var2.a;
                    if (n(m27Var4, (i17) g68Var2.b) != 0 && m27Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    m27 m27Var5 = (m27) arrayList.get(size);
                    m27Var5.i(null);
                    arrayList2.remove(m27Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    s55Var.b(rv7.g4, (m27) arrayList.remove(size2));
                }
                s55Var.b(515, l27Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + cs4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            s55Var.b(515, l27Var);
        }
    }

    public final int n(m27 m27Var, i17 i17Var) {
        int i = m27Var.i(i17Var);
        if (i != 0) {
            int i2 = i & 1;
            s55 s55Var = this.a;
            if (i2 != 0) {
                s55Var.b(rv7.h4, m27Var);
            }
            if ((i & 2) != 0) {
                s55Var.b(rv7.i4, m27Var);
            }
            if ((i & 4) != 0) {
                s55Var.b(rv7.j4, m27Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        m27 m27Var = this.v;
        if (m27Var != null && !m27Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        m27 m27Var2 = this.v;
        eo8 eo8Var = this.s;
        ArrayList arrayList = this.j;
        if (m27Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                m27 m27Var3 = (m27) obj;
                if (m27Var3.c() == eo8Var && m27Var3.b.equals("DEFAULT_ROUTE") && m27Var3.f()) {
                    this.v = m27Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        m27 m27Var4 = this.w;
        if (m27Var4 != null && !m27Var4.f()) {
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
                m27 m27Var5 = (m27) obj2;
                if (m27Var5.c() == eo8Var && m27Var5.m("android.media.intent.category.LIVE_AUDIO") && !m27Var5.m("android.media.intent.category.LIVE_VIDEO") && m27Var5.f()) {
                    this.w = m27Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        m27 m27Var6 = this.d;
        if (m27Var6 == null || !m27Var6.g) {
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
