// default package

import android.R;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yq4 {
    public final hc2 a;
    public final a61 d;
    public int f;
    public rq9 g;
    public ge6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public yq4(hc2 hc2Var) {
        this.a = hc2Var;
        this.d = new a61(hc2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        rq9 rq9Var = this.g;
        Rect rect = this.c;
        if (rq9Var != null) {
            rq9Var.setBounds(rect);
            this.g.draw(canvas);
        }
        ge6 ge6Var = this.h;
        if (z) {
            if (ge6Var == null) {
                ge6 ge6Var2 = new ge6();
                this.h = ge6Var2;
                ge6Var2.D = true;
            } else if (ge6Var.c() || this.h.d()) {
                ge6 ge6Var3 = this.h;
                ge6Var3.b = -1L;
                ge6Var3.c = -1L;
            }
        } else if (ge6Var != null && !ge6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        ge6 ge6Var4 = this.h;
        if (ge6Var4 == null || ge6Var4.c()) {
            return;
        }
        this.h.l(this.b);
        this.h.g(ave.q1(0.7f, this.f), ave.q1(1.3f, this.f), ave.q1(1.5f, this.f), ave.q1(2.0f, this.f));
        this.h.setBounds(rect);
        canvas.save();
        this.h.draw(canvas);
        canvas.restore();
        this.a.invalidate();
    }

    public final void b(StaticLayout[] staticLayoutArr, boolean z) {
        float M;
        int M2 = pm.M(4.0f) + (((int) ave.R2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, oia.U0) - 1);
        float min = Math.min(9, oia.U0);
        float min2 = Math.min(3, oia.U0);
        float f = -pm.M(c50.B(min, 9.0f, 2.66f, 4.0f));
        float f2 = -pm.M(3.0f);
        float M3 = pm.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + pm.M(r1);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + pm.M(r1);
        this.b.rewind();
        if (!z) {
            max = oia.U0 / 2.0f;
        }
        float M4 = pm.M(max) << 1;
        RectF rectF = this.e;
        rectF.set(f, f2, f + M4, M4 + f2);
        this.b.arcTo(rectF, 180.0f, 90.0f);
        float f3 = lineWidth - lineWidth2;
        float max2 = Math.abs(f3) < ((float) pm.M(min2 + min)) ? Math.max(lineWidth, lineWidth2) : lineWidth;
        if (Math.abs(f3) > pm.M(r14)) {
            float M5 = pm.M(min2) << 1;
            if (lineWidth < lineWidth2) {
                float A = of4.A(M3, f2, 0.45f, f2);
                M = pm.M(min) << 1;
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
                float A2 = of4.A(M3, f2, 0.55f, f2);
                float f5 = A2 - f2;
                rectF.set(max2 - f5, f2, max2, A2);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                M = pm.M(min) << 1;
                rectF.set(lineWidth - f5, f2, lineWidth, A2);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, A2, lineWidth2 + M5, M5 + A2);
                this.b.arcTo(rectF, 270.0f, -90.0f);
                rectF.set(lineWidth2 - M, M3 - M, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            }
        } else {
            M = pm.M(min) << 1;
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
            rq9 rq9Var = this.g;
            if (rq9Var == null) {
                this.g = ave.d0(i, 2, -1);
            } else {
                ave.G1(rq9Var, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        rq9 rq9Var;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (rq9Var = this.g) != null) {
            rq9Var.setHotspot(centerX, centerY);
        }
        rq9 rq9Var2 = this.g;
        if (rq9Var2 != null) {
            rq9Var2.setState(z ? new int[]{R.attr.state_enabled, R.attr.state_pressed} : new int[0]);
        }
        this.a.invalidate();
    }
}
