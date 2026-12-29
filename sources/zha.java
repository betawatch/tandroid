// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zha extends View implements rle {
    public static final yva x;
    public ImageReceiver a;
    public sd0 b;
    public qw9 c;
    public Paint d;
    public Paint e;
    public sza f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        yva yvaVar = new yva(new xha((byte) 0), new xha((byte) 1));
        yvaVar.c = 100.0f;
        x = yvaVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (!z) {
            this.n = f;
            invalidate();
            return;
        }
        sza szaVar = this.f;
        if (szaVar != null) {
            szaVar.d();
        }
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.s = false;
        this.r = false;
        float f2 = this.n;
        if (!z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            this.h = duration;
            duration.setInterpolator(i63.f);
            this.h.addUpdateListener(new f8a(this, (byte) 7));
            this.h.addListener(new by8((Object) this, (byte) 23));
            this.h.start();
            return;
        }
        final float f3 = f2 * 100.0f;
        sza szaVar2 = new sza(this, x);
        szaVar2.b = f3;
        szaVar2.c = true;
        this.f = szaVar2;
        final boolean z3 = f < this.n;
        final float f4 = f * 100.0f;
        this.s = z3;
        this.r = !z3;
        tza tzaVar = new tza(f4);
        tzaVar.i = f4;
        tzaVar.b(450.0f);
        tzaVar.a(1.0f);
        szaVar2.m = tzaVar;
        this.f.b(new gw3() { // from class: yha
            @Override // gw3
            public final void a(sza szaVar3, float f5, float f6) {
                zha zhaVar = zha.this;
                boolean z4 = z3;
                if (z4) {
                    if (f5 > f3 / 2.0f || !zhaVar.s) {
                        return;
                    }
                } else if (f5 < f4 / 2.0f || !zhaVar.r) {
                    return;
                }
                zhaVar.s = !z4;
                zhaVar.r = z4;
            }
        });
        this.f.a(new yx0(this, (byte) 10));
        this.f.h();
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.c.setState(getDrawableState());
    }

    public float getProgress() {
        return this.n;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.c.jumpToCurrentState();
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
        Paint paint = this.d;
        Paint paint2 = this.e;
        canvas.save();
        float f = 1.0f;
        if (this.r) {
            f = 1.0f - this.n;
        } else if (this.s) {
            f = this.n;
        }
        canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
        super.onDraw(canvas);
        this.a.g(canvas);
        int i = (int) (this.n * 255.0f);
        paint.setAlpha(i);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, Math.min(getWidth(), getHeight()) / 2.0f, paint);
        canvas.save();
        paint2.setAlpha(i);
        float strokeWidth = paint2.getStrokeWidth() + nm.M(10.0f);
        canvas.drawLine(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth, paint2);
        canvas.drawLine(strokeWidth, getHeight() - strokeWidth, getWidth() - strokeWidth, strokeWidth, paint2);
        canvas.restore();
        this.c.setBounds(0, 0, getWidth(), getHeight());
        this.c.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getLayoutParams().width, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getLayoutParams().height, TLObject.FLAG_30));
        this.a.g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAvatar(TLObject tLObject) {
        sd0 sd0Var = this.b;
        setContentDescription(fj6.a0("AccDescrSendAsPeer", null, 2131754770, tLObject instanceof k2d ? faf.k((k2d) tLObject, true) : tLObject instanceof bxb ? ((bxb) tLObject).title : tLObject instanceof lyb ? ((lyb) tLObject).title : ""));
        sd0Var.n(tLObject);
        this.a.S(tLObject, sd0Var, null);
    }

    public void setProgress(float f) {
        a(true, f != 0.0f, f);
    }

    @Override // rle
    public final void updateColors() {
        this.d.setColor(yle.v0(null, yle.Of, false));
        this.e.setColor(yle.v0(null, yle.Nf, false));
        if (this.c != null) {
            int q1 = yle.q1(0.2f, yle.v0(null, yle.X5, false));
            if (q1 != this.w) {
                this.w = q1;
                yle.G1(this.c, q1, true);
            }
            invalidate();
            return;
        }
        this.w = yle.q1(0.2f, yle.v0(null, yle.X5, false));
        int M = nm.M(18.0f);
        int i = this.w;
        qw9 h0 = yle.h0(M, M, M, M, 0, i, i);
        this.c = h0;
        h0.setCallback(this);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.c == drawable;
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
