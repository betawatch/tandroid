// default package

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yi2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static yi2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final gf9 c;
    public final gf9 d;
    public final gf9 e;
    public long f;
    public long h;
    public int n;

    static {
        int i;
        boolean z;
        int i2 = 60;
        long[] jArr = new long[60];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i3 + 1;
            int i5 = 2;
            int i6 = 1;
            for (int i7 = 2; i7 <= i2; i7++) {
                if (i2 % i7 == 0 && Math.abs(i7 - i4) < Math.abs(i6 - i4)) {
                    i6 = i7;
                }
            }
            int i8 = i2 / i6;
            long j = 0;
            for (int i9 = 0; i9 < i2; i9 += i8) {
                j |= 1 << i9;
            }
            int i10 = i4 - i6;
            int abs = Math.abs(i10);
            int i11 = 0;
            while (i11 < abs) {
                int i12 = (((i11 << 1) + 1) * 60) / (abs << 1);
                int i13 = 0;
                while (true) {
                    i = i2;
                    if (i13 < i2) {
                        int i14 = 0;
                        while (i14 < i5) {
                            int i15 = ((i12 + (i14 == 0 ? i13 : -i13)) + 60) % 60;
                            long j2 = 1 << i15;
                            long j3 = j & j2;
                            if (i10 > 0) {
                                if (j3 == 0 && (i8 % 2 != 0 || i15 % 2 != 0)) {
                                    j |= j2;
                                    z = true;
                                    break;
                                }
                                i14++;
                                i5 = 2;
                            } else if (j3 != 0) {
                                j &= ~j2;
                                z = true;
                                break;
                            } else {
                                i14++;
                                i5 = 2;
                            }
                        }
                        z = false;
                        if (!z) {
                            i13++;
                            i2 = i;
                            i5 = 2;
                        }
                    }
                }
                i11++;
                i2 = i;
                i5 = 2;
            }
            jArr[i3] = j;
            i3 = i4;
        }
        r = jArr;
    }

    public yi2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new gf9(0, false);
        this.d = new gf9(0, false);
        this.e = new gf9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void c() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        xob.c("Choreographer60FpsContent must be used on the main thread");
    }

    public static yi2 d() {
        c();
        yi2 yi2Var = s;
        if (yi2Var != null) {
            return yi2Var;
        }
        yi2 yi2Var2 = new yi2();
        s = yi2Var2;
        return yi2Var2;
    }

    public final void a(int i, Runnable runnable) {
        c();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        g(runnable);
        e(max).c.add(runnable);
    }

    public final void b(sm smVar, int i) {
        c();
        int max = Math.max(1, Math.min(i, 60));
        f(smVar);
        e(max).b.add(smVar);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        long j2 = this.h;
        long j3 = 0;
        if (j2 == 0) {
            this.h = j;
        } else {
            long j4 = (j - j2) + this.f;
            this.f = j4;
            this.h = j;
            if (j4 >= 16666666) {
                this.f = j4 % 16666666;
                gf9 gf9Var = this.d;
                gf9 gf9Var2 = this.c;
                gf9 gf9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    xi2 xi2Var = (xi2) sparseArray.valueAt(i);
                    if ((xi2Var.a & j5) != j3) {
                        gf9 gf9Var4 = xi2Var.d;
                        if (gf9Var4 != null) {
                            xi2Var.d = null;
                            Iterator it = gf9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = xi2Var.b.iterator();
                        while (it2.hasNext()) {
                            sm smVar = (sm) it2.next();
                            switch (smVar.a) {
                                case 0:
                                    tm tmVar = (tm) smVar.b;
                                    int i2 = tmVar.R0 + 1;
                                    tmVar.R0 = i2;
                                    if (i2 > 10) {
                                        tmVar.S0 = true;
                                    }
                                    tmVar.i();
                                    if (!tmVar.V0) {
                                        break;
                                    } else {
                                        tmVar.U0 = true;
                                        tmVar.t();
                                        break;
                                    }
                                case 1:
                                    EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) smVar.b;
                                    Field field = EditTextBoldCursor.F1;
                                    editTextBoldCursor.invalidate();
                                    break;
                                default:
                                    u89 u89Var = (u89) smVar.b;
                                    int i3 = u89Var.L0 + 1;
                                    u89Var.L0 = i3;
                                    if (i3 > 10) {
                                        u89Var.M0 = true;
                                    }
                                    u89Var.h();
                                    if (!u89Var.P0) {
                                        break;
                                    } else {
                                        u89Var.O0 = true;
                                        u89Var.t();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = xi2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = gf9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = gf9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                gf9Var3.clear();
                gf9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = gf9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    gf9Var.clear();
                }
                int i4 = this.n + 1;
                this.n = i4;
                if (i4 == 60) {
                    this.n = 0;
                }
            }
        }
        this.a.postFrameCallback(this);
    }

    public final xi2 e(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        xi2 xi2Var = (xi2) sparseArray.get(max);
        if (xi2Var != null) {
            return xi2Var;
        }
        xi2 xi2Var2 = new xi2(r[max - 1]);
        sparseArray.put(max, xi2Var2);
        return xi2Var2;
    }

    public final void f(sm smVar) {
        c();
        if (smVar == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size() || ((xi2) sparseArray.valueAt(i)).b.remove(smVar)) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void g(Runnable runnable) {
        c();
        if (runnable == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size() || ((xi2) sparseArray.valueAt(i)).c.remove(runnable)) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void h(Runnable runnable) {
        c();
        if (runnable == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            gf9 gf9Var = ((xi2) sparseArray.valueAt(i)).d;
            if (gf9Var != null && gf9Var.remove(runnable)) {
                return;
            } else {
                i++;
            }
        }
    }
}
