// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v5d extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final e4d e;
    public final RectF f;

    public v5d(Context context, e4d e4dVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = e4dVar;
        e4dVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, zdf.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, zdf.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        e4d e4dVar = this.e;
        e4dVar.d(x, y);
        Paint paint = e4dVar.l;
        int alpha = (this.d ? paint : e4dVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : e4dVar.b()).setAlpha(v18.d4);
        canvas.drawRoundRect(rectF, cm.M(16.0f), cm.M(16.0f), this.d ? paint : e4dVar.b());
        if (!this.d) {
            paint = e4dVar.b();
        }
        paint.setAlpha(alpha);
        if (e4dVar.e) {
            int alpha2 = ((Paint) e4dVar.d.a).getAlpha();
            ((Paint) e4dVar.d.a).setAlpha(v18.d4);
            canvas.drawRoundRect(rectF, cm.M(16.0f), cm.M(16.0f), (Paint) e4dVar.d.a);
            ((Paint) e4dVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
