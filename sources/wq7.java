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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wq7 extends View implements tqb {
    public final Paint a;
    public final Paint b;
    public final mn c;
    public final io d;
    public int e;
    public float f;
    public ValueAnimator h;

    public wq7(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        r53 r53Var = r53.h;
        this.c = new mn(this, 0L, 320L, r53Var);
        io ioVar = new io(false, true, true);
        this.d = ioVar;
        this.f = 1.0f;
        paint.setColor(brb.w0(null, brb.Fi, false));
        paint2.setColor(brb.w0(null, brb.h5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(hm.L(4.0f));
        ioVar.setCallback(this);
        ioVar.n(0.35f, 200L, r53Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = ioVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(hm.L(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        ioVar.w(hm.L(13.3f));
        ioVar.u(brb.w0(null, brb.Ji, false));
        ioVar.N = hm.L(64.0f);
        ioVar.b = 1;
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
                ofFloat.addUpdateListener(new ah4(this, (byte) 29));
                this.h.addListener(new zb5(this, (byte) 20));
                b10.o(2.0f, this.h);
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
        io ioVar = this.d;
        float N = hm.N(12.66f) + ioVar.c();
        float N2 = hm.N(20.3f);
        RectF rectF = hm.P;
        rectF.set((getWidth() - N) / 2.0f, (getHeight() - N2) / 2.0f, (getWidth() + N) / 2.0f, (getHeight() + N2) / 2.0f);
        int i = (int) (e * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, hm.L(30.0f), hm.L(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, hm.L(30.0f), hm.L(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -hm.L(1.0f));
        ioVar.setBounds(0, 0, getWidth(), getHeight());
        ioVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.a.setColor(brb.w0(null, brb.Fi, false));
            this.b.setColor(brb.w0(null, brb.h5, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.d || super.verifyDrawable(drawable);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
