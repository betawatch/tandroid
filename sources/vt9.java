// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vt9 extends tt9 {
    public final ut9[] c0;
    public final int d0;
    public int e0;
    public ut9 f0;
    public ut9 g0;
    public final wk2 h0;

    public vt9(xu9 xu9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(xu9Var, rect, i);
        this.e0 = -1;
        this.h0 = new wk2(new hj8(this, (byte) 11));
        this.c0 = new ut9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            ut9[] ut9VarArr = this.c0;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            ut9VarArr[i2] = new ut9(xu9Var, i, xu9Var.l(pageButton.text, xu9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, hmd.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new um9(this, (byte) 8));
        }
        if (pageblockbuttonrow.align_left) {
            this.d0 = 1;
        } else if (pageblockbuttonrow.align_center) {
            this.d0 = 3;
        } else if (pageblockbuttonrow.align_right) {
            this.d0 = 2;
        } else {
            this.d0 = 4;
        }
        l0(k0());
    }

    @Override // tt9
    public final int J() {
        ut9[] ut9VarArr = this.c0;
        int M = ut9VarArr.length == 0 ? nm.M(this.a.M + 18) : ut9VarArr[0].c();
        Rect rect = this.b;
        return nm.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // tt9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // tt9
    public final boolean Q() {
        return this.g0 != null;
    }

    @Override // tt9
    public final void U() {
        for (ut9 ut9Var : this.c0) {
            ut9Var.a.k(this.b0);
        }
    }

    @Override // tt9
    public final void W() {
        for (ut9 ut9Var : this.c0) {
            ut9Var.a.h(this.b0);
        }
    }

    @Override // tt9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.b0;
        if (view == null) {
            return false;
        }
        return this.h0.a(view, motionEvent);
    }

    public final ut9 j0(float f, float f2) {
        n0();
        ut9[] ut9VarArr = this.c0;
        int M = ut9VarArr.length == 0 ? nm.M(this.a.M + 18) : ut9VarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (ut9 ut9Var : ut9VarArr) {
            if (f >= ut9Var.d && f <= r1 + ut9Var.e) {
                return ut9Var;
            }
        }
        return null;
    }

    public final int k0() {
        ut9[] ut9VarArr = this.c0;
        int length = ut9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * nm.M(7.0f);
        for (ut9 ut9Var : ut9VarArr) {
            M += ut9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.e0 = i;
        ut9[] ut9VarArr = this.c0;
        int length = ut9VarArr.length;
        if (length != 0) {
            int M = nm.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (ut9 ut9Var : ut9VarArr) {
                int h = ut9Var.h();
                ut9Var.e = h;
                i6 += h;
            }
            int i7 = this.d0;
            if (i6 > max) {
                int i8 = 0;
                for (ut9 ut9Var2 : ut9VarArr) {
                    i8 += ut9Var2.e - ut9Var2.e();
                }
                if (i8 <= 0) {
                    for (ut9 ut9Var3 : ut9VarArr) {
                        ut9Var3.e = ut9Var3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < ut9VarArr.length) {
                        ut9 ut9Var4 = ut9VarArr[i9];
                        int e = ut9Var4.e - ut9Var4.e();
                        if (i9 == ut9VarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        ut9Var4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[ut9VarArr.length];
                int length2 = ut9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < ut9VarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = ut9VarArr[i12].e) > i11) {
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
                    for (int i15 = 0; i15 < ut9VarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            ut9VarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (ut9 ut9Var5 : ut9VarArr) {
                i5 += ut9Var5.e;
            }
            int F = nu8.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (ut9 ut9Var6 : ut9VarArr) {
                ut9Var6.d = i17;
                i17 += ut9Var6.e + M;
            }
        }
    }

    public final void m0(ut9 ut9Var) {
        ut9 ut9Var2 = this.f0;
        if (ut9Var2 != ut9Var) {
            if (ut9Var2 != null) {
                ut9Var2.m(false);
            }
            this.f0 = ut9Var;
            if (ut9Var != null) {
                ut9Var.m(true);
            }
        }
    }

    public final void n0() {
        xu9 xu9Var = this.a;
        int i = xu9Var.C;
        int i2 = xu9Var.S;
        int i3 = ((i + i2) + xu9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.e0 != max) {
            l0(max);
        }
    }

    @Override // tt9
    public final void r(Canvas canvas) {
        n0();
        for (ut9 ut9Var : this.c0) {
            canvas.save();
            canvas.translate(ut9Var.d, Math.round((J() - ut9Var.c()) / 2.0f));
            ut9Var.a(canvas);
            canvas.restore();
        }
    }
}
