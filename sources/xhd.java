// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.RectF;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xhd implements vb1, nd6, yx2, rl8, iy7, p2a, v22, qkb, ud1, nd2, ak, uw3, ymc, jk4, SuccessContinuation, up4, mp3 {
    public static xhd b;
    public static final gy4 c;
    public static final gsf d;
    public Object a;

    static {
        byte b2 = 1;
        c = new gy4(b2);
        d = new gsf(b2);
    }

    public xhd(byte b2) {
        qtf qtfVar;
        o97 o97Var;
        switch (b2) {
            case 2:
                try {
                    qtfVar = (qtf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    qtfVar = d;
                }
                ntf ntfVar = new ntf(gsf.b, qtfVar);
                Charset charset = rsf.a;
                this.a = ntfVar;
                break;
            case 7:
                this.a = new AtomicInteger(0);
                break;
            case 21:
                this.a = new LinkedHashMap();
                break;
            default:
                o49 o49Var = o49.c;
                try {
                    o97Var = (o97) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    o97Var = c;
                }
                o97[] o97VarArr = {gy4.b, o97Var};
                aq6 aq6Var = new aq6();
                aq6Var.a = o97VarArr;
                Charset charset2 = ax5.a;
                this.a = aq6Var;
                break;
        }
    }

    public static xhd M0(int i) {
        Point point = am.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new xhd(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new xhd(i2, i3, i3, i2);
        }
        return (i == 1) == (i2 < i3) ? new xhd(i2, i3, new int[0]) : new xhd(i3, i2, new int[0]);
    }

    public static synchronized xhd Z0(Context context) {
        xhd c1;
        synchronized (xhd.class) {
            c1 = c1(context.getApplicationContext());
        }
        return c1;
    }

    public static synchronized xhd c1(Context context) {
        xhd xhdVar;
        String e;
        synchronized (xhd.class) {
            xhdVar = b;
            if (xhdVar == null) {
                xhdVar = new xhd();
                idb a = idb.a(context);
                xhdVar.a = a;
                a.b();
                String e2 = a.e("defaultGoogleSignInAccount");
                if (!TextUtils.isEmpty(e2) && (e = a.e(idb.f("googleSignInOptions", e2))) != null) {
                    try {
                        GoogleSignInOptions.b(e);
                    } catch (JSONException unused) {
                    }
                }
                b = xhdVar;
            }
        }
        return xhdVar;
    }

    @Override // vb1
    public final void A(String str) {
        w8 w8Var = (w8) this.a;
        w8Var.finishFragment(false);
        e64 e64Var = w8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) e64Var.b;
        w8 w8Var2 = (w8) e64Var.c;
        String str2 = LaunchActivity.D1;
        ce ceVar = new ce(3, null, launchActivity);
        ceVar.j0 = false;
        ceVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new xy3(ceVar, w8Var2, (byte) 13));
    }

    public final ek B0(float f, float f2, int i, int i2) {
        ek b2;
        ek b3;
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        bl0 bl0Var = (bl0) this.a;
        int min = Math.min(bl0Var.a - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min < f3) {
            throw bu7.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(bl0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw bu7.a();
        }
        bl0 bl0Var2 = (bl0) this.a;
        fk fkVar = new fk(bl0Var2, max, max2, min, min2, f);
        int i4 = fkVar.e;
        int i5 = fkVar.c;
        int i6 = i4 + i5;
        int i7 = fkVar.f;
        int i8 = (i7 / 2) + fkVar.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (i11 < i6 && !bl0Var2.b(i11, i10)) {
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!bl0Var2.b(i11, i10)) {
                    if (i12 == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i12 != 2) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else {
                    if (fkVar.a(iArr) && (b3 = fkVar.b(i10, i11, iArr)) != null) {
                        return b3;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (fkVar.a(iArr) && (b2 = fkVar.b(i10, i6, iArr)) != null) {
                return b2;
            }
        }
        ArrayList arrayList = fkVar.b;
        if (arrayList.isEmpty()) {
            throw bu7.a();
        }
        return (ek) arrayList.get(0);
    }

    @Override // nd2
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // nd2
    public final boolean D1(an anVar) {
        return false;
    }

    @Override // v22
    public final boolean E0() {
        return false;
    }

    public final int F0(boolean z) {
        b32 b32Var = (b32) this.a;
        int i = b32Var.o() ? b32Var.C3 : b32Var.B3;
        if (i <= 0) {
            i = li7.d1().getInt(b32Var.o() ? "kbd_height_land3" : "kbd_height", am.M(200.0f));
        }
        int i2 = i + b32Var.T.e;
        if (z) {
            i2 += am.M(200.0f);
        }
        int i3 = b32Var.h0;
        if (i3 <= 0) {
            return i2;
        }
        vw3 j0 = b32Var.j0();
        return Math.max(am.M(100.0f), Math.min(i2, ((i3 - b32Var.T.c) - b32Var.N0()) - (j0 != null ? j0.getMeasuredHeight() : 0)));
    }

    @Override // nd2
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // jk4
    public final void H(ca7 ca7Var) {
        wq2 wq2Var = (wq2) this.a;
        wq2Var.p1.presentFragment(c5a.L(wq2Var.a, ca7Var));
        wq2Var.dismiss();
    }

    public final qj2 H0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (qj2 qj2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(qj2Var.b);
            arrayList2.add(qj2Var.c);
            arrayList3.add(qj2Var.d);
            arrayList4.add(qj2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        g5f.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new qj2(iArr3, z1f.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), z1f.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), z1f.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    @Override // nd6
    public final void I(int i, int i2) {
        ((df9) this.a).p(i, i2);
    }

    @Override // nd2
    public final boolean J() {
        return false;
    }

    @Override // nd6
    public final void J0(int i, int i2) {
        ((df9) this.a).n(i, i2, null);
    }

    @Override // nd2
    public final ul8 J1() {
        return null;
    }

    @Override // vb1
    public final boolean K(String str, ob1 ob1Var) {
        return false;
    }

    @Override // p2a
    public final boolean L0(int i, View view) {
        return false;
    }

    @Override // nd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // nd2
    public final boolean M() {
        return false;
    }

    @Override // nd2
    public final int N() {
        return 0;
    }

    @Override // nd2
    public final String O0(td2 td2Var) {
        return null;
    }

    @Override // nd2
    public final int P(td2 td2Var) {
        return 0;
    }

    public final void Q0() {
        ((vy0) this.a).n0 = false;
    }

    @Override // nd2
    public final qw1 R() {
        return null;
    }

    public final void R0(sm1 sm1Var) {
        ((vy0) this.a).G0 = sm1Var;
    }

    @Override // nd2
    public final boolean R1(ca7 ca7Var) {
        return true;
    }

    @Override // nd2
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // jk4
    public final boolean U() {
        return false;
    }

    public final void U0() {
        ((vy0) this.a).show();
    }

    public final float V0(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        xhd xhdVar;
        int i13;
        int i14 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i15 = 2;
        int i16 = (-abs) / 2;
        int i17 = i5 < i7 ? 1 : -1;
        int i18 = i6 < i8 ? 1 : -1;
        int i19 = i7 + i17;
        int i20 = i5;
        int i21 = i6;
        int i22 = 0;
        while (true) {
            if (i20 == i19) {
                i9 = i15;
                break;
            }
            if (z) {
                i11 = i20;
                i10 = i21;
            } else {
                i10 = i20;
                i11 = i21;
            }
            boolean z2 = z;
            if (i22 == i14) {
                i12 = i14;
                i13 = abs;
                xhdVar = this;
            } else {
                i12 = 0;
                xhdVar = this;
                i13 = abs;
            }
            if (i12 == ((bl0) xhdVar.a).b(i10, i11)) {
                if (i22 == 2) {
                    return e2f.b(i20, i21, i5, i6);
                }
                i22++;
            }
            i16 += abs2;
            if (i16 > 0) {
                if (i21 == i8) {
                    i9 = 2;
                    break;
                }
                i21 += i18;
                i16 -= i13;
            }
            i20 += i17;
            abs = i13;
            z = z2;
            i14 = 1;
            i15 = 2;
        }
        if (i22 == i9) {
            return e2f.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override // nd2
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        return false;
    }

    @Override // iy7
    public final void W(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        lk0 lk0Var = (lk0) this.a;
        if (charSequence != null) {
            if (lk0Var.S()) {
                lk0Var.X(charSequence);
            }
            wk0 wk0Var = lk0Var.m0;
            dp7 dp7Var = wk0Var.q;
            if (dp7Var == null) {
                dp7Var = new dp7();
                wk0Var.q = dp7Var;
            }
            wk0.f(dp7Var, null);
        }
    }

    public final float W0(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        bl0 bl0Var = (bl0) this.a;
        float V0 = V0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = bl0Var.a;
            if (i5 >= i7) {
                float f3 = ((i7 - 1) - i) / (i5 - i);
                int i8 = i7 - 1;
                f = f3;
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i9 = (int) (f4 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f4 / (i2 - i9);
        } else {
            int i10 = bl0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (V0(i, i2, (int) (((i5 - i) * f2) + i), i6) + V0) - 1.0f;
    }

    @Override // nd2
    public final boolean W1(td2 td2Var) {
        return false;
    }

    @Override // nd2
    public final boolean Y() {
        return false;
    }

    @Override // nd2
    public final CharacterStyle Z(td2 td2Var) {
        return null;
    }

    public final synchronized void a1() {
        idb idbVar = (idb) this.a;
        ReentrantLock reentrantLock = idbVar.a;
        reentrantLock.lock();
        try {
            idbVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // nd2
    public final boolean b() {
        return false;
    }

    @Override // nd2
    public final boolean b0() {
        return false;
    }

    @Override // p2a
    public final void c(int i, boolean z) {
        up0 up0Var = ((np0) this.a).d;
        up0Var.e0 = i;
        up0Var.K0(true);
    }

    @Override // vb1
    public final String d0() {
        return null;
    }

    @Override // jk4
    public final boolean e(ck4 ck4Var) {
        return false;
    }

    @Override // nd6
    public final void e0(int i, int i2) {
        ((df9) this.a).q(i, i2);
    }

    @Override // nd2, jm1
    public final boolean f() {
        return true;
    }

    @Override // nd2
    public final void g() {
        a.t();
        boolean z = o21.a;
        a.q();
        v11.u(((ch1) this.a).n.getParentActivity(), o21.g);
    }

    @Override // up4
    public final Object i(vp4 vp4Var, dz2 dz2Var) {
        Object i = ((bq4) this.a).i(new ga3(vp4Var, (byte) 0), dz2Var);
        return i == zz2.a ? i : mhc.a;
    }

    @Override // nd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // ymc
    public final void invalidate() {
        ((td2) ((kd2) this.a).b).invalidate();
    }

    @Override // nd2
    public final boolean j0(td2 td2Var, boolean z) {
        return false;
    }

    @Override // nd2
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        return false;
    }

    @Override // rl8
    public final void l(ca7 ca7Var) {
        m mVar = ((o) this.a).v0[0];
        if (mVar != null) {
            mVar.b.N0(true);
        }
    }

    public final void l0(qj2 qj2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = qj2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(qj2Var.e[0]), qj2Var);
    }

    @Override // nd2
    public final mub l2() {
        return null;
    }

    @Override // v22
    public final void m(p1 p1Var) {
        int i;
        i = ((e) ((p51) this.a)).currentAccount;
        ru7.f(i).d(p1Var);
    }

    @Override // nd2
    public final boolean m1() {
        return false;
    }

    @Override // nd2
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // nd2
    public final /* synthetic */ boolean n1(ca7 ca7Var) {
        return kq1.a(ca7Var);
    }

    @Override // qkb
    public final boolean o(long j, int i, int i2, int i3, rkb rkbVar) {
        v91 v91Var = (v91) this.a;
        if (v91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= v91Var.b.getChildCount()) {
                    break;
                }
                View childAt = v91Var.b.getChildAt(i4);
                if (childAt instanceof s91) {
                    s91 s91Var = (s91) childAt;
                    if (s91Var.n != null) {
                        for (int i5 = 0; i5 < s91Var.n.size(); i5++) {
                            ArrayList arrayList = ((t91) s91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = s91Var.n.keyAt(i5);
                                v91Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) s91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    rkbVar.c = imageReceiver;
                                    mh0 mh0Var = v91Var.j0;
                                    if (mh0Var == null) {
                                        mh0Var = new mh0(this, (byte) 25);
                                        v91Var.j0 = mh0Var;
                                    }
                                    rkbVar.e = mh0Var;
                                    rkbVar.a = s91Var;
                                    rkbVar.g = v91Var.fragmentView;
                                    rkbVar.h = am.M(36.0f);
                                    rkbVar.i = v91Var.fragmentView.getBottom();
                                    rkbVar.b = null;
                                    return true;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
                i4++;
            }
        }
        return false;
    }

    @Override // nd2
    public final boolean o1(td2 td2Var, int i) {
        return false;
    }

    @Override // nd6
    public final void p(int i, int i2) {
        ((df9) this.a).j(i, i2);
    }

    @Override // nd2
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // ak
    public final void s(int i, int i2, boolean z) {
        ((ix1) this.a).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // nd2
    public final String t(long j) {
        return null;
    }

    public final float t0(fl4 fl4Var, fl4 fl4Var2) {
        int i = (int) fl4Var.a;
        int i2 = (int) fl4Var.b;
        int i3 = (int) fl4Var2.a;
        int i4 = (int) fl4Var2.b;
        float W0 = W0(i, i2, i3, i4);
        float W02 = W0((int) fl4Var2.a, i4, (int) fl4Var.a, i2);
        return Float.isNaN(W0) ? W02 / 7.0f : Float.isNaN(W02) ? W0 / 7.0f : (W0 + W02) / 14.0f;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        aja ajaVar = (aja) obj;
        b13 b13Var = ((z03) this.a).e;
        if (ajaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        w03 w03Var = b13.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{b13Var.h(), b13Var.m.h((m23) b13Var.e.b, null)});
    }

    @Override // nd2
    public final boolean u0(td2 td2Var) {
        return false;
    }

    @Override // rl8
    public final TextureView v() {
        return null;
    }

    @Override // nd2
    public final int v0() {
        return 0;
    }

    @Override // v22
    public final boolean w() {
        return false;
    }

    @Override // qkb
    public final void x(long j, int i, id8 id8Var) {
        v91 v91Var = (v91) this.a;
        if (v91Var.b == null) {
            id8Var.run();
        }
        v91Var.b.post(id8Var);
    }

    @Override // nd2
    public final boolean x0(long j) {
        return false;
    }

    @Override // nd2
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(td2Var.getContext(), str);
    }

    @Override // nd2
    public final boolean z1() {
        return false;
    }

    @Override // nd2
    public final void C1() {
    }

    @Override // nd2
    public final void T0() {
    }

    @Override // v22
    public final void a0() {
    }

    @Override // p2a
    public final void d() {
    }

    @Override // nd2
    public final void d2() {
    }

    @Override // v22
    public final void h0() {
    }

    @Override // jk4
    public final void j() {
    }

    @Override // nd2
    public final void k2() {
    }

    @Override // vb1
    public final void onDismiss() {
    }

    @Override // nd2
    public final void q() {
    }

    @Override // nd2
    public final void q0() {
    }

    @Override // rl8
    public final void B(ca7 ca7Var) {
    }

    @Override // nd2
    public final void C0(td2 td2Var) {
    }

    @Override // nd2
    public final void F(td2 td2Var) {
    }

    @Override // nd2
    public final void H1(td2 td2Var) {
    }

    @Override // nd2
    public final void I1(td2 td2Var) {
    }

    @Override // nd2
    public final void K0(td2 td2Var) {
    }

    @Override // nd2
    public final void N1(td2 td2Var) {
    }

    @Override // nd2
    public final void O(td2 td2Var) {
    }

    @Override // nd2
    public final void P0(td2 td2Var) {
    }

    @Override // nd2
    public final void Q(td2 td2Var) {
    }

    @Override // nd2
    public final void S(ca7 ca7Var) {
    }

    @Override // nd2
    public final void X(int i) {
    }

    @Override // nd2
    public final void X0(td2 td2Var) {
    }

    @Override // p2a
    public final void a(float f) {
    }

    @Override // nd2
    public final void b1(td2 td2Var) {
    }

    @Override // nd2
    public final void c0(ca7 ca7Var) {
    }

    @Override // nd2
    public final void d1(td2 td2Var) {
    }

    @Override // nd2
    public final void e2(td2 td2Var) {
    }

    @Override // nd2
    public final void f0(String str) {
    }

    @Override // qkb
    public final void h(boolean z) {
    }

    @Override // nd2
    public final void i0(td2 td2Var) {
    }

    @Override // nd2
    public final void k(td2 td2Var) {
    }

    @Override // nd2
    public final void k1(td2 td2Var) {
    }

    @Override // nd2
    public final void m2(td2 td2Var) {
    }

    @Override // v22
    public final void o0(Object obj) {
    }

    @Override // nd2
    public final void q1(z97 z97Var) {
    }

    @Override // vb1
    public final void w0(rn7 rn7Var) {
    }

    @Override // nd2
    public final void y1(td2 td2Var) {
    }

    @Override // nd2
    public final void z(td2 td2Var) {
    }

    @Override // v22
    public final void z0(TLRPC.User user) {
    }

    @Override // nd2
    public final void A0(td2 td2Var, boolean z) {
    }

    @Override // nd2
    public final void B1(td2 td2Var, rr0 rr0Var) {
    }

    @Override // nd2
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // nd2
    public final void K1(String str, String str2) {
    }

    @Override // nd2
    public final void M1(td2 td2Var, cb8 cb8Var) {
    }

    @Override // nd2
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // nd2
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // nd2
    public final void g0(td2 td2Var, int i) {
    }

    @Override // nd2
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // nd2
    public final void p1(td2 td2Var, boolean z) {
    }

    @Override // nd2
    public final void s0(td2 td2Var, long j) {
    }

    @Override // nd2
    public final void u1(td2 td2Var, int i) {
    }

    @Override // nd2
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // nd2
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    @Override // nd2
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // nd2
    public final void N0(td2 td2Var, float f, float f2) {
    }

    @Override // nd2
    public final void a2(td2 td2Var, float f, float f2) {
    }

    @Override // nd2
    public final void h2(td2 td2Var, boolean z, boolean z2) {
    }

    @Override // nd2
    public final void j1(td2 td2Var, float f, float f2) {
    }

    @Override // nd2
    public final void m0(td2 td2Var, int i, int i2) {
    }

    @Override // jk4
    public final void r(ca7 ca7Var, View view, int i) {
    }

    @Override // nd2
    public final void u(td2 td2Var, float f, float f2) {
    }

    @Override // nd2
    public final void v1(td2 td2Var, boolean z, boolean z2) {
    }

    public xhd(int i, int i2, int... iArr) {
        ww5[] ww5VarArr = new ww5[(iArr.length / 2) + 1];
        this.a = ww5VarArr;
        ww5 ww5Var = new ww5(i, i2);
        int i3 = 0;
        ww5VarArr[0] = ww5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((ww5[]) this.a)[i4] = new ww5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public /* synthetic */ xhd(Object obj) {
        this.a = obj;
    }

    public xhd(Context context, ewb ewbVar) {
        vy0 vy0Var = new vy0(1, ewbVar, context, false);
        this.a = vy0Var;
        vy0Var.F();
    }

    @Override // nd2
    public final void V(td2 td2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // nd2
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // nd2
    public final void p0(td2 td2Var, float f, float f2, boolean z) {
    }

    @Override // nd2
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // nd2
    public final void G(td2 td2Var, int i, float f, float f2, boolean z) {
    }

    @Override // nd2
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // nd2
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // nd2
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // v22
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // nd2
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // v22
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
