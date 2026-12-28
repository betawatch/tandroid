// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zjf extends ym5 {
    public final /* synthetic */ byte o1 = 1;
    public final Object p1;
    public final Object q1;

    public zjf(Activity activity) {
        super(activity, 3);
        this.p1 = new pa9[2];
        this.q1 = new int[2];
        r(true);
        this.O = Layout.Alignment.ALIGN_NORMAL;
        this.d = 3200L;
        this.a0 = true;
        this.e = true;
        o(8.0f, 6.0f, 10.0f, 6.0f);
        this.y0 = 0.0f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        while (i < 2) {
            ((pa9[]) this.p1)[i] = new pa9(i == 0 ? R.raw.ticks_single : R.raw.ticks_double, nm.M(24.0f), nm.M(24.0f));
            ((pa9[]) this.p1)[i].setCallback(this);
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new oi2(((pa9[]) this.p1)[i]), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) ki6.M0(i == 0 ? 2131748940 : 2131748941, null));
            i++;
        }
        v(spannableStringBuilder);
    }

    @Override // ym5
    public final void c(Canvas canvas, float f) {
        switch (this.o1) {
            case 0:
                Paint paint = (Paint) this.p1;
                jgf jgfVar = (jgf) this.q1;
                paint.setShader(jgfVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.J.getAlpha(), jgfVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.I0, paint);
                if (jgfVar.e) {
                    paint.setShader(((Paint) jgfVar.d.a).getShader());
                    canvas.drawPath(this.I0, paint);
                }
                canvas.restore();
                break;
            default:
                super.c(canvas, f);
                break;
        }
    }

    @Override // ym5, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.o1) {
            case 0:
                ((jgf) this.q1).d(getX(), getY());
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ym5, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.o1) {
            case 1:
                pa9[] pa9VarArr = (pa9[]) this.p1;
                return (pa9VarArr != null && (drawable == pa9VarArr[0] || drawable == pa9VarArr[1])) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public zjf(Activity activity, int i, jgf jgfVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.p1 = paint;
        this.q1 = jgfVar;
        jgfVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
