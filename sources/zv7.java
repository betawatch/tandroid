// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zv7 extends View implements bwb {
    public final Paint a;
    public final Paint b;
    public final fn c;
    public final ho d;
    public int e;
    public float f;
    public ValueAnimator h;

    public zv7(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        r63 r63Var = r63.h;
        this.c = new fn(this, 0L, 320L, r63Var);
        ho hoVar = new ho(false, true, true);
        this.d = hoVar;
        this.f = 1.0f;
        paint.setColor(jwb.x0(null, jwb.Di, false));
        paint2.setColor(jwb.x0(null, jwb.h5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(am.M(4.0f));
        hoVar.setCallback(this);
        hoVar.n(0.35f, 200L, r63Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = hoVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(am.M(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        hoVar.w(am.M(13.3f));
        hoVar.u(jwb.x0(null, jwb.Hi, false));
        hoVar.N = am.M(64.0f);
        hoVar.b = 1;
    }

    public final boolean a(int i) {
        int i2 = this.e;
        if (i2 != i) {
            r1 = i2 < i;
            this.e = i;
            this.d.t(i > 0 ? String.valueOf(i) : "", true, true);
            if (r1) {
                ValueAnimator valueAnimator = this.h;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.h = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.h = ofFloat;
                ofFloat.addUpdateListener(new ue6(this, (byte) 6));
                this.h.addListener(new ax4(this, (byte) 26));
                j10.o(2.0f, this.h);
                this.h.setDuration(200L);
                this.h.start();
            }
        }
        return r1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float e = this.c.e(false, this.e > 0 ? 1.0f : 0.0f);
        canvas.save();
        float f = this.f;
        canvas.scale(f * e, f * e, getWidth() / 2.0f, getHeight() / 2.0f);
        ho hoVar = this.d;
        float O = am.O(12.66f) + hoVar.c();
        float O2 = am.O(20.3f);
        RectF rectF = am.P;
        rectF.set((getWidth() - O) / 2.0f, (getHeight() - O2) / 2.0f, (getWidth() + O) / 2.0f, (getHeight() + O2) / 2.0f);
        int i = (int) (e * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, am.M(30.0f), am.M(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, am.M(30.0f), am.M(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -am.M(1.0f));
        hoVar.setBounds(0, 0, getWidth(), getHeight());
        hoVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // bwb
    public final void updateColors() {
        try {
            this.a.setColor(jwb.x0(null, jwb.Di, false));
            this.b.setColor(jwb.x0(null, jwb.h5, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.d || super.verifyDrawable(drawable);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
