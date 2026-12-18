// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class znb extends View {
    public final vl8 a;
    public boolean b;
    public final hn c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public rm f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public znb(Context context, vl8 vl8Var) {
        super(context);
        this.c = new hn(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = vl8Var;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.e.H();
        this.s = true;
        rm rmVar = this.f;
        if (rmVar != null) {
            rmVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.e.J();
        this.s = false;
        rm rmVar = this.f;
        if (rmVar != null) {
            rmVar.o(this);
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
            float e = this.c.e(false, this.b ? 1.0f : 0.0f);
            vl8 vl8Var = this.a;
            if (e < 1.0f) {
                Drawable drawable = vl8Var.o;
                Drawable drawable2 = vl8Var.o;
                drawable.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
                drawable2.setAlpha(v18.d4);
                drawable2.draw(canvas);
            }
            if (e > 0.0f) {
                Drawable drawable3 = vl8Var.p;
                Drawable drawable4 = vl8Var.p;
                drawable3.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
                drawable4.setAlpha((int) (e * 255.0f));
                drawable4.draw(canvas);
                return;
            }
            return;
        }
        if (!this.h) {
            return;
        }
        rm rmVar = this.f;
        ImageReceiver imageReceiver = this.d;
        ImageReceiver imageReceiver2 = rmVar != null ? rmVar.k : imageReceiver;
        if (this.r) {
            ImageReceiver imageReceiver3 = this.e;
            if (imageReceiver3.m() != null) {
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                float f = measuredWidth / 2.0f;
                float f2 = measuredWidth << 1;
                imageReceiver3.h0(getPaddingLeft() - f, getPaddingTop() - f, f2, f2);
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

    public void setReaction(vk9 vk9Var) {
        String str;
        String str2;
        this.n = vk9Var == null || ((str2 = vk9Var.f) != null && str2.equals("❤"));
        if (vk9Var == null || (str = vk9Var.f) == null || !str.equals("❤")) {
            this.b = false;
        } else {
            this.b = true;
        }
        rm rmVar = this.f;
        if (rmVar != null) {
            rmVar.o(this);
        }
        this.f = null;
        if (vk9Var != null) {
            if (vk9Var.g != 0) {
                rm rmVar2 = new rm(3, ztc.w0, vk9Var.g);
                this.f = rmVar2;
                if (this.s) {
                    rmVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(ztc.w0).r.get(vk9Var.f);
                if (tL_availableReaction != null) {
                    this.d.c0(qy5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", av3.f(tL_availableReaction.static_icon, j6c.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
