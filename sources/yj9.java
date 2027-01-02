// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yj9 extends wj9 {
    public final xj9[] c0;
    public final int d0;
    public int e0;
    public xj9 f0;
    public xj9 g0;
    public final oi2 h0;

    public yj9(al9 al9Var, Rect rect, int i, zic zicVar) {
        super(al9Var, rect, i);
        this.e0 = -1;
        this.h0 = new oi2(new vm7(this, (byte) 16));
        this.c0 = new xj9[zicVar.buttons.size()];
        int size = zicVar.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            xj9[] xj9VarArr = this.c0;
            qkc qkcVar = zicVar.buttons.get(i2);
            xj9VarArr[i2] = new xj9(al9Var, i, al9Var.l(qkcVar.text, al9.Q(16, 13)), qkcVar, qkcVar.type, qkcVar.style, ovd.d(qkcVar, fxb.class), false, false, false, false, null, new vf9(this, (byte) 4));
        }
        if (zicVar.align_left) {
            this.d0 = 1;
        } else if (zicVar.align_center) {
            this.d0 = 3;
        } else if (zicVar.align_right) {
            this.d0 = 2;
        } else {
            this.d0 = 4;
        }
        l0(k0());
    }

    @Override // wj9
    public final int J() {
        xj9[] xj9VarArr = this.c0;
        int M = xj9VarArr.length == 0 ? pm.M(this.a.M + 18) : xj9VarArr[0].c();
        Rect rect = this.b;
        return pm.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // wj9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // wj9
    public final boolean Q() {
        return this.g0 != null;
    }

    @Override // wj9
    public final void U() {
        for (xj9 xj9Var : this.c0) {
            xj9Var.a.k(this.b0);
        }
    }

    @Override // wj9
    public final void W() {
        for (xj9 xj9Var : this.c0) {
            xj9Var.a.f(this.b0);
        }
    }

    @Override // wj9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.b0;
        if (view == null) {
            return false;
        }
        return this.h0.a(view, motionEvent);
    }

    public final xj9 j0(float f, float f2) {
        n0();
        xj9[] xj9VarArr = this.c0;
        int M = xj9VarArr.length == 0 ? pm.M(this.a.M + 18) : xj9VarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (xj9 xj9Var : xj9VarArr) {
            if (f >= xj9Var.d && f <= r1 + xj9Var.e) {
                return xj9Var;
            }
        }
        return null;
    }

    public final int k0() {
        xj9[] xj9VarArr = this.c0;
        int length = xj9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * pm.M(7.0f);
        for (xj9 xj9Var : xj9VarArr) {
            M += xj9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.e0 = i;
        xj9[] xj9VarArr = this.c0;
        int length = xj9VarArr.length;
        if (length != 0) {
            int M = pm.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (xj9 xj9Var : xj9VarArr) {
                int h = xj9Var.h();
                xj9Var.e = h;
                i6 += h;
            }
            int i7 = this.d0;
            if (i6 > max) {
                int i8 = 0;
                for (xj9 xj9Var2 : xj9VarArr) {
                    i8 += xj9Var2.e - xj9Var2.e();
                }
                if (i8 <= 0) {
                    for (xj9 xj9Var3 : xj9VarArr) {
                        xj9Var3.e = xj9Var3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < xj9VarArr.length) {
                        xj9 xj9Var4 = xj9VarArr[i9];
                        int e = xj9Var4.e - xj9Var4.e();
                        if (i9 == xj9VarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        xj9Var4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[xj9VarArr.length];
                int length2 = xj9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < xj9VarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = xj9VarArr[i12].e) > i11) {
                            zArr[i12] = true;
                            max -= i2;
                            length2--;
                            z = true;
                        }
                    }
                }
                if (length2 > 0) {
                    int i13 = max / length2;
                    int i14 = max - (length2 * i13);
                    for (int i15 = 0; i15 < xj9VarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            xj9VarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (xj9 xj9Var5 : xj9VarArr) {
                i5 += xj9Var5.e;
            }
            int F = qm8.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (xj9 xj9Var6 : xj9VarArr) {
                xj9Var6.d = i17;
                i17 += xj9Var6.e + M;
            }
        }
    }

    public final void m0(xj9 xj9Var) {
        xj9 xj9Var2 = this.f0;
        if (xj9Var2 != xj9Var) {
            if (xj9Var2 != null) {
                xj9Var2.m(false);
            }
            this.f0 = xj9Var;
            if (xj9Var != null) {
                xj9Var.m(true);
            }
        }
    }

    public final void n0() {
        al9 al9Var = this.a;
        int i = al9Var.C;
        int i2 = al9Var.S;
        int i3 = ((i + i2) + al9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.e0 != max) {
            l0(max);
        }
    }

    @Override // wj9
    public final void r(Canvas canvas) {
        n0();
        for (xj9 xj9Var : this.c0) {
            canvas.save();
            canvas.translate(xj9Var.d, Math.round((J() - xj9Var.c()) / 2.0f));
            xj9Var.a(canvas);
            canvas.restore();
        }
    }
}
