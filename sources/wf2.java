// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wf2 {
    public final vf2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public wf2(vf2 vf2Var) {
        this.a = vf2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i;
        boolean z;
        vf2 vf2Var = this.a;
        vf2Var.B0(0);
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
            vf2Var.y0 = an.M(60.0f) + vf2Var.y0;
            if (z4 != this.f) {
                this.f = 0;
                int E = g09.E(75.0f, vf2Var.j7, i);
                float O = (vf2Var.j7 - an.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(vf2.x0(5, oo6.M0(2131743002, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(vf2.x0(30, oo6.M0(2131744973, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(vf2.x0(31, oo6.M0(2131744974, "SharedContactAdd"), E, O));
                }
            }
        }
    }

    public final void b(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        o71 o71Var;
        vf2 vf2Var = this.a;
        Drawable[] drawableArr = vf2Var.M2;
        jf2 jf2Var = vf2Var.X0;
        nr9 nr9Var = vf2Var.y8;
        if (nr9Var == null) {
            nr9Var = new nr9(vf2Var);
            vf2Var.y8 = nr9Var;
        }
        int a = nr9Var.a(vf2Var.W5, vf2Var.Ia, vf2Var.Ja, vf2Var.pc, 4);
        if (vf2Var.fb == null) {
            vf2Var.fb = new o71(vf2Var, 2.0f, 2.0f);
        }
        int M = (int) (jf2Var.O0 - an.M(13.0f));
        int M2 = vf2Var.m7 - an.M(62.0f);
        ll9 ll9Var = vf2Var.R;
        if (!ll9Var.p) {
            M2 -= ll9Var.n;
        }
        if (vf2Var.F7) {
            M2 -= an.M(vf2Var.Z3() ? 39.3f : 41.0f);
        }
        int i = M2;
        if (vf2Var.y2 == null) {
            vf2Var.y2 = new RectF();
        }
        float backgroundDrawableRight = (vf2Var.getBackgroundDrawableRight() - (an.M(10.0f) + ((!vf2Var.W5.a4() || vf2Var.I6 || vf2Var.M) ? 0 : an.M(6.0f)))) - vf2Var.getExtraTextX();
        cg2 cg2Var = vf2Var.Hb;
        if (cg2Var.x0) {
            backgroundDrawableRight += cg2Var.i0;
        }
        vf2Var.y2.set(M, jf2Var.P0 - an.M(9.0f), backgroundDrawableRight, an.M(38.0f) + i);
        float a2 = vf2Var.fb.a(0.0125f);
        boolean z3 = a2 != 1.0f;
        if (z3) {
            canvas.save();
            canvas.scale(a2, a2, vf2Var.y2.centerX(), vf2Var.y2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            vf2Var.O2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (jf2Var.P0 - an.M(9.0f)), (int) backgroundDrawableRight, an.M(38.0f) + i);
            if (vf2Var.L2 != fqd.q1(0.1f, vf2Var.y8.h())) {
                Drawable drawable2 = drawableArr[0];
                int q1 = fqd.q1(0.1f, vf2Var.y8.h());
                vf2Var.L2 = q1;
                fqd.G1(drawable2, q1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(pwa.U0 / 3.0f);
        int i2 = (int) floor;
        float f3 = 1.0f;
        vf2Var.y8.c(floor, floor, floor, 1.0f, canvas, vf2Var.y2);
        vf2Var.y8.f(canvas, vf2Var.y2, 1.0f);
        fqd.L2.setColor(a);
        fqd.M2.setColor(fqd.u0(fqd.Rd, vf2Var.pc));
        if (vf2Var.W5.a4()) {
            fqd.M2.setColor(fqd.u0(fqd.Qc, vf2Var.pc));
        } else {
            fqd.M2.setColor(fqd.u0(fqd.Pc, vf2Var.pc));
        }
        if (vf2Var.r2 != null) {
            canvas.save();
            canvas.translate(jf2Var.O0 + jf2Var.Q0 + an.M(9.0f), an.M(27.0f) + vf2Var.tb);
            vf2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (vf2Var.k3 != null) {
            canvas.save();
            canvas.translate(jf2Var.O0 + jf2Var.Q0 + an.M(9.0f), an.M(50.0f) + vf2Var.tb);
            vf2Var.k3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            fqd.G2.setColor(a);
            fqd.W1.setColor(fqd.q1(0.1f, a));
            int alpha = fqd.G2.getAlpha();
            fqd.G2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(vf2Var.y2.left + an.M(10.0f), an.M(f) + i, vf2Var.y2.right - an.M(7.0f), Math.max(1, an.M(0.66f)) + an.M(f) + i, fqd.G2);
            fqd.G2.setAlpha(alpha);
            int M3 = an.M(f) + i;
            float M4 = an.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            boolean z4 = arrayList2 != null && arrayList2.size() > 1;
            int i3 = vf2Var.y8.x;
            int i4 = 0;
            while (i4 < this.g.size()) {
                qf2 qf2Var = (qf2) this.g.get(i4);
                float f4 = qf2Var.b;
                RectF rectF = qf2Var.e;
                float min = Math.min(f4 + M4, vf2Var.y2.right);
                rectF.set(M4, M3, min, an.M(36.0f) + M3);
                if (z4 && qf2Var.g == null) {
                    vf2Var.qb = i3;
                    z = false;
                    f3a Y = fqd.Y(i3, 0, 0, i4 == this.g.size() - 1 ? i2 : 0, 0);
                    qf2Var.g = Y;
                    Y.setCallback(vf2Var);
                } else {
                    z = false;
                }
                f3a f3aVar = qf2Var.g;
                float f5 = f3;
                if (f3aVar != null) {
                    f3aVar.setBounds((int) M4, M3, (int) min, an.M(36.0f) + M3);
                    qf2Var.g.draw(canvas);
                }
                if (z3 || (o71Var = qf2Var.f) == null) {
                    z2 = z;
                    f2 = f5;
                } else {
                    f2 = o71Var.a(0.02f);
                    z2 = f2 != f5 ? true : z;
                }
                if (z2) {
                    canvas.save();
                    canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                }
                if (qf2Var.d != null) {
                    canvas.save();
                    canvas.translate(qf2Var.c + M4, an.M(10.5f) + M3);
                    qf2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z2) {
                    canvas.restore();
                }
                M4 += qf2Var.b;
                i4++;
                f3 = f5;
            }
        }
        if (z3) {
            canvas.restore();
        }
    }
}
