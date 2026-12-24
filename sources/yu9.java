// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class yu9 extends wu9 {
    public final xu9[] Z;
    public final int a0;
    public int b0;
    public xu9 c0;
    public xu9 d0;
    public final nl2 e0;

    public yu9(aw9 aw9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(aw9Var, rect, i);
        this.b0 = -1;
        this.e0 = new nl2(new oq9((Object) this, (byte) 2));
        this.Z = new xu9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            xu9[] xu9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            xu9VarArr[i2] = new xu9(aw9Var, i, aw9Var.l(pageButton.text, aw9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, rtb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new j69(this, (byte) 26));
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

    @Override // wu9
    public final int J() {
        xu9[] xu9VarArr = this.Z;
        int M = xu9VarArr.length == 0 ? bm.M(this.a.M + 18) : xu9VarArr[0].c();
        Rect rect = this.b;
        return bm.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // wu9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // wu9
    public final boolean R() {
        return this.d0 != null;
    }

    @Override // wu9
    public final void U() {
        for (xu9 xu9Var : this.Z) {
            xu9Var.a.k(this.Y);
        }
    }

    @Override // wu9
    public final void W() {
        for (xu9 xu9Var : this.Z) {
            xu9Var.a.h(this.Y);
        }
    }

    @Override // wu9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view == null) {
            return false;
        }
        return this.e0.a(view, motionEvent);
    }

    public final xu9 j0(float f, float f2) {
        n0();
        xu9[] xu9VarArr = this.Z;
        int M = xu9VarArr.length == 0 ? bm.M(this.a.M + 18) : xu9VarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (xu9 xu9Var : xu9VarArr) {
            if (f >= xu9Var.d && f <= r1 + xu9Var.e) {
                return xu9Var;
            }
        }
        return null;
    }

    public final int k0() {
        xu9[] xu9VarArr = this.Z;
        int length = xu9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * bm.M(7.0f);
        for (xu9 xu9Var : xu9VarArr) {
            M += xu9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.b0 = i;
        xu9[] xu9VarArr = this.Z;
        int length = xu9VarArr.length;
        if (length != 0) {
            int M = bm.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (xu9 xu9Var : xu9VarArr) {
                int h = xu9Var.h();
                xu9Var.e = h;
                i6 += h;
            }
            int i7 = this.a0;
            if (i6 > max) {
                int i8 = 0;
                for (xu9 xu9Var2 : xu9VarArr) {
                    i8 += xu9Var2.e - xu9Var2.e();
                }
                if (i8 <= 0) {
                    for (xu9 xu9Var3 : xu9VarArr) {
                        xu9Var3.e = xu9Var3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < xu9VarArr.length) {
                        xu9 xu9Var4 = xu9VarArr[i9];
                        int e = xu9Var4.e - xu9Var4.e();
                        if (i9 == xu9VarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        xu9Var4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[xu9VarArr.length];
                int length2 = xu9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < xu9VarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = xu9VarArr[i12].e) > i11) {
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
                    for (int i15 = 0; i15 < xu9VarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            xu9VarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (xu9 xu9Var5 : xu9VarArr) {
                i5 += xu9Var5.e;
            }
            int F = vu8.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (xu9 xu9Var6 : xu9VarArr) {
                xu9Var6.d = i17;
                i17 += xu9Var6.e + M;
            }
        }
    }

    public final void m0(xu9 xu9Var) {
        xu9 xu9Var2 = this.c0;
        if (xu9Var2 != xu9Var) {
            if (xu9Var2 != null) {
                xu9Var2.m(false);
            }
            this.c0 = xu9Var;
            if (xu9Var != null) {
                xu9Var.m(true);
            }
        }
    }

    public final void n0() {
        aw9 aw9Var = this.a;
        int i = aw9Var.C;
        int i2 = aw9Var.S;
        int i3 = ((i + i2) + aw9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override // wu9
    public final void r(Canvas canvas) {
        n0();
        for (xu9 xu9Var : this.Z) {
            canvas.save();
            canvas.translate(xu9Var.d, Math.round((J() - xu9Var.c()) / 2.0f));
            xu9Var.a(canvas);
            canvas.restore();
        }
    }
}
