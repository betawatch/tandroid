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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vb5 {
    public static final /* synthetic */ int F = 0;
    public q87 A;
    public int B;
    public b73 C;
    public bb7 D;
    public final ei3 E;
    public final ml3 c;
    public t97 d;
    public k97 e;
    public o4e f;
    public r97 g;
    public final Context h;
    public final s25 n;
    public final lo4 o;
    public final boolean p;
    public final boolean q;
    public v77 r;
    public final kw8 s;
    public final nj2 t;
    public x97 u;
    public t97 v;
    public t97 w;
    public t97 x;
    public j97 y;
    public q87 z;
    public final sb5 a = new sb5(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vb5(Context context) {
        boolean z;
        l97 l97Var;
        ml3 ml3Var;
        s25 s25Var = new s25();
        byte b = 0;
        s25Var.c = 0;
        s25Var.d = 3;
        this.n = s25Var;
        this.o = new lo4((Object) this, (byte) 7);
        this.E = new ei3(this);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = yd7.b;
            Intent intent = new Intent(context, (Class<?>) yd7.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = o1c.b;
                Intent intent2 = new Intent(context, (Class<?>) o1c.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new v77(context, new up4((Object) this, (byte) 6));
                kw8 gw8Var = i < 24 ? new gw8(context, this) : new kw8(context, this);
                this.s = gw8Var;
                rb5 rb5Var = new rb5(this, b);
                nj2 nj2Var = new nj2();
                nj2Var.d = new Handler(Looper.getMainLooper());
                nj2Var.e = rb5Var;
                this.t = nj2Var;
                a(gw8Var, true);
                l97Var = this.r;
                if (l97Var != null) {
                    a(l97Var, true);
                }
                ml3Var = new ml3(context, this);
                this.c = ml3Var;
                Handler handler = (Handler) ml3Var.d;
                if (ml3Var.a) {
                    ml3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) ml3Var.b).registerReceiver((vl) ml3Var.g, intentFilter, null, handler);
                    handler.post((kk7) ml3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = o1c.b;
        Intent intent22 = new Intent(context, (Class<?>) o1c.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new v77(context, new up4((Object) this, (byte) 6));
        if (i < 24) {
        }
        this.s = gw8Var;
        rb5 rb5Var2 = new rb5(this, b);
        nj2 nj2Var2 = new nj2();
        nj2Var2.d = new Handler(Looper.getMainLooper());
        nj2Var2.e = rb5Var2;
        this.t = nj2Var2;
        a(gw8Var, true);
        l97Var = this.r;
        if (l97Var != null) {
        }
        ml3Var = new ml3(context, this);
        this.c = ml3Var;
        Handler handler2 = (Handler) ml3Var.d;
        if (ml3Var.a) {
        }
    }

    public final void a(l97 l97Var, boolean z) {
        if (d(l97Var) == null) {
            s97 s97Var = new s97(l97Var, z);
            this.l.add(s97Var);
            this.a.b(513, s97Var);
            m(s97Var, (dx4) l97Var.n);
            v97.b();
            l97Var.f = this.o;
            l97Var.h(this.z);
        }
    }

    public final String b(s97 s97Var, String str) {
        String flattenToShortString = ((ComponentName) s97Var.d.b).flattenToShortString();
        boolean z = s97Var.c;
        String r = z ? str : rl4.r(flattenToShortString, ":", str);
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
                if (((t97) arrayList.get(i)).c.equals(r)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", y50.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = r + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            i3 = -1;
                            break;
                        }
                        if (((t97) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new me8(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new me8(flattenToShortString, str), r);
        return r;
    }

    public final t97 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t97 t97Var = (t97) obj;
            if (t97Var != this.v && t97Var.c() == this.s && t97Var.m("android.media.intent.category.LIVE_AUDIO") && !t97Var.m("android.media.intent.category.LIVE_VIDEO") && t97Var.f()) {
                return t97Var;
            }
        }
        return this.v;
    }

    public final s97 d(l97 l97Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s97 s97Var = (s97) obj;
            if (s97Var.a == l97Var) {
                return s97Var;
            }
        }
        return null;
    }

    public final t97 e() {
        t97 t97Var = this.d;
        if (t97Var != null) {
            return t97Var;
        }
        w5c.h("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        x97 x97Var = this.u;
        return x97Var == null || x97Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<t97> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((t97) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    k97 k97Var = (k97) entry.getValue();
                    k97Var.h(0);
                    k97Var.d();
                    it2.remove();
                }
            }
            for (t97 t97Var : unmodifiableList) {
                if (!hashMap.containsKey(t97Var.c)) {
                    k97 e = t97Var.c().e(t97Var.b, this.d.b);
                    e.e();
                    hashMap.put(t97Var.c, e);
                }
            }
        }
    }

    public final void h(vb5 vb5Var, t97 t97Var, k97 k97Var, int i, t97 t97Var2, ArrayList arrayList) {
        o4e o4eVar;
        r97 r97Var = this.g;
        if (r97Var != null) {
            r97Var.a();
            this.g = null;
        }
        r97 r97Var2 = new r97(vb5Var, t97Var, k97Var, i, t97Var2, arrayList);
        this.g = r97Var2;
        if (r97Var2.b != 3 || (o4eVar = this.f) == null) {
            r97Var2.b();
            return;
        }
        t97 t97Var3 = this.d;
        t97 t97Var4 = (t97) r97Var2.g;
        byte b = 1;
        o4e.c.b("Prepare transfer from Route(%s) to Route(%s)", t97Var3, t97Var4);
        xc1 xc1Var = new xc1();
        xc1Var.c = new ev9();
        zc1 zc1Var = new zc1(xc1Var);
        yc1 yc1Var = zc1Var.b;
        xc1Var.b = zc1Var;
        xc1Var.a = q3e.class;
        try {
            xc1Var.a = Boolean.valueOf(o4eVar.b.post(new ig1(o4eVar, t97Var3, t97Var4, xc1Var, (byte) 2)));
        } catch (Exception e) {
            yc1Var.l(e);
        }
        r97 r97Var3 = this.g;
        vb5 vb5Var2 = (vb5) ((WeakReference) r97Var3.j).get();
        if (vb5Var2 == null || vb5Var2.g != r97Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            r97Var3.a();
        } else {
            if (((zc1) r97Var3.k) != null) {
                w5c.h("future is already set");
                return;
            }
            r97Var3.k = zc1Var;
            q97 q97Var = new q97(r97Var3, (byte) 0);
            sb5 sb5Var = vb5Var2.a;
            Objects.requireNonNull(sb5Var);
            yc1Var.b(q97Var, new dj2(sb5Var, b));
        }
    }

    public final void i(t97 t97Var, int i) {
        if (!this.j.contains(t97Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + t97Var);
        } else {
            if (!t97Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + t97Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                l97 c = t97Var.c();
                v77 v77Var = this.r;
                if (c == v77Var && this.d != t97Var) {
                    v77Var.s(t97Var.b);
                    return;
                }
            }
            j(t97Var, i);
        }
    }

    public final void j(t97 t97Var, int i) {
        dx4 dx4Var;
        if (this.d == t97Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            j97 j97Var = this.y;
            if (j97Var != null) {
                j97Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (dx4Var = t97Var.a.e) != null && dx4Var.c) {
            j97 c = t97Var.c().c(t97Var.b);
            if (c != null) {
                Executor k = ue.k(this.h);
                ei3 ei3Var = this.E;
                synchronized (c.a) {
                    if (k == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (ei3Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = k;
                    c.c = ei3Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        o87 o87Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new h97(c, ei3Var, o87Var, arrayList2, (byte) 0));
                    }
                }
                this.x = t97Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + t97Var);
        }
        k97 d = t97Var.c().d(t97Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, t97Var, d, i, null, null);
            return;
        }
        this.d = t97Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(j38.k4, new me8(null, t97Var));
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
        q87 q87Var;
        int i;
        boolean z;
        int i2;
        m97 m97Var = new m97();
        nj2 nj2Var = this.t;
        long j = 0;
        nj2Var.a = 0L;
        int i3 = 0;
        nj2Var.c = false;
        nj2Var.b = SystemClock.elapsedRealtime();
        ((Handler) nj2Var.d).removeCallbacks((rb5) nj2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (nj2Var.c) {
                    long j3 = nj2Var.a;
                    if (j3 > j2) {
                        ((Handler) nj2Var.d).postDelayed((rb5) nj2Var.e, j3);
                    }
                }
                boolean z4 = nj2Var.c;
                this.B = i4;
                n97 g = z2 ? m97Var.g() : n97.c;
                n97 g2 = m97Var.g();
                if (f()) {
                    q87 q87Var2 = this.A;
                    if (q87Var2 != null) {
                        q87Var2.a();
                        if (q87Var2.b.equals(g2)) {
                        }
                    }
                    if (!g2.d() || z4) {
                        q87Var = new q87(g2, z4);
                        this.A = q87Var;
                    } else if (this.A != null) {
                        this.A = null;
                        q87Var = null;
                    }
                    this.r.h(q87Var);
                }
                q87 q87Var3 = this.z;
                if (q87Var3 != null) {
                    q87Var3.a();
                    if (q87Var3.b.equals(g) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!g.d() || z4) {
                    this.z = new q87(g, z4);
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
                    l97 l97Var = ((s97) obj).a;
                    if (l97Var != this.r) {
                        l97Var.h(this.z);
                    }
                }
                return;
            }
            v97 v97Var = (v97) ((WeakReference) arrayList.get(size)).get();
            if (v97Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = v97Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    p97 p97Var = (p97) arrayList3.get(i6);
                    n97 n97Var = p97Var.c;
                    if (n97Var == null) {
                        wo6.j("selector must not be null");
                        return;
                    }
                    m97Var.f(n97Var.c());
                    long j4 = j;
                    int i7 = (p97Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = p97Var.e;
                    if (i7 == 0) {
                        nj2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = nj2Var.b;
                        if (j6 - j5 < 30000) {
                            nj2Var.a = Math.max(nj2Var.a, (j5 + 30000) - j6);
                            z = true;
                            nj2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = p97Var.d;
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
                    i2 = p97Var.d;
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
        t97 t97Var = this.d;
        if (t97Var == null) {
            b73 b73Var = this.C;
            if (b73Var != null) {
                b73Var.i();
                return;
            }
            return;
        }
        int i = t97Var.p;
        s25 s25Var = this.n;
        s25Var.a = i;
        s25Var.b = t97Var.q;
        s25Var.c = (!t97Var.e() || v97.g()) ? t97Var.o : 0;
        s25Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            s25Var.e = v77.p(this.e);
        } else {
            s25Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((ub5) arrayList.get(0)).getClass();
            throw null;
        }
        b73 b73Var2 = this.C;
        if (b73Var2 != null) {
            t97 t97Var2 = this.d;
            t97 t97Var3 = this.v;
            if (t97Var3 == null) {
                w5c.h("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (t97Var2 == t97Var3 || t97Var2 == this.w) {
                b73Var2.i();
                return;
            }
            int i2 = s25Var.c == 1 ? 2 : 0;
            int i3 = s25Var.b;
            int i4 = s25Var.a;
            String str = (String) s25Var.e;
            bb7 bb7Var = (bb7) b73Var2.b;
            if (bb7Var != null) {
                r54 r54Var = (r54) b73Var2.c;
                if (r54Var != null && i2 == 0 && i3 == 0) {
                    r54Var.c = i4;
                    ubd.a(r54Var.b(), i4);
                } else {
                    r54 r54Var2 = new r54(b73Var2, i2, i3, i4, str);
                    b73Var2.c = r54Var2;
                    ((oa7) bb7Var.b).a.setPlaybackToRemote(r54Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((dx4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(s97 s97Var, dx4 dx4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        dx4 dx4Var2 = s97Var.e;
        ArrayList arrayList = s97Var.b;
        if (dx4Var2 != dx4Var) {
            s97Var.e = dx4Var;
            ArrayList arrayList2 = this.j;
            sb5 sb5Var = this.a;
            if (dx4Var != null) {
                List list = dx4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    o87 o87Var = (o87) list.get(i2);
                    if (o87Var != null && o87Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    o87 o87Var2 = (o87) it2.next();
                    if (o87Var2 == null || !o87Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + o87Var2);
                    } else {
                        String d = o87Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((t97) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            t97 t97Var = new t97(s97Var, d, b(s97Var, d), o87Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, t97Var);
                            arrayList2.add(t97Var);
                            if (o87Var2.c().isEmpty()) {
                                t97Var.i(o87Var2);
                                sb5Var.b(j38.f4, t97Var);
                            } else {
                                arrayList3.add(new me8(t97Var, o87Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + o87Var2);
                            } else {
                                t97 t97Var2 = (t97) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!o87Var2.c().isEmpty()) {
                                    arrayList4.add(new me8(t97Var2, o87Var2));
                                } else if (n(t97Var2, o87Var2) != 0 && t97Var2 == this.d) {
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
                    me8 me8Var = (me8) obj;
                    t97 t97Var3 = (t97) me8Var.a;
                    t97Var3.i((o87) me8Var.b);
                    sb5Var.b(j38.f4, t97Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    me8 me8Var2 = (me8) obj2;
                    t97 t97Var4 = (t97) me8Var2.a;
                    if (n(t97Var4, (o87) me8Var2.b) != 0 && t97Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    t97 t97Var5 = (t97) arrayList.get(size);
                    t97Var5.i(null);
                    arrayList2.remove(t97Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    sb5Var.b(j38.g4, (t97) arrayList.remove(size2));
                }
                sb5Var.b(515, s97Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + dx4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            sb5Var.b(515, s97Var);
        }
    }

    public final int n(t97 t97Var, o87 o87Var) {
        int i = t97Var.i(o87Var);
        if (i != 0) {
            int i2 = i & 1;
            sb5 sb5Var = this.a;
            if (i2 != 0) {
                sb5Var.b(j38.h4, t97Var);
            }
            if ((i & 2) != 0) {
                sb5Var.b(j38.i4, t97Var);
            }
            if ((i & 4) != 0) {
                sb5Var.b(j38.j4, t97Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        t97 t97Var = this.v;
        if (t97Var != null && !t97Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        t97 t97Var2 = this.v;
        kw8 kw8Var = this.s;
        ArrayList arrayList = this.j;
        if (t97Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                t97 t97Var3 = (t97) obj;
                if (t97Var3.c() == kw8Var && t97Var3.b.equals("DEFAULT_ROUTE") && t97Var3.f()) {
                    this.v = t97Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        t97 t97Var4 = this.w;
        if (t97Var4 != null && !t97Var4.f()) {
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
                t97 t97Var5 = (t97) obj2;
                if (t97Var5.c() == kw8Var && t97Var5.m("android.media.intent.category.LIVE_AUDIO") && !t97Var5.m("android.media.intent.category.LIVE_VIDEO") && t97Var5.f()) {
                    this.w = t97Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        t97 t97Var6 = this.d;
        if (t97Var6 == null || !t97Var6.g) {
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
