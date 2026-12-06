// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class xo2 extends FrameLayout {
    public final ImageView a;
    public final zn b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public int f;
    public float h;
    public ValueAnimator n;

    public xo2(Context context, em0 em0Var) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.h = 1.0f;
        b7f.a(this);
        zn znVar = new zn(false, true, true);
        this.b = znVar;
        znVar.u(-9866632);
        znVar.w(ul.M(9.0f));
        znVar.setCallback(this);
        znVar.x(ul.p1("fonts/num.otf"));
        znVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        FrameLayout frameLayout = new FrameLayout(context);
        klb klbVar = new klb();
        klbVar.a = em0Var;
        klbVar.a();
        klbVar.g.setColor(-14670806);
        klbVar.invalidateSelf();
        klbVar.f = ul.M(1.0f);
        frameLayout.setBackground(klbVar);
        addView(frameLayout, n0f.e(40, 40, 17));
        ImageView k = xg4.k(context, R.drawable.menu_comments);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        k.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(k, n0f.e(20, 20, 17));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(R.drawable.menu_comments_arrow);
        imageView.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(imageView, n0f.e(20, 20, 17));
        imageView.setPivotX(ul.M(10.27f));
        imageView.setPivotY(ul.M(9.58f));
    }

    public final void a(boolean z, boolean z2) {
        if (z2 && this.e == z) {
            return;
        }
        this.e = z;
        ImageView imageView = this.a;
        if (z2) {
            er8.t(imageView.animate().rotation(z ? 0.0f : 180.0f), n63.h, 420L);
        } else {
            imageView.setRotation(z ? 0.0f : 180.0f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yt7.d4, 31);
        super.dispatchDraw(canvas);
        float f = this.h;
        zn znVar = this.b;
        float i = znVar.i() * f;
        float max = Math.max(ul.M(12.0f), znVar.c() + ul.M(6.0f));
        canvas.save();
        RectF rectF = ul.P;
        rectF.set(getWidth() - max, 0.0f, getWidth(), ul.M(13.0f));
        canvas.scale(i, i, rectF.centerX(), rectF.centerY());
        rectF.inset(-ul.M(2.0f), -ul.M(2.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.d);
        rectF.set(getWidth() - max, 0.0f, getWidth(), ul.M(13.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.c);
        canvas.translate(((max - znVar.c()) / 2.0f) + rectF.left, ul.M(7.0f));
        znVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    public void setCount(int i) {
        this.b.t(i <= 0 ? "" : fg6.E(i, ','), true, true);
        if (this.f != i) {
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.n = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.n = ofFloat;
            ofFloat.addUpdateListener(new lt1(this, (byte) 17));
            this.n.addListener(new ji2(this, (byte) 2));
            f10.o(2.5f, this.n);
            this.n.setDuration(200L);
            this.n.start();
            this.f = i;
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }
}
