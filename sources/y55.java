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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class y55 {
    public static final /* synthetic */ int F = 0;
    public n17 A;
    public int B;
    public lp3 C;
    public y37 D;
    public final w64 E;
    public final sh3 c;
    public p27 d;
    public h27 e;
    public trd f;
    public n27 g;
    public final Context h;
    public final lx4 n;
    public final xl4 o;
    public final boolean p;
    public final boolean q;
    public s07 r;
    public final ho8 s;
    public final gh2 t;
    public t27 u;
    public p27 v;
    public p27 w;
    public p27 x;
    public g27 y;
    public n17 z;
    public final v55 a = new v55(this);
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
    public y55(Context context) {
        boolean z;
        i27 i27Var;
        sh3 sh3Var;
        lx4 lx4Var = new lx4();
        lx4Var.c = 0;
        lx4Var.d = 3;
        this.n = lx4Var;
        this.o = new xl4((Object) this, (byte) 6);
        this.E = new w64(this);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = v67.b;
            Intent intent = new Intent(context, (Class<?>) v67.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = krb.b;
                Intent intent2 = new Intent(context, (Class<?>) krb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new s07(context, new pd3(this, (byte) 11));
                ho8 do8Var = i < 24 ? new do8(context, this) : new ho8(context, this);
                this.s = do8Var;
                ll4 ll4Var = new ll4(this, (byte) 25);
                gh2 gh2Var = new gh2();
                gh2Var.d = new Handler(Looper.getMainLooper());
                gh2Var.e = ll4Var;
                this.t = gh2Var;
                a(do8Var, true);
                i27Var = this.r;
                if (i27Var != null) {
                    a(i27Var, true);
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
                    handler.post((jd7) sh3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = krb.b;
        Intent intent22 = new Intent(context, (Class<?>) krb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new s07(context, new pd3(this, (byte) 11));
        if (i < 24) {
        }
        this.s = do8Var;
        ll4 ll4Var2 = new ll4(this, (byte) 25);
        gh2 gh2Var2 = new gh2();
        gh2Var2.d = new Handler(Looper.getMainLooper());
        gh2Var2.e = ll4Var2;
        this.t = gh2Var2;
        a(do8Var, true);
        i27Var = this.r;
        if (i27Var != null) {
        }
        sh3Var = new sh3(context, this);
        this.c = sh3Var;
        Handler handler2 = (Handler) sh3Var.d;
        if (sh3Var.a) {
        }
    }

    public final void a(i27 i27Var, boolean z) {
        if (d(i27Var) == null) {
            o27 o27Var = new o27(i27Var, z);
            this.l.add(o27Var);
            this.a.b(513, o27Var);
            m(o27Var, (ds4) i27Var.n);
            r27.b();
            i27Var.f = this.o;
            i27Var.h(this.z);
        }
    }

    public final String b(o27 o27Var, String str) {
        String flattenToShortString = ((ComponentName) o27Var.d.b).flattenToShortString();
        boolean z = o27Var.c;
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
                if (((p27) arrayList.get(i)).c.equals(p)) {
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
                        if (((p27) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new j68(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new j68(flattenToShortString, str), p);
        return p;
    }

    public final p27 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p27 p27Var = (p27) obj;
            if (p27Var != this.v && p27Var.c() == this.s && p27Var.m("android.media.intent.category.LIVE_AUDIO") && !p27Var.m("android.media.intent.category.LIVE_VIDEO") && p27Var.f()) {
                return p27Var;
            }
        }
        return this.v;
    }

    public final o27 d(i27 i27Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o27 o27Var = (o27) obj;
            if (o27Var.a == i27Var) {
                return o27Var;
            }
        }
        return null;
    }

    public final p27 e() {
        p27 p27Var = this.d;
        if (p27Var != null) {
            return p27Var;
        }
        vrb.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        t27 t27Var = this.u;
        return t27Var == null || t27Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<p27> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((p27) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    h27 h27Var = (h27) entry.getValue();
                    h27Var.h(0);
                    h27Var.d();
                    it2.remove();
                }
            }
            for (p27 p27Var : unmodifiableList) {
                if (!hashMap.containsKey(p27Var.c)) {
                    h27 e = p27Var.c().e(p27Var.b, this.d.b);
                    e.e();
                    hashMap.put(p27Var.c, e);
                }
            }
        }
    }

    public final void h(y55 y55Var, p27 p27Var, h27 h27Var, int i, p27 p27Var2, ArrayList arrayList) {
        trd trdVar;
        n27 n27Var = this.g;
        if (n27Var != null) {
            n27Var.a();
            this.g = null;
        }
        n27 n27Var2 = new n27(y55Var, p27Var, h27Var, i, p27Var2, arrayList);
        this.g = n27Var2;
        if (n27Var2.b != 3 || (trdVar = this.f) == null) {
            n27Var2.b();
            return;
        }
        p27 p27Var3 = this.d;
        p27 p27Var4 = (p27) n27Var2.g;
        byte b = 2;
        trd.c.b("Prepare transfer from Route(%s) to Route(%s)", p27Var3, p27Var4);
        hb1 hb1Var = new hb1();
        hb1Var.c = new pm9();
        jb1 jb1Var = new jb1(hb1Var);
        ib1 ib1Var = jb1Var.b;
        hb1Var.b = jb1Var;
        hb1Var.a = uqd.class;
        try {
            hb1Var.a = Boolean.valueOf(trdVar.b.post(new re1(trdVar, p27Var3, p27Var4, hb1Var, (byte) 2)));
        } catch (Exception e) {
            ib1Var.l(e);
        }
        n27 n27Var3 = this.g;
        y55 y55Var2 = (y55) ((WeakReference) n27Var3.j).get();
        if (y55Var2 == null || y55Var2.g != n27Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            n27Var3.a();
        } else {
            if (((jb1) n27Var3.k) != null) {
                vrb.b("future is already set");
                return;
            }
            n27Var3.k = jb1Var;
            m27 m27Var = new m27(n27Var3, (byte) 0);
            v55 v55Var = y55Var2.a;
            Objects.requireNonNull(v55Var);
            ib1Var.b(m27Var, new wg2(v55Var, b));
        }
    }

    public final void i(p27 p27Var, int i) {
        if (!this.j.contains(p27Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + p27Var);
        } else {
            if (!p27Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + p27Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                i27 c = p27Var.c();
                s07 s07Var = this.r;
                if (c == s07Var && this.d != p27Var) {
                    s07Var.s(p27Var.b);
                    return;
                }
            }
            j(p27Var, i);
        }
    }

    public final void j(p27 p27Var, int i) {
        ds4 ds4Var;
        if (this.d == p27Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            g27 g27Var = this.y;
            if (g27Var != null) {
                g27Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (ds4Var = p27Var.a.e) != null && ds4Var.c) {
            g27 c = p27Var.c().c(p27Var.b);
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
                        l17 l17Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new e27(c, w64Var, l17Var, arrayList2, (byte) 0));
                    }
                }
                this.x = p27Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + p27Var);
        }
        h27 d = p27Var.c().d(p27Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, p27Var, d, i, null, null);
            return;
        }
        this.d = p27Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(uv7.k4, new j68(null, p27Var));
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
        n17 n17Var;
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
                j27 b = z2 ? ak2Var.b() : j27.c;
                j27 b2 = ak2Var.b();
                if (f()) {
                    n17 n17Var2 = this.A;
                    if (n17Var2 != null) {
                        n17Var2.a();
                        if (n17Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        n17Var = new n17(b2, z4);
                        this.A = n17Var;
                    } else if (this.A != null) {
                        this.A = null;
                        n17Var = null;
                    }
                    this.r.h(n17Var);
                }
                n17 n17Var3 = this.z;
                if (n17Var3 != null) {
                    n17Var3.a();
                    if (n17Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new n17(b, z4);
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
                    i27 i27Var = ((o27) obj).a;
                    if (i27Var != this.r) {
                        i27Var.h(this.z);
                    }
                }
                return;
            }
            r27 r27Var = (r27) ((WeakReference) arrayList.get(size)).get();
            if (r27Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = r27Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    l27 l27Var = (l27) arrayList3.get(i6);
                    j27 j27Var = l27Var.c;
                    if (j27Var == null) {
                        ji6.j("selector must not be null");
                        return;
                    }
                    ak2Var.a(j27Var.c());
                    long j4 = j;
                    int i7 = (l27Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = l27Var.e;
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
                            i2 = l27Var.d;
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
                    i2 = l27Var.d;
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
        p27 p27Var = this.d;
        if (p27Var == null) {
            lp3 lp3Var = this.C;
            if (lp3Var != null) {
                lp3Var.o();
                return;
            }
            return;
        }
        int i = p27Var.p;
        lx4 lx4Var = this.n;
        lx4Var.a = i;
        lx4Var.b = p27Var.q;
        lx4Var.c = (!p27Var.e() || r27.g()) ? p27Var.o : 0;
        lx4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            lx4Var.e = s07.p(this.e);
        } else {
            lx4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((x55) arrayList.get(0)).getClass();
            throw null;
        }
        lp3 lp3Var2 = this.C;
        if (lp3Var2 != null) {
            p27 p27Var2 = this.d;
            p27 p27Var3 = this.v;
            if (p27Var3 == null) {
                vrb.b("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (p27Var2 == p27Var3 || p27Var2 == this.w) {
                lp3Var2.o();
                return;
            }
            int i2 = lx4Var.c == 1 ? 2 : 0;
            int i3 = lx4Var.b;
            int i4 = lx4Var.a;
            String str = (String) lx4Var.e;
            y37 y37Var = (y37) lp3Var2.b;
            if (y37Var != null) {
                p14 p14Var = (p14) lp3Var2.c;
                if (p14Var != null && i2 == 0 && i3 == 0) {
                    p14Var.c = i4;
                    zyc.a(p14Var.b(), i4);
                } else {
                    p14 p14Var2 = new p14(lp3Var2, i2, i3, i4, str);
                    lp3Var2.c = p14Var2;
                    ((l37) y37Var.b).a.setPlaybackToRemote(p14Var2.b());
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
    public final void m(o27 o27Var, ds4 ds4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        ds4 ds4Var2 = o27Var.e;
        ArrayList arrayList = o27Var.b;
        if (ds4Var2 != ds4Var) {
            o27Var.e = ds4Var;
            ArrayList arrayList2 = this.j;
            v55 v55Var = this.a;
            if (ds4Var != null) {
                List list = ds4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    l17 l17Var = (l17) list.get(i2);
                    if (l17Var != null && l17Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    l17 l17Var2 = (l17) it2.next();
                    if (l17Var2 == null || !l17Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + l17Var2);
                    } else {
                        String d = l17Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((p27) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            p27 p27Var = new p27(o27Var, d, b(o27Var, d), l17Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, p27Var);
                            arrayList2.add(p27Var);
                            if (l17Var2.c().isEmpty()) {
                                p27Var.i(l17Var2);
                                v55Var.b(uv7.f4, p27Var);
                            } else {
                                arrayList3.add(new j68(p27Var, l17Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + l17Var2);
                            } else {
                                p27 p27Var2 = (p27) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!l17Var2.c().isEmpty()) {
                                    arrayList4.add(new j68(p27Var2, l17Var2));
                                } else if (n(p27Var2, l17Var2) != 0 && p27Var2 == this.d) {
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
                    j68 j68Var = (j68) obj;
                    p27 p27Var3 = (p27) j68Var.a;
                    p27Var3.i((l17) j68Var.b);
                    v55Var.b(uv7.f4, p27Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    j68 j68Var2 = (j68) obj2;
                    p27 p27Var4 = (p27) j68Var2.a;
                    if (n(p27Var4, (l17) j68Var2.b) != 0 && p27Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    p27 p27Var5 = (p27) arrayList.get(size);
                    p27Var5.i(null);
                    arrayList2.remove(p27Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    v55Var.b(uv7.g4, (p27) arrayList.remove(size2));
                }
                v55Var.b(515, o27Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + ds4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            v55Var.b(515, o27Var);
        }
    }

    public final int n(p27 p27Var, l17 l17Var) {
        int i = p27Var.i(l17Var);
        if (i != 0) {
            int i2 = i & 1;
            v55 v55Var = this.a;
            if (i2 != 0) {
                v55Var.b(uv7.h4, p27Var);
            }
            if ((i & 2) != 0) {
                v55Var.b(uv7.i4, p27Var);
            }
            if ((i & 4) != 0) {
                v55Var.b(uv7.j4, p27Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        p27 p27Var = this.v;
        if (p27Var != null && !p27Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        p27 p27Var2 = this.v;
        ho8 ho8Var = this.s;
        ArrayList arrayList = this.j;
        if (p27Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                p27 p27Var3 = (p27) obj;
                if (p27Var3.c() == ho8Var && p27Var3.b.equals("DEFAULT_ROUTE") && p27Var3.f()) {
                    this.v = p27Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        p27 p27Var4 = this.w;
        if (p27Var4 != null && !p27Var4.f()) {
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
                p27 p27Var5 = (p27) obj2;
                if (p27Var5.c() == ho8Var && p27Var5.m("android.media.intent.category.LIVE_AUDIO") && !p27Var5.m("android.media.intent.category.LIVE_VIDEO") && p27Var5.f()) {
                    this.w = p27Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        p27 p27Var6 = this.d;
        if (p27Var6 == null || !p27Var6.g) {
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
