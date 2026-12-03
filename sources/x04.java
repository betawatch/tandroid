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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class x04 extends ViewGroup implements otb {
    public boolean E;
    public Boolean F;
    public float G;
    public float H;
    public boolean I;
    public ValueAnimator J;
    public int K;
    public int L;
    public int M;
    public float N;
    public final /* synthetic */ a14 O;
    public Long a;
    public boolean b;
    public final boolean c;
    public final af0 d;
    public final k79 e;
    public final hq8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public f34 w;
    public dm x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x04(a14 a14Var, Context context, int i) {
        super(context);
        this.O = a14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(wtb.N(a14Var.k(), 0, 0));
        k79 k79Var = new k79(i, ol.M(24.0f), ol.M(24.0f), false, null);
        this.e = k79Var;
        k79Var.setBounds(ol.M(3.0f), ol.M(3.0f), ol.M(27.0f), ol.M(27.0f));
        k79Var.N(this);
        k79Var.F(true);
        k79Var.start();
        d();
    }

    private void setColor(int i) {
        a14 a14Var = this.O;
        int i2 = a14Var.T;
        if (i2 == 5 || i2 == 7) {
            i = a14Var.Q;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        af0 af0Var = this.d;
        if (af0Var != null && !this.c) {
            af0Var.setColorFilter(porterDuffColorFilter);
            af0Var.invalidate();
        }
        k79 k79Var = this.e;
        if (k79Var != null) {
            k79Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        hq8 hq8Var = this.f;
        if (hq8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            hq8Var.setImageResource(R.drawable.msg_mini_lockedemoji);
            return;
        }
        Drawable mutate = getResources().getDrawable(R.drawable.msg_mini_addemoji).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        hq8Var.setImageDrawable(mutate);
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Ef));
        hashSet.add(Integer.valueOf(wtb.Gf));
        hashSet.add(Integer.valueOf(wtb.Nl));
    }

    public final void b() {
        ul ulVar;
        dm dmVar = this.x;
        if (dmVar == null || (ulVar = dmVar.k) == null) {
            return;
        }
        if (ulVar.y() != null) {
            ulVar.y().I(0);
            ulVar.y().stop();
        } else if (ulVar.m() != null) {
            ulVar.m().stop();
        }
    }

    public final void c() {
        cr5 cr5Var;
        TLRPC.PhotoSize x;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        dm m;
        af0 af0Var = this.d;
        if (af0Var == null) {
            return;
        }
        if (this.y && this.E) {
            dm dmVar = this.x;
            if (dmVar != null) {
                dmVar.o(af0Var);
                this.x = null;
            } else if (this.s != null || this.r != null) {
                af0Var.b();
                TLRPC.Document document = this.s;
                int i = xgc.t0;
                a14 a14Var = this.O;
                if (document != null) {
                    m = dm.l(i, a14Var.S, document);
                    this.x = m;
                } else {
                    m = dm.m(i, this.r.longValue(), null, a14Var.S);
                    this.x = m;
                }
                m.b(af0Var);
                af0Var.setImageDrawable(this.x);
            }
            af0Var.b();
            f34 f34Var = this.w;
            if (f34Var != null) {
                TLRPC.StickerSet stickerSet = f34Var.b;
                if (stickerSet == null || (x = pe4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
                    cr5Var = null;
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
                    TLRPC.FileLocation fileLocation = x.location;
                    cr5Var = cr5.h(fileLocation, x.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, x.type);
                }
                this.d.o(cr5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    gw6.d0(xgc.t0).n0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            dm dmVar2 = this.x;
            if (dmVar2 != null) {
                dmVar2.o(af0Var);
                this.x = null;
            }
            af0Var.b();
        }
        if (this.y && this.E) {
            af0Var.onAttachedToWindow();
        } else {
            af0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        a14 a14Var = this.O;
        int k = a14Var.k();
        rtb rtbVar = a14Var.s;
        wtb.F1(background, k, false);
        if (a14Var.P) {
            setColor(lo2.o(wtb.v0(wtb.Nl, rtbVar), (int) (ol.S1(0.4f, 0.8f, this.H) * 255.0f)));
        } else {
            setColor(lo2.f(this.H, wtb.v0(wtb.Ef, rtbVar), wtb.v0(wtb.Gf, rtbVar)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        k79 k79Var = this.e;
        if (k79Var == null || !this.E) {
            return;
        }
        k79Var.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.E) {
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    public final void e(boolean z) {
        if (Math.abs(this.G - (z ? 1.0f : 0.0f)) < 0.01f) {
            return;
        }
        float f = z ? 1.0f : 0.0f;
        this.G = f;
        hq8 hq8Var = this.f;
        hq8Var.setScaleX(f);
        hq8Var.setScaleY(this.G);
        hq8Var.setAlpha(this.G);
        hq8Var.setVisibility(z ? 0 : 8);
    }

    public final void f() {
        hq8 hq8Var = this.f;
        if (hq8Var == null || hq8Var.h || !(getDrawable() instanceof dm)) {
            return;
        }
        if (((dm) getDrawable()).c()) {
            hq8Var.setImageReceiver(null);
            hq8Var.setColor(this.O.Q);
            return;
        }
        ul ulVar = ((dm) getDrawable()).k;
        if (ulVar != null) {
            hq8Var.setImageReceiver(ulVar);
            hq8Var.invalidate();
        }
    }

    public final void g(boolean z, boolean z2) {
        af0 af0Var = this.d;
        if ((af0Var == null || af0Var.getImageReceiver().T != null || this.O.P) && this.I != z) {
            this.I = z;
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.J = null;
            }
            if (!z) {
                b();
            }
            if (!z2) {
                this.H = z ? 1.0f : 0.0f;
                d();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
            this.J = ofFloat;
            ofFloat.addUpdateListener(new gt1(this, (byte) 25));
            this.J.addListener(new y7((byte) 29, (Object) this, z));
            this.J.setDuration(lm5.d() ? 0L : 350L);
            this.J.setInterpolator(j63.h);
            this.J.start();
        }
    }

    public Drawable getDrawable() {
        af0 af0Var = this.d;
        if (af0Var != null) {
            return af0Var.getImageReceiver().T;
        }
        return null;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (lm5.b(this)) {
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
        if (this.E) {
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
            f34 f34Var = this.w;
            if (f34Var == null || (stickerSet = f34Var.b) == null || (str = stickerSet.title) == null) {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = s87.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = dm.e(xgc.t0, l.longValue())) != null) {
                        contentDescription = s87.V(e, null, null);
                    }
                }
            } else {
                contentDescription = str;
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = of6.M0(2131750788, null);
            if (contentDescription == null) {
                contentDescription = M0;
            } else {
                contentDescription = ((Object) contentDescription) + ", " + M0;
            }
        }
        if (contentDescription != null) {
            accessibilityNodeInfo.setContentDescription(contentDescription);
        }
        accessibilityNodeInfo.setSelected(this.I);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        af0 af0Var = this.d;
        if (af0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            af0Var.layout(i5 - (af0Var.getMeasuredWidth() / 2), i6 - (af0Var.getMeasuredHeight() / 2), (af0Var.getMeasuredWidth() / 2) + i5, (af0Var.getMeasuredHeight() / 2) + i6);
        }
        hq8 hq8Var = this.f;
        if (hq8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            hq8Var.layout(i7 - hq8Var.getMeasuredWidth(), i8 - hq8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(ol.M(30.0f), ol.M(30.0f));
        af0 af0Var = this.d;
        if (af0Var != null) {
            af0Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), TLObject.FLAG_30));
        }
        hq8 hq8Var = this.f;
        if (hq8Var != null) {
            hq8Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(12.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(12.0f), TLObject.FLAG_30));
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        ul ulVar;
        dm dmVar = this.x;
        if (dmVar != null && (ulVar = dmVar.k) != null) {
            if (ulVar.m() != null) {
                ulVar.m().y(0L, true, false);
            }
            ulVar.w0(false);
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
        dm dmVar = this.x;
        af0 af0Var = this.d;
        if (dmVar != null) {
            dmVar.o(af0Var);
            this.x = null;
        }
        af0Var.b();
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
        dm dmVar = this.x;
        af0 af0Var = this.d;
        if (dmVar != null) {
            dmVar.o(af0Var);
            this.x = null;
        }
        af0Var.b();
        this.s = null;
        this.r = j != 0 ? Long.valueOf(j) : null;
        c();
    }

    public void setDrawable(Drawable drawable) {
        setAnimatedEmojiDocument(null);
        setStickerThumb(null);
        this.d.setImageDrawable(drawable);
    }

    public void setStickerThumb(f34 f34Var) {
        if (f34Var != null && f34Var.b == null) {
            f34Var = null;
        }
        f34 f34Var2 = this.w;
        if (f34Var2 == null || f34Var == null || f34Var2.b.id != f34Var.b.id) {
            dm dmVar = this.x;
            af0 af0Var = this.d;
            if (dmVar != null && this.s == null && this.r == null) {
                dmVar.o(af0Var);
                this.x = null;
            }
            af0Var.b();
            this.w = f34Var;
            c();
        }
    }

    @Override // otb
    public final void updateColors() {
        a14 a14Var = this.O;
        try {
            int v0 = wtb.v0(wtb.Ef, a14Var.s);
            int v02 = wtb.v0(wtb.Gf, a14Var.s);
            int k = a14Var.k();
            if (v0 == this.K && v02 == this.L && k == this.M && this.N == this.H) {
                return;
            }
            this.K = v0;
            this.L = v02;
            this.M = k;
            this.N = this.H;
            d();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (lm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x04(a14 a14Var, Context context, int i, boolean z) {
        super(context);
        this.O = a14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(wtb.Y(a14Var.k(), 8, 8));
        }
        af0 af0Var = new af0(context);
        this.d = af0Var;
        af0Var.x = false;
        af0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(af0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x04(a14 a14Var, Context context, TLRPC.Document document) {
        super(context);
        this.O = a14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        u04 u04Var = new u04(this, context);
        this.d = u04Var;
        u04Var.x = false;
        this.s = document;
        this.c = true;
        u04Var.setColorFilter(a14Var.getEmojiColorFilter());
        addView(u04Var);
        int i = hq8.M;
        v04 v04Var = new v04(1, a14Var.s, context);
        this.f = v04Var;
        v04Var.setAlpha(0.0f);
        v04Var.setScaleX(0.0f);
        v04Var.setScaleY(0.0f);
        f();
        addView(v04Var);
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x04(a14 a14Var, Context context, long j) {
        super(context);
        this.O = a14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        jc0 jc0Var = new jc0((byte) 4, context, this);
        this.d = jc0Var;
        jc0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        jc0Var.setColorFilter(a14Var.getEmojiColorFilter());
        addView(jc0Var);
        int i = hq8.M;
        w04 w04Var = new w04(1, a14Var.s, context);
        this.f = w04Var;
        w04Var.setAlpha(0.0f);
        w04Var.setScaleX(0.0f);
        w04Var.setScaleY(0.0f);
        f();
        addView(w04Var);
        d();
    }
}
