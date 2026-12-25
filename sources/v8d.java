// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v8d extends ss5 {
    public final /* synthetic */ byte o1 = 1;
    public final Object p1;
    public final Object q1;

    public v8d(Activity activity) {
        super(activity, 3);
        this.p1 = new vi9[2];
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
            ((vi9[]) this.p1)[i] = new vi9(i == 0 ? R.raw.ticks_single : R.raw.ticks_double, cn.M(24.0f), cn.M(24.0f));
            ((vi9[]) this.p1)[i].setCallback(this);
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new il2(((vi9[]) this.p1)[i]), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) uo6.M0(i == 0 ? 2131748940 : 2131748941, null));
            i++;
        }
        v(spannableStringBuilder);
    }

    @Override // ss5
    public final void c(Canvas canvas, float f) {
        switch (this.o1) {
            case 0:
                Paint paint = (Paint) this.p1;
                d5d d5dVar = (d5d) this.q1;
                paint.setShader(d5dVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.J.getAlpha(), d5dVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.I0, paint);
                if (d5dVar.e) {
                    paint.setShader(((Paint) d5dVar.d.a).getShader());
                    canvas.drawPath(this.I0, paint);
                }
                canvas.restore();
                break;
            default:
                super.c(canvas, f);
                break;
        }
    }

    @Override // ss5, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.o1) {
            case 0:
                ((d5d) this.q1).d(getX(), getY());
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ss5, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.o1) {
            case 1:
                vi9[] vi9VarArr = (vi9[]) this.p1;
                return (vi9VarArr != null && (drawable == vi9VarArr[0] || drawable == vi9VarArr[1])) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public v8d(Activity activity, int i, d5d d5dVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.p1 = paint;
        this.q1 = d5dVar;
        d5dVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
