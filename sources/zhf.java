// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zhf extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final jgf e;
    public final RectF f;

    public zhf(Context context, jgf jgfVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = jgfVar;
        jgfVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, nqh.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, nqh.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        jgf jgfVar = this.e;
        jgfVar.d(x, y);
        Paint paint = jgfVar.l;
        int alpha = (this.d ? paint : jgfVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : jgfVar.b()).setAlpha(yv7.d4);
        canvas.drawRoundRect(rectF, nm.M(16.0f), nm.M(16.0f), this.d ? paint : jgfVar.b());
        if (!this.d) {
            paint = jgfVar.b();
        }
        paint.setAlpha(alpha);
        if (jgfVar.e) {
            int alpha2 = ((Paint) jgfVar.d.a).getAlpha();
            ((Paint) jgfVar.d.a).setAlpha(yv7.d4);
            canvas.drawRoundRect(rectF, nm.M(16.0f), nm.M(16.0f), (Paint) jgfVar.d.a);
            ((Paint) jgfVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
