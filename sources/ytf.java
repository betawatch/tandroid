// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ytf extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final ksf e;
    public final RectF f;

    public ytf(Context context, ksf ksfVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = ksfVar;
        ksfVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, g2i.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, g2i.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        ksf ksfVar = this.e;
        ksfVar.d(x, y);
        Paint paint = ksfVar.l;
        int alpha = (this.d ? paint : ksfVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : ksfVar.b()).setAlpha(ws7.d4);
        canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), this.d ? paint : ksfVar.b());
        if (!this.d) {
            paint = ksfVar.b();
        }
        paint.setAlpha(alpha);
        if (ksfVar.e) {
            int alpha2 = ((Paint) ksfVar.d.a).getAlpha();
            ((Paint) ksfVar.d.a).setAlpha(ws7.d4);
            canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), (Paint) ksfVar.d.a);
            ((Paint) ksfVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
