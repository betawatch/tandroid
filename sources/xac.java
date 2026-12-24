// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xac extends yg0 {
    public Drawable K;
    public final boolean L;
    public float M;
    public float N;
    public final /* synthetic */ hbc O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xac(hbc hbcVar, Activity activity) {
        super(activity);
        this.O = hbcVar;
        this.L = true;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        return this.K;
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        this.M = 0.0f;
        this.N = 0.0f;
        boolean z = this.L;
        hbc hbcVar = this.O;
        if (z) {
            Drawable drawable = this.K;
            if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof dv7)) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.K.draw(canvas);
            } else if (drawable instanceof BitmapDrawable) {
                if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / cn.p;
                    canvas.scale(f, f);
                    this.K.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                    this.K.draw(canvas);
                    canvas.restore();
                } else {
                    int measuredHeight = getMeasuredHeight();
                    float max = Math.max(getMeasuredWidth() / this.K.getIntrinsicWidth(), measuredHeight / this.K.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(this.K.getIntrinsicWidth() * max * hbcVar.D1);
                    int ceil2 = (int) Math.ceil(this.K.getIntrinsicHeight() * max * hbcVar.D1);
                    int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                    int i = (measuredHeight - ceil2) / 2;
                    this.N = i;
                    this.K.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                    this.K.draw(canvas);
                }
            }
        }
        if (hbcVar.f2) {
            if (!hbcVar.c.isFinished() && hbcVar.c.computeScrollOffset()) {
                if (hbcVar.c.getStartX() < hbcVar.b2 && hbcVar.c.getStartX() > 0) {
                    hbcVar.c2 = hbcVar.c.getCurrX();
                }
                hbcVar.f1();
                invalidate();
            }
            canvas.save();
            float f2 = -hbcVar.c2;
            this.M = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (hbcVar.R1) {
            float f3 = hbcVar.s1;
            if (f3 > 0.0f) {
                canvas.drawColor(or2.p(-16777216, (int) (f3 * 255.0f * hbcVar.t1)));
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        hbc hbcVar = this.O;
        qjd qjdVar = hbcVar.A1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        qjdVar.getClass();
        float a = qjd.a(measuredWidth, measuredHeight);
        hbcVar.D1 = a;
        if (hbcVar.J1) {
            setScaleX(a);
            setScaleY(hbcVar.D1);
        }
        if (hbcVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (hbcVar.g2 != measuredWidth2) {
            hbcVar.f2 = false;
            if (hbcVar.H1 != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / hbcVar.H1.getHeight()) * r1.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    hbcVar.f2 = true;
                    hbcVar.e2 = (int) ((hbcVar.H1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    hbcVar.c2 = measuredWidth3;
                    hbcVar.d2 = measuredWidth3;
                    hbcVar.b2 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    hbcVar.f1();
                }
            }
            if (!hbcVar.f2) {
                u(-1, -1);
                this.w = false;
            }
        }
        hbcVar.g2 = measuredWidth2;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.K = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // yg0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.K == drawable || super.verifyDrawable(drawable);
    }
}
