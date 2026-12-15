// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zd2 {
    public final yd2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public zd2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i;
        boolean z;
        yd2 yd2Var = this.a;
        yd2Var.A0(0);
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
            yd2Var.v0 = bm.M(60.0f) + yd2Var.v0;
            if (z4 != this.f) {
                this.f = 0;
                int E = ft8.E(75.0f, yd2Var.g7, i);
                float O = (yd2Var.g7 - bm.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(yd2.w0(5, ki6.M0(2131743111, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(yd2.w0(30, ki6.M0(2131745051, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(yd2.w0(31, ki6.M0(2131745052, "SharedContactAdd"), E, O));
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
        yd2 yd2Var = this.a;
        Drawable[] drawableArr = yd2Var.J2;
        hm hmVar = yd2Var.U0;
        ck9 ck9Var = yd2Var.v8;
        if (ck9Var == null) {
            ck9Var = new ck9(yd2Var);
            yd2Var.v8 = ck9Var;
        }
        int a = ck9Var.a(yd2Var.T5, yd2Var.Ba, yd2Var.Ca, yd2Var.ic, 4);
        if (yd2Var.Ya == null) {
            yd2Var.Ya = new e61(yd2Var, 2.0f, 2.0f);
        }
        int M = (int) (hmVar.L0 - bm.M(13.0f));
        int M2 = yd2Var.j7 - bm.M(62.0f);
        be9 be9Var = yd2Var.O;
        if (!be9Var.p) {
            M2 -= be9Var.n;
        }
        if (yd2Var.C7) {
            M2 -= bm.M(yd2Var.N3() ? 39.3f : 41.0f);
        }
        int i = M2;
        if (yd2Var.v2 == null) {
            yd2Var.v2 = new RectF();
        }
        float backgroundDrawableRight = (yd2Var.getBackgroundDrawableRight() - (bm.M(10.0f) + ((!yd2Var.T5.Q3() || yd2Var.F6 || yd2Var.J) ? 0 : bm.M(6.0f)))) - yd2Var.getExtraTextX();
        fe2 fe2Var = yd2Var.Ab;
        if (fe2Var.x0) {
            backgroundDrawableRight += fe2Var.i0;
        }
        yd2Var.v2.set(M, hmVar.M0 - bm.M(9.0f), backgroundDrawableRight, bm.M(38.0f) + i);
        float a2 = yd2Var.Ya.a(0.0125f);
        boolean z3 = a2 != 1.0f;
        if (z3) {
            canvas.save();
            canvas.scale(a2, a2, yd2Var.v2.centerX(), yd2Var.v2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            yd2Var.L2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (hmVar.M0 - bm.M(9.0f)), (int) backgroundDrawableRight, bm.M(38.0f) + i);
            if (yd2Var.I2 != gyb.p1(0.1f, yd2Var.v8.h())) {
                Drawable drawable2 = drawableArr[0];
                int p1 = gyb.p1(0.1f, yd2Var.v8.h());
                yd2Var.I2 = p1;
                gyb.F1(drawable2, p1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(joa.U0 / 3.0f);
        int i2 = (int) floor;
        float f3 = 1.0f;
        yd2Var.v8.c(floor, floor, floor, 1.0f, canvas, yd2Var.v2);
        yd2Var.v8.f(canvas, yd2Var.v2, 1.0f);
        gyb.L2.setColor(a);
        gyb.M2.setColor(gyb.u0(gyb.Rd, yd2Var.ic));
        if (yd2Var.T5.Q3()) {
            gyb.M2.setColor(gyb.u0(gyb.Qc, yd2Var.ic));
        } else {
            gyb.M2.setColor(gyb.u0(gyb.Pc, yd2Var.ic));
        }
        if (yd2Var.o2 != null) {
            canvas.save();
            canvas.translate(hmVar.L0 + hmVar.N0 + bm.M(9.0f), bm.M(27.0f) + yd2Var.mb);
            yd2Var.o2.draw(canvas);
            canvas.restore();
        }
        if (yd2Var.h3 != null) {
            canvas.save();
            canvas.translate(hmVar.L0 + hmVar.N0 + bm.M(9.0f), bm.M(50.0f) + yd2Var.mb);
            yd2Var.h3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            gyb.G2.setColor(a);
            gyb.W1.setColor(gyb.p1(0.1f, a));
            int alpha = gyb.G2.getAlpha();
            gyb.G2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(yd2Var.v2.left + bm.M(10.0f), bm.M(f) + i, yd2Var.v2.right - bm.M(7.0f), Math.max(1, bm.M(0.66f)) + bm.M(f) + i, gyb.G2);
            gyb.G2.setAlpha(alpha);
            int M3 = bm.M(f) + i;
            float M4 = bm.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            boolean z4 = arrayList2 != null && arrayList2.size() > 1;
            int i3 = yd2Var.v8.x;
            int i4 = 0;
            while (i4 < this.g.size()) {
                ud2 ud2Var = (ud2) this.g.get(i4);
                float f4 = ud2Var.b;
                RectF rectF = ud2Var.e;
                float min = Math.min(f4 + M4, yd2Var.v2.right);
                rectF.set(M4, M3, min, bm.M(36.0f) + M3);
                if (z4 && ud2Var.g == null) {
                    yd2Var.jb = i3;
                    z = false;
                    zv9 X = gyb.X(i3, 0, 0, i4 == this.g.size() - 1 ? i2 : 0, 0);
                    ud2Var.g = X;
                    X.setCallback(yd2Var);
                } else {
                    z = false;
                }
                zv9 zv9Var = ud2Var.g;
                float f5 = f3;
                if (zv9Var != null) {
                    zv9Var.setBounds((int) M4, M3, (int) min, bm.M(36.0f) + M3);
                    ud2Var.g.draw(canvas);
                }
                if (z3 || (e61Var = ud2Var.f) == null) {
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
                if (ud2Var.d != null) {
                    canvas.save();
                    canvas.translate(ud2Var.c + M4, bm.M(10.5f) + M3);
                    ud2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z2) {
                    canvas.restore();
                }
                M4 += ud2Var.b;
                i4++;
                f3 = f5;
            }
        }
        if (z3) {
            canvas.restore();
        }
    }
}
