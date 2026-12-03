// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zr extends LinearLayout implements otb {
    public static final /* synthetic */ int h = 0;
    public Paint a;
    public Paint b;
    public yr c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int w0 = wtb.w0(null, wtb.G6, false);
        int i = wtb.I6;
        textView.setTextColor(lo2.f(f, w0, wtb.w0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(lo2.f(f, lo2.o(wtb.w0(null, wtb.M6, false), 63), wtb.w0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, ol.M(ol.S1(0.5f, 2.0f, f))));
        invalidate();
    }

    public final void b(boolean z, boolean z2) {
        float f = z ? 1.0f : 0.0f;
        float f2 = this.e;
        if (f == f2 && z2) {
            return;
        }
        if (!z2) {
            a(f);
            return;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(250L);
        duration.setInterpolator(fv3.e);
        duration.addUpdateListener(new g0(this, (byte) 6));
        duration.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = ol.P;
        yr yrVar = this.c;
        rectF.set(yrVar.getLeft() + strokeWidth, yrVar.getTop() + strokeWidth, yrVar.getRight() - strokeWidth, yrVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, ol.M(18.0f), ol.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, ol.M(18.0f), ol.M(18.0f), paint);
    }

    @Override // otb
    public final void updateColors() {
        try {
            if (!this.f || this.d == null) {
                return;
            }
            a(this.e);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
