// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ys3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final StaticLayout c;
    public final float d;
    public final float e;
    private final Path f;
    public bf3 h;
    public boolean n;
    public final um r;

    public ys3(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.f = new Path();
        um umVar = new um(this);
        this.r = umVar;
        paint.setColor(-869783512);
        paint.setPathEffect(new CornerPathEffect(pl.M(6.0f)));
        textPaint.setTextSize(pl.M(14.0f));
        textPaint.setColor(-1);
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(ag6.N0("StoryDraftSaved"), textPaint, r1.x, TextUtils.TruncateAt.END), textPaint, pl.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.c = staticLayout;
        this.d = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        umVar.e(true, 0.0f);
    }

    public final void a(boolean z) {
        bf3 bf3Var;
        if (!z && (bf3Var = this.h) != null) {
            pl.r(bf3Var);
            this.h = null;
        }
        this.n = z;
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float d = this.r.d(this.n);
        if (d <= 0.0f) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, (this.n ? j63.k.getInterpolation(d) : 1.0f) * pl.M(12.0f));
        float interpolation = j63.h.getInterpolation(d);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float M = pl.M(22.0f) + this.d;
        float min = (measuredWidth / 2.0f) - Math.min(pl.M(135.0f), 0.35f * measuredWidth);
        float w = cq1.w(M, 2.0f, min, pl.M(8.0f));
        this.f.rewind();
        this.f.moveTo(w, 0.0f);
        float f = M + w;
        this.f.lineTo(f, 0.0f);
        this.f.lineTo(f, measuredHeight - pl.M(18.0f));
        this.f.lineTo(pl.M(7.0f) + min, measuredHeight - pl.M(18.0f));
        this.f.lineTo(pl.M(1.0f) + min, measuredHeight - pl.M(12.0f));
        this.f.lineTo(min - pl.M(1.0f), measuredHeight - pl.M(12.0f));
        this.f.lineTo(min - pl.M(7.0f), measuredHeight - pl.M(18.0f));
        this.f.lineTo(w, measuredHeight - pl.M(18.0f));
        this.f.close();
        Paint paint = this.a;
        paint.setAlpha((int) (204.0f * interpolation));
        canvas.drawPath(this.f, paint);
        canvas.save();
        StaticLayout staticLayout = this.c;
        canvas.translate((w + pl.M(11.0f)) - this.e, ((measuredHeight - pl.M(18.0f)) - staticLayout.getHeight()) / 2.0f);
        this.b.setAlpha((int) (interpolation * 255.0f));
        staticLayout.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(50.0f));
    }
}
