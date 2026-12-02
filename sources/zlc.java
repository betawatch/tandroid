// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class zlc extends View implements om4 {
    public Paint a;
    public Paint b;
    public gn c;
    public boolean d;
    public lm e;

    public final void a(long j, boolean z) {
        long j2 = j % 60;
        long j3 = (j - j2) / 60;
        StringBuilder sb = new StringBuilder(5);
        if (j3 < 10) {
            sb.append('0');
        }
        sb.append(j3);
        sb.append(':');
        if (j2 < 10) {
            sb.append('0');
        }
        sb.append(j2);
        this.c.t(sb, z, true);
    }

    public final void b(boolean z, boolean z2) {
        this.d = z;
        if (!z2) {
            this.e.e(true, z ? 1.0f : 0.0f);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.b;
        gn gnVar = this.c;
        super.onDraw(canvas);
        float e = this.e.e(false, this.d ? 1.0f : 0.0f);
        float M = gl.M(12.66f) * e;
        float c = gnVar.c() + M;
        RectF rectF = gl.P;
        rectF.set(((getWidth() - c) / 2.0f) - gl.M(8.0f), gl.M(18.0f), ((getWidth() + c) / 2.0f) + gl.M(8.0f), gl.M(40.0f));
        canvas.drawRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), this.a);
        if (e > 0.0f) {
            paint.setAlpha((int) (Utilities.i((((float) Math.sin(((System.currentTimeMillis() % 2000) / 1000.0f) * 3.141592653589793d)) / 4.0f) + 0.75f, 1.0f, 0.0f) * 255.0f));
            invalidate();
            canvas.drawCircle(rectF.left + gl.M(10.66f), rectF.centerY(), gl.M(4.0f) * e, paint);
        }
        gnVar.setBounds((int) (rectF.left + M), ((int) rectF.top) - gl.M(1.0f), (int) rectF.right, (int) rectF.bottom);
        gnVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(45.0f), TLObject.FLAG_30));
    }

    @Override // om4
    public void setInvert(float f) {
        this.a.setColor(yn2.f(f, 1056964608, TLObject.FLAG_28));
        this.c.u(yn2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
