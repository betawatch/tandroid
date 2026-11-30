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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class x05 {
    public static final /* synthetic */ int F = 0;
    public kw6 A;
    public int B;
    public zm3 C;
    public vy6 D;
    public final e44 E;
    public final hf3 c;
    public nx6 d;
    public ex6 e;
    public ljd f;
    public lx6 g;
    public final Context h;
    public final aj6 n;
    public final ui4 o;
    public final boolean p;
    public final boolean q;
    public ov6 r;
    public final mh8 s;
    public final if2 t;
    public rx6 u;
    public nx6 v;
    public nx6 w;
    public nx6 x;
    public dx6 y;
    public kw6 z;
    public final u05 a = new u05(this);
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
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x05(Context context) {
        boolean z;
        fx6 fx6Var;
        hf3 hf3Var;
        aj6 aj6Var = new aj6();
        aj6Var.c = 0;
        aj6Var.d = 3;
        this.n = aj6Var;
        byte b = 4;
        this.o = new ui4(this, b);
        this.E = new e44(this, (byte) 5);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = r17.b;
            Intent intent = new Intent(context, (Class<?>) r17.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = tjb.b;
                Intent intent2 = new Intent(context, (Class<?>) tjb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new ov6(context, new hk4(this, b));
                mh8 ih8Var = i < 24 ? new ih8(context, this) : new mh8(context, this);
                this.s = ih8Var;
                lm4 lm4Var = new lm4(this, (byte) 18);
                if2 if2Var = new if2();
                if2Var.d = new Handler(Looper.getMainLooper());
                if2Var.e = lm4Var;
                this.t = if2Var;
                a(ih8Var, true);
                fx6Var = this.r;
                if (fx6Var != null) {
                    a(fx6Var, true);
                }
                hf3Var = new hf3(context, this);
                this.c = hf3Var;
                Handler handler = (Handler) hf3Var.d;
                if (hf3Var.a) {
                    hf3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) hf3Var.b).registerReceiver((zj) hf3Var.g, intentFilter, null, handler);
                    handler.post((uj7) hf3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = tjb.b;
        Intent intent22 = new Intent(context, (Class<?>) tjb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new ov6(context, new hk4(this, b));
        if (i < 24) {
        }
        this.s = ih8Var;
        lm4 lm4Var2 = new lm4(this, (byte) 18);
        if2 if2Var2 = new if2();
        if2Var2.d = new Handler(Looper.getMainLooper());
        if2Var2.e = lm4Var2;
        this.t = if2Var2;
        a(ih8Var, true);
        fx6Var = this.r;
        if (fx6Var != null) {
        }
        hf3Var = new hf3(context, this);
        this.c = hf3Var;
        Handler handler2 = (Handler) hf3Var.d;
        if (hf3Var.a) {
        }
    }

    public final void a(fx6 fx6Var, boolean z) {
        if (d(fx6Var) == null) {
            mx6 mx6Var = new mx6(fx6Var, z);
            this.l.add(mx6Var);
            this.a.b(513, mx6Var);
            m(mx6Var, (dp4) fx6Var.n);
            px6.b();
            fx6Var.f = this.o;
            fx6Var.h(this.z);
        }
    }

    public final String b(mx6 mx6Var, String str) {
        String flattenToShortString = ((ComponentName) mx6Var.d.b).flattenToShortString();
        boolean z = mx6Var.c;
        String p = z ? str : me4.p(flattenToShortString, ":", str);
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
                if (((nx6) arrayList.get(i)).c.equals(p)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", b00.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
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
                        if (((nx6) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new pz7(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new pz7(flattenToShortString, str), p);
        return p;
    }

    public final nx6 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nx6 nx6Var = (nx6) obj;
            if (nx6Var != this.v && nx6Var.c() == this.s && nx6Var.m("android.media.intent.category.LIVE_AUDIO") && !nx6Var.m("android.media.intent.category.LIVE_VIDEO") && nx6Var.f()) {
                return nx6Var;
            }
        }
        return this.v;
    }

    public final mx6 d(fx6 fx6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mx6 mx6Var = (mx6) obj;
            if (mx6Var.a == fx6Var) {
                return mx6Var;
            }
        }
        return null;
    }

    public final nx6 e() {
        nx6 nx6Var = this.d;
        if (nx6Var != null) {
            return nx6Var;
        }
        wtb.i("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        rx6 rx6Var = this.u;
        return rx6Var == null || rx6Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<nx6> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((nx6) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    ex6 ex6Var = (ex6) entry.getValue();
                    ex6Var.h(0);
                    ex6Var.d();
                    it2.remove();
                }
            }
            for (nx6 nx6Var : unmodifiableList) {
                if (!hashMap.containsKey(nx6Var.c)) {
                    ex6 e = nx6Var.c().e(nx6Var.b, this.d.b);
                    e.e();
                    hashMap.put(nx6Var.c, e);
                }
            }
        }
    }

    public final void h(x05 x05Var, nx6 nx6Var, ex6 ex6Var, int i, nx6 nx6Var2, ArrayList arrayList) {
        ljd ljdVar;
        lx6 lx6Var = this.g;
        if (lx6Var != null) {
            lx6Var.e();
            this.g = null;
        }
        lx6 lx6Var2 = new lx6(x05Var, nx6Var, ex6Var, i, nx6Var2, arrayList);
        this.g = lx6Var2;
        if (lx6Var2.b != 3 || (ljdVar = this.f) == null) {
            lx6Var2.j();
            return;
        }
        nx6 nx6Var3 = this.d;
        nx6 nx6Var4 = (nx6) lx6Var2.h;
        byte b = 2;
        ljd.c.b("Prepare transfer from Route(%s) to Route(%s)", nx6Var3, nx6Var4);
        v91 v91Var = new v91();
        v91Var.c = new cg9();
        x91 x91Var = new x91(v91Var);
        w91 w91Var = x91Var.b;
        v91Var.b = x91Var;
        v91Var.a = mid.class;
        try {
            v91Var.a = Boolean.valueOf(ljdVar.b.post(new fd1(ljdVar, nx6Var3, nx6Var4, v91Var, (byte) 1)));
        } catch (Exception e) {
            w91Var.l(e);
        }
        lx6 lx6Var3 = this.g;
        x05 x05Var2 = (x05) ((WeakReference) lx6Var3.s).get();
        if (x05Var2 == null || x05Var2.g != lx6Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            lx6Var3.e();
        } else {
            if (((x91) lx6Var3.w) != null) {
                wtb.i("future is already set");
                return;
            }
            lx6Var3.w = x91Var;
            kx6 kx6Var = new kx6(lx6Var3, (byte) 0);
            u05 u05Var = x05Var2.a;
            Objects.requireNonNull(u05Var);
            w91Var.b(kx6Var, new ye2(u05Var, b));
        }
    }

    public final void i(nx6 nx6Var, int i) {
        if (!this.j.contains(nx6Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + nx6Var);
        } else {
            if (!nx6Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + nx6Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                fx6 c = nx6Var.c();
                ov6 ov6Var = this.r;
                if (c == ov6Var && this.d != nx6Var) {
                    ov6Var.s(nx6Var.b);
                    return;
                }
            }
            j(nx6Var, i);
        }
    }

    public final void j(nx6 nx6Var, int i) {
        dp4 dp4Var;
        if (this.d == nx6Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            dx6 dx6Var = this.y;
            if (dx6Var != null) {
                dx6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (dp4Var = nx6Var.a.e) != null && dp4Var.c) {
            dx6 c = nx6Var.c().c(nx6Var.b);
            if (c != null) {
                Executor g = rr.g(this.h);
                e44 e44Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (e44Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = e44Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        iw6 iw6Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new bx6(c, e44Var, iw6Var, arrayList2, (byte) 0));
                    }
                }
                this.x = nx6Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + nx6Var);
        }
        ex6 d = nx6Var.c().d(nx6Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, nx6Var, d, i, null, null);
            return;
        }
        this.d = nx6Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(ep7.k4, new pz7(null, nx6Var));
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
        kw6 kw6Var;
        int i;
        boolean z;
        int i2;
        gx6 gx6Var = new gx6();
        if2 if2Var = this.t;
        long j = 0;
        if2Var.a = 0L;
        int i3 = 0;
        if2Var.c = false;
        if2Var.b = SystemClock.elapsedRealtime();
        ((Handler) if2Var.d).removeCallbacks((lm4) if2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (if2Var.c) {
                    long j3 = if2Var.a;
                    if (j3 > j2) {
                        ((Handler) if2Var.d).postDelayed((lm4) if2Var.e, j3);
                    }
                }
                boolean z4 = if2Var.c;
                this.B = i4;
                hx6 b = z2 ? gx6Var.b() : hx6.c;
                hx6 b2 = gx6Var.b();
                if (f()) {
                    kw6 kw6Var2 = this.A;
                    if (kw6Var2 != null) {
                        kw6Var2.a();
                        if (kw6Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        kw6Var = new kw6(b2, z4);
                        this.A = kw6Var;
                    } else if (this.A != null) {
                        this.A = null;
                        kw6Var = null;
                    }
                    this.r.h(kw6Var);
                }
                kw6 kw6Var3 = this.z;
                if (kw6Var3 != null) {
                    kw6Var3.a();
                    if (kw6Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new kw6(b, z4);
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
                    fx6 fx6Var = ((mx6) obj).a;
                    if (fx6Var != this.r) {
                        fx6Var.h(this.z);
                    }
                }
                return;
            }
            px6 px6Var = (px6) ((WeakReference) arrayList.get(size)).get();
            if (px6Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = px6Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    jx6 jx6Var = (jx6) arrayList3.get(i6);
                    hx6 hx6Var = jx6Var.c;
                    if (hx6Var == null) {
                        kr5.i("selector must not be null");
                        return;
                    }
                    gx6Var.a(hx6Var.c());
                    long j4 = j;
                    int i7 = (jx6Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = jx6Var.e;
                    if (i7 == 0) {
                        if2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = if2Var.b;
                        if (j6 - j5 < 30000) {
                            if2Var.a = Math.max(if2Var.a, (j5 + 30000) - j6);
                            z = true;
                            if2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = jx6Var.d;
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
                    i2 = jx6Var.d;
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
        nx6 nx6Var = this.d;
        if (nx6Var == null) {
            zm3 zm3Var = this.C;
            if (zm3Var != null) {
                zm3Var.o();
                return;
            }
            return;
        }
        int i = nx6Var.p;
        aj6 aj6Var = this.n;
        aj6Var.a = i;
        aj6Var.b = nx6Var.q;
        aj6Var.c = (!nx6Var.e() || px6.g()) ? nx6Var.o : 0;
        aj6Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            aj6Var.e = ov6.p(this.e);
        } else {
            aj6Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((w05) arrayList.get(0)).getClass();
            throw null;
        }
        zm3 zm3Var2 = this.C;
        if (zm3Var2 != null) {
            nx6 nx6Var2 = this.d;
            nx6 nx6Var3 = this.v;
            if (nx6Var3 == null) {
                wtb.i("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (nx6Var2 == nx6Var3 || nx6Var2 == this.w) {
                zm3Var2.o();
                return;
            }
            int i2 = aj6Var.c == 1 ? 2 : 0;
            int i3 = aj6Var.b;
            int i4 = aj6Var.a;
            String str = (String) aj6Var.e;
            vy6 vy6Var = (vy6) zm3Var2.b;
            if (vy6Var != null) {
                xy3 xy3Var = (xy3) zm3Var2.c;
                if (xy3Var != null && i2 == 0 && i3 == 0) {
                    xy3Var.c = i4;
                    crc.a(xy3Var.b(), i4);
                } else {
                    xy3 xy3Var2 = new xy3(zm3Var2, i2, i3, i4, str);
                    zm3Var2.c = xy3Var2;
                    ((iy6) vy6Var.b).a.setPlaybackToRemote(xy3Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((dp4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(mx6 mx6Var, dp4 dp4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        dp4 dp4Var2 = mx6Var.e;
        ArrayList arrayList = mx6Var.b;
        if (dp4Var2 != dp4Var) {
            mx6Var.e = dp4Var;
            ArrayList arrayList2 = this.j;
            u05 u05Var = this.a;
            if (dp4Var != null) {
                List list = dp4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    iw6 iw6Var = (iw6) list.get(i2);
                    if (iw6Var != null && iw6Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    iw6 iw6Var2 = (iw6) it2.next();
                    if (iw6Var2 == null || !iw6Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + iw6Var2);
                    } else {
                        String d = iw6Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((nx6) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            nx6 nx6Var = new nx6(mx6Var, d, b(mx6Var, d), iw6Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, nx6Var);
                            arrayList2.add(nx6Var);
                            if (iw6Var2.c().isEmpty()) {
                                nx6Var.i(iw6Var2);
                                u05Var.b(ep7.f4, nx6Var);
                            } else {
                                arrayList3.add(new pz7(nx6Var, iw6Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + iw6Var2);
                            } else {
                                nx6 nx6Var2 = (nx6) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!iw6Var2.c().isEmpty()) {
                                    arrayList4.add(new pz7(nx6Var2, iw6Var2));
                                } else if (n(nx6Var2, iw6Var2) != 0 && nx6Var2 == this.d) {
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
                    pz7 pz7Var = (pz7) obj;
                    nx6 nx6Var3 = (nx6) pz7Var.a;
                    nx6Var3.i((iw6) pz7Var.b);
                    u05Var.b(ep7.f4, nx6Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    pz7 pz7Var2 = (pz7) obj2;
                    nx6 nx6Var4 = (nx6) pz7Var2.a;
                    if (n(nx6Var4, (iw6) pz7Var2.b) != 0 && nx6Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    nx6 nx6Var5 = (nx6) arrayList.get(size);
                    nx6Var5.i(null);
                    arrayList2.remove(nx6Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    u05Var.b(ep7.g4, (nx6) arrayList.remove(size2));
                }
                u05Var.b(515, mx6Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + dp4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            u05Var.b(515, mx6Var);
        }
    }

    public final int n(nx6 nx6Var, iw6 iw6Var) {
        int i = nx6Var.i(iw6Var);
        if (i != 0) {
            int i2 = i & 1;
            u05 u05Var = this.a;
            if (i2 != 0) {
                u05Var.b(ep7.h4, nx6Var);
            }
            if ((i & 2) != 0) {
                u05Var.b(ep7.i4, nx6Var);
            }
            if ((i & 4) != 0) {
                u05Var.b(ep7.j4, nx6Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        nx6 nx6Var = this.v;
        if (nx6Var != null && !nx6Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        nx6 nx6Var2 = this.v;
        mh8 mh8Var = this.s;
        ArrayList arrayList = this.j;
        if (nx6Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                nx6 nx6Var3 = (nx6) obj;
                if (nx6Var3.c() == mh8Var && nx6Var3.b.equals("DEFAULT_ROUTE") && nx6Var3.f()) {
                    this.v = nx6Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        nx6 nx6Var4 = this.w;
        if (nx6Var4 != null && !nx6Var4.f()) {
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
                nx6 nx6Var5 = (nx6) obj2;
                if (nx6Var5.c() == mh8Var && nx6Var5.m("android.media.intent.category.LIVE_AUDIO") && !nx6Var5.m("android.media.intent.category.LIVE_VIDEO") && nx6Var5.f()) {
                    this.w = nx6Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        nx6 nx6Var6 = this.d;
        if (nx6Var6 == null || !nx6Var6.g) {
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
