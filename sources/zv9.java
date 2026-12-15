// default package

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.RectF;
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
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zv9 implements bk, e97, yw0, s7a, jz7, fua, rl7, o87, z3a, qu1, mg8, xj1, bpc, yk4, SuccessContinuation, kq4 {
    public static zv9 c;
    public static final aw9 d = new aw9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile zv9 f;
    public final /* synthetic */ byte a;
    public Object b;

    public zv9(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new CopyOnWriteArrayList();
                break;
            case 12:
                this.b = new LongSparseArray();
                break;
            case 24:
                this.b = new LinkedHashMap();
                break;
            default:
                this.b = new vj2[jk.values().length];
                break;
        }
    }

    public static zv9 C(Context context) {
        zv9 zv9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                zv9 zv9Var2 = new zv9((byte) 1, false);
                rq4 rq4Var = new rq4((byte) 9);
                rq4Var.b = applicationContext;
                rq4Var.c = applicationContext.getContentResolver();
                zv9Var2.b = rq4Var;
                f = zv9Var2;
            }
            zv9Var = f;
        }
        return zv9Var;
    }

    public static synchronized zv9 z() {
        zv9 zv9Var;
        synchronized (zv9.class) {
            zv9Var = c;
            if (zv9Var == null) {
                zv9Var = new zv9((byte) 0, false);
                c = zv9Var;
            }
        }
        return zv9Var;
    }

    @Override // jz7
    public final void A2(Object obj) {
        lk0 lk0Var = (lk0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (lk0Var.S()) {
                lk0Var.X(lk0Var.q(R.string.fingerprint_not_recognized));
            }
            wk0 wk0Var = lk0Var.m0;
            if (wk0Var.l) {
                Executor executor = wk0Var.b;
                if (executor == null) {
                    executor = new jk0((byte) 1);
                }
                executor.execute(new ck0(lk0Var, (byte) 0));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            wk0 wk0Var2 = lk0Var.m0;
            dq7 dq7Var = wk0Var2.s;
            if (dq7Var == null) {
                dq7Var = new dq7();
                wk0Var2.s = dq7Var;
            }
            wk0.f(dq7Var, Boolean.FALSE);
        }
    }

    @Override // fua
    public final float B() {
        return o40.d(9.66f, oh0.h(((l81) this.b).Q), 0);
    }

    @Override // fua
    public final int D() {
        return ((l81) this.b).R;
    }

    @Override // xj1
    public final View E() {
        return (kyc) this.b;
    }

    public final boolean F(w47 w47Var) {
        rq4 rq4Var = (rq4) this.b;
        z47 z47Var = w47Var.a;
        rq4Var.getClass();
        int i = z47Var.c;
        String str = z47Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 23 && str.equals("android.media.session.MediaController")) {
                return true;
            }
            ApplicationInfo applicationInfo = ((Context) rq4Var.b).getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (i2 < 28) {
                    i = applicationInfo.uid;
                }
                if (i == 1000 || i == Process.myUid() || rq4Var.y(z47Var, "android.permission.STATUS_BAR_SERVICE") || rq4Var.y(z47Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString((ContentResolver) rq4Var.c, "enabled_notification_listeners");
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
            lqd.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    public final ck2 G() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ck2 ck2Var : ((LinkedHashMap) this.b).values()) {
            arrayList.add(ck2Var.b);
            arrayList2.add(ck2Var.c);
            arrayList3.add(ck2Var.d);
            arrayList4.add(ck2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        m7f.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new ck2(iArr3, f4f.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), f4f.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), f4f.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                b1 b1Var = (b1) this.b;
                b1Var.h1(i, i2, z);
                b1Var.dismiss();
                break;
            default:
                bm.g3(new be((Object) this, i, (byte) 7), 50L);
                break;
        }
    }

    @Override // e97
    public final boolean I(l87 l87Var) {
        switch (this.a) {
            case 3:
                e9 e9Var = (e9) this.b;
                if (l87Var != e9Var.c) {
                    p87 p87Var = ((eob) l87Var).A;
                    e97 e97Var = e9Var.e;
                    if (e97Var != null) {
                        return e97Var.I(l87Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((bq) this.b).f.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(sv7.s1, l87Var);
                return true;
        }
    }

    public final void J(long j, long j2, long j3, Object obj) {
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

    public final Object K(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    @Override // mg8
    public final void N() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((gw1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    @Override // yk4
    public final boolean b(rk4 rk4Var) {
        return false;
    }

    @Override // z3a
    public final void c(int i, boolean z) {
        fi1 fi1Var = ((di1) this.b).f;
        fi1Var.E = i;
        fi1Var.d(true);
    }

    @Override // e97
    public final void e(l87 l87Var, boolean z) {
        switch (this.a) {
            case 3:
                if (l87Var instanceof eob) {
                    ((eob) l87Var).z.k().c(false);
                }
                e97 e97Var = ((e9) this.b).e;
                if (e97Var != null) {
                    e97Var.e(l87Var, z);
                    break;
                }
                break;
            default:
                ((bq) this.b).g(l87Var);
                break;
        }
    }

    @Override // kq4
    public final Object g(lq4 lq4Var, qz2 qz2Var) {
        Object g = ((rq4) this.b).g(new ua3(lq4Var, (byte) 0), qz2Var);
        return g == m03.a ? g : ojc.a;
    }

    @Override // s7a
    public final CharSequence getContentDescription() {
        p30 p30Var = (p30) this.b;
        return ii6.a0("AccDescrPlayerDuration", null, 2131754801, ii6.G(p30Var.s2 / 60, "Minutes", new Object[0]) + ' ' + ii6.G(p30Var.s2 % 60, "Seconds", new Object[0]), ii6.G(p30Var.t2 / 60, "Minutes", new Object[0]) + ' ' + ii6.G(p30Var.t2 % 60, "Seconds", new Object[0]));
    }

    @Override // bpc
    public final void invalidate() {
        ((yd2) ((pd2) this.b).b).invalidate();
    }

    @Override // o87
    public final void j(l87 l87Var, p87 p87Var) {
        ((te1) this.b).f.removeCallbacksAndMessages(l87Var);
    }

    @Override // s7a
    public final void k(boolean z, float f2) {
        if (z) {
            MediaController.y().f0(MediaController.y().v0, f2);
        }
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var == null || !bb7Var.K3()) {
            return;
        }
        ((p30) this.b).R0(bb7Var, false);
    }

    @Override // rl7
    public final void n(boolean z) {
        gr5 gr5Var;
        gr5 gr5Var2;
        gr5 gr5Var3;
        gr5 gr5Var4;
        y91 y91Var = (y91) this.b;
        y91Var.finishFragment();
        gr5Var = ((e) y91Var).parentLayout;
        if (gr5Var != null) {
            gr5Var2 = ((e) y91Var).parentLayout;
            if (gr5Var2.getFragmentStack().size() >= 2) {
                gr5Var3 = ((e) y91Var).parentLayout;
                List fragmentStack = gr5Var3.getFragmentStack();
                gr5Var4 = ((e) y91Var).parentLayout;
                e eVar = (e) fragmentStack.get(gr5Var4.getFragmentStack().size() - 2);
                if (eVar instanceof gw1) {
                    ((gw1) eVar).j6(y91Var.Q, y91Var.R + 86400, z);
                    return;
                }
                return;
            }
        }
        gw1 gw1Var = y91Var.O;
        if (gw1Var != null) {
            gw1Var.j6(y91Var.Q, y91Var.R + 86400, z);
        }
    }

    @Override // qu1
    public final void o(String str) {
        ((gw1) ((ko0) this.b).c).pa(str, false);
    }

    @Override // z3a
    public final boolean o2(int i, View view) {
        return false;
    }

    @Override // yk4
    public final void p(bb7 bb7Var) {
        ir2 ir2Var = (ir2) this.b;
        ir2Var.p1.presentFragment(k6a.M(ir2Var.a, bb7Var));
        ir2Var.dismiss();
    }

    @Override // s7a
    public final int p0() {
        return 0;
    }

    @Override // fua
    public final void q(boolean z) {
        on0 on0Var = ((l81) this.b).U;
        if (on0Var == null || on0Var.f == z) {
            return;
        }
        on0Var.a(z, true);
    }

    @Override // xj1
    public final void s(boolean z) {
        ((kyc) this.b).setEditPillHidden(z);
    }

    @Override // o87
    public final void t(l87 l87Var, p87 p87Var) {
        te1 te1Var = (te1) this.b;
        Handler handler = te1Var.f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = te1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (l87Var == ((se1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new re1(this, i2 < arrayList.size() ? (se1) arrayList.get(i2) : null, p87Var, l87Var), l87Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        oka okaVar = (oka) obj;
        o13 o13Var = ((m13) this.b).e;
        if (okaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        j13 j13Var = o13.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{o13Var.h(), o13Var.m.h((y23) o13Var.e.b, null)});
    }

    @Override // yk4
    public final boolean u() {
        return false;
    }

    @Override // xj1
    public final void v(RectF rectF) {
        ((kyc) this.b).l(rectF);
    }

    public final void w(ck2 ck2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
        long[] jArr = ck2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(ck2Var.e[0]), ck2Var);
    }

    public final void x(sk0 sk0Var, rk0 rk0Var) {
        ju4 ju4Var = (ju4) this.b;
        if (ju4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (ju4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        ju4 ju4Var2 = (ju4) this.b;
        lk0 lk0Var = (lk0) ju4Var2.D("androidx.biometric.BiometricFragment");
        if (lk0Var == null) {
            lk0Var = new lk0();
            te0 te0Var = new te0(ju4Var2);
            te0Var.f(0, lk0Var, "androidx.biometric.BiometricFragment");
            te0Var.e(true, true);
            ju4Var2.A(true);
            ju4Var2.E();
        }
        ht4 k = lk0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        lk0Var.m0.d = sk0Var;
        int a = n3e.a(sk0Var, rk0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && rk0Var == null) {
            lk0Var.m0.e = nre.a();
        } else {
            lk0Var.m0.e = rk0Var;
        }
        boolean R = lk0Var.R();
        wk0 wk0Var = lk0Var.m0;
        if (R) {
            wk0Var.i = lk0Var.q(R.string.confirm_device_credential_password);
        } else {
            wk0Var.i = null;
        }
        if (lk0Var.R() && new pk0(new ok0(k, (byte) 0)).a(sv7.d4) != 0) {
            lk0Var.m0.l = true;
            lk0Var.T();
        } else if (lk0Var.m0.n) {
            lk0Var.l0.postDelayed(new kk0(lk0Var), 600L);
        } else {
            lk0Var.Y();
        }
    }

    public final LongSparseArray y(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override // s7a
    public final void A() {
    }

    @Override // z3a
    public final void d() {
    }

    @Override // yk4
    public final void h() {
    }

    @Override // z3a
    public final void a(float f2) {
    }

    @Override // mg8
    public final void f(ArrayList arrayList) {
    }

    @Override // qu1
    public final void r(int i) {
    }

    @Override // qu1
    public final void l(boolean z, boolean z2) {
    }

    public /* synthetic */ zv9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zv9(m13 m13Var, String str) {
        this.a = (byte) 26;
        this.b = m13Var;
    }

    public /* synthetic */ zv9(byte b, boolean z) {
        this.a = b;
    }

    public zv9(LaunchActivity launchActivity, Executor executor, g4e g4eVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            hi6.j("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            ju4 t = launchActivity.t();
            wk0 wk0Var = (wk0) new lx8(launchActivity).g(wk0.class);
            this.b = t;
            wk0Var.b = executor;
            wk0Var.c = g4eVar;
            return;
        }
        hi6.j("Executor must not be null.");
        throw null;
    }

    @Override // yk4
    public final void i(bb7 bb7Var, View view, int i) {
    }
}
