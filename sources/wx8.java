// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wx8 extends hx8 {
    public final hp d;
    public final vi9 e;
    public final bp0 f;
    public float h;

    public wx8(View view, bqd bqdVar) {
        super(bqdVar);
        vi9 vi9Var = new vi9(view);
        this.e = vi9Var;
        vi9Var.d(null, true, false);
        vi9Var.t = 650.0f;
        vi9Var.e(false, 0.69f);
        vi9Var.p.setStrokeWidth(an.M(1.5f));
        this.f = new bp0(260L, view, c93.h);
        hp hpVar = new hp(true, false, false);
        this.d = hpVar;
        hpVar.x(an.o());
        hpVar.w(an.M(13.0f));
        hpVar.b = 17;
        int u0 = fqd.u0(fqd.c6, bqdVar);
        if (this.b != u0) {
            fqd.G1(this.a, u0, false);
            this.b = u0;
        }
    }

    @Override // hx8
    public final void a(int i) {
        this.a.setAlpha(i);
        this.d.C = i;
    }

    public final float b() {
        return this.f.e;
    }

    public final void c(int i) {
        this.d.u(i);
        this.e.o = i;
    }

    public final void d(float f) {
        if (this.h != f) {
            this.h = f;
            Rect bounds = getBounds();
            int i = (int) this.h;
            this.d.setBounds(bounds.left, bounds.top + i, bounds.right, bounds.bottom + i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f = this.f.e;
        if (f < 1.0f) {
            rx3.b(canvas, this.d, 1.0f - f);
        }
        if (f > 0.0f) {
            float exactCenterX = getBounds().exactCenterX();
            float exactCenterY = getBounds().exactCenterY();
            canvas.save();
            canvas.scale(f, f, exactCenterX, exactCenterY);
            this.e.a(canvas);
            canvas.restore();
        }
    }

    @Override // hx8, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect bounds = getBounds();
        int i = (int) this.h;
        this.d.setBounds(bounds.left, bounds.top + i, bounds.right, bounds.bottom + i);
        int M = an.M(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - M, centerY - M, centerX + M, centerY + M);
    }
}
