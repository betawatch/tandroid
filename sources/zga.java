// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zga extends View implements oxb {
    public static final pva x;
    public ImageReceiver a;
    public ad0 b;
    public tv9 c;
    public Paint d;
    public Paint e;
    public jza f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        pva pvaVar = new pva(new dy9((byte) 26), new dy9((byte) 27));
        pvaVar.c = 100.0f;
        x = pvaVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (!z) {
            this.n = f;
            invalidate();
            return;
        }
        jza jzaVar = this.f;
        if (jzaVar != null) {
            jzaVar.d();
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
            duration.setInterpolator(f73.f);
            this.h.addUpdateListener(new aaa(this, (byte) 4));
            this.h.addListener(new w09((Object) this, (byte) 19));
            this.h.start();
            return;
        }
        final float f3 = f2 * 100.0f;
        jza jzaVar2 = new jza(this, x);
        jzaVar2.b = f3;
        jzaVar2.c = true;
        this.f = jzaVar2;
        final boolean z3 = f < this.n;
        final float f4 = f * 100.0f;
        this.s = z3;
        this.r = !z3;
        kza kzaVar = new kza(f4);
        kzaVar.i = f4;
        kzaVar.b(450.0f);
        kzaVar.a(1.0f);
        jzaVar2.m = kzaVar;
        this.f.b(new ov3() { // from class: yga
            @Override // ov3
            public final void a(jza jzaVar3, float f5, float f6) {
                zga zgaVar = zga.this;
                boolean z4 = z3;
                if (z4) {
                    if (f5 > f3 / 2.0f || !zgaVar.s) {
                        return;
                    }
                } else if (f5 < f4 / 2.0f || !zgaVar.r) {
                    return;
                }
                zgaVar.s = !z4;
                zgaVar.r = z4;
            }
        });
        this.f.a(new qx0(this, (byte) 10));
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
        this.a.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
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
        this.a.h(canvas, null);
        int i = (int) (this.n * 255.0f);
        paint.setAlpha(i);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, Math.min(getWidth(), getHeight()) / 2.0f, paint);
        canvas.save();
        paint2.setAlpha(i);
        float strokeWidth = paint2.getStrokeWidth() + bm.M(10.0f);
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
        this.a.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAvatar(TLObject tLObject) {
        ad0 ad0Var = this.b;
        setContentDescription(fi6.a0("AccDescrSendAsPeer", null, 2131754770, tLObject instanceof TLRPC.User ? klc.k((TLRPC.User) tLObject, true) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : tLObject instanceof TLRPC.ChatInvite ? ((TLRPC.ChatInvite) tLObject).title : ""));
        ad0Var.k(tLObject);
        this.a.U(tLObject, ad0Var, null);
    }

    public void setProgress(float f) {
        a(true, f != 0.0f, f);
    }

    @Override // oxb
    public final void updateColors() {
        this.d.setColor(vxb.v0(null, vxb.Of, false));
        this.e.setColor(vxb.v0(null, vxb.Nf, false));
        if (this.c != null) {
            int p1 = vxb.p1(0.2f, vxb.v0(null, vxb.X5, false));
            if (p1 != this.w) {
                this.w = p1;
                vxb.F1(this.c, p1, true);
            }
            invalidate();
            return;
        }
        this.w = vxb.p1(0.2f, vxb.v0(null, vxb.X5, false));
        int M = bm.M(18.0f);
        int i = this.w;
        tv9 g0 = vxb.g0(M, M, M, M, 0, i, i);
        this.c = g0;
        g0.setCallback(this);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.c == drawable;
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
