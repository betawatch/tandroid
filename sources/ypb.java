// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ypb extends View {
    public final hn8 a;
    public boolean b;
    public final io c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public rn f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public ypb(Context context, hn8 hn8Var) {
        super(context);
        this.c = new io(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = hn8Var;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.e.H();
        this.s = true;
        rn rnVar = this.f;
        if (rnVar != null) {
            rnVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.e.J();
        this.s = false;
        rn rnVar = this.f;
        if (rnVar != null) {
            rnVar.o(this);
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
            hn8 hn8Var = this.a;
            if (f < 1.0f) {
                Drawable drawable = hn8Var.o;
                Drawable drawable2 = hn8Var.o;
                drawable.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
                drawable2.setAlpha(j38.d4);
                drawable2.draw(canvas);
            }
            if (f > 0.0f) {
                Drawable drawable3 = hn8Var.p;
                Drawable drawable4 = hn8Var.p;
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
        rn rnVar = this.f;
        ImageReceiver imageReceiver = this.d;
        ImageReceiver imageReceiver2 = rnVar != null ? rnVar.k : imageReceiver;
        if (this.r) {
            ImageReceiver imageReceiver3 = this.e;
            if (imageReceiver3.m() != null) {
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                float f2 = measuredWidth / 2.0f;
                float f3 = measuredWidth << 1;
                imageReceiver3.h0(getPaddingLeft() - f2, getPaddingTop() - f2, f3, f3);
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
            imageReceiver2.h0(getPaddingLeft(), getPaddingTop(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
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

    public void setReaction(pm9 pm9Var) {
        String str;
        String str2;
        this.n = pm9Var == null || ((str2 = pm9Var.f) != null && str2.equals("❤"));
        if (pm9Var == null || (str = pm9Var.f) == null || !str.equals("❤")) {
            this.b = false;
        } else {
            this.b = true;
        }
        rn rnVar = this.f;
        if (rnVar != null) {
            rnVar.o(this);
        }
        this.f = null;
        if (pm9Var != null) {
            if (pm9Var.g != 0) {
                rn rnVar2 = new rn(3, hwc.w0, pm9Var.g);
                this.f = rnVar2;
                if (this.s) {
                    rnVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(hwc.w0).r.get(pm9Var.f);
                if (tL_availableReaction != null) {
                    this.d.c0(xz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", hw3.f(tL_availableReaction.static_icon, l8c.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
