// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xf2 {
    public final wf2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public xf2(wf2 wf2Var) {
        this.a = wf2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i;
        boolean z;
        wf2 wf2Var = this.a;
        wf2Var.B0(0);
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
            wf2Var.y0 = an.M(60.0f) + wf2Var.y0;
            if (z4 != this.f) {
                this.f = 0;
                int E = g19.E(75.0f, wf2Var.j7, i);
                float O = (wf2Var.j7 - an.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(wf2.x0(5, qo6.M0(2131743002, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(wf2.x0(30, qo6.M0(2131744973, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(wf2.x0(31, qo6.M0(2131744974, "SharedContactAdd"), E, O));
                }
            }
        }
    }

    public final void b(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        p71 p71Var;
        wf2 wf2Var = this.a;
        Drawable[] drawableArr = wf2Var.M2;
        kf2 kf2Var = wf2Var.X0;
        ms9 ms9Var = wf2Var.y8;
        if (ms9Var == null) {
            ms9Var = new ms9(wf2Var);
            wf2Var.y8 = ms9Var;
        }
        int a = ms9Var.a(wf2Var.W5, wf2Var.Ia, wf2Var.Ja, wf2Var.pc, 4);
        if (wf2Var.fb == null) {
            wf2Var.fb = new p71(wf2Var, 2.0f, 2.0f);
        }
        int M = (int) (kf2Var.O0 - an.M(13.0f));
        int M2 = wf2Var.m7 - an.M(62.0f);
        km9 km9Var = wf2Var.R;
        if (!km9Var.p) {
            M2 -= km9Var.n;
        }
        if (wf2Var.F7) {
            M2 -= an.M(wf2Var.Z3() ? 39.3f : 41.0f);
        }
        int i = M2;
        if (wf2Var.y2 == null) {
            wf2Var.y2 = new RectF();
        }
        float backgroundDrawableRight = (wf2Var.getBackgroundDrawableRight() - (an.M(10.0f) + ((!wf2Var.W5.a4() || wf2Var.I6 || wf2Var.M) ? 0 : an.M(6.0f)))) - wf2Var.getExtraTextX();
        dg2 dg2Var = wf2Var.Hb;
        if (dg2Var.x0) {
            backgroundDrawableRight += dg2Var.i0;
        }
        wf2Var.y2.set(M, kf2Var.P0 - an.M(9.0f), backgroundDrawableRight, an.M(38.0f) + i);
        float a2 = wf2Var.fb.a(0.0125f);
        boolean z3 = a2 != 1.0f;
        if (z3) {
            canvas.save();
            canvas.scale(a2, a2, wf2Var.y2.centerX(), wf2Var.y2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            wf2Var.O2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (kf2Var.P0 - an.M(9.0f)), (int) backgroundDrawableRight, an.M(38.0f) + i);
            if (wf2Var.L2 != ord.q1(0.1f, wf2Var.y8.h())) {
                Drawable drawable2 = drawableArr[0];
                int q1 = ord.q1(0.1f, wf2Var.y8.h());
                wf2Var.L2 = q1;
                ord.G1(drawable2, q1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(pxa.U0 / 3.0f);
        int i2 = (int) floor;
        float f3 = 1.0f;
        wf2Var.y8.c(floor, floor, floor, 1.0f, canvas, wf2Var.y2);
        wf2Var.y8.f(canvas, wf2Var.y2, 1.0f);
        ord.L2.setColor(a);
        ord.M2.setColor(ord.u0(ord.Rd, wf2Var.pc));
        if (wf2Var.W5.a4()) {
            ord.M2.setColor(ord.u0(ord.Qc, wf2Var.pc));
        } else {
            ord.M2.setColor(ord.u0(ord.Pc, wf2Var.pc));
        }
        if (wf2Var.r2 != null) {
            canvas.save();
            canvas.translate(kf2Var.O0 + kf2Var.Q0 + an.M(9.0f), an.M(27.0f) + wf2Var.tb);
            wf2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (wf2Var.k3 != null) {
            canvas.save();
            canvas.translate(kf2Var.O0 + kf2Var.Q0 + an.M(9.0f), an.M(50.0f) + wf2Var.tb);
            wf2Var.k3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            ord.G2.setColor(a);
            ord.W1.setColor(ord.q1(0.1f, a));
            int alpha = ord.G2.getAlpha();
            ord.G2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(wf2Var.y2.left + an.M(10.0f), an.M(f) + i, wf2Var.y2.right - an.M(7.0f), Math.max(1, an.M(0.66f)) + an.M(f) + i, ord.G2);
            ord.G2.setAlpha(alpha);
            int M3 = an.M(f) + i;
            float M4 = an.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            boolean z4 = arrayList2 != null && arrayList2.size() > 1;
            int i3 = wf2Var.y8.x;
            int i4 = 0;
            while (i4 < this.g.size()) {
                rf2 rf2Var = (rf2) this.g.get(i4);
                float f4 = rf2Var.b;
                RectF rectF = rf2Var.e;
                float min = Math.min(f4 + M4, wf2Var.y2.right);
                rectF.set(M4, M3, min, an.M(36.0f) + M3);
                if (z4 && rf2Var.g == null) {
                    wf2Var.qb = i3;
                    z = false;
                    e4a Y = ord.Y(i3, 0, 0, i4 == this.g.size() - 1 ? i2 : 0, 0);
                    rf2Var.g = Y;
                    Y.setCallback(wf2Var);
                } else {
                    z = false;
                }
                e4a e4aVar = rf2Var.g;
                float f5 = f3;
                if (e4aVar != null) {
                    e4aVar.setBounds((int) M4, M3, (int) min, an.M(36.0f) + M3);
                    rf2Var.g.draw(canvas);
                }
                if (z3 || (p71Var = rf2Var.f) == null) {
                    z2 = z;
                    f2 = f5;
                } else {
                    f2 = p71Var.a(0.02f);
                    z2 = f2 != f5 ? true : z;
                }
                if (z2) {
                    canvas.save();
                    canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                }
                if (rf2Var.d != null) {
                    canvas.save();
                    canvas.translate(rf2Var.c + M4, an.M(10.5f) + M3);
                    rf2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z2) {
                    canvas.restore();
                }
                M4 += rf2Var.b;
                i4++;
                f3 = f5;
            }
        }
        if (z3) {
            canvas.restore();
        }
    }
}
