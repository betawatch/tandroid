// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zs extends LinearLayout implements rle {
    public static final /* synthetic */ int h = 0;
    public Paint a;
    public Paint b;
    public ys c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int v0 = yle.v0(null, yle.A6, false);
        int i = yle.C6;
        textView.setTextColor(so2.f(f, v0, yle.v0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(so2.f(f, so2.p(yle.v0(null, yle.G6, false), 63), yle.v0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, nm.M(nm.V1(0.5f, 2.0f, f))));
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
        duration.setInterpolator(tw3.e);
        duration.addUpdateListener(new f0(this, (byte) 8));
        duration.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = nm.P;
        ys ysVar = this.c;
        rectF.set(ysVar.getLeft() + strokeWidth, ysVar.getTop() + strokeWidth, ysVar.getRight() - strokeWidth, ysVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), paint);
    }

    @Override // rle
    public final void updateColors() {
        try {
            if (!this.f || this.d == null) {
                return;
            }
            a(this.e);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
