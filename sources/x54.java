// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class x54 extends ViewGroup implements e8c {
    public boolean H;
    public Boolean I;
    public float J;
    public float K;
    public boolean L;
    public ValueAnimator M;
    public int N;
    public int O;
    public int P;
    public float Q;
    public final /* synthetic */ a64 R;
    public Long a;
    public boolean b;
    public final boolean c;
    public final yg0 d;
    public final vj9 e;
    public final e29 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public d84 w;
    public rn x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x54(a64 a64Var, Context context, int i) {
        super(context);
        this.R = a64Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(l8c.L(a64Var.k(), 0, 0));
        vj9 vj9Var = new vj9(i, cn.M(24.0f), cn.M(24.0f), false, null);
        this.e = vj9Var;
        vj9Var.setBounds(cn.M(3.0f), cn.M(3.0f), cn.M(27.0f), cn.M(27.0f));
        vj9Var.N(this);
        vj9Var.F(true);
        vj9Var.start();
        d();
    }

    private void setColor(int i) {
        a64 a64Var = this.R;
        int i2 = a64Var.W;
        if (i2 == 5 || i2 == 7) {
            i = a64Var.T;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        yg0 yg0Var = this.d;
        if (yg0Var != null && !this.c) {
            yg0Var.setColorFilter(porterDuffColorFilter);
            yg0Var.invalidate();
        }
        vj9 vj9Var = this.e;
        if (vj9Var != null) {
            vj9Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        e29 e29Var = this.f;
        if (e29Var == null) {
            return;
        }
        this.I = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            e29Var.setImageResource(R.drawable.msg_mini_lockedemoji);
            return;
        }
        Drawable mutate = getResources().getDrawable(R.drawable.msg_mini_addemoji).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        e29Var.setImageDrawable(mutate);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.yf));
        hashSet.add(Integer.valueOf(l8c.Af));
        hashSet.add(Integer.valueOf(l8c.Fl));
    }

    public final void b() {
        in inVar;
        rn rnVar = this.x;
        if (rnVar == null || (inVar = rnVar.k) == null) {
            return;
        }
        if (inVar.x() != null) {
            inVar.x().I(0);
            inVar.x().stop();
        } else if (inVar.l() != null) {
            inVar.l().stop();
        }
    }

    public final void c() {
        xz5 xz5Var;
        TLRPC.PhotoSize y;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        rn m;
        yg0 yg0Var = this.d;
        if (yg0Var == null) {
            return;
        }
        if (this.y && this.H) {
            rn rnVar = this.x;
            if (rnVar != null) {
                rnVar.o(yg0Var);
                this.x = null;
            } else if (this.s != null || this.r != null) {
                yg0Var.c();
                TLRPC.Document document = this.s;
                int i = hwc.w0;
                a64 a64Var = this.R;
                if (document != null) {
                    m = rn.l(i, a64Var.V, document);
                    this.x = m;
                } else {
                    m = rn.m(i, this.r.longValue(), null, a64Var.V);
                    this.x = m;
                }
                m.b(yg0Var);
                yg0Var.setImageDrawable(this.x);
            }
            yg0Var.c();
            d84 d84Var = this.w;
            if (d84Var != null) {
                TLRPC.StickerSet stickerSet = d84Var.b;
                if (stickerSet == null || (y = ok4.y(stickerSet.thumbs, 90, false, null, false)) == null) {
                    xz5Var = null;
                } else {
                    if (stickerSet.access_hash != 0) {
                        tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetShortName.id = stickerSet.id;
                        tL_inputStickerSetShortName.access_hash = stickerSet.access_hash;
                    } else {
                        tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = stickerSet.short_name;
                    }
                    TLRPC.InputStickerSet inputStickerSet = tL_inputStickerSetShortName;
                    TLRPC.FileLocation fileLocation = y.location;
                    xz5Var = xz5.h(fileLocation, y.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, y.type);
                }
                this.d.o(xz5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    x57.e0(hwc.w0).o0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            rn rnVar2 = this.x;
            if (rnVar2 != null) {
                rnVar2.o(yg0Var);
                this.x = null;
            }
            yg0Var.c();
        }
        if (this.y && this.H) {
            yg0Var.onAttachedToWindow();
        } else {
            yg0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        a64 a64Var = this.R;
        int k = a64Var.k();
        h8c h8cVar = a64Var.s;
        l8c.G1(background, k, false);
        if (a64Var.S) {
            setColor(or2.p(l8c.u0(l8c.Fl, h8cVar), (int) (cn.V1(0.4f, 0.8f, this.K) * 255.0f)));
        } else {
            setColor(or2.f(this.K, l8c.u0(l8c.yf, h8cVar), l8c.u0(l8c.Af, h8cVar)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        vj9 vj9Var = this.e;
        if (vj9Var == null || !this.H) {
            return;
        }
        vj9Var.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.H) {
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    public final void e(boolean z) {
        if (Math.abs(this.J - (z ? 1.0f : 0.0f)) < 0.01f) {
            return;
        }
        float f = z ? 1.0f : 0.0f;
        this.J = f;
        e29 e29Var = this.f;
        e29Var.setScaleX(f);
        e29Var.setScaleY(this.J);
        e29Var.setAlpha(this.J);
        e29Var.setVisibility(z ? 0 : 8);
    }

    public final void f() {
        e29 e29Var = this.f;
        if (e29Var == null || e29Var.h || !(getDrawable() instanceof rn)) {
            return;
        }
        if (((rn) getDrawable()).c()) {
            e29Var.setImageReceiver(null);
            e29Var.setColor(this.R.T);
            return;
        }
        in inVar = ((rn) getDrawable()).k;
        if (inVar != null) {
            e29Var.setImageReceiver(inVar);
            e29Var.invalidate();
        }
    }

    public final void g(boolean z, boolean z2) {
        yg0 yg0Var = this.d;
        if ((yg0Var == null || yg0Var.getImageReceiver().W != null || this.R.S) && this.L != z) {
            this.L = z;
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.M = null;
            }
            if (!z) {
                b();
            }
            if (!z2) {
                this.K = z ? 1.0f : 0.0f;
                d();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, z ? 1.0f : 0.0f);
            this.M = ofFloat;
            ofFloat.addUpdateListener(new cv1(this, (byte) 26));
            this.M.addListener(new a8((byte) 28, (Object) this, z));
            this.M.setDuration(cv5.d() ? 0L : 350L);
            this.M.setInterpolator(m93.h);
            this.M.start();
        }
    }

    public Drawable getDrawable() {
        yg0 yg0Var = this.d;
        if (yg0Var != null) {
            return yg0Var.getImageReceiver().W;
        }
        return null;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (cv5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        c();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.H) {
            super.onDraw(canvas);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        TLRPC.Document e;
        TLRPC.StickerSet stickerSet;
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription == null) {
            d84 d84Var = this.w;
            if (d84Var == null || (stickerSet = d84Var.b) == null || (str = stickerSet.title) == null) {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = fi7.W(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = rn.e(hwc.w0, l.longValue())) != null) {
                        contentDescription = fi7.W(e, null, null);
                    }
                }
            } else {
                contentDescription = str;
            }
        }
        Boolean bool = this.I;
        if (bool != null && !bool.booleanValue()) {
            String M0 = xo6.M0(2131750754, null);
            if (contentDescription == null) {
                contentDescription = M0;
            } else {
                contentDescription = ((Object) contentDescription) + ", " + M0;
            }
        }
        if (contentDescription != null) {
            accessibilityNodeInfo.setContentDescription(contentDescription);
        }
        accessibilityNodeInfo.setSelected(this.L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yg0 yg0Var = this.d;
        if (yg0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            yg0Var.layout(i5 - (yg0Var.getMeasuredWidth() / 2), i6 - (yg0Var.getMeasuredHeight() / 2), (yg0Var.getMeasuredWidth() / 2) + i5, (yg0Var.getMeasuredHeight() / 2) + i6);
        }
        e29 e29Var = this.f;
        if (e29Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            e29Var.layout(i7 - e29Var.getMeasuredWidth(), i8 - e29Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cn.M(30.0f), cn.M(30.0f));
        yg0 yg0Var = this.d;
        if (yg0Var != null) {
            yg0Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_30));
        }
        e29 e29Var = this.f;
        if (e29Var != null) {
            e29Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(12.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(12.0f), TLObject.FLAG_30));
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        in inVar;
        rn rnVar = this.x;
        if (rnVar != null && (inVar = rnVar.k) != null) {
            if (inVar.l() != null) {
                inVar.l().y(0L, true, false);
            }
            inVar.v0(false);
        }
        return super.performClick();
    }

    public void setAnimatedEmojiDocument(TLRPC.Document document) {
        TLRPC.Document document2 = this.s;
        if ((document2 != null || this.r != null) && document != null) {
            Long l = this.r;
            if ((l != null ? l.longValue() : document2.id) == document.id) {
                return;
            }
        }
        rn rnVar = this.x;
        yg0 yg0Var = this.d;
        if (rnVar != null) {
            rnVar.o(yg0Var);
            this.x = null;
        }
        yg0Var.c();
        this.s = document;
        this.r = null;
        c();
    }

    public void setAnimatedEmojiDocumentId(long j) {
        TLRPC.Document document = this.s;
        if ((document != null || this.r != null) && j != 0) {
            Long l = this.r;
            if ((l != null ? l.longValue() : document.id) == j) {
                return;
            }
        }
        rn rnVar = this.x;
        yg0 yg0Var = this.d;
        if (rnVar != null) {
            rnVar.o(yg0Var);
            this.x = null;
        }
        yg0Var.c();
        this.s = null;
        this.r = j != 0 ? Long.valueOf(j) : null;
        c();
    }

    public void setDrawable(Drawable drawable) {
        setAnimatedEmojiDocument(null);
        setStickerThumb(null);
        this.d.setImageDrawable(drawable);
    }

    public void setStickerThumb(d84 d84Var) {
        if (d84Var != null && d84Var.b == null) {
            d84Var = null;
        }
        d84 d84Var2 = this.w;
        if (d84Var2 == null || d84Var == null || d84Var2.b.id != d84Var.b.id) {
            rn rnVar = this.x;
            yg0 yg0Var = this.d;
            if (rnVar != null && this.s == null && this.r == null) {
                rnVar.o(yg0Var);
                this.x = null;
            }
            yg0Var.c();
            this.w = d84Var;
            c();
        }
    }

    @Override // e8c
    public final void updateColors() {
        a64 a64Var = this.R;
        try {
            int u0 = l8c.u0(l8c.yf, a64Var.s);
            int u02 = l8c.u0(l8c.Af, a64Var.s);
            int k = a64Var.k();
            if (u0 == this.N && u02 == this.O && k == this.P && this.Q == this.K) {
                return;
            }
            this.N = u0;
            this.O = u02;
            this.P = k;
            this.Q = this.K;
            d();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (cv5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x54(a64 a64Var, Context context, int i, boolean z) {
        super(context);
        this.R = a64Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(l8c.W(a64Var.k(), 8, 8));
        }
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.x = false;
        yg0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(yg0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x54(a64 a64Var, Context context, TLRPC.Document document) {
        super(context);
        this.R = a64Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        u54 u54Var = new u54(this, context);
        this.d = u54Var;
        u54Var.x = false;
        this.s = document;
        this.c = true;
        u54Var.setColorFilter(a64Var.getEmojiColorFilter());
        addView(u54Var);
        int i = e29.P;
        v54 v54Var = new v54(1, a64Var.s, context);
        this.f = v54Var;
        v54Var.setAlpha(0.0f);
        v54Var.setScaleX(0.0f);
        v54Var.setScaleY(0.0f);
        f();
        addView(v54Var);
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x54(a64 a64Var, Context context, long j) {
        super(context);
        this.R = a64Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        ge0 ge0Var = new ge0((byte) 4, context, this);
        this.d = ge0Var;
        ge0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        ge0Var.setColorFilter(a64Var.getEmojiColorFilter());
        addView(ge0Var);
        int i = e29.P;
        w54 w54Var = new w54(1, a64Var.s, context);
        this.f = w54Var;
        w54Var.setAlpha(0.0f);
        w54Var.setScaleX(0.0f);
        w54Var.setScaleY(0.0f);
        f();
        addView(w54Var);
        d();
    }
}
