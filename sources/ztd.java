// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ztd extends vg0 {
    public Drawable K;
    public final boolean L;
    public float M;
    public float N;
    public final /* synthetic */ jud O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ztd(jud judVar, Activity activity) {
        super(activity);
        this.O = judVar;
        this.L = true;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        return this.K;
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        this.M = 0.0f;
        this.N = 0.0f;
        boolean z = this.L;
        jud judVar = this.O;
        if (z) {
            Drawable drawable = this.K;
            if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof zu7)) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.K.draw(canvas);
            } else if (drawable instanceof BitmapDrawable) {
                if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / an.p;
                    canvas.scale(f, f);
                    this.K.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                    this.K.draw(canvas);
                    canvas.restore();
                } else {
                    int measuredHeight = getMeasuredHeight();
                    float max = Math.max(getMeasuredWidth() / this.K.getIntrinsicWidth(), measuredHeight / this.K.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(this.K.getIntrinsicWidth() * max * judVar.D1);
                    int ceil2 = (int) Math.ceil(this.K.getIntrinsicHeight() * max * judVar.D1);
                    int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                    int i = (measuredHeight - ceil2) / 2;
                    this.N = i;
                    this.K.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                    this.K.draw(canvas);
                }
            }
        }
        if (judVar.f2) {
            if (!judVar.c.isFinished() && judVar.c.computeScrollOffset()) {
                if (judVar.c.getStartX() < judVar.b2 && judVar.c.getStartX() > 0) {
                    judVar.c2 = judVar.c.getCurrX();
                }
                judVar.f1();
                invalidate();
            }
            canvas.save();
            float f2 = -judVar.c2;
            this.M = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (judVar.R1) {
            float f3 = judVar.s1;
            if (f3 > 0.0f) {
                canvas.drawColor(gr2.p(-16777216, (int) (f3 * 255.0f * judVar.t1)));
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        jud judVar = this.O;
        x2f x2fVar = judVar.A1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        x2fVar.getClass();
        float a = x2f.a(measuredWidth, measuredHeight);
        judVar.D1 = a;
        if (judVar.J1) {
            setScaleX(a);
            setScaleY(judVar.D1);
        }
        if (judVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (judVar.g2 != measuredWidth2) {
            judVar.f2 = false;
            if (judVar.H1 != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / judVar.H1.getHeight()) * r1.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    judVar.f2 = true;
                    judVar.e2 = (int) ((judVar.H1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    judVar.c2 = measuredWidth3;
                    judVar.d2 = measuredWidth3;
                    judVar.b2 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    judVar.f1();
                }
            }
            if (!judVar.f2) {
                u(-1, -1);
                this.w = false;
            }
        }
        judVar.g2 = measuredWidth2;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.K = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // vg0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.K == drawable || super.verifyDrawable(drawable);
    }
}
