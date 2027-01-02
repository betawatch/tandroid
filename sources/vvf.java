// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vvf extends yh5 {
    public final /* synthetic */ byte o1 = 1;
    public final Object p1;
    public final Object q1;

    public vvf(Activity activity) {
        super(activity, 3);
        this.p1 = new n39[2];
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
            ((n39[]) this.p1)[i] = new n39(i == 0 ? R.raw.ticks_single : R.raw.ticks_double, pm.M(24.0f), pm.M(24.0f));
            ((n39[]) this.p1)[i].setCallback(this);
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new hg2(((n39[]) this.p1)[i]), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) md6.M0(i == 0 ? 2131748940 : 2131748941, null));
            i++;
        }
        v(spannableStringBuilder);
    }

    @Override // yh5
    public final void c(Canvas canvas, float f) {
        switch (this.o1) {
            case 0:
                Paint paint = (Paint) this.p1;
                isf isfVar = (isf) this.q1;
                paint.setShader(isfVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.J.getAlpha(), isfVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.I0, paint);
                if (isfVar.e) {
                    paint.setShader(((Paint) isfVar.d.a).getShader());
                    canvas.drawPath(this.I0, paint);
                }
                canvas.restore();
                break;
            default:
                super.c(canvas, f);
                break;
        }
    }

    @Override // yh5, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.o1) {
            case 0:
                ((isf) this.q1).d(getX(), getY());
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // yh5, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.o1) {
            case 1:
                n39[] n39VarArr = (n39[]) this.p1;
                return (n39VarArr != null && (drawable == n39VarArr[0] || drawable == n39VarArr[1])) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public vvf(Activity activity, int i, isf isfVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.p1 = paint;
        this.q1 = isfVar;
        isfVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
