// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x8b extends View {
    public final vb8 a;
    public boolean b;
    public final un c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public en f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public x8b(Context context, vb8 vb8Var) {
        super(context);
        this.c = new un(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = vb8Var;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.e.H();
        this.s = true;
        en enVar = this.f;
        if (enVar != null) {
            enVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.e.J();
        this.s = false;
        en enVar = this.f;
        if (enVar != null) {
            enVar.o(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        if (this.n) {
            float f = this.c.f(false, this.b ? 1.0f : 0.0f);
            vb8 vb8Var = this.a;
            if (f < 1.0f) {
                Drawable drawable = vb8Var.o;
                Drawable drawable2 = vb8Var.o;
                drawable.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
                drawable2.setAlpha(ws7.d4);
                drawable2.draw(canvas);
            }
            if (f > 0.0f) {
                Drawable drawable3 = vb8Var.p;
                Drawable drawable4 = vb8Var.p;
                drawable3.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
                drawable4.setAlpha((int) (f * 255.0f));
                drawable4.draw(canvas);
                return;
            }
            return;
        }
        if (!this.h) {
            return;
        }
        en enVar = this.f;
        ImageReceiver imageReceiver = this.d;
        ImageReceiver imageReceiver2 = enVar != null ? enVar.k : imageReceiver;
        if (this.r) {
            ImageReceiver imageReceiver3 = this.e;
            if (imageReceiver3.m() != null) {
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                float f2 = measuredWidth / 2.0f;
                float f3 = measuredWidth << 1;
                imageReceiver3.g0(getPaddingLeft() - f2, getPaddingTop() - f2, f3, f3);
                if (imageReceiver3.x() != null && imageReceiver3.x().w()) {
                    this.r = false;
                    imageReceiver.n1 = (byte) 0;
                }
                imageReceiver2 = imageReceiver3;
                if (imageReceiver2 == null) {
                    imageReceiver2.g(canvas);
                    return;
                }
                return;
            }
        }
        if (imageReceiver2 != null) {
            imageReceiver2.g0(getPaddingLeft(), getPaddingTop(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        }
        if (imageReceiver2 == null) {
        }
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(p99 p99Var) {
        String str;
        String str2;
        this.n = p99Var == null || ((str2 = p99Var.f) != null && str2.equals("❤"));
        if (p99Var == null || (str = p99Var.f) == null || !str.equals("❤")) {
            this.b = false;
        } else {
            this.b = true;
        }
        en enVar = this.f;
        if (enVar != null) {
            enVar.o(this);
        }
        this.f = null;
        if (p99Var != null) {
            if (p99Var.g != 0) {
                en enVar2 = new en(3, zhf.w0, p99Var.g);
                this.f = enVar2;
                if (this.s) {
                    enVar2.b(this);
                }
            } else {
                blb blbVar = (blb) cw6.e0(zhf.w0).r.get(p99Var.f);
                if (blbVar != null) {
                    this.d.b0(tq5.c(blbVar.center_icon), "40_40_lastreactframe", lr3.f(blbVar.static_icon, ave.U6, 1.0f, null), "webp", blbVar, 1);
                }
            }
        }
        invalidate();
    }
}
