// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vi1 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    private final Path e;
    private final Path f;
    public boolean h;
    public boolean n;
    public final b61 r;
    public boolean s;
    public final gn w;
    public final /* synthetic */ wi1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi1(wi1 wi1Var, Activity activity) {
        super(activity);
        this.x = wi1Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Path();
        this.f = new Path();
        this.r = new b61(this);
        this.w = new gn(this, 0L, 320L, a73.h);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(fk7 fk7Var) {
        k0c k0cVar = this.x.a;
        boolean a = k0cVar != null ? k0cVar.a() : p0c.I.o();
        Paint paint = this.c;
        Paint paint2 = this.b;
        if (a && fk7Var.g() != fk7Var.f() && fk7Var.i() == fk7Var.f()) {
            paint2.setColor(fk7Var.e(1, k0cVar));
            paint.setColor(fk7Var.e(0, k0cVar));
        } else {
            paint2.setColor(fk7Var.e(0, k0cVar));
            paint.setColor(fk7Var.e(1, k0cVar));
        }
        this.d.setColor(fk7Var.e(2, k0cVar));
        this.h = fk7Var.g() != fk7Var.f();
        this.n = fk7Var.i() != fk7Var.f();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float a = this.r.a(0.05f);
        canvas.scale(a, a, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        canvas.save();
        canvas.clipPath(this.e);
        canvas.drawPaint(this.b);
        if (this.h) {
            canvas.drawPath(this.f, this.c);
        }
        canvas.restore();
        if (this.n) {
            canvas.save();
            RectF rectF = bm.P;
            rectF.set((getMeasuredWidth() - bm.M(12.4f)) / 2.0f, (getMeasuredHeight() - bm.M(12.4f)) / 2.0f, (bm.M(12.4f) + getMeasuredWidth()) / 2.0f, (bm.M(12.4f) + getMeasuredHeight()) / 2.0f);
            canvas.rotate(45.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            canvas.drawRoundRect(rectF, bm.M(2.33f), bm.M(2.33f), this.d);
            canvas.restore();
        }
        float e = this.w.e(this.s);
        if (e > 0.0f) {
            float O = bm.O(2.0f);
            Paint paint = this.a;
            paint.setStrokeWidth(O);
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, bm.V1((paint.getStrokeWidth() * 0.5f) + bm.M(20.0f), bm.M(20.0f) - (paint.getStrokeWidth() * 2.0f), e), paint);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(bm.M(56.0f), bm.M(56.0f));
        this.e.rewind();
        this.e.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, bm.M(20.0f), Path.Direction.CW);
        this.f.rewind();
        this.f.moveTo(getMeasuredWidth(), 0.0f);
        this.f.lineTo(getMeasuredWidth(), getMeasuredHeight());
        this.f.lineTo(0.0f, getMeasuredHeight());
        this.f.close();
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        this.a.setColor(i);
    }

    @Override // android.view.View
    public final void setPressed(boolean z) {
        super.setPressed(z);
        this.r.c(z);
    }
}
