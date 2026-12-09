// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wd2 {
    public final vd2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public wd2(vd2 vd2Var) {
        this.a = vd2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i;
        boolean z;
        vd2 vd2Var = this.a;
        vd2Var.A0(0);
        if (this.b) {
            boolean z2 = this.d;
            if (this.c) {
                boolean z3 = (z2 ? 1 : 0) | 2;
                i = (z2 ? 1 : 0) + 1;
                z = z3;
            } else {
                i = z2 ? 1 : 0;
                z = z2;
            }
            boolean z4 = z;
            if (this.e) {
                i++;
                z4 = (z ? 1 : 0) | 4;
            }
            if (i == 0) {
                this.g = null;
                this.f = 0;
                return;
            }
            vd2Var.u0 = bm.M(60.0f) + vd2Var.u0;
            if (z4 != this.f) {
                this.f = 0;
                int E = js8.E(75.0f, vd2Var.d7, i);
                float O = (vd2Var.d7 - bm.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(vd2.v0(5, kh6.M0(2131743141, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(vd2.v0(30, kh6.M0(2131745081, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(vd2.v0(31, kh6.M0(2131745082, "SharedContactAdd"), E, O));
                }
            }
        }
    }

    public final void b(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        e61 e61Var;
        vd2 vd2Var = this.a;
        Drawable[] drawableArr = vd2Var.I2;
        hm hmVar = vd2Var.T0;
        dj9 dj9Var = vd2Var.s8;
        if (dj9Var == null) {
            dj9Var = new dj9(vd2Var);
            vd2Var.s8 = dj9Var;
        }
        int a = dj9Var.a(vd2Var.S5, vd2Var.ya, vd2Var.za, vd2Var.fc, 4);
        if (vd2Var.Va == null) {
            vd2Var.Va = new e61(vd2Var, 2.0f, 2.0f);
        }
        int M = (int) (hmVar.L0 - bm.M(13.0f));
        int M2 = vd2Var.g7 - bm.M(62.0f);
        cd9 cd9Var = vd2Var.N;
        if (!cd9Var.p) {
            M2 -= cd9Var.n;
        }
        if (vd2Var.z7) {
            M2 -= bm.M(vd2Var.G3() ? 39.3f : 41.0f);
        }
        int i = M2;
        if (vd2Var.u2 == null) {
            vd2Var.u2 = new RectF();
        }
        float backgroundDrawableRight = (vd2Var.getBackgroundDrawableRight() - (bm.M(10.0f) + ((!vd2Var.S5.P3() || vd2Var.E6 || vd2Var.J) ? 0 : bm.M(6.0f)))) - vd2Var.getExtraTextX();
        ce2 ce2Var = vd2Var.xb;
        if (ce2Var.x0) {
            backgroundDrawableRight += ce2Var.i0;
        }
        vd2Var.u2.set(M, hmVar.M0 - bm.M(9.0f), backgroundDrawableRight, bm.M(38.0f) + i);
        float a2 = vd2Var.Va.a(0.0125f);
        boolean z3 = a2 != 1.0f;
        if (z3) {
            canvas.save();
            canvas.scale(a2, a2, vd2Var.u2.centerX(), vd2Var.u2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            vd2Var.K2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (hmVar.M0 - bm.M(9.0f)), (int) backgroundDrawableRight, bm.M(38.0f) + i);
            if (vd2Var.H2 != nwb.r1(0.1f, vd2Var.s8.h())) {
                Drawable drawable2 = drawableArr[0];
                int r1 = nwb.r1(0.1f, vd2Var.s8.h());
                vd2Var.H2 = r1;
                nwb.H1(drawable2, r1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(bna.T0 / 3.0f);
        int i2 = (int) floor;
        float f3 = 1.0f;
        vd2Var.s8.c(floor, floor, floor, 1.0f, canvas, vd2Var.u2);
        vd2Var.s8.f(canvas, vd2Var.u2, 1.0f);
        nwb.R2.setColor(a);
        nwb.S2.setColor(nwb.w0(nwb.Xd, vd2Var.fc));
        if (vd2Var.S5.P3()) {
            nwb.S2.setColor(nwb.w0(nwb.Wc, vd2Var.fc));
        } else {
            nwb.S2.setColor(nwb.w0(nwb.Vc, vd2Var.fc));
        }
        if (vd2Var.n2 != null) {
            canvas.save();
            canvas.translate(hmVar.L0 + hmVar.N0 + bm.M(9.0f), bm.M(27.0f) + vd2Var.jb);
            vd2Var.n2.draw(canvas);
            canvas.restore();
        }
        if (vd2Var.g3 != null) {
            canvas.save();
            canvas.translate(hmVar.L0 + hmVar.N0 + bm.M(9.0f), bm.M(50.0f) + vd2Var.jb);
            vd2Var.g3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            nwb.M2.setColor(a);
            nwb.Y1.setColor(nwb.r1(0.1f, a));
            int alpha = nwb.M2.getAlpha();
            nwb.M2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(vd2Var.u2.left + bm.M(10.0f), bm.M(f) + i, vd2Var.u2.right - bm.M(7.0f), Math.max(1, bm.M(0.66f)) + bm.M(f) + i, nwb.M2);
            nwb.M2.setAlpha(alpha);
            int M3 = bm.M(f) + i;
            float M4 = bm.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            boolean z4 = arrayList2 != null && arrayList2.size() > 1;
            int i3 = vd2Var.s8.x;
            int i4 = 0;
            while (i4 < this.g.size()) {
                rd2 rd2Var = (rd2) this.g.get(i4);
                float f4 = rd2Var.b;
                RectF rectF = rd2Var.e;
                float min = Math.min(f4 + M4, vd2Var.u2.right);
                rectF.set(M4, M3, min, bm.M(36.0f) + M3);
                if (z4 && rd2Var.g == null) {
                    vd2Var.gb = i3;
                    z = false;
                    pg0 a0 = nwb.a0(i3, 0, 0, i4 == this.g.size() - 1 ? i2 : 0, 0);
                    rd2Var.g = a0;
                    a0.setCallback(vd2Var);
                } else {
                    z = false;
                }
                pg0 pg0Var = rd2Var.g;
                float f5 = f3;
                if (pg0Var != null) {
                    pg0Var.setBounds((int) M4, M3, (int) min, bm.M(36.0f) + M3);
                    rd2Var.g.draw(canvas);
                }
                if (z3 || (e61Var = rd2Var.f) == null) {
                    z2 = z;
                    f2 = f5;
                } else {
                    f2 = e61Var.a(0.02f);
                    z2 = f2 != f5 ? true : z;
                }
                if (z2) {
                    canvas.save();
                    canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                }
                if (rd2Var.d != null) {
                    canvas.save();
                    canvas.translate(rd2Var.c + M4, bm.M(10.5f) + M3);
                    rd2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z2) {
                    canvas.restore();
                }
                M4 += rd2Var.b;
                i4++;
                f3 = f5;
            }
        }
        if (z3) {
            canvas.restore();
        }
    }
}
