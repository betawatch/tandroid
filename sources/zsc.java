// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zsc extends ek5 {
    public final /* synthetic */ byte X0 = 1;
    public final Object Y0;
    public final Object Z0;

    public zsc(Activity activity) {
        super(activity, 3);
        this.Y0 = new k79[2];
        this.Z0 = new int[2];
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
            ((k79[]) this.Y0)[i] = new k79(i == 0 ? R.raw.ticks_single : R.raw.ticks_double, ol.M(24.0f), ol.M(24.0f));
            ((k79[]) this.Y0)[i].setCallback(this);
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new ji2(((k79[]) this.Y0)[i]), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) of6.M0(i == 0 ? 2131749044 : 2131749045, null));
            i++;
        }
        u(spannableStringBuilder);
    }

    @Override // ek5
    public final void c(Canvas canvas, float f) {
        switch (this.X0) {
            case 0:
                Paint paint = (Paint) this.Y0;
                lpc lpcVar = (lpc) this.Z0;
                paint.setShader(lpcVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.G.getAlpha(), lpcVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.F0, paint);
                if (lpcVar.e) {
                    paint.setShader(((Paint) lpcVar.d.a).getShader());
                    canvas.drawPath(this.F0, paint);
                }
                canvas.restore();
                break;
            default:
                super.c(canvas, f);
                break;
        }
    }

    @Override // ek5, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.X0) {
            case 0:
                ((lpc) this.Z0).d(getX(), getY());
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ek5, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.X0) {
            case 1:
                k79[] k79VarArr = (k79[]) this.Y0;
                return (k79VarArr != null && (drawable == k79VarArr[0] || drawable == k79VarArr[1])) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public zsc(Activity activity, int i, lpc lpcVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.Y0 = paint;
        this.Z0 = lpcVar;
        lpcVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
