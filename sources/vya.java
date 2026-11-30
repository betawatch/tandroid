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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vya extends View {
    public final uya a;
    public final trb b;
    public float c;
    public float d;
    public Drawable e;

    public vya(int i, trb trbVar, Context context) {
        super(context);
        this.b = trbVar;
        uya uyaVar = new uya(i, trbVar, this);
        this.a = uyaVar;
        uyaVar.y.setCallback(this);
        lq7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        uya uyaVar = this.a;
        ul ulVar = uyaVar.e;
        nz4 nz4Var = uyaVar.j;
        ImageReceiver imageReceiver = uyaVar.d;
        uyaVar.N = false;
        uyaVar.Q = null;
        uyaVar.R = null;
        uyaVar.p = false;
        uyaVar.k = (TL_stars.starGiftAttributeBackdrop) e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        uyaVar.l = (TL_stars.starGiftAttributePattern) e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = uyaVar.m;
        uyaVar.m = (TL_stars.starGiftAttributeModel) e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = uyaVar.f;
        uyaVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = uyaVar.l;
        if (stargiftattributepattern != null) {
            ulVar.i(stargiftattributepattern.document, false);
        } else {
            ulVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = uyaVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            h3b.d1(imageReceiver, uyaVar.m.document, lq7.u1);
        }
        boolean z2 = tL_starGiftUnique.burned;
        uyaVar.L = z2;
        if (z2) {
            nz4Var.f(xrb.v0(xrb.q7, uyaVar.c));
            uyaVar.M = vsb.b;
            nz4Var.h(11, xd6.M0(2131749831, null), true);
        } else {
            nz4Var.e(uyaVar.k, true, false);
            nz4Var.h(11, xd6.M0(2131749832, null), true);
        }
        if (uyaVar.S) {
            imageReceiver.I();
            ulVar.a();
            uyaVar.y.d.I();
        }
        uyaVar.O = b00.y(64.0f, (hl.q.y - a.getCurrentActionBarHeight()) - hl.m, (int) (hl.P1() ? hl.Q0() * 0.6f : (hl.q.x * 0.62f) - hl.M(34.0f)));
        if (!hl.P1()) {
            uyaVar.O = (int) (uyaVar.O * 1.2f);
        }
        uyaVar.O -= hl.M(8.0f);
        uyaVar.h(tL_starGiftUnique, j, tL_textWithEntities, str);
        e94 e94Var = uyaVar.T;
        if (z) {
            int round = Math.round(e94Var.h ? e94Var.g : e94Var.f);
            int i = uyaVar.O;
            if (round != i) {
                e94Var.a(i);
            }
        } else {
            e94Var.c(uyaVar.O);
        }
        requestLayout();
        invalidate();
    }

    public uya getLayout() {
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
        uya uyaVar = this.a;
        uyaVar.S = false;
        uyaVar.d.K();
        uyaVar.e.b();
        ay4 ay4Var = uyaVar.y;
        ay4Var.d.K();
        hm.release((View) null, ay4Var.q);
        ay4Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int height = getParent() instanceof View ? ((View) getParent()).getHeight() : 0;
        trb trbVar = this.b;
        if (trbVar != null) {
            trbVar.b(0.0f, getY(), getMeasuredWidth(), height);
        } else {
            xrb.q(0.0f, getY(), getMeasuredWidth(), height);
        }
        uya uyaVar = this.a;
        this.c = (getWidth() - ((int) uyaVar.T.f)) / 2.0f;
        float M = uyaVar.T.f + hl.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.d - hl.M(4.0f);
        RectF rectF = hl.P;
        rectF.set(width, M2, M + width, uyaVar.P + M2 + hl.M(8.0f));
        Rect rect = hl.Q;
        rectF.round(rect);
        this.e.setBounds(rect);
        this.e.draw(canvas);
        canvas.save();
        canvas.translate(this.c, this.d);
        uyaVar.b(canvas);
        uyaVar.c(canvas);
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
