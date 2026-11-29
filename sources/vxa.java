// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vxa extends View {
    public final uxa a;
    public final wqb b;
    public float c;
    public float d;
    public Drawable e;

    public vxa(int i, wqb wqbVar, Context context) {
        super(context);
        this.b = wqbVar;
        uxa uxaVar = new uxa(i, wqbVar, this);
        this.a = uxaVar;
        uxaVar.y.setCallback(this);
        op7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        uxa uxaVar = this.a;
        um umVar = uxaVar.e;
        oz4 oz4Var = uxaVar.j;
        ImageReceiver imageReceiver = uxaVar.d;
        uxaVar.N = false;
        uxaVar.Q = null;
        uxaVar.R = null;
        uxaVar.p = false;
        uxaVar.k = (TL_stars.starGiftAttributeBackdrop) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        uxaVar.l = (TL_stars.starGiftAttributePattern) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = uxaVar.m;
        uxaVar.m = (TL_stars.starGiftAttributeModel) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = uxaVar.f;
        uxaVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = uxaVar.l;
        if (stargiftattributepattern != null) {
            umVar.i(stargiftattributepattern.document, false);
        } else {
            umVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = uxaVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            h2b.e1(imageReceiver, uxaVar.m.document, op7.u1);
        }
        boolean z2 = tL_starGiftUnique.burned;
        uxaVar.L = z2;
        if (z2) {
            oz4Var.f(brb.v0(brb.q7, uxaVar.c));
            uxaVar.M = asb.b;
            oz4Var.h(11, nd6.M0(2131749807, null), true);
        } else {
            oz4Var.e(uxaVar.k, true, false);
            oz4Var.h(11, nd6.M0(2131749808, null), true);
        }
        if (uxaVar.S) {
            imageReceiver.I();
            umVar.a();
            uxaVar.y.d.I();
        }
        uxaVar.O = b10.y(64.0f, (hm.q.y - a.getCurrentActionBarHeight()) - hm.m, (int) (hm.O1() ? hm.P0() * 0.6f : (hm.q.x * 0.62f) - hm.L(34.0f)));
        if (!hm.O1()) {
            uxaVar.O = (int) (uxaVar.O * 1.2f);
        }
        uxaVar.O -= hm.L(8.0f);
        uxaVar.h(tL_starGiftUnique, j, tL_textWithEntities, str);
        w94 w94Var = uxaVar.T;
        if (z) {
            int round = Math.round(w94Var.h ? w94Var.g : w94Var.f);
            int i = uxaVar.O;
            if (round != i) {
                w94Var.a(i);
            }
        } else {
            w94Var.c(uxaVar.O);
        }
        requestLayout();
        invalidate();
    }

    public uxa getLayout() {
        return this.a;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uxa uxaVar = this.a;
        uxaVar.S = false;
        uxaVar.d.K();
        uxaVar.e.b();
        by4 by4Var = uxaVar.y;
        by4Var.d.K();
        hn.release((View) null, by4Var.q);
        by4Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int height = getParent() instanceof View ? ((View) getParent()).getHeight() : 0;
        wqb wqbVar = this.b;
        if (wqbVar != null) {
            wqbVar.b(0.0f, getY(), getMeasuredWidth(), height);
        } else {
            brb.q(0.0f, getY(), getMeasuredWidth(), height);
        }
        uxa uxaVar = this.a;
        this.c = (getWidth() - ((int) uxaVar.T.f)) / 2.0f;
        float L = uxaVar.T.f + hm.L(8.0f);
        float width = (getWidth() - L) / 2.0f;
        float L2 = this.d - hm.L(4.0f);
        RectF rectF = hm.P;
        rectF.set(width, L2, L + width, uxaVar.P + L2 + hm.L(8.0f));
        Rect rect = hm.Q;
        rectF.round(rect);
        this.e.setBounds(rect);
        this.e.draw(canvas);
        canvas.save();
        canvas.translate(this.c, this.d);
        uxaVar.b(canvas);
        uxaVar.c(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = (int) this.a.T.f;
        this.c = (size - i3) / 2.0f;
        float paddingTop = getPaddingTop();
        this.d = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + r4.P);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.e(this.c, this.d, motionEvent);
    }

    public void setLayoutBackground(Drawable drawable) {
        this.e = drawable;
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a.y;
    }
}
