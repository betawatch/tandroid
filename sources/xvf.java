// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xvf extends wj5 {
    public final /* synthetic */ byte o1 = 1;
    public final Object p1;
    public final Object q1;

    public xvf(Activity activity) {
        super(activity, 3);
        this.p1 = new a79[2];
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
            ((a79[]) this.p1)[i] = new a79(i == 0 ? R.raw.ticks_single : R.raw.ticks_double, pm.M(24.0f), pm.M(24.0f));
            ((a79[]) this.p1)[i].setCallback(this);
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new ch2(((a79[]) this.p1)[i]), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) rf6.M0(i == 0 ? 2131748940 : 2131748941, null));
            i++;
        }
        v(spannableStringBuilder);
    }

    @Override // wj5
    public final void c(Canvas canvas, float f) {
        switch (this.o1) {
            case 0:
                Paint paint = (Paint) this.p1;
                ksf ksfVar = (ksf) this.q1;
                paint.setShader(ksfVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.J.getAlpha(), ksfVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.I0, paint);
                if (ksfVar.e) {
                    paint.setShader(((Paint) ksfVar.d.a).getShader());
                    canvas.drawPath(this.I0, paint);
                }
                canvas.restore();
                break;
            default:
                super.c(canvas, f);
                break;
        }
    }

    @Override // wj5, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.o1) {
            case 0:
                ((ksf) this.q1).d(getX(), getY());
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // wj5, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.o1) {
            case 1:
                a79[] a79VarArr = (a79[]) this.p1;
                return (a79VarArr != null && (drawable == a79VarArr[0] || drawable == a79VarArr[1])) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public xvf(Activity activity, int i, ksf ksfVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.p1 = paint;
        this.q1 = ksfVar;
        ksfVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
