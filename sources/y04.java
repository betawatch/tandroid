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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class y04 extends ViewGroup implements ptb {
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
    public final /* synthetic */ b14 O;
    public Long a;
    public boolean b;
    public final boolean c;
    public final bf0 d;
    public final l79 e;
    public final iq8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public g34 w;
    public em x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(b14 b14Var, Context context, int i) {
        super(context);
        this.O = b14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(wtb.N(b14Var.k(), 0, 0));
        l79 l79Var = new l79(i, pl.M(24.0f), pl.M(24.0f), false, null);
        this.e = l79Var;
        l79Var.setBounds(pl.M(3.0f), pl.M(3.0f), pl.M(27.0f), pl.M(27.0f));
        l79Var.N(this);
        l79Var.F(true);
        l79Var.start();
        d();
    }

    private void setColor(int i) {
        b14 b14Var = this.O;
        int i2 = b14Var.T;
        if (i2 == 5 || i2 == 7) {
            i = b14Var.Q;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        bf0 bf0Var = this.d;
        if (bf0Var != null && !this.c) {
            bf0Var.setColorFilter(porterDuffColorFilter);
            bf0Var.invalidate();
        }
        l79 l79Var = this.e;
        if (l79Var != null) {
            l79Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        iq8 iq8Var = this.f;
        if (iq8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            iq8Var.setImageResource(R.drawable.msg_mini_lockedemoji);
            return;
        }
        Drawable mutate = getResources().getDrawable(R.drawable.msg_mini_addemoji).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        iq8Var.setImageDrawable(mutate);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Ef));
        hashSet.add(Integer.valueOf(wtb.Gf));
        hashSet.add(Integer.valueOf(wtb.Nl));
    }

    public final void b() {
        vl vlVar;
        em emVar = this.x;
        if (emVar == null || (vlVar = emVar.k) == null) {
            return;
        }
        if (vlVar.y() != null) {
            vlVar.y().I(0);
            vlVar.y().stop();
        } else if (vlVar.m() != null) {
            vlVar.m().stop();
        }
    }

    public final void c() {
        er5 er5Var;
        TLRPC.PhotoSize x;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        em m;
        bf0 bf0Var = this.d;
        if (bf0Var == null) {
            return;
        }
        if (this.y && this.E) {
            em emVar = this.x;
            if (emVar != null) {
                emVar.o(bf0Var);
                this.x = null;
            } else if (this.s != null || this.r != null) {
                bf0Var.b();
                TLRPC.Document document = this.s;
                int i = ygc.t0;
                b14 b14Var = this.O;
                if (document != null) {
                    m = em.l(i, b14Var.S, document);
                    this.x = m;
                } else {
                    m = em.m(i, this.r.longValue(), null, b14Var.S);
                    this.x = m;
                }
                m.b(bf0Var);
                bf0Var.setImageDrawable(this.x);
            }
            bf0Var.b();
            g34 g34Var = this.w;
            if (g34Var != null) {
                TLRPC.StickerSet stickerSet = g34Var.b;
                if (stickerSet == null || (x = qe4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
                    er5Var = null;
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
                    er5Var = er5.h(fileLocation, x.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, x.type);
                }
                this.d.o(er5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    iw6.d0(ygc.t0).n0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            em emVar2 = this.x;
            if (emVar2 != null) {
                emVar2.o(bf0Var);
                this.x = null;
            }
            bf0Var.b();
        }
        if (this.y && this.E) {
            bf0Var.onAttachedToWindow();
        } else {
            bf0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        b14 b14Var = this.O;
        int k = b14Var.k();
        stb stbVar = b14Var.s;
        wtb.F1(background, k, false);
        if (b14Var.P) {
            setColor(mo2.o(wtb.v0(wtb.Nl, stbVar), (int) (pl.T1(0.4f, 0.8f, this.H) * 255.0f)));
        } else {
            setColor(mo2.f(this.H, wtb.v0(wtb.Ef, stbVar), wtb.v0(wtb.Gf, stbVar)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        l79 l79Var = this.e;
        if (l79Var == null || !this.E) {
            return;
        }
        l79Var.draw(canvas);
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
        iq8 iq8Var = this.f;
        iq8Var.setScaleX(f);
        iq8Var.setScaleY(this.G);
        iq8Var.setAlpha(this.G);
        iq8Var.setVisibility(z ? 0 : 8);
    }

    public final void f() {
        iq8 iq8Var = this.f;
        if (iq8Var == null || iq8Var.h || !(getDrawable() instanceof em)) {
            return;
        }
        if (((em) getDrawable()).c()) {
            iq8Var.setImageReceiver(null);
            iq8Var.setColor(this.O.Q);
            return;
        }
        vl vlVar = ((em) getDrawable()).k;
        if (vlVar != null) {
            iq8Var.setImageReceiver(vlVar);
            iq8Var.invalidate();
        }
    }

    public final void g(boolean z, boolean z2) {
        bf0 bf0Var = this.d;
        if ((bf0Var == null || bf0Var.getImageReceiver().T != null || this.O.P) && this.I != z) {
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
            ofFloat.addUpdateListener(new ht1(this, (byte) 25));
            this.J.addListener(new y7((byte) 29, (Object) this, z));
            this.J.setDuration(nm5.d() ? 0L : 350L);
            this.J.setInterpolator(k63.h);
            this.J.start();
        }
    }

    public Drawable getDrawable() {
        bf0 bf0Var = this.d;
        if (bf0Var != null) {
            return bf0Var.getImageReceiver().T;
        }
        return null;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (nm5.b(this)) {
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
            g34 g34Var = this.w;
            if (g34Var == null || (stickerSet = g34Var.b) == null || (str = stickerSet.title) == null) {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = u87.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = em.e(ygc.t0, l.longValue())) != null) {
                        contentDescription = u87.V(e, null, null);
                    }
                }
            } else {
                contentDescription = str;
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = qf6.M0(2131750788, null);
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
        bf0 bf0Var = this.d;
        if (bf0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            bf0Var.layout(i5 - (bf0Var.getMeasuredWidth() / 2), i6 - (bf0Var.getMeasuredHeight() / 2), (bf0Var.getMeasuredWidth() / 2) + i5, (bf0Var.getMeasuredHeight() / 2) + i6);
        }
        iq8 iq8Var = this.f;
        if (iq8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            iq8Var.layout(i7 - iq8Var.getMeasuredWidth(), i8 - iq8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(pl.M(30.0f), pl.M(30.0f));
        bf0 bf0Var = this.d;
        if (bf0Var != null) {
            bf0Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), TLObject.FLAG_30));
        }
        iq8 iq8Var = this.f;
        if (iq8Var != null) {
            iq8Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(12.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(12.0f), TLObject.FLAG_30));
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        vl vlVar;
        em emVar = this.x;
        if (emVar != null && (vlVar = emVar.k) != null) {
            if (vlVar.m() != null) {
                vlVar.m().y(0L, true, false);
            }
            vlVar.w0(false);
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
        em emVar = this.x;
        bf0 bf0Var = this.d;
        if (emVar != null) {
            emVar.o(bf0Var);
            this.x = null;
        }
        bf0Var.b();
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
        em emVar = this.x;
        bf0 bf0Var = this.d;
        if (emVar != null) {
            emVar.o(bf0Var);
            this.x = null;
        }
        bf0Var.b();
        this.s = null;
        this.r = j != 0 ? Long.valueOf(j) : null;
        c();
    }

    public void setDrawable(Drawable drawable) {
        setAnimatedEmojiDocument(null);
        setStickerThumb(null);
        this.d.setImageDrawable(drawable);
    }

    public void setStickerThumb(g34 g34Var) {
        if (g34Var != null && g34Var.b == null) {
            g34Var = null;
        }
        g34 g34Var2 = this.w;
        if (g34Var2 == null || g34Var == null || g34Var2.b.id != g34Var.b.id) {
            em emVar = this.x;
            bf0 bf0Var = this.d;
            if (emVar != null && this.s == null && this.r == null) {
                emVar.o(bf0Var);
                this.x = null;
            }
            bf0Var.b();
            this.w = g34Var;
            c();
        }
    }

    @Override // ptb
    public final void updateColors() {
        b14 b14Var = this.O;
        try {
            int v0 = wtb.v0(wtb.Ef, b14Var.s);
            int v02 = wtb.v0(wtb.Gf, b14Var.s);
            int k = b14Var.k();
            if (v0 == this.K && v02 == this.L && k == this.M && this.N == this.H) {
                return;
            }
            this.K = v0;
            this.L = v02;
            this.M = k;
            this.N = this.H;
            d();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (nm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(b14 b14Var, Context context, int i, boolean z) {
        super(context);
        this.O = b14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(wtb.Y(b14Var.k(), 8, 8));
        }
        bf0 bf0Var = new bf0(context);
        this.d = bf0Var;
        bf0Var.x = false;
        bf0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(bf0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(b14 b14Var, Context context, TLRPC.Document document) {
        super(context);
        this.O = b14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        v04 v04Var = new v04(this, context);
        this.d = v04Var;
        v04Var.x = false;
        this.s = document;
        this.c = true;
        v04Var.setColorFilter(b14Var.getEmojiColorFilter());
        addView(v04Var);
        int i = iq8.M;
        w04 w04Var = new w04(1, b14Var.s, context);
        this.f = w04Var;
        w04Var.setAlpha(0.0f);
        w04Var.setScaleX(0.0f);
        w04Var.setScaleY(0.0f);
        f();
        addView(w04Var);
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(b14 b14Var, Context context, long j) {
        super(context);
        this.O = b14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        kc0 kc0Var = new kc0((byte) 4, context, this);
        this.d = kc0Var;
        kc0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        kc0Var.setColorFilter(b14Var.getEmojiColorFilter());
        addView(kc0Var);
        int i = iq8.M;
        x04 x04Var = new x04(1, b14Var.s, context);
        this.f = x04Var;
        x04Var.setAlpha(0.0f);
        x04Var.setScaleX(0.0f);
        x04Var.setScaleY(0.0f);
        f();
        addView(x04Var);
        d();
    }
}
