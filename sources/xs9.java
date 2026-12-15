// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xs9 extends vs9 {
    public final ws9[] Z;
    public final int a0;
    public int b0;
    public ws9 c0;
    public ws9 d0;
    public final nl2 e0;

    public xs9(zt9 zt9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(zt9Var, rect, i);
        this.b0 = -1;
        this.e0 = new nl2(new uz8(this, (byte) 8));
        this.Z = new ws9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            ws9[] ws9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            ws9VarArr[i2] = new ws9(zt9Var, i, zt9Var.l(pageButton.text, zt9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, yqb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new f49(this, (byte) 26));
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

    @Override // vs9
    public final int J() {
        ws9[] ws9VarArr = this.Z;
        int M = ws9VarArr.length == 0 ? bm.M(this.a.M + 18) : ws9VarArr[0].d();
        Rect rect = this.b;
        return bm.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // vs9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // vs9
    public final boolean R() {
        return this.d0 != null;
    }

    @Override // vs9
    public final void U() {
        for (ws9 ws9Var : this.Z) {
            ws9Var.a(this.Y);
        }
    }

    @Override // vs9
    public final void W() {
        for (ws9 ws9Var : this.Z) {
            ws9Var.a.h(this.Y);
        }
    }

    @Override // vs9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view == null) {
            return false;
        }
        return this.e0.a(view, motionEvent);
    }

    public final ws9 j0(float f, float f2) {
        n0();
        ws9[] ws9VarArr = this.Z;
        int M = ws9VarArr.length == 0 ? bm.M(this.a.M + 18) : ws9VarArr[0].d();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (ws9 ws9Var : ws9VarArr) {
            if (f >= ws9Var.d && f <= r1 + ws9Var.e) {
                return ws9Var;
            }
        }
        return null;
    }

    public final int k0() {
        ws9[] ws9VarArr = this.Z;
        int length = ws9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * bm.M(7.0f);
        for (ws9 ws9Var : ws9VarArr) {
            M += ws9Var.i();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.b0 = i;
        ws9[] ws9VarArr = this.Z;
        int length = ws9VarArr.length;
        if (length != 0) {
            int M = bm.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (ws9 ws9Var : ws9VarArr) {
                int i7 = ws9Var.i();
                ws9Var.e = i7;
                i6 += i7;
            }
            int i8 = this.a0;
            if (i6 > max) {
                int i9 = 0;
                for (ws9 ws9Var2 : ws9VarArr) {
                    i9 += ws9Var2.e - ws9Var2.f();
                }
                if (i9 <= 0) {
                    for (ws9 ws9Var3 : ws9VarArr) {
                        ws9Var3.e = ws9Var3.f();
                    }
                } else {
                    int min = Math.min(i6 - max, i9);
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < ws9VarArr.length) {
                        ws9 ws9Var4 = ws9VarArr[i10];
                        int f = ws9Var4.e - ws9Var4.f();
                        if (i10 == ws9VarArr.length - 1) {
                            i4 = min - i11;
                            i3 = i10;
                        } else {
                            i3 = i10;
                            i4 = (int) ((min * f) / i9);
                        }
                        int min2 = Math.min(i4, f);
                        ws9Var4.e -= min2;
                        i11 += min2;
                        i10 = i3 + 1;
                    }
                }
            } else if (i8 == 4) {
                boolean[] zArr = new boolean[ws9VarArr.length];
                int length2 = ws9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i12 = max / length2;
                    z = false;
                    for (int i13 = 0; i13 < ws9VarArr.length; i13++) {
                        if (!zArr[i13] && (i2 = ws9VarArr[i13].e) > i12) {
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
                    for (int i16 = 0; i16 < ws9VarArr.length; i16++) {
                        if (!zArr[i16]) {
                            int i17 = i15 - 1;
                            ws9VarArr[i16].e = (i15 > 0 ? 1 : 0) + i14;
                            i15 = i17;
                        }
                    }
                }
            }
            for (ws9 ws9Var5 : ws9VarArr) {
                i5 += ws9Var5.e;
            }
            int F = zs8.F(i8);
            int i18 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (ws9 ws9Var6 : ws9VarArr) {
                ws9Var6.d = i18;
                i18 += ws9Var6.e + M;
            }
        }
    }

    public final void m0(ws9 ws9Var) {
        ws9 ws9Var2 = this.c0;
        if (ws9Var2 != ws9Var) {
            if (ws9Var2 != null) {
                ws9Var2.n(false);
            }
            this.c0 = ws9Var;
            if (ws9Var != null) {
                ws9Var.n(true);
            }
        }
    }

    public final void n0() {
        zt9 zt9Var = this.a;
        int i = zt9Var.C;
        int i2 = zt9Var.S;
        int i3 = ((i + i2) + zt9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override // vs9
    public final void r(Canvas canvas) {
        n0();
        for (ws9 ws9Var : this.Z) {
            canvas.save();
            canvas.translate(ws9Var.d, Math.round((J() - ws9Var.d()) / 2.0f));
            ws9Var.b(canvas);
            canvas.restore();
        }
    }
}
