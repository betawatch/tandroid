// default package

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class yi2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static yi2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final be9 c;
    public final be9 d;
    public final be9 e;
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
        this.c = new be9(0, false);
        this.d = new be9(0, false);
        this.e = new be9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void c() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        knb.g("Choreographer60FpsContent must be used on the main thread");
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

    public final void b(rm rmVar, int i) {
        c();
        int max = Math.max(1, Math.min(i, 60));
        f(rmVar);
        e(max).b.add(rmVar);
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
                be9 be9Var = this.d;
                be9 be9Var2 = this.c;
                be9 be9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    xi2 xi2Var = (xi2) sparseArray.valueAt(i);
                    if ((xi2Var.a & j5) != j3) {
                        be9 be9Var4 = xi2Var.d;
                        if (be9Var4 != null) {
                            xi2Var.d = null;
                            Iterator it = be9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = xi2Var.b.iterator();
                        while (it2.hasNext()) {
                            rm rmVar = (rm) it2.next();
                            switch (rmVar.a) {
                                case 0:
                                    sm smVar = (sm) rmVar.b;
                                    int i2 = smVar.R0 + 1;
                                    smVar.R0 = i2;
                                    if (i2 > 10) {
                                        smVar.S0 = true;
                                    }
                                    smVar.i();
                                    if (!smVar.V0) {
                                        break;
                                    } else {
                                        smVar.U0 = true;
                                        smVar.t();
                                        break;
                                    }
                                case 1:
                                    EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) rmVar.b;
                                    Field field = EditTextBoldCursor.F1;
                                    editTextBoldCursor.invalidate();
                                    break;
                                default:
                                    l79 l79Var = (l79) rmVar.b;
                                    int i3 = l79Var.L0 + 1;
                                    l79Var.L0 = i3;
                                    if (i3 > 10) {
                                        l79Var.M0 = true;
                                    }
                                    l79Var.h();
                                    if (!l79Var.P0) {
                                        break;
                                    } else {
                                        l79Var.O0 = true;
                                        l79Var.s();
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
                Iterator it4 = be9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = be9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                be9Var3.clear();
                be9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = be9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    be9Var.clear();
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

    public final void f(rm rmVar) {
        c();
        if (rmVar == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size() || ((xi2) sparseArray.valueAt(i)).b.remove(rmVar)) {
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
            be9 be9Var = ((xi2) sparseArray.valueAt(i)).d;
            if (be9Var != null && be9Var.remove(runnable)) {
                return;
            } else {
                i++;
            }
        }
    }
}
