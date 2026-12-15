// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x9a extends View {
    public boolean E;
    public Drawable F;
    public Rect G;
    public float H;
    public boolean I;
    public ValueAnimator J;
    public w9a K;
    public ny3 L;
    public boolean M;
    public boolean N;
    public float O;
    public float P;
    public int Q;
    public boolean R;
    public float S;
    public float T;
    public float U;
    public final jd2 V;
    public final /* synthetic */ paa W;
    public boolean a;
    public boolean b;
    public int c;
    public TLRPC.Document d;
    public bn e;
    public final xt5[] f;
    public ImageReceiver h;
    public final ImageReceiver n;
    public ImageReceiver r;
    public boolean s;
    public TL_stars.TL_starGiftUnique w;
    public Integer x;
    public ae9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9a(paa paaVar, Context context) {
        super(context);
        this.W = paaVar;
        this.a = false;
        this.b = false;
        this.f = new xt5[2];
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.n = imageReceiver;
        this.U = 1.0f;
        this.V = new jd2(this, (byte) 2);
        imageReceiver.y = true;
        setFocusable(true);
    }

    public final void a(q9a q9aVar) {
        if (this.h == null) {
            ImageReceiver imageReceiver = new ImageReceiver(q9aVar);
            this.h = imageReceiver;
            imageReceiver.m0(7);
            if (this.I) {
                this.h.I();
            }
            this.h.S0 = true;
        }
    }

    public final void b() {
        Paint paint;
        w9a w9aVar = this.K;
        if (w9aVar != null) {
            w9aVar.h = false;
            w9aVar.n = -1;
            if (w9aVar.a != 2 || (paint = w9aVar.y) == null) {
                return;
            }
            paint.setColor(gyb.v0(null, gyb.U6, false));
            return;
        }
        Context context = getContext();
        int i = zt8.M;
        this.K = new w9a(this, context);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(16.66f), TLObject.FLAG_30);
        this.K.measure(makeMeasureSpec, makeMeasureSpec);
        w9a w9aVar2 = this.K;
        w9aVar2.layout(0, 0, w9aVar2.getMeasuredWidth(), this.K.getMeasuredHeight());
    }

    public final void c(TLRPC.Document document, q9a q9aVar) {
        this.d = document;
        a(q9aVar);
        nqb f = ls3.f(document, gyb.g6, 0.2f, null);
        int i = this.W.a0;
        ImageReceiver imageReceiver = this.h;
        if (i == 6) {
            imageReceiver.Z(vt5.b(document), !bf6.e(16388) ? "34_34_firstframe" : "34_34", null, null, f, document.size, null, document, 0);
        } else {
            imageReceiver.Z(vt5.b(document), "100_100_firstframe", null, null, f, 0L, "tgs", document, 0);
        }
        this.R = true;
        this.e = null;
    }

    public final void d(boolean z, boolean z2) {
        if (this.M != z) {
            this.M = z;
            if (z2) {
                return;
            }
            this.S = z ? 1.0f : 0.0f;
            this.T = z ? 1.0f : 0.0f;
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.M || !z || !z2 || this.W.a0 == 14) {
            this.N = false;
            d(z, z2);
            return;
        }
        byte b = 1;
        this.N = true;
        this.T = 1.0f;
        this.S = 1.0f;
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.J.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.O, 1.6f, 0.7f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new u9a(this, b));
        this.J.addListener(new v9a(this, (byte) 2));
        this.J.setInterpolator(new LinearInterpolator());
        this.J.setDuration(200L);
        this.J.start();
    }

    public final void f() {
        if (!this.M || this.W.a0 == 14) {
            return;
        }
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.J.cancel();
        }
        this.O = 1.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new u9a(this, (byte) 2));
        this.J.addListener(new v9a(this, (byte) 1));
        o40.p(5.0f, this.J);
        this.J.setDuration(350L);
        this.J.start();
        d(false, true);
    }

    public float getAnimatedScale() {
        return this.U;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (dp5.b || getParent() == null) {
            return;
        }
        ((View) getParent()).invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.I) {
            return;
        }
        this.I = true;
        Drawable drawable = this.F;
        if (drawable instanceof qm) {
            ((qm) drawable).a(this.V);
        }
        ImageReceiver imageReceiver = this.h;
        if (imageReceiver != null) {
            imageReceiver.p0((View) getParent());
            this.h.I();
        }
        this.n.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.I) {
            this.I = false;
            Drawable drawable = this.F;
            if (drawable instanceof qm) {
                ((qm) drawable).n(this.V);
                hm hmVar = ((qm) this.F).k;
                if (hmVar != null) {
                    hmVar.S(false);
                }
            }
            ImageReceiver imageReceiver = this.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                this.h.S(false);
            }
            this.n.K();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        bn bnVar;
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str2 = null;
        if (this.a) {
            str2 = ki6.M0(2131745930, null);
        } else {
            ae9 ae9Var = this.y;
            if (ae9Var == null || (str = ae9Var.f) == null) {
                TLRPC.Document document = this.d;
                if (document == null && (bnVar = this.e) != null && (document = bnVar.document) == null) {
                    document = qm.e(this.W.W, bnVar.getDocumentId());
                }
                if (document != null) {
                    str2 = db7.V(document, null, null);
                }
            } else {
                str2 = str;
            }
        }
        if (str2 != null) {
            accessibilityNodeInfo.setContentDescription(str2);
        }
        accessibilityNodeInfo.setSelected(this.M);
        accessibilityNodeInfo.setClickable(true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30));
    }

    public void setAnimatedScale(float f) {
        this.U = f;
    }

    public void setDrawable(Drawable drawable) {
        Drawable drawable2 = this.F;
        if (drawable2 != drawable) {
            boolean z = this.I;
            jd2 jd2Var = this.V;
            if (z && drawable2 != null && (drawable2 instanceof qm)) {
                ((qm) drawable2).n(jd2Var);
            }
            this.F = drawable;
            if (this.I && (drawable instanceof qm)) {
                ((qm) drawable).a(jd2Var);
            }
        }
    }

    public void setEmojicon(String str) {
        if (TextUtils.isEmpty(str)) {
            this.L = null;
        } else {
            this.L = ry3.g(str);
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.J) != null) {
                valueAnimator.removeAllListeners();
                this.J.cancel();
            }
            if (z) {
                return;
            }
            float f = this.O;
            if (f == 0.0f || this.W.a0 == 14) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            this.J = ofFloat;
            ofFloat.addUpdateListener(new u9a(this, (byte) 0));
            this.J.addListener(new v9a(this, (byte) 0));
            o40.p(5.0f, this.J);
            this.J.setDuration(350L);
            this.J.start();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (dp5.b) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
