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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vaa extends View implements tqb {
    public static final voa x;
    public ImageReceiver a;
    public rc0 b;
    public hg0 c;
    public Paint d;
    public Paint e;
    public qsa f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        voa voaVar = new voa(new ou9((byte) 16), new ou9((byte) 17));
        voaVar.c = 100.0f;
        x = voaVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (!z) {
            this.n = f;
            invalidate();
            return;
        }
        qsa qsaVar = this.f;
        if (qsaVar != null) {
            qsaVar.d();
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
            duration.setInterpolator(r53.f);
            this.h.addUpdateListener(new o69(this, (byte) 25));
            this.h.addListener(new z89((Object) this, (byte) 12));
            this.h.start();
            return;
        }
        float f3 = f2 * 100.0f;
        qsa qsaVar2 = new qsa(this, x);
        qsaVar2.b = f3;
        qsaVar2.c = true;
        this.f = qsaVar2;
        boolean z3 = f < this.n;
        float f4 = f * 100.0f;
        this.s = z3;
        this.r = !z3;
        rsa rsaVar = new rsa(f4);
        rsaVar.i = f4;
        rsaVar.b(450.0f);
        rsaVar.a(1.0f);
        qsaVar2.m = rsaVar;
        this.f.b(new e12(this, z3, f3, f4));
        this.f.a(new hx0(this, (byte) 9));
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
        float strokeWidth = paint2.getStrokeWidth() + hm.L(10.0f);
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
        rc0 rc0Var = this.b;
        setContentDescription(nd6.a0("AccDescrSendAsPeer", null, 2131754770, tLObject instanceof TLRPC.User ? nec.k((TLRPC.User) tLObject, true) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : tLObject instanceof TLRPC.ChatInvite ? ((TLRPC.ChatInvite) tLObject).title : ""));
        rc0Var.k(tLObject);
        this.a.U(tLObject, rc0Var, null);
    }

    public void setProgress(float f) {
        a(true, f != 0.0f, f);
    }

    @Override // tqb
    public final void updateColors() {
        this.d.setColor(brb.w0(null, brb.Uf, false));
        this.e.setColor(brb.w0(null, brb.Tf, false));
        if (this.c != null) {
            int p1 = brb.p1(0.2f, brb.w0(null, brb.d6, false));
            if (p1 != this.w) {
                this.w = p1;
                brb.F1(this.c, p1, true);
            }
            invalidate();
            return;
        }
        this.w = brb.p1(0.2f, brb.w0(null, brb.d6, false));
        int L = hm.L(18.0f);
        int i = this.w;
        hg0 i0 = brb.i0(L, L, L, L, 0, i, i);
        this.c = i0;
        i0.setCallback(this);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.c == drawable;
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
