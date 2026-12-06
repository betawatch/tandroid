// default package

import android.R;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wr4 {
    public final qd2 a;
    public final z51 d;
    public int f;
    public kg0 g;
    public lf6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public wr4(qd2 qd2Var) {
        this.a = qd2Var;
        this.d = new z51(qd2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        kg0 kg0Var = this.g;
        Rect rect = this.c;
        if (kg0Var != null) {
            kg0Var.setBounds(rect);
            this.g.draw(canvas);
        }
        lf6 lf6Var = this.h;
        if (z) {
            if (lf6Var == null) {
                lf6 lf6Var2 = new lf6();
                this.h = lf6Var2;
                lf6Var2.D = true;
            } else if (lf6Var.c() || this.h.d()) {
                lf6 lf6Var3 = this.h;
                lf6Var3.b = -1L;
                lf6Var3.c = -1L;
            }
        } else if (lf6Var != null && !lf6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        lf6 lf6Var4 = this.h;
        if (lf6Var4 == null || lf6Var4.c()) {
            return;
        }
        this.h.l(this.b);
        this.h.g(svb.r1(0.7f, this.f), svb.r1(1.3f, this.f), svb.r1(1.5f, this.f), svb.r1(2.0f, this.f));
        this.h.setBounds(rect);
        canvas.save();
        this.h.draw(canvas);
        canvas.restore();
        this.a.invalidate();
    }

    public final void b(StaticLayout[] staticLayoutArr, boolean z) {
        float M;
        int M2 = ul.M(4.0f) + (((int) svb.X2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, fma.T0) - 1);
        float min = Math.min(9, fma.T0);
        float min2 = Math.min(3, fma.T0);
        float f = -ul.M(f10.B(min, 9.0f, 2.66f, 4.0f));
        float f2 = -ul.M(3.0f);
        float M3 = ul.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + ul.M(r1);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + ul.M(r1);
        this.b.rewind();
        if (!z) {
            max = fma.T0 / 2.0f;
        }
        float M4 = ul.M(max) << 1;
        RectF rectF = this.e;
        rectF.set(f, f2, f + M4, M4 + f2);
        this.b.arcTo(rectF, 180.0f, 90.0f);
        float f3 = lineWidth - lineWidth2;
        float max2 = Math.abs(f3) < ((float) ul.M(min2 + min)) ? Math.max(lineWidth, lineWidth2) : lineWidth;
        if (Math.abs(f3) > ul.M(r14)) {
            float M5 = ul.M(min2) << 1;
            if (lineWidth < lineWidth2) {
                float A = xg4.A(M3, f2, 0.45f, f2);
                M = ul.M(min) << 1;
                rectF.set(max2 - M, f2, max2, f2 + M);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                rectF.set(lineWidth, A - M5, M5 + lineWidth, A);
                this.b.arcTo(rectF, 180.0f, -90.0f);
                float f4 = lineWidth2 - (M3 - A);
                rectF.set(f4, A, lineWidth2, M3);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                rectF.set(f4, A, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            } else {
                float A2 = xg4.A(M3, f2, 0.55f, f2);
                float f5 = A2 - f2;
                rectF.set(max2 - f5, f2, max2, A2);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                M = ul.M(min) << 1;
                rectF.set(lineWidth - f5, f2, lineWidth, A2);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, A2, lineWidth2 + M5, M5 + A2);
                this.b.arcTo(rectF, 270.0f, -90.0f);
                rectF.set(lineWidth2 - M, M3 - M, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            }
        } else {
            M = ul.M(min) << 1;
            float f6 = max2 - M;
            rectF.set(f6, f2, max2, f2 + M);
            this.b.arcTo(rectF, 270.0f, 90.0f);
            rectF.set(f6, M3 - M, max2, M3);
            this.b.arcTo(rectF, 0.0f, 90.0f);
        }
        rectF.set(f, M3 - M, M + f, M3);
        this.b.arcTo(rectF, 90.0f, 90.0f);
        this.b.close();
        this.c.set((int) f, (int) f2, (int) Math.max(lineWidth, lineWidth2), (int) M3);
    }

    public final void c(int i) {
        if (this.f != i) {
            kg0 kg0Var = this.g;
            if (kg0Var == null) {
                this.g = svb.f0(i, 2, -1);
            } else {
                svb.H1(kg0Var, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        kg0 kg0Var;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (kg0Var = this.g) != null) {
            kg0Var.setHotspot(centerX, centerY);
        }
        kg0 kg0Var2 = this.g;
        if (kg0Var2 != null) {
            kg0Var2.setState(z ? new int[]{R.attr.state_enabled, R.attr.state_pressed} : new int[0]);
        }
        this.a.invalidate();
    }
}
