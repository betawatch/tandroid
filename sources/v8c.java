// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v8c extends xf0 {
    public Drawable K;
    public final boolean L;
    public float M;
    public float N;
    public final /* synthetic */ f9c O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8c(f9c f9cVar, Activity activity) {
        super(activity);
        this.O = f9cVar;
        this.L = true;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        return this.K;
    }

    @Override // xf0, android.view.View
    public final void onDraw(Canvas canvas) {
        this.M = 0.0f;
        this.N = 0.0f;
        boolean z = this.L;
        f9c f9cVar = this.O;
        if (z) {
            Drawable drawable = this.K;
            if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof rt7)) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.K.draw(canvas);
            } else if (drawable instanceof BitmapDrawable) {
                if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / cm.p;
                    canvas.scale(f, f);
                    this.K.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                    this.K.draw(canvas);
                    canvas.restore();
                } else {
                    int measuredHeight = getMeasuredHeight();
                    float max = Math.max(getMeasuredWidth() / this.K.getIntrinsicWidth(), measuredHeight / this.K.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(this.K.getIntrinsicWidth() * max * f9cVar.D1);
                    int ceil2 = (int) Math.ceil(this.K.getIntrinsicHeight() * max * f9cVar.D1);
                    int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                    int i = (measuredHeight - ceil2) / 2;
                    this.N = i;
                    this.K.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                    this.K.draw(canvas);
                }
            }
        }
        if (f9cVar.f2) {
            if (!f9cVar.c.isFinished() && f9cVar.c.computeScrollOffset()) {
                if (f9cVar.c.getStartX() < f9cVar.b2 && f9cVar.c.getStartX() > 0) {
                    f9cVar.c2 = f9cVar.c.getCurrX();
                }
                f9cVar.f1();
                invalidate();
            }
            canvas.save();
            float f2 = -f9cVar.c2;
            this.M = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (f9cVar.R1) {
            float f3 = f9cVar.s1;
            if (f3 > 0.0f) {
                canvas.drawColor(lq2.o(-16777216, (int) (f3 * 255.0f * f9cVar.t1)));
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        f9c f9cVar = this.O;
        bhd bhdVar = f9cVar.A1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        bhdVar.getClass();
        float a = bhd.a(measuredWidth, measuredHeight);
        f9cVar.D1 = a;
        if (f9cVar.J1) {
            setScaleX(a);
            setScaleY(f9cVar.D1);
        }
        if (f9cVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (f9cVar.g2 != measuredWidth2) {
            f9cVar.f2 = false;
            if (f9cVar.H1 != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / f9cVar.H1.getHeight()) * r1.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    f9cVar.f2 = true;
                    f9cVar.e2 = (int) ((f9cVar.H1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    f9cVar.c2 = measuredWidth3;
                    f9cVar.d2 = measuredWidth3;
                    f9cVar.b2 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    f9cVar.f1();
                }
            }
            if (!f9cVar.f2) {
                u(-1, -1);
                this.w = false;
            }
        }
        f9cVar.g2 = measuredWidth2;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.K = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // xf0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.K == drawable || super.verifyDrawable(drawable);
    }
}
