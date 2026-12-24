// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vy extends View {
    public final ImageReceiver a;
    public final Drawable b;
    public final Paint c;
    public final Paint d;

    public vy(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.setAlpha(0.0f);
        imageReceiver.h1 = new m0(this, (byte) 21);
        this.b = context.getDrawable(R.drawable.input_attach).mutate().getConstantState().newDrawable();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(3.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), bm.M(10.0f) + getHeight());
        canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), this.d);
        float M = bm.M(42.0f);
        float M2 = bm.M(42.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0((getWidth() / 2.0f) - bm.M(66.0f), (getHeight() / 2.0f) - (bm.M(42.0f) / 2.0f), M, M2);
        imageReceiver.g(canvas);
        Paint paint = this.c;
        canvas.drawLine((getWidth() / 2.0f) - bm.M(8.0f), getHeight() / 2.0f, (getWidth() / 2.0f) + bm.M(8.0f), getHeight() / 2.0f, paint);
        canvas.drawLine(getWidth() / 2.0f, (getHeight() / 2.0f) - bm.M(8.0f), getWidth() / 2.0f, bm.M(8.0f) + (getHeight() / 2.0f), paint);
        int M3 = bm.M(24.0f) + (getWidth() / 2);
        int height = (getHeight() / 2) - (bm.M(42.0f) / 2);
        int M4 = bm.M(66.0f) + (getWidth() / 2);
        int M5 = (bm.M(42.0f) / 2) + (getHeight() / 2);
        Drawable drawable = this.b;
        drawable.setBounds(M3, height, M4, M5);
        drawable.draw(canvas);
    }

    public void setAttachBot(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_attachMenuBotIcon m0 = uz6.m0(tL_attachMenuBot);
        if (m0 != null) {
            this.a.b0(gu5.b(m0.icon), "42_42", os3.f(m0.icon, p0c.k5, 1.0f, null), "svg", tL_attachMenuBot, 0);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.d.setColor(i);
    }

    public void setColor(int i) {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.b.setColorFilter(i, mode);
        this.c.setColor(i);
        this.a.o1 = new PorterDuffColorFilter(i, mode);
    }
}
