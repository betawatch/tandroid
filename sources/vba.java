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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vba extends View implements qrb {
    public static final upa x;
    public ImageReceiver a;
    public rb0 b;
    public hf0 c;
    public Paint d;
    public Paint e;
    public pta f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        upa upaVar = new upa(new bv9((byte) 21), new bv9((byte) 22));
        upaVar.c = 100.0f;
        x = upaVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (!z) {
            this.n = f;
            invalidate();
            return;
        }
        pta ptaVar = this.f;
        if (ptaVar != null) {
            ptaVar.d();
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
            duration.setInterpolator(v43.f);
            this.h.addUpdateListener(new q79(this, (byte) 23));
            this.h.addListener(new gs9((Object) this, (byte) 10));
            this.h.start();
            return;
        }
        float f3 = f2 * 100.0f;
        pta ptaVar2 = new pta(this, x);
        ptaVar2.b = f3;
        ptaVar2.c = true;
        this.f = ptaVar2;
        boolean z3 = f < this.n;
        float f4 = f * 100.0f;
        this.s = z3;
        this.r = !z3;
        qta qtaVar = new qta(f4);
        qtaVar.i = f4;
        qtaVar.b(450.0f);
        qtaVar.a(1.0f);
        ptaVar2.m = qtaVar;
        this.f.b(new i02(this, z3, f3, f4));
        this.f.a(new iw0(this, (byte) 9));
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
        float strokeWidth = paint2.getStrokeWidth() + hl.M(10.0f);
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
        rb0 rb0Var = this.b;
        setContentDescription(xd6.a0("AccDescrSendAsPeer", null, 2131754770, tLObject instanceof TLRPC.User ? jfc.k((TLRPC.User) tLObject, true) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : tLObject instanceof TLRPC.ChatInvite ? ((TLRPC.ChatInvite) tLObject).title : ""));
        rb0Var.k(tLObject);
        this.a.U(tLObject, rb0Var, null);
    }

    public void setProgress(float f) {
        a(true, f != 0.0f, f);
    }

    @Override // qrb
    public final void updateColors() {
        this.d.setColor(xrb.w0(null, xrb.Uf, false));
        this.e.setColor(xrb.w0(null, xrb.Tf, false));
        if (this.c != null) {
            int p1 = xrb.p1(0.2f, xrb.w0(null, xrb.d6, false));
            if (p1 != this.w) {
                this.w = p1;
                xrb.F1(this.c, p1, true);
            }
            invalidate();
            return;
        }
        this.w = xrb.p1(0.2f, xrb.w0(null, xrb.d6, false));
        int M = hl.M(18.0f);
        int i = this.w;
        hf0 i0 = xrb.i0(M, M, M, M, 0, i, i);
        this.c = i0;
        i0.setCallback(this);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.c == drawable;
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
