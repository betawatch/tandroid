// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xm9 extends vm9 {
    public final wm9[] X;
    public final int Y;
    public int Z;
    public wm9 a0;
    public wm9 b0;
    public final kk2 c0;

    public xm9(zn9 zn9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(zn9Var, rect, i);
        this.Z = -1;
        this.c0 = new kk2(new e29(this, (byte) 6));
        this.X = new wm9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            wm9[] wm9VarArr = this.X;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            wm9VarArr[i2] = new wm9(zn9Var, i, zn9Var.l(pageButton.text, zn9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, ekb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new j89(this, (byte) 12));
        }
        if (pageblockbuttonrow.align_left) {
            this.Y = 1;
        } else if (pageblockbuttonrow.align_center) {
            this.Y = 3;
        } else if (pageblockbuttonrow.align_right) {
            this.Y = 2;
        } else {
            this.Y = 4;
        }
        j0(i0());
    }

    @Override // vm9
    public final int H() {
        wm9[] wm9VarArr = this.X;
        int L = wm9VarArr.length == 0 ? hm.L(this.a.M + 18) : wm9VarArr[0].d();
        Rect rect = this.b;
        return hm.L(4.333f) + rect.top + L + rect.bottom;
    }

    @Override // vm9
    public final int J() {
        Rect rect = this.b;
        return i0() + rect.left + rect.right;
    }

    @Override // vm9
    public final boolean P() {
        return this.b0 != null;
    }

    @Override // vm9
    public final void S() {
        for (wm9 wm9Var : this.X) {
            wm9Var.a(this.W);
        }
    }

    @Override // vm9
    public final void U() {
        for (wm9 wm9Var : this.X) {
            wm9Var.a.f(this.W);
        }
    }

    @Override // vm9
    public final boolean X(MotionEvent motionEvent) {
        View view = this.W;
        if (view == null) {
            return false;
        }
        return this.c0.a(view, motionEvent);
    }

    public final wm9 h0(float f, float f2) {
        l0();
        wm9[] wm9VarArr = this.X;
        int L = wm9VarArr.length == 0 ? hm.L(this.a.M + 18) : wm9VarArr[0].d();
        float H = (H() - L) / 2.0f;
        if (f2 < H || f2 > H + L) {
            return null;
        }
        for (wm9 wm9Var : wm9VarArr) {
            if (f >= wm9Var.d && f <= r1 + wm9Var.e) {
                return wm9Var;
            }
        }
        return null;
    }

    public final int i0() {
        wm9[] wm9VarArr = this.X;
        int length = wm9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int L = (length - 1) * hm.L(7.0f);
        for (wm9 wm9Var : wm9VarArr) {
            L += wm9Var.i();
        }
        return Math.min(this.c, L);
    }

    public final void j0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.Z = i;
        wm9[] wm9VarArr = this.X;
        int length = wm9VarArr.length;
        if (length != 0) {
            int L = hm.L(7.0f);
            int i5 = (length - 1) * L;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (wm9 wm9Var : wm9VarArr) {
                int i7 = wm9Var.i();
                wm9Var.e = i7;
                i6 += i7;
            }
            int i8 = this.Y;
            if (i6 > max) {
                int i9 = 0;
                for (wm9 wm9Var2 : wm9VarArr) {
                    i9 += wm9Var2.e - wm9Var2.f();
                }
                if (i9 <= 0) {
                    for (wm9 wm9Var3 : wm9VarArr) {
                        wm9Var3.e = wm9Var3.f();
                    }
                } else {
                    int min = Math.min(i6 - max, i9);
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < wm9VarArr.length) {
                        wm9 wm9Var4 = wm9VarArr[i10];
                        int f = wm9Var4.e - wm9Var4.f();
                        if (i10 == wm9VarArr.length - 1) {
                            i4 = min - i11;
                            i3 = i10;
                        } else {
                            i3 = i10;
                            i4 = (int) ((min * f) / i9);
                        }
                        int min2 = Math.min(i4, f);
                        wm9Var4.e -= min2;
                        i11 += min2;
                        i10 = i3 + 1;
                    }
                }
            } else if (i8 == 4) {
                boolean[] zArr = new boolean[wm9VarArr.length];
                int length2 = wm9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i12 = max / length2;
                    z = false;
                    for (int i13 = 0; i13 < wm9VarArr.length; i13++) {
                        if (!zArr[i13] && (i2 = wm9VarArr[i13].e) > i12) {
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
                    for (int i16 = 0; i16 < wm9VarArr.length; i16++) {
                        if (!zArr[i16]) {
                            int i17 = i15 - 1;
                            wm9VarArr[i16].e = (i15 > 0 ? 1 : 0) + i14;
                            i15 = i17;
                        }
                    }
                }
            }
            for (wm9 wm9Var5 : wm9VarArr) {
                i5 += wm9Var5.e;
            }
            int F = um8.F(i8);
            int i18 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (wm9 wm9Var6 : wm9VarArr) {
                wm9Var6.d = i18;
                i18 += wm9Var6.e + L;
            }
        }
    }

    public final void k0(wm9 wm9Var) {
        wm9 wm9Var2 = this.a0;
        if (wm9Var2 != wm9Var) {
            if (wm9Var2 != null) {
                wm9Var2.n(false);
            }
            this.a0 = wm9Var;
            if (wm9Var != null) {
                wm9Var.n(true);
            }
        }
    }

    public final void l0() {
        zn9 zn9Var = this.a;
        int i = zn9Var.C;
        int i2 = zn9Var.S;
        int i3 = ((i + i2) + zn9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.Z != max) {
            j0(max);
        }
    }

    @Override // vm9
    public final void p(Canvas canvas) {
        l0();
        for (wm9 wm9Var : this.X) {
            canvas.save();
            canvas.translate(wm9Var.d, Math.round((H() - wm9Var.d()) / 2.0f));
            wm9Var.b(canvas);
            canvas.restore();
        }
    }
}
