// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yre extends ls5 {
    public final /* synthetic */ byte o1 = 1;
    public final Object p1;
    public final Object q1;

    public yre(Activity activity) {
        super(activity, 3);
        this.p1 = new qi9[2];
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
            ((qi9[]) this.p1)[i] = new qi9(i == 0 ? R.raw.ticks_single : R.raw.ticks_double, an.M(24.0f), an.M(24.0f));
            ((qi9[]) this.p1)[i].setCallback(this);
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new al2(((qi9[]) this.p1)[i]), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) oo6.M0(i == 0 ? 2131748940 : 2131748941, null));
            i++;
        }
        v(spannableStringBuilder);
    }

    @Override // ls5
    public final void c(Canvas canvas, float f) {
        switch (this.o1) {
            case 0:
                Paint paint = (Paint) this.p1;
                foe foeVar = (foe) this.q1;
                paint.setShader(foeVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.J.getAlpha(), foeVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.I0, paint);
                if (foeVar.e) {
                    paint.setShader(((Paint) foeVar.d.a).getShader());
                    canvas.drawPath(this.I0, paint);
                }
                canvas.restore();
                break;
            default:
                super.c(canvas, f);
                break;
        }
    }

    @Override // ls5, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.o1) {
            case 0:
                ((foe) this.q1).d(getX(), getY());
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ls5, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.o1) {
            case 1:
                qi9[] qi9VarArr = (qi9[]) this.p1;
                return (qi9VarArr != null && (drawable == qi9VarArr[0] || drawable == qi9VarArr[1])) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public yre(Activity activity, int i, foe foeVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.p1 = paint;
        this.q1 = foeVar;
        foeVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
