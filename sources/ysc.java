// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ysc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final irc e;
    public final RectF f;

    public ysc(Context context, irc ircVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = ircVar;
        ircVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, n0f.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, n0f.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        irc ircVar = this.e;
        ircVar.d(x, y);
        Paint paint = ircVar.l;
        int alpha = (this.d ? paint : ircVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : ircVar.b()).setAlpha(yt7.d4);
        canvas.drawRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), this.d ? paint : ircVar.b());
        if (!this.d) {
            paint = ircVar.b();
        }
        paint.setAlpha(alpha);
        if (ircVar.e) {
            int alpha2 = ((Paint) ircVar.d.a).getAlpha();
            ((Paint) ircVar.d.a).setAlpha(yt7.d4);
            canvas.drawRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), (Paint) ircVar.d.a);
            ((Paint) ircVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
