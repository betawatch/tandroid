// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zwc extends sm5 {
    public final /* synthetic */ byte l1 = 1;
    public final Object m1;
    public final Object n1;

    public zwc(Activity activity) {
        super(activity, 3);
        this.m1 = new ab9[2];
        this.n1 = new int[2];
        q(true);
        this.L = Layout.Alignment.ALIGN_NORMAL;
        this.d = 3200L;
        this.U = true;
        this.e = true;
        n(8.0f, 6.0f, 10.0f, 6.0f);
        this.v0 = 0.0f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        while (i < 2) {
            ((ab9[]) this.m1)[i] = new ab9(i == 0 ? R.raw.ticks_single : R.raw.ticks_double, bm.M(24.0f), bm.M(24.0f));
            ((ab9[]) this.m1)[i].setCallback(this);
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new ej2(((ab9[]) this.m1)[i]), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) fi6.M0(i == 0 ? 2131749019 : 2131749020, null));
            i++;
        }
        u(spannableStringBuilder);
    }

    @Override // sm5
    public final void c(Canvas canvas, float f) {
        switch (this.l1) {
            case 0:
                Paint paint = (Paint) this.m1;
                ktc ktcVar = (ktc) this.n1;
                paint.setShader(ktcVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.G.getAlpha(), ktcVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.F0, paint);
                if (ktcVar.e) {
                    paint.setShader(((Paint) ktcVar.d.a).getShader());
                    canvas.drawPath(this.F0, paint);
                }
                canvas.restore();
                break;
            default:
                super.c(canvas, f);
                break;
        }
    }

    @Override // sm5, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.l1) {
            case 0:
                ((ktc) this.n1).d(getX(), getY());
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // sm5, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.l1) {
            case 1:
                ab9[] ab9VarArr = (ab9[]) this.m1;
                return (ab9VarArr != null && (drawable == ab9VarArr[0] || drawable == ab9VarArr[1])) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public zwc(Activity activity, int i, ktc ktcVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.m1 = paint;
        this.n1 = ktcVar;
        ktcVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
