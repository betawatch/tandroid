// default package

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wg2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static wg2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final l99 c;
    public final l99 d;
    public final l99 e;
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

    public wg2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new l99(0, false);
        this.d = new l99(0, false);
        this.e = new l99(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void d() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        fce.b("Choreographer60FpsContent must be used on the main thread");
    }

    public static wg2 e() {
        d();
        wg2 wg2Var = s;
        if (wg2Var != null) {
            return wg2Var;
        }
        wg2 wg2Var2 = new wg2();
        s = wg2Var2;
        return wg2Var2;
    }

    public final void a(int i, Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        h(runnable);
        f(max).c.add(runnable);
    }

    public final void b(sn snVar, int i) {
        d();
        int max = Math.max(1, Math.min(i, 60));
        g(snVar);
        f(max).b.add(snVar);
    }

    public final void c(int i, Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        i(runnable);
        vg2 f = f(max);
        l99 l99Var = f.d;
        if (l99Var == null) {
            l99Var = new l99(0, false);
            f.d = l99Var;
        }
        l99Var.add(runnable);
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
                l99 l99Var = this.d;
                l99 l99Var2 = this.c;
                l99 l99Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    vg2 vg2Var = (vg2) sparseArray.valueAt(i);
                    if ((vg2Var.a & j5) != j3) {
                        l99 l99Var4 = vg2Var.d;
                        if (l99Var4 != null) {
                            vg2Var.d = null;
                            Iterator it = l99Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = vg2Var.b.iterator();
                        while (it2.hasNext()) {
                            sn snVar = (sn) it2.next();
                            switch (snVar.a) {
                                case 0:
                                    tn tnVar = (tn) snVar.b;
                                    int i2 = tnVar.T0 + 1;
                                    tnVar.T0 = i2;
                                    if (i2 > 10) {
                                        tnVar.U0 = true;
                                    }
                                    tnVar.i();
                                    if (!tnVar.X0) {
                                        break;
                                    } else {
                                        tnVar.W0 = true;
                                        tnVar.t();
                                        break;
                                    }
                                case 1:
                                    EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) snVar.b;
                                    Field field = EditTextBoldCursor.I1;
                                    editTextBoldCursor.invalidate();
                                    break;
                                default:
                                    n39 n39Var = (n39) snVar.b;
                                    int i3 = n39Var.M0 + 1;
                                    n39Var.M0 = i3;
                                    if (i3 > 10) {
                                        n39Var.N0 = true;
                                    }
                                    n39Var.h();
                                    if (!n39Var.Q0) {
                                        break;
                                    } else {
                                        n39Var.P0 = true;
                                        n39Var.t();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = vg2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = l99Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = l99Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                l99Var3.clear();
                l99Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = l99Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    l99Var.clear();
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

    public final vg2 f(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        vg2 vg2Var = (vg2) sparseArray.get(max);
        if (vg2Var != null) {
            return vg2Var;
        }
        vg2 vg2Var2 = new vg2(r[max - 1]);
        sparseArray.put(max, vg2Var2);
        return vg2Var2;
    }

    public final void g(sn snVar) {
        d();
        if (snVar == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size() || ((vg2) sparseArray.valueAt(i)).b.remove(snVar)) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void h(Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size() || ((vg2) sparseArray.valueAt(i)).c.remove(runnable)) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void i(Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            l99 l99Var = ((vg2) sparseArray.valueAt(i)).d;
            if (l99Var != null && l99Var.remove(runnable)) {
                return;
            } else {
                i++;
            }
        }
    }
}
