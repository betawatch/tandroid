// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xo9 extends vo9 {
    public final wo9[] Z;
    public final int a0;
    public int b0;
    public wo9 c0;
    public wo9 d0;
    public final fk2 e0;

    public xo9(zp9 zp9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(zp9Var, rect, i);
        this.b0 = -1;
        this.e0 = new fk2(new qu8(this, (byte) 8));
        this.Z = new wo9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            wo9[] wo9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            wo9VarArr[i2] = new wo9(zp9Var, i, zp9Var.l(pageButton.text, zp9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, gmb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new ba9(this, (byte) 13));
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

    @Override // vo9
    public final int J() {
        wo9[] wo9VarArr = this.Z;
        int M = wo9VarArr.length == 0 ? gl.M(this.a.M + 18) : wo9VarArr[0].d();
        Rect rect = this.b;
        return gl.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // vo9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // vo9
    public final boolean R() {
        return this.d0 != null;
    }

    @Override // vo9
    public final void U() {
        for (wo9 wo9Var : this.Z) {
            wo9Var.a(this.Y);
        }
    }

    @Override // vo9
    public final void W() {
        for (wo9 wo9Var : this.Z) {
            wo9Var.a.h(this.Y);
        }
    }

    @Override // vo9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view == null) {
            return false;
        }
        return this.e0.a(view, motionEvent);
    }

    public final wo9 j0(float f, float f2) {
        n0();
        wo9[] wo9VarArr = this.Z;
        int M = wo9VarArr.length == 0 ? gl.M(this.a.M + 18) : wo9VarArr[0].d();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (wo9 wo9Var : wo9VarArr) {
            if (f >= wo9Var.d && f <= r1 + wo9Var.e) {
                return wo9Var;
            }
        }
        return null;
    }

    public final int k0() {
        wo9[] wo9VarArr = this.Z;
        int length = wo9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * gl.M(7.0f);
        for (wo9 wo9Var : wo9VarArr) {
            M += wo9Var.i();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.b0 = i;
        wo9[] wo9VarArr = this.Z;
        int length = wo9VarArr.length;
        if (length != 0) {
            int M = gl.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (wo9 wo9Var : wo9VarArr) {
                int i7 = wo9Var.i();
                wo9Var.e = i7;
                i6 += i7;
            }
            int i8 = this.a0;
            if (i6 > max) {
                int i9 = 0;
                for (wo9 wo9Var2 : wo9VarArr) {
                    i9 += wo9Var2.e - wo9Var2.f();
                }
                if (i9 <= 0) {
                    for (wo9 wo9Var3 : wo9VarArr) {
                        wo9Var3.e = wo9Var3.f();
                    }
                } else {
                    int min = Math.min(i6 - max, i9);
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < wo9VarArr.length) {
                        wo9 wo9Var4 = wo9VarArr[i10];
                        int f = wo9Var4.e - wo9Var4.f();
                        if (i10 == wo9VarArr.length - 1) {
                            i4 = min - i11;
                            i3 = i10;
                        } else {
                            i3 = i10;
                            i4 = (int) ((min * f) / i9);
                        }
                        int min2 = Math.min(i4, f);
                        wo9Var4.e -= min2;
                        i11 += min2;
                        i10 = i3 + 1;
                    }
                }
            } else if (i8 == 4) {
                boolean[] zArr = new boolean[wo9VarArr.length];
                int length2 = wo9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i12 = max / length2;
                    z = false;
                    for (int i13 = 0; i13 < wo9VarArr.length; i13++) {
                        if (!zArr[i13] && (i2 = wo9VarArr[i13].e) > i12) {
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
                    for (int i16 = 0; i16 < wo9VarArr.length; i16++) {
                        if (!zArr[i16]) {
                            int i17 = i15 - 1;
                            wo9VarArr[i16].e = (i15 > 0 ? 1 : 0) + i14;
                            i15 = i17;
                        }
                    }
                }
            }
            for (wo9 wo9Var5 : wo9VarArr) {
                i5 += wo9Var5.e;
            }
            int F = yo8.F(i8);
            int i18 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (wo9 wo9Var6 : wo9VarArr) {
                wo9Var6.d = i18;
                i18 += wo9Var6.e + M;
            }
        }
    }

    public final void m0(wo9 wo9Var) {
        wo9 wo9Var2 = this.c0;
        if (wo9Var2 != wo9Var) {
            if (wo9Var2 != null) {
                wo9Var2.n(false);
            }
            this.c0 = wo9Var;
            if (wo9Var != null) {
                wo9Var.n(true);
            }
        }
    }

    public final void n0() {
        zp9 zp9Var = this.a;
        int i = zp9Var.C;
        int i2 = zp9Var.S;
        int i3 = ((i + i2) + zp9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override // vo9
    public final void r(Canvas canvas) {
        n0();
        for (wo9 wo9Var : this.Z) {
            canvas.save();
            canvas.translate(wo9Var.d, Math.round((J() - wo9Var.d()) / 2.0f));
            wo9Var.b(canvas);
            canvas.restore();
        }
    }
}
