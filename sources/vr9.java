// default package

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.Window;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class vr9 implements gj, c67, bw0, o3a, upa, mi7, m57, vz9, yt1, fc8, zi1, z89, SuccessContinuation, g6a, qd6, kv7 {
    public static vr9 c;
    public static final wr9 d = new wr9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile vr9 f;
    public final /* synthetic */ byte a;
    public Object b;

    public vr9(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new LongSparseArray();
                break;
            case 22:
                this.b = new HashMap();
                break;
            case 27:
                this.b = new j5b(tdc.b);
                break;
            default:
                this.b = new ni2[oj.values().length];
                break;
        }
    }

    public static vr9 A(Context context) {
        vr9 vr9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                boolean z = false;
                vr9 vr9Var2 = new vr9((byte) 1, z);
                jl4 jl4Var = new jl4((byte) 10, z);
                jl4Var.b = applicationContext;
                jl4Var.c = applicationContext.getContentResolver();
                vr9Var2.b = jl4Var;
                f = vr9Var2;
            }
            vr9Var = f;
        }
        return vr9Var;
    }

    public static synchronized vr9 z() {
        vr9 vr9Var;
        synchronized (vr9.class) {
            vr9Var = c;
            if (vr9Var == null) {
                vr9Var = new vr9((byte) 0, false);
                c = vr9Var;
            }
        }
        return vr9Var;
    }

    public final boolean B(u17 u17Var) {
        jl4 jl4Var = (jl4) this.b;
        x17 x17Var = u17Var.a;
        jl4Var.getClass();
        int i = x17Var.c;
        String str = x17Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 23 && str.equals("android.media.session.MediaController")) {
                return true;
            }
            ApplicationInfo applicationInfo = ((Context) jl4Var.b).getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (i2 < 28) {
                    i = applicationInfo.uid;
                }
                if (i == 1000 || i == Process.myUid() || jl4Var.r(x17Var, "android.permission.STATUS_BAR_SERVICE") || jl4Var.r(x17Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString((ContentResolver) jl4Var.c, "enabled_notification_listeners");
                if (string != null) {
                    for (String str2 : string.split(":")) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                        if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            bld.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    public final void C(long j, long j2, long j3, Object obj) {
        LongSparseArray longSparseArray = (LongSparseArray) this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            longSparseArray2 = new LongSparseArray();
            longSparseArray.put(j, longSparseArray2);
        }
        LongSparseArray longSparseArray3 = (LongSparseArray) longSparseArray2.get(j2);
        if (longSparseArray3 == null) {
            longSparseArray3 = new LongSparseArray();
            longSparseArray2.put(j2, longSparseArray3);
        }
        longSparseArray3.get(j3);
        longSparseArray3.put(j3, obj);
    }

    @Override // kv7
    public final void C0(Object obj) {
        k66 k66Var = (k66) obj;
        yg3 yg3Var = (yg3) this.b;
        if (k66Var == null || !yg3Var.s0) {
            return;
        }
        kk4.g(yg3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
    }

    public final Object D(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    @Override // zi1
    public final void E(boolean z) {
        ((etc) this.b).setEditPillHidden(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r6.a > r2.a) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(h5b h5bVar) {
        Object obj;
        Object obj2;
        h5bVar.getClass();
        j5b j5bVar = (j5b) this.b;
        do {
            Object objectVolatile = dx.a.getObjectVolatile(j5bVar, j5b.e);
            obj = dmd.a;
            obj2 = objectVolatile;
            if (objectVolatile == obj) {
                obj2 = null;
            }
            h5b h5bVar2 = (h5b) obj2;
            if (!(h5bVar2 instanceof s99 ? true : uu5.a(h5bVar2, tdc.b))) {
                if (!(h5bVar2 instanceof q73)) {
                    if (!(h5bVar2 instanceof tj4)) {
                        throw new cr2();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (h5bVar2 != null) {
                    obj = h5bVar2;
                }
            }
            h5bVar2 = h5bVar;
            if (obj2 == null) {
            }
            if (h5bVar2 != null) {
            }
        } while (!j5bVar.d(obj2, obj));
    }

    @Override // zi1
    public final void G(RectF rectF) {
        ((etc) this.b).l(rectF);
    }

    @Override // zi1
    public final View J() {
        return (etc) this.b;
    }

    @Override // c67
    public final boolean L(j57 j57Var) {
        switch (this.a) {
            case 3:
                b9 b9Var = (b9) this.b;
                if (j57Var != b9Var.c) {
                    n57 n57Var = ((djb) j57Var).A;
                    c67 c67Var = b9Var.e;
                    if (c67Var != null) {
                        return c67Var.L(j57Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((ap) this.b).f.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(or7.s1, j57Var);
                return true;
        }
    }

    @Override // qd6
    public final void W0(td6 td6Var, long j, long j2, int i) {
        s28 s28Var = (s28) td6Var;
        o73 o73Var = (o73) this.b;
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        if (i != 0) {
            b7b b7bVar = s28Var.d;
            nd6Var.d = b7bVar.c;
            nd6Var.e = b7bVar.d;
            nd6Var.f = j2;
            nd6Var.g = b7bVar.b;
        }
        o73Var.r.u(new od6(nd6Var), s28Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // vz9
    public final void c(int i, boolean z) {
        hh1 hh1Var = ((fh1) this.b).f;
        hh1Var.E = i;
        hh1Var.d(true);
    }

    @Override // upa
    public final float c0() {
        return m00.d(9.66f, pg0.h(((l71) this.b).Q), 0);
    }

    @Override // c67
    public final void f(j57 j57Var, boolean z) {
        switch (this.a) {
            case 3:
                if (j57Var instanceof djb) {
                    ((djb) j57Var).z.k().c(false);
                }
                c67 c67Var = ((b9) this.b).e;
                if (c67Var != null) {
                    c67Var.f(j57Var, z);
                    break;
                }
                break;
            default:
                ((ap) this.b).g(j57Var);
                break;
        }
    }

    @Override // qd6
    public final rd6 f2(td6 td6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        cf6 cf6Var;
        s28 s28Var = (s28) td6Var;
        o73 o73Var = (o73) this.b;
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        b7b b7bVar = s28Var.d;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        dd ddVar = new dd((Object) iOException, i, (byte) 8);
        synchronized (o73Var.u) {
            size = o73Var.B.size();
            mr5 listIterator = o73Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) o73Var.A.get(((cf6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        ld6 ld6Var = new ld6(false, size, i2, 1, 0);
        o73Var.n.getClass();
        md6 u3 = rcf.u3(ld6Var, ddVar);
        if (u3 != null && u3.a == 1) {
            Uri uri = s28Var.b.a;
            synchronized (o73Var.u) {
                mr5 listIterator2 = o73Var.B.listIterator(0);
                while (true) {
                    if (!listIterator2.hasNext()) {
                        cf6Var = null;
                        break;
                    }
                    cf6Var = (cf6) listIterator2.next();
                    if (uri.equals(cf6Var.a)) {
                        break;
                    }
                }
                if (cf6Var != null) {
                    o73Var.A.put(cf6Var.b, Long.valueOf(u3.b + j));
                }
            }
            if (cf6Var != null) {
                o73Var.I.postDelayed(o73Var.w, 0L);
                o73Var.r.s(od6Var, s28Var.c, iOException, true);
                o73Var.n.getClass();
                return u07.y;
            }
        }
        o73Var.n.getClass();
        long w3 = rcf.w3(ddVar);
        rd6 rd6Var = w3 == -9223372036854775807L ? u07.E : new rd6(0, w3);
        boolean a = rd6Var.a();
        o73Var.r.s(od6Var, s28Var.c, iOException, !a);
        if (!a) {
            o73Var.n.getClass();
        }
        return rd6Var;
    }

    @Override // m57
    public final void g(j57 j57Var, n57 n57Var) {
        ((td1) this.b).f.removeCallbacksAndMessages(j57Var);
    }

    @Override // qd6
    public final void g0(td6 td6Var, long j, long j2) {
        long j3;
        s28 s28Var = (s28) td6Var;
        o73 o73Var = (o73) this.b;
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        b7b b7bVar = s28Var.d;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        o73Var.n.getClass();
        o73Var.r.p(od6Var, s28Var.c);
        f73 f73Var = (f73) s28Var.f;
        f73 f73Var2 = o73Var.J;
        int size = f73Var2 == null ? 0 : f73Var2.l.size();
        long j4 = f73Var.b(0).b;
        int i = 0;
        while (i < size && o73Var.J.b(i).b < j4) {
            i++;
        }
        if (f73Var.d) {
            if (size - i > f73Var.l.size()) {
                bld.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = o73Var.P;
                j3 = -9223372036854775807L;
                if (j5 == -9223372036854775807L || f73Var.h * 1000 > j5) {
                    o73Var.O = 0;
                } else {
                    bld.f("DashMediaSource", "Loaded stale dynamic manifest: " + f73Var.h + ", " + o73Var.P);
                }
            }
            int i2 = o73Var.O;
            o73Var.O = i2 + 1;
            if (i2 < o73Var.n.v3(s28Var.c)) {
                o73Var.I.postDelayed(o73Var.w, Math.min((o73Var.O - 1) * 1000, 5000));
                return;
            } else {
                o73Var.H = new zl2();
                return;
            }
        }
        j3 = -9223372036854775807L;
        o73Var.J = f73Var;
        o73Var.K &= f73Var.d;
        o73Var.L = j - j2;
        o73Var.M = j;
        o73Var.Q += i;
        Uri uri = s28Var.b.a;
        synchronized (o73Var.u) {
            mr5 listIterator = o73Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                if (uri.equals(((cf6) listIterator.next()).a)) {
                    if (f73Var.m.isEmpty()) {
                        o73Var.B = or5.u(new cf6(a2e.a(s28Var.d.c)));
                    } else {
                        o73Var.B = f73Var.m;
                    }
                }
            }
        }
        f73 f73Var3 = o73Var.J;
        if (!f73Var3.d || o73Var.N != j3) {
            o73Var.z(true);
            return;
        }
        d23 d23Var = f73Var3.i;
        if (d23Var == null) {
            o73Var.w();
            return;
        }
        String str = d23Var.b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                o73Var.N = mhc.W(d23Var.c) - o73Var.M;
                o73Var.z(true);
                return;
            } catch (q28 e2) {
                o73Var.y(e2);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            o73Var.A(d23Var, new n73());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            o73Var.A(d23Var, new mof((byte) 16));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            o73Var.w();
        } else {
            o73Var.y(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override // o3a
    public final CharSequence getContentDescription() {
        s20 s20Var = (s20) this.b;
        return ue6.a0("AccDescrPlayerDuration", null, 2131754801, ue6.G(s20Var.s2 / 60, "Minutes", new Object[0]) + ' ' + ue6.G(s20Var.s2 % 60, "Seconds", new Object[0]), ue6.G(s20Var.t2 / 60, "Minutes", new Object[0]) + ' ' + ue6.G(s20Var.t2 % 60, "Seconds", new Object[0]));
    }

    @Override // yt1
    public final void h(String str) {
        ((ov1) ((mn0) this.b).c).sa(str, false);
    }

    @Override // upa
    public final int h0() {
        return ((l71) this.b).R;
    }

    @Override // mi7
    public final void i(boolean z) {
        wn5 wn5Var;
        wn5 wn5Var2;
        wn5 wn5Var3;
        wn5 wn5Var4;
        x81 x81Var = (x81) this.b;
        x81Var.finishFragment();
        wn5Var = ((e) x81Var).parentLayout;
        if (wn5Var != null) {
            wn5Var2 = ((e) x81Var).parentLayout;
            if (wn5Var2.getFragmentStack().size() >= 2) {
                wn5Var3 = ((e) x81Var).parentLayout;
                List fragmentStack = wn5Var3.getFragmentStack();
                wn5Var4 = ((e) x81Var).parentLayout;
                e eVar = (e) fragmentStack.get(wn5Var4.getFragmentStack().size() - 2);
                if (eVar instanceof ov1) {
                    ((ov1) eVar).k6(x81Var.Q, x81Var.R + 86400, z);
                    return;
                }
                return;
            }
        }
        ov1 ov1Var = x81Var.O;
        if (ov1Var != null) {
            ov1Var.k6(x81Var.Q, x81Var.R + 86400, z);
        }
    }

    @Override // z89
    public final void j(View view, o99 o99Var, boolean z, boolean z2) {
        ze2 ze2Var = (ze2) this.b;
        ze2Var.a.wb(null, ze2Var.e, ze2Var.b, view, 0.0f, 0.0f, o99Var, false, z, z2, false);
        gl.d3(new od2(this, (byte) 2));
    }

    @Override // o3a
    public final int j0() {
        return 0;
    }

    @Override // z89
    public final boolean k() {
        return true;
    }

    @Override // z89
    public final boolean l() {
        return false;
    }

    @Override // o3a
    public final void n(boolean z, float f2) {
        if (z) {
            MediaController.z().k0(MediaController.z().v0, f2);
        }
        z77 z77Var = MediaController.z().v0;
        if (z77Var == null || !z77Var.I3()) {
            return;
        }
        ((s20) this.b).R0(z77Var, false);
    }

    @Override // m57
    public final void o(j57 j57Var, n57 n57Var) {
        td1 td1Var = (td1) this.b;
        Handler handler = td1Var.f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = td1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (j57Var == ((sd1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new rd1(this, i2 < arrayList.size() ? (sd1) arrayList.get(i2) : null, n57Var, j57Var), j57Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // fc8
    public final void p() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((ov1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override // upa
    public final void s(boolean z) {
        qm0 qm0Var = ((l71) this.b).U;
        if (qm0Var == null || qm0Var.f == z) {
            return;
        }
        qm0Var.a(z, true);
    }

    @Override // z89
    public final boolean t() {
        return false;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        fga fgaVar = (fga) obj;
        ni2 ni2Var = (ni2) this.b;
        if (fgaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        b03 b03Var = (b03) ni2Var.c;
        wz2 wz2Var = b03.r;
        b03Var.h();
        b03Var.m.h((l13) b03Var.e.b, null);
        b03Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public final LongSparseArray u(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    public final h5b v() {
        Object objectVolatile = dx.a.getObjectVolatile((j5b) this.b, j5b.e);
        if (objectVolatile == dmd.a) {
            objectVolatile = null;
        }
        return (h5b) objectVolatile;
    }

    @Override // qd6
    public final void w(td6 td6Var, long j, long j2, boolean z) {
        ((o73) this.b).x((s28) td6Var, j, j2);
    }

    @Override // vz9
    public final boolean w0(int i, View view) {
        return false;
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                b1 b1Var = (b1) this.b;
                b1Var.h1(i, i2, z);
                b1Var.dismiss();
                break;
            case 8:
                gl.e3(new yd((Object) this, i, (byte) 6), 50L);
                break;
            default:
                w82 w82Var = (w82) this.b;
                w82Var.W(z, i, i2, 0L, false);
                z97 z97Var = w82Var.l0;
                if (z97Var != null) {
                    z97Var.g();
                    w82Var.l0 = null;
                    break;
                }
                break;
        }
    }

    @Override // vz9
    public final void e() {
    }

    @Override // z89
    public final void r() {
    }

    @Override // o3a
    public final void x() {
    }

    @Override // vz9
    public final void a(float f2) {
    }

    @Override // fc8
    public final void d(ArrayList arrayList) {
    }

    @Override // yt1
    public final void m(int i) {
    }

    @Override // yt1
    public final void b(boolean z, boolean z2) {
    }

    public /* synthetic */ vr9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public vr9(ao5 ao5Var) {
        this.a = (byte) 9;
        x1f.h(ao5Var);
        this.b = ao5Var;
    }

    public /* synthetic */ vr9(byte b, boolean z) {
        this.a = b;
    }

    @Override // z89
    public final void q(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
