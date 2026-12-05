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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zu7 extends View implements evb {
    public final Paint a;
    public final Paint b;
    public final um c;
    public final un d;
    public int e;
    public float f;
    public ValueAnimator h;

    public zu7(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        j63 j63Var = j63.h;
        this.c = new um(this, 0L, 320L, j63Var);
        un unVar = new un(false, true, true);
        this.d = unVar;
        this.f = 1.0f;
        paint.setColor(lvb.w0(null, lvb.Fi, false));
        paint2.setColor(lvb.w0(null, lvb.h5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pl.M(4.0f));
        unVar.setCallback(this);
        unVar.n(0.35f, 200L, j63Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = unVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(pl.M(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        unVar.w(pl.M(13.3f));
        unVar.u(lvb.w0(null, lvb.Ji, false));
        unVar.N = pl.M(64.0f);
        unVar.b = 1;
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
                ofFloat.addUpdateListener(new pd6(this, (byte) 4));
                this.h.addListener(new sw4(this, (byte) 24));
                a10.o(2.0f, this.h);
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
        un unVar = this.d;
        float O = pl.O(12.66f) + unVar.c();
        float O2 = pl.O(20.3f);
        RectF rectF = pl.P;
        rectF.set((getWidth() - O) / 2.0f, (getHeight() - O2) / 2.0f, (getWidth() + O) / 2.0f, (getHeight() + O2) / 2.0f);
        int i = (int) (e * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, pl.M(30.0f), pl.M(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, pl.M(30.0f), pl.M(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -pl.M(1.0f));
        unVar.setBounds(0, 0, getWidth(), getHeight());
        unVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // evb
    public final void updateColors() {
        try {
            this.a.setColor(lvb.w0(null, lvb.Fi, false));
            this.b.setColor(lvb.w0(null, lvb.h5, false));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.d || super.verifyDrawable(drawable);
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
