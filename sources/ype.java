// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ype extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final foe e;
    public final RectF f;

    public ype(Context context, foe foeVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = foeVar;
        foeVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, hyg.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, hyg.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        foe foeVar = this.e;
        foeVar.d(x, y);
        Paint paint = foeVar.l;
        int alpha = (this.d ? paint : foeVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : foeVar.b()).setAlpha(q28.d4);
        canvas.drawRoundRect(rectF, an.M(16.0f), an.M(16.0f), this.d ? paint : foeVar.b());
        if (!this.d) {
            paint = foeVar.b();
        }
        paint.setAlpha(alpha);
        if (foeVar.e) {
            int alpha2 = ((Paint) foeVar.d.a).getAlpha();
            ((Paint) foeVar.d.a).setAlpha(q28.d4);
            canvas.drawRoundRect(rectF, an.M(16.0f), an.M(16.0f), (Paint) foeVar.d.a);
            ((Paint) foeVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
