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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class x25 {
    public static final /* synthetic */ int F = 0;
    public nw6 A;
    public int B;
    public qg2 C;
    public yy6 D;
    public final o53 E;
    public final pf3 c;
    public qx6 d;
    public hx6 e;
    public hpg f;
    public ox6 g;
    public final Context h;
    public final du4 n;
    public final kg4 o;
    public final boolean p;
    public final boolean q;
    public tv6 r;
    public final zh8 s;
    public final ke2 t;
    public ux6 u;
    public qx6 v;
    public qx6 w;
    public qx6 x;
    public gx6 y;
    public nw6 z;
    public final u25 a = new u25(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x25(Context context) {
        boolean z;
        ix6 ix6Var;
        pf3 pf3Var;
        du4 du4Var = new du4();
        du4Var.c = 0;
        du4Var.d = 3;
        this.n = du4Var;
        this.o = new kg4(this);
        this.E = new o53((Object) this, (byte) 14);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = v17.b;
            Intent intent = new Intent(context, (Class<?>) v17.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = xeb.b;
                Intent intent2 = new Intent(context, (Class<?>) xeb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new tv6(context, new se3((Object) this, (byte) 11));
                zh8 vh8Var = i < 24 ? new vh8(context, this) : new zh8(context, this);
                this.s = vh8Var;
                sh4 sh4Var = new sh4(this, (byte) 28);
                ke2 ke2Var = new ke2();
                ke2Var.d = new Handler(Looper.getMainLooper());
                ke2Var.e = sh4Var;
                this.t = ke2Var;
                a(vh8Var, true);
                ix6Var = this.r;
                if (ix6Var != null) {
                    a(ix6Var, true);
                }
                pf3Var = new pf3(context, this);
                this.c = pf3Var;
                Handler handler = (Handler) pf3Var.d;
                if (pf3Var.a) {
                    pf3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) pf3Var.b).registerReceiver((il) pf3Var.g, intentFilter, null, handler);
                    handler.post((ci6) pf3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = xeb.b;
        Intent intent22 = new Intent(context, (Class<?>) xeb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new tv6(context, new se3((Object) this, (byte) 11));
        if (i < 24) {
        }
        this.s = vh8Var;
        sh4 sh4Var2 = new sh4(this, (byte) 28);
        ke2 ke2Var2 = new ke2();
        ke2Var2.d = new Handler(Looper.getMainLooper());
        ke2Var2.e = sh4Var2;
        this.t = ke2Var2;
        a(vh8Var, true);
        ix6Var = this.r;
        if (ix6Var != null) {
        }
        pf3Var = new pf3(context, this);
        this.c = pf3Var;
        Handler handler2 = (Handler) pf3Var.d;
        if (pf3Var.a) {
        }
    }

    public final void a(ix6 ix6Var, boolean z) {
        if (d(ix6Var) == null) {
            px6 px6Var = new px6(ix6Var, z);
            this.l.add(px6Var);
            this.a.b(513, px6Var);
            m(px6Var, (ro4) ix6Var.n);
            sx6.b();
            ix6Var.f = this.o;
            ix6Var.h(this.z);
        }
    }

    public final String b(px6 px6Var, String str) {
        String flattenToShortString = ((ComponentName) px6Var.d.b).flattenToShortString();
        boolean z = px6Var.c;
        String s = z ? str : vd4.s(flattenToShortString, ":", str);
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
                if (((qx6) arrayList.get(i)).c.equals(s)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", b50.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = s + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            i3 = -1;
                            break;
                        }
                        if (((qx6) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new f18(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new f18(flattenToShortString, str), s);
        return s;
    }

    public final qx6 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qx6 qx6Var = (qx6) obj;
            if (qx6Var != this.v && qx6Var.c() == this.s && qx6Var.m("android.media.intent.category.LIVE_AUDIO") && !qx6Var.m("android.media.intent.category.LIVE_VIDEO") && qx6Var.f()) {
                return qx6Var;
            }
        }
        return this.v;
    }

    public final px6 d(ix6 ix6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            px6 px6Var = (px6) obj;
            if (px6Var.a == ix6Var) {
                return px6Var;
            }
        }
        return null;
    }

    public final qx6 e() {
        qx6 qx6Var = this.d;
        if (qx6Var != null) {
            return qx6Var;
        }
        fce.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        ux6 ux6Var = this.u;
        return ux6Var == null || ux6Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<qx6> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((qx6) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    hx6 hx6Var = (hx6) entry.getValue();
                    hx6Var.h(0);
                    hx6Var.d();
                    it2.remove();
                }
            }
            for (qx6 qx6Var : unmodifiableList) {
                if (!hashMap.containsKey(qx6Var.c)) {
                    hx6 e = qx6Var.c().e(qx6Var.b, this.d.b);
                    e.e();
                    hashMap.put(qx6Var.c, e);
                }
            }
        }
    }

    public final void h(x25 x25Var, qx6 qx6Var, hx6 hx6Var, int i, qx6 qx6Var2, ArrayList arrayList) {
        hpg hpgVar;
        ox6 ox6Var = this.g;
        if (ox6Var != null) {
            ox6Var.a();
            this.g = null;
        }
        ox6 ox6Var2 = new ox6(x25Var, qx6Var, hx6Var, i, qx6Var2, arrayList);
        this.g = ox6Var2;
        if (ox6Var2.b != 3 || (hpgVar = this.f) == null) {
            ox6Var2.d();
            return;
        }
        qx6 qx6Var3 = this.d;
        qx6 qx6Var4 = (qx6) ox6Var2.h;
        byte b = 1;
        hpg.c.b("Prepare transfer from Route(%s) to Route(%s)", qx6Var3, qx6Var4);
        pa1 pa1Var = new pa1();
        pa1Var.c = new ee9();
        ra1 ra1Var = new ra1(pa1Var);
        qa1 qa1Var = ra1Var.b;
        pa1Var.b = ra1Var;
        pa1Var.a = jog.class;
        try {
            pa1Var.a = Boolean.valueOf(hpgVar.b.post(new zd1(hpgVar, qx6Var3, qx6Var4, pa1Var, (byte) 2)));
        } catch (Exception e) {
            qa1Var.l(e);
        }
        ox6 ox6Var3 = this.g;
        x25 x25Var2 = (x25) ((WeakReference) ox6Var3.j).get();
        if (x25Var2 == null || x25Var2.g != ox6Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            ox6Var3.a();
        } else {
            if (((ra1) ox6Var3.k) != null) {
                fce.b("future is already set");
                return;
            }
            ox6Var3.k = ra1Var;
            nx6 nx6Var = new nx6(ox6Var3, (byte) 0);
            u25 u25Var = x25Var2.a;
            Objects.requireNonNull(u25Var);
            qa1Var.b(nx6Var, new ce2(u25Var, b));
        }
    }

    public final void i(qx6 qx6Var, int i) {
        if (!this.j.contains(qx6Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + qx6Var);
        } else {
            if (!qx6Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + qx6Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                ix6 c = qx6Var.c();
                tv6 tv6Var = this.r;
                if (c == tv6Var && this.d != qx6Var) {
                    tv6Var.s(qx6Var.b);
                    return;
                }
            }
            j(qx6Var, i);
        }
    }

    public final void j(qx6 qx6Var, int i) {
        ro4 ro4Var;
        if (this.d == qx6Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            gx6 gx6Var = this.y;
            if (gx6Var != null) {
                gx6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (ro4Var = qx6Var.a.e) != null && ro4Var.c) {
            gx6 c = qx6Var.c().c(qx6Var.b);
            if (c != null) {
                Executor k = re.k(this.h);
                o53 o53Var = this.E;
                synchronized (c.a) {
                    if (k == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (o53Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = k;
                    c.c = o53Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        lw6 lw6Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new ex6(c, o53Var, lw6Var, arrayList2, (byte) 0));
                    }
                }
                this.x = qx6Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + qx6Var);
        }
        hx6 d = qx6Var.c().d(qx6Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, qx6Var, d, i, null, null);
            return;
        }
        this.d = qx6Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(jq7.k4, new f18(null, qx6Var));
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
        nw6 nw6Var;
        int i;
        boolean z;
        int i2;
        jx6 jx6Var = new jx6();
        ke2 ke2Var = this.t;
        long j = 0;
        ke2Var.a = 0L;
        int i3 = 0;
        ke2Var.c = false;
        ke2Var.b = SystemClock.elapsedRealtime();
        ((Handler) ke2Var.d).removeCallbacks((sh4) ke2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (ke2Var.c) {
                    long j3 = ke2Var.a;
                    if (j3 > j2) {
                        ((Handler) ke2Var.d).postDelayed((sh4) ke2Var.e, j3);
                    }
                }
                boolean z4 = ke2Var.c;
                this.B = i4;
                kx6 b = z2 ? jx6Var.b() : kx6.c;
                kx6 b2 = jx6Var.b();
                if (f()) {
                    nw6 nw6Var2 = this.A;
                    if (nw6Var2 != null) {
                        nw6Var2.a();
                        if (nw6Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        nw6Var = new nw6(b2, z4);
                        this.A = nw6Var;
                    } else if (this.A != null) {
                        this.A = null;
                        nw6Var = null;
                    }
                    this.r.h(nw6Var);
                }
                nw6 nw6Var3 = this.z;
                if (nw6Var3 != null) {
                    nw6Var3.a();
                    if (nw6Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new nw6(b, z4);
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
                    ix6 ix6Var = ((px6) obj).a;
                    if (ix6Var != this.r) {
                        ix6Var.h(this.z);
                    }
                }
                return;
            }
            sx6 sx6Var = (sx6) ((WeakReference) arrayList.get(size)).get();
            if (sx6Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = sx6Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    mx6 mx6Var = (mx6) arrayList3.get(i6);
                    kx6 kx6Var = mx6Var.c;
                    if (kx6Var == null) {
                        ld6.l("selector must not be null");
                        return;
                    }
                    jx6Var.a(kx6Var.c());
                    long j4 = j;
                    int i7 = (mx6Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = mx6Var.e;
                    if (i7 == 0) {
                        ke2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = ke2Var.b;
                        if (j6 - j5 < 30000) {
                            ke2Var.a = Math.max(ke2Var.a, (j5 + 30000) - j6);
                            z = true;
                            ke2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = mx6Var.d;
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
                    i2 = mx6Var.d;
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
        qx6 qx6Var = this.d;
        if (qx6Var == null) {
            qg2 qg2Var = this.C;
            if (qg2Var != null) {
                qg2Var.i();
                return;
            }
            return;
        }
        int i = qx6Var.p;
        du4 du4Var = this.n;
        du4Var.a = i;
        du4Var.b = qx6Var.q;
        du4Var.c = (!qx6Var.e() || sx6.g()) ? qx6Var.o : 0;
        du4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            du4Var.e = tv6.p(this.e);
        } else {
            du4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((w25) arrayList.get(0)).getClass();
            throw null;
        }
        qg2 qg2Var2 = this.C;
        if (qg2Var2 != null) {
            qx6 qx6Var2 = this.d;
            qx6 qx6Var3 = this.v;
            if (qx6Var3 == null) {
                fce.b("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (qx6Var2 == qx6Var3 || qx6Var2 == this.w) {
                qg2Var2.i();
                return;
            }
            int i2 = du4Var.c == 1 ? 2 : 0;
            int i3 = du4Var.b;
            int i4 = du4Var.a;
            String str = (String) du4Var.e;
            yy6 yy6Var = (yy6) qg2Var2.b;
            if (yy6Var != null) {
                zy3 zy3Var = (zy3) qg2Var2.c;
                if (zy3Var != null && i2 == 0 && i3 == 0) {
                    zy3Var.c = i4;
                    ixf.a(zy3Var.b(), i4);
                } else {
                    zy3 zy3Var2 = new zy3(i2, i3, i4, qg2Var2, str);
                    qg2Var2.c = zy3Var2;
                    ((ly6) yy6Var.b).a.setPlaybackToRemote(zy3Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((ro4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(px6 px6Var, ro4 ro4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        ro4 ro4Var2 = px6Var.e;
        ArrayList arrayList = px6Var.b;
        if (ro4Var2 != ro4Var) {
            px6Var.e = ro4Var;
            ArrayList arrayList2 = this.j;
            u25 u25Var = this.a;
            if (ro4Var != null) {
                List list = ro4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    lw6 lw6Var = (lw6) list.get(i2);
                    if (lw6Var != null && lw6Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    lw6 lw6Var2 = (lw6) it2.next();
                    if (lw6Var2 == null || !lw6Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + lw6Var2);
                    } else {
                        String d = lw6Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((qx6) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            qx6 qx6Var = new qx6(px6Var, d, b(px6Var, d), lw6Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, qx6Var);
                            arrayList2.add(qx6Var);
                            if (lw6Var2.c().isEmpty()) {
                                qx6Var.i(lw6Var2);
                                u25Var.b(jq7.f4, qx6Var);
                            } else {
                                arrayList3.add(new f18(qx6Var, lw6Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + lw6Var2);
                            } else {
                                qx6 qx6Var2 = (qx6) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!lw6Var2.c().isEmpty()) {
                                    arrayList4.add(new f18(qx6Var2, lw6Var2));
                                } else if (n(qx6Var2, lw6Var2) != 0 && qx6Var2 == this.d) {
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
                    f18 f18Var = (f18) obj;
                    qx6 qx6Var3 = (qx6) f18Var.a;
                    qx6Var3.i((lw6) f18Var.b);
                    u25Var.b(jq7.f4, qx6Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    f18 f18Var2 = (f18) obj2;
                    qx6 qx6Var4 = (qx6) f18Var2.a;
                    if (n(qx6Var4, (lw6) f18Var2.b) != 0 && qx6Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    qx6 qx6Var5 = (qx6) arrayList.get(size);
                    qx6Var5.i(null);
                    arrayList2.remove(qx6Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    u25Var.b(jq7.g4, (qx6) arrayList.remove(size2));
                }
                u25Var.b(515, px6Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + ro4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            u25Var.b(515, px6Var);
        }
    }

    public final int n(qx6 qx6Var, lw6 lw6Var) {
        int i = qx6Var.i(lw6Var);
        if (i != 0) {
            int i2 = i & 1;
            u25 u25Var = this.a;
            if (i2 != 0) {
                u25Var.b(jq7.h4, qx6Var);
            }
            if ((i & 2) != 0) {
                u25Var.b(jq7.i4, qx6Var);
            }
            if ((i & 4) != 0) {
                u25Var.b(jq7.j4, qx6Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        qx6 qx6Var = this.v;
        if (qx6Var != null && !qx6Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        qx6 qx6Var2 = this.v;
        zh8 zh8Var = this.s;
        ArrayList arrayList = this.j;
        if (qx6Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                qx6 qx6Var3 = (qx6) obj;
                if (qx6Var3.c() == zh8Var && qx6Var3.b.equals("DEFAULT_ROUTE") && qx6Var3.f()) {
                    this.v = qx6Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        qx6 qx6Var4 = this.w;
        if (qx6Var4 != null && !qx6Var4.f()) {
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
                qx6 qx6Var5 = (qx6) obj2;
                if (qx6Var5.c() == zh8Var && qx6Var5.m("android.media.intent.category.LIVE_AUDIO") && !qx6Var5.m("android.media.intent.category.LIVE_VIDEO") && qx6Var5.f()) {
                    this.w = qx6Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        qx6 qx6Var6 = this.d;
        if (qx6Var6 == null || !qx6Var6.g) {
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
