// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zo9 extends xo9 {
    public final yo9[] Z;
    public final int a0;
    public int b0;
    public yo9 c0;
    public yo9 d0;
    public final fk2 e0;

    public zo9(bq9 bq9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(bq9Var, rect, i);
        this.b0 = -1;
        this.e0 = new fk2(new ru8(this, (byte) 8));
        this.Z = new yo9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            yo9[] yo9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            yo9VarArr[i2] = new yo9(bq9Var, i, bq9Var.l(pageButton.text, bq9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, hmb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new v89(this, (byte) 15));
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

    @Override // xo9
    public final int J() {
        yo9[] yo9VarArr = this.Z;
        int M = yo9VarArr.length == 0 ? gl.M(this.a.M + 18) : yo9VarArr[0].d();
        Rect rect = this.b;
        return gl.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // xo9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // xo9
    public final boolean R() {
        return this.d0 != null;
    }

    @Override // xo9
    public final void U() {
        for (yo9 yo9Var : this.Z) {
            yo9Var.a(this.Y);
        }
    }

    @Override // xo9
    public final void W() {
        for (yo9 yo9Var : this.Z) {
            yo9Var.a.h(this.Y);
        }
    }

    @Override // xo9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view == null) {
            return false;
        }
        return this.e0.a(view, motionEvent);
    }

    public final yo9 j0(float f, float f2) {
        n0();
        yo9[] yo9VarArr = this.Z;
        int M = yo9VarArr.length == 0 ? gl.M(this.a.M + 18) : yo9VarArr[0].d();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (yo9 yo9Var : yo9VarArr) {
            if (f >= yo9Var.d && f <= r1 + yo9Var.e) {
                return yo9Var;
            }
        }
        return null;
    }

    public final int k0() {
        yo9[] yo9VarArr = this.Z;
        int length = yo9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * gl.M(7.0f);
        for (yo9 yo9Var : yo9VarArr) {
            M += yo9Var.i();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.b0 = i;
        yo9[] yo9VarArr = this.Z;
        int length = yo9VarArr.length;
        if (length != 0) {
            int M = gl.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (yo9 yo9Var : yo9VarArr) {
                int i7 = yo9Var.i();
                yo9Var.e = i7;
                i6 += i7;
            }
            int i8 = this.a0;
            if (i6 > max) {
                int i9 = 0;
                for (yo9 yo9Var2 : yo9VarArr) {
                    i9 += yo9Var2.e - yo9Var2.f();
                }
                if (i9 <= 0) {
                    for (yo9 yo9Var3 : yo9VarArr) {
                        yo9Var3.e = yo9Var3.f();
                    }
                } else {
                    int min = Math.min(i6 - max, i9);
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < yo9VarArr.length) {
                        yo9 yo9Var4 = yo9VarArr[i10];
                        int f = yo9Var4.e - yo9Var4.f();
                        if (i10 == yo9VarArr.length - 1) {
                            i4 = min - i11;
                            i3 = i10;
                        } else {
                            i3 = i10;
                            i4 = (int) ((min * f) / i9);
                        }
                        int min2 = Math.min(i4, f);
                        yo9Var4.e -= min2;
                        i11 += min2;
                        i10 = i3 + 1;
                    }
                }
            } else if (i8 == 4) {
                boolean[] zArr = new boolean[yo9VarArr.length];
                int length2 = yo9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i12 = max / length2;
                    z = false;
                    for (int i13 = 0; i13 < yo9VarArr.length; i13++) {
                        if (!zArr[i13] && (i2 = yo9VarArr[i13].e) > i12) {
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
                    for (int i16 = 0; i16 < yo9VarArr.length; i16++) {
                        if (!zArr[i16]) {
                            int i17 = i15 - 1;
                            yo9VarArr[i16].e = (i15 > 0 ? 1 : 0) + i14;
                            i15 = i17;
                        }
                    }
                }
            }
            for (yo9 yo9Var5 : yo9VarArr) {
                i5 += yo9Var5.e;
            }
            int F = zo8.F(i8);
            int i18 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (yo9 yo9Var6 : yo9VarArr) {
                yo9Var6.d = i18;
                i18 += yo9Var6.e + M;
            }
        }
    }

    public final void m0(yo9 yo9Var) {
        yo9 yo9Var2 = this.c0;
        if (yo9Var2 != yo9Var) {
            if (yo9Var2 != null) {
                yo9Var2.n(false);
            }
            this.c0 = yo9Var;
            if (yo9Var != null) {
                yo9Var.n(true);
            }
        }
    }

    public final void n0() {
        bq9 bq9Var = this.a;
        int i = bq9Var.C;
        int i2 = bq9Var.S;
        int i3 = ((i + i2) + bq9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override // xo9
    public final void r(Canvas canvas) {
        n0();
        for (yo9 yo9Var : this.Z) {
            canvas.save();
            canvas.translate(yo9Var.d, Math.round((J() - yo9Var.d()) / 2.0f));
            yo9Var.b(canvas);
            canvas.restore();
        }
    }
}
