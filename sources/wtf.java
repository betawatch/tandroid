// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wtf extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final isf e;
    public final RectF f;

    public wtf(Context context, isf isfVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = isfVar;
        isfVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, f2i.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, f2i.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        isf isfVar = this.e;
        isfVar.d(x, y);
        Paint paint = isfVar.l;
        int alpha = (this.d ? paint : isfVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : isfVar.b()).setAlpha(jq7.d4);
        canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), this.d ? paint : isfVar.b());
        if (!this.d) {
            paint = isfVar.b();
        }
        paint.setAlpha(alpha);
        if (isfVar.e) {
            int alpha2 = ((Paint) isfVar.d.a).getAlpha();
            ((Paint) isfVar.d.a).setAlpha(jq7.d4);
            canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), (Paint) isfVar.d.a);
            ((Paint) isfVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
