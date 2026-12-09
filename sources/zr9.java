// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zr9 extends xr9 {
    public final yr9[] Z;
    public final int a0;
    public int b0;
    public yr9 c0;
    public yr9 d0;
    public final bl2 e0;

    public zr9(bt9 bt9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(bt9Var, rect, i);
        this.b0 = -1;
        this.e0 = new bl2(new n19(this, (byte) 7));
        this.Z = new yr9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            yr9[] yr9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            yr9VarArr[i2] = new yr9(bt9Var, i, bt9Var.l(pageButton.text, bt9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, rpb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new o39(this, (byte) 25));
        }
        if (pageblockbuttonrow.align_left) {
            this.a0 = 1;
        } else if (pageblockbuttonrow.align_center) {
            this.a0 = 3;
        } else if (pageblockbuttonrow.align_right) {
            this.a0 = 2;
        } else {
            this.a0 = 4;
        }
        l0(k0());
    }

    @Override // xr9
    public final int J() {
        yr9[] yr9VarArr = this.Z;
        int M = yr9VarArr.length == 0 ? bm.M(this.a.M + 18) : yr9VarArr[0].d();
        Rect rect = this.b;
        return bm.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // xr9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // xr9
    public final boolean R() {
        return this.d0 != null;
    }

    @Override // xr9
    public final void U() {
        for (yr9 yr9Var : this.Z) {
            yr9Var.a(this.Y);
        }
    }

    @Override // xr9
    public final void W() {
        for (yr9 yr9Var : this.Z) {
            yr9Var.a.h(this.Y);
        }
    }

    @Override // xr9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view == null) {
            return false;
        }
        return this.e0.a(view, motionEvent);
    }

    public final yr9 j0(float f, float f2) {
        n0();
        yr9[] yr9VarArr = this.Z;
        int M = yr9VarArr.length == 0 ? bm.M(this.a.M + 18) : yr9VarArr[0].d();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (yr9 yr9Var : yr9VarArr) {
            if (f >= yr9Var.d && f <= r1 + yr9Var.e) {
                return yr9Var;
            }
        }
        return null;
    }

    public final int k0() {
        yr9[] yr9VarArr = this.Z;
        int length = yr9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * bm.M(7.0f);
        for (yr9 yr9Var : yr9VarArr) {
            M += yr9Var.i();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.b0 = i;
        yr9[] yr9VarArr = this.Z;
        int length = yr9VarArr.length;
        if (length != 0) {
            int M = bm.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (yr9 yr9Var : yr9VarArr) {
                int i7 = yr9Var.i();
                yr9Var.e = i7;
                i6 += i7;
            }
            int i8 = this.a0;
            if (i6 > max) {
                int i9 = 0;
                for (yr9 yr9Var2 : yr9VarArr) {
                    i9 += yr9Var2.e - yr9Var2.f();
                }
                if (i9 <= 0) {
                    for (yr9 yr9Var3 : yr9VarArr) {
                        yr9Var3.e = yr9Var3.f();
                    }
                } else {
                    int min = Math.min(i6 - max, i9);
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < yr9VarArr.length) {
                        yr9 yr9Var4 = yr9VarArr[i10];
                        int f = yr9Var4.e - yr9Var4.f();
                        if (i10 == yr9VarArr.length - 1) {
                            i4 = min - i11;
                            i3 = i10;
                        } else {
                            i3 = i10;
                            i4 = (int) ((min * f) / i9);
                        }
                        int min2 = Math.min(i4, f);
                        yr9Var4.e -= min2;
                        i11 += min2;
                        i10 = i3 + 1;
                    }
                }
            } else if (i8 == 4) {
                boolean[] zArr = new boolean[yr9VarArr.length];
                int length2 = yr9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i12 = max / length2;
                    z = false;
                    for (int i13 = 0; i13 < yr9VarArr.length; i13++) {
                        if (!zArr[i13] && (i2 = yr9VarArr[i13].e) > i12) {
                            zArr[i13] = true;
                            max -= i2;
                            length2--;
                            z = true;
                        }
                    }
                }
                if (length2 > 0) {
                    int i14 = max / length2;
                    int i15 = max - (length2 * i14);
                    for (int i16 = 0; i16 < yr9VarArr.length; i16++) {
                        if (!zArr[i16]) {
                            int i17 = i15 - 1;
                            yr9VarArr[i16].e = (i15 > 0 ? 1 : 0) + i14;
                            i15 = i17;
                        }
                    }
                }
            }
            for (yr9 yr9Var5 : yr9VarArr) {
                i5 += yr9Var5.e;
            }
            int F = js8.F(i8);
            int i18 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (yr9 yr9Var6 : yr9VarArr) {
                yr9Var6.d = i18;
                i18 += yr9Var6.e + M;
            }
        }
    }

    public final void m0(yr9 yr9Var) {
        yr9 yr9Var2 = this.c0;
        if (yr9Var2 != yr9Var) {
            if (yr9Var2 != null) {
                yr9Var2.n(false);
            }
            this.c0 = yr9Var;
            if (yr9Var != null) {
                yr9Var.n(true);
            }
        }
    }

    public final void n0() {
        bt9 bt9Var = this.a;
        int i = bt9Var.C;
        int i2 = bt9Var.S;
        int i3 = ((i + i2) + bt9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override // xr9
    public final void r(Canvas canvas) {
        n0();
        for (yr9 yr9Var : this.Z) {
            canvas.save();
            canvas.translate(yr9Var.d, Math.round((J() - yr9Var.d()) / 2.0f));
            yr9Var.b(canvas);
            canvas.restore();
        }
    }
}
