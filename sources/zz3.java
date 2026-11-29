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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class zz3 extends ViewGroup implements tqb {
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
    public final /* synthetic */ c04 O;
    public Long a;
    public boolean b;
    public final boolean c;
    public final df0 d;
    public final q49 e;
    public final on8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public h24 w;
    public wm x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz3(c04 c04Var, Context context, int i) {
        super(context);
        this.O = c04Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(brb.N(c04Var.k(), 0, 0));
        q49 q49Var = new q49(i, hm.L(24.0f), hm.L(24.0f), false, null);
        this.e = q49Var;
        q49Var.setBounds(hm.L(3.0f), hm.L(3.0f), hm.L(27.0f), hm.L(27.0f));
        q49Var.M(this);
        q49Var.E(true);
        q49Var.start();
        d();
    }

    private void setColor(int i) {
        c04 c04Var = this.O;
        int i2 = c04Var.T;
        if (i2 == 5 || i2 == 7) {
            i = c04Var.Q;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        df0 df0Var = this.d;
        if (df0Var != null && !this.c) {
            df0Var.setColorFilter(porterDuffColorFilter);
            df0Var.invalidate();
        }
        q49 q49Var = this.e;
        if (q49Var != null) {
            q49Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        on8 on8Var = this.f;
        if (on8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            on8Var.setImageResource(R.drawable.msg_mini_lockedemoji);
            return;
        }
        Drawable mutate = getResources().getDrawable(R.drawable.msg_mini_addemoji).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        on8Var.setImageDrawable(mutate);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Ef));
        hashSet.add(Integer.valueOf(brb.Gf));
        hashSet.add(Integer.valueOf(brb.Nl));
    }

    public final void b() {
        nm nmVar;
        wm wmVar = this.x;
        if (wmVar == null || (nmVar = wmVar.k) == null) {
            return;
        }
        if (nmVar.y() != null) {
            nmVar.y().H(0);
            nmVar.y().stop();
        } else if (nmVar.m() != null) {
            nmVar.m().stop();
        }
    }

    public final void c() {
        ep5 ep5Var;
        TLRPC.PhotoSize w;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        wm m;
        df0 df0Var = this.d;
        if (df0Var == null) {
            return;
        }
        if (this.y && this.E) {
            wm wmVar = this.x;
            if (wmVar != null) {
                wmVar.o(df0Var);
                this.x = null;
            } else if (this.s != null || this.r != null) {
                df0Var.b();
                TLRPC.Document document = this.s;
                int i = aec.t0;
                c04 c04Var = this.O;
                if (document != null) {
                    m = wm.l(i, c04Var.S, document);
                    this.x = m;
                } else {
                    m = wm.m(i, this.r.longValue(), null, c04Var.S);
                    this.x = m;
                }
                m.b(df0Var);
                df0Var.setImageDrawable(this.x);
            }
            df0Var.b();
            h24 h24Var = this.w;
            if (h24Var != null) {
                TLRPC.StickerSet stickerSet = h24Var.b;
                if (stickerSet == null || (w = ad4.w(stickerSet.thumbs, 90, false, null, false)) == null) {
                    ep5Var = null;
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
                    TLRPC.FileLocation fileLocation = w.location;
                    ep5Var = ep5.h(fileLocation, w.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, w.type);
                }
                this.d.o(ep5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    iu6.d0(aec.t0).n0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            wm wmVar2 = this.x;
            if (wmVar2 != null) {
                wmVar2.o(df0Var);
                this.x = null;
            }
            df0Var.b();
        }
        if (this.y && this.E) {
            df0Var.onAttachedToWindow();
        } else {
            df0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        c04 c04Var = this.O;
        int k = c04Var.k();
        wqb wqbVar = c04Var.s;
        brb.F1(background, k, false);
        if (c04Var.P) {
            setColor(co2.p(brb.v0(brb.Nl, wqbVar), (int) (hm.R1(0.4f, 0.8f, this.H) * 255.0f)));
        } else {
            setColor(co2.f(this.H, brb.v0(brb.Ef, wqbVar), brb.v0(brb.Gf, wqbVar)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        q49 q49Var = this.e;
        if (q49Var == null || !this.E) {
            return;
        }
        q49Var.draw(canvas);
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
        on8 on8Var = this.f;
        on8Var.setScaleX(f);
        on8Var.setScaleY(this.G);
        on8Var.setAlpha(this.G);
        on8Var.setVisibility(z ? 0 : 8);
    }

    public final void f() {
        on8 on8Var = this.f;
        if (on8Var == null || on8Var.h || !(getDrawable() instanceof wm)) {
            return;
        }
        if (((wm) getDrawable()).c()) {
            on8Var.setImageReceiver(null);
            on8Var.setColor(this.O.Q);
            return;
        }
        nm nmVar = ((wm) getDrawable()).k;
        if (nmVar != null) {
            on8Var.setImageReceiver(nmVar);
            on8Var.invalidate();
        }
    }

    public final void g(boolean z, boolean z2) {
        df0 df0Var = this.d;
        if ((df0Var == null || df0Var.getImageReceiver().T != null || this.O.P) && this.I != z) {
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
            ofFloat.addUpdateListener(new ft1(this, (byte) 23));
            this.J.addListener(new y7((byte) 29, (Object) this, z));
            this.J.setDuration(lk5.d() ? 0L : 350L);
            this.J.setInterpolator(r53.h);
            this.J.start();
        }
    }

    public Drawable getDrawable() {
        df0 df0Var = this.d;
        if (df0Var != null) {
            return df0Var.getImageReceiver().T;
        }
        return null;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (lk5.b(this)) {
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
            h24 h24Var = this.w;
            if (h24Var == null || (stickerSet = h24Var.b) == null || (str = stickerSet.title) == null) {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = s67.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = wm.e(aec.t0, l.longValue())) != null) {
                        contentDescription = s67.V(e, null, null);
                    }
                }
            } else {
                contentDescription = str;
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = nd6.M0(2131750764, null);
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
        df0 df0Var = this.d;
        if (df0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            df0Var.layout(i5 - (df0Var.getMeasuredWidth() / 2), i6 - (df0Var.getMeasuredHeight() / 2), (df0Var.getMeasuredWidth() / 2) + i5, (df0Var.getMeasuredHeight() / 2) + i6);
        }
        on8 on8Var = this.f;
        if (on8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            on8Var.layout(i7 - on8Var.getMeasuredWidth(), i8 - on8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(hm.L(30.0f), hm.L(30.0f));
        df0 df0Var = this.d;
        if (df0Var != null) {
            df0Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(24.0f), TLObject.FLAG_30));
        }
        on8 on8Var = this.f;
        if (on8Var != null) {
            on8Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(12.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(12.0f), TLObject.FLAG_30));
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        nm nmVar;
        wm wmVar = this.x;
        if (wmVar != null && (nmVar = wmVar.k) != null) {
            if (nmVar.m() != null) {
                nmVar.m().y(0L, true, false);
            }
            nmVar.w0(false);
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
        wm wmVar = this.x;
        df0 df0Var = this.d;
        if (wmVar != null) {
            wmVar.o(df0Var);
            this.x = null;
        }
        df0Var.b();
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
        wm wmVar = this.x;
        df0 df0Var = this.d;
        if (wmVar != null) {
            wmVar.o(df0Var);
            this.x = null;
        }
        df0Var.b();
        this.s = null;
        this.r = j != 0 ? Long.valueOf(j) : null;
        c();
    }

    public void setDrawable(Drawable drawable) {
        setAnimatedEmojiDocument(null);
        setStickerThumb(null);
        this.d.setImageDrawable(drawable);
    }

    public void setStickerThumb(h24 h24Var) {
        if (h24Var != null && h24Var.b == null) {
            h24Var = null;
        }
        h24 h24Var2 = this.w;
        if (h24Var2 == null || h24Var == null || h24Var2.b.id != h24Var.b.id) {
            wm wmVar = this.x;
            df0 df0Var = this.d;
            if (wmVar != null && this.s == null && this.r == null) {
                wmVar.o(df0Var);
                this.x = null;
            }
            df0Var.b();
            this.w = h24Var;
            c();
        }
    }

    @Override // tqb
    public final void updateColors() {
        c04 c04Var = this.O;
        try {
            int v0 = brb.v0(brb.Ef, c04Var.s);
            int v02 = brb.v0(brb.Gf, c04Var.s);
            int k = c04Var.k();
            if (v0 == this.K && v02 == this.L && k == this.M && this.N == this.H) {
                return;
            }
            this.K = v0;
            this.L = v02;
            this.M = k;
            this.N = this.H;
            d();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (lk5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz3(c04 c04Var, Context context, int i, boolean z) {
        super(context);
        this.O = c04Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(brb.Y(c04Var.k(), 8, 8));
        }
        df0 df0Var = new df0(context);
        this.d = df0Var;
        df0Var.x = false;
        df0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(df0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz3(c04 c04Var, Context context, TLRPC.Document document) {
        super(context);
        this.O = c04Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        wz3 wz3Var = new wz3(this, context);
        this.d = wz3Var;
        wz3Var.x = false;
        this.s = document;
        this.c = true;
        wz3Var.setColorFilter(c04Var.getEmojiColorFilter());
        addView(wz3Var);
        int i = on8.M;
        xz3 xz3Var = new xz3(1, c04Var.s, context);
        this.f = xz3Var;
        xz3Var.setAlpha(0.0f);
        xz3Var.setScaleX(0.0f);
        xz3Var.setScaleY(0.0f);
        f();
        addView(xz3Var);
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz3(c04 c04Var, Context context, long j) {
        super(context);
        this.O = c04Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        mc0 mc0Var = new mc0((byte) 4, context, this);
        this.d = mc0Var;
        mc0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        mc0Var.setColorFilter(c04Var.getEmojiColorFilter());
        addView(mc0Var);
        int i = on8.M;
        yz3 yz3Var = new yz3(1, c04Var.s, context);
        this.f = yz3Var;
        yz3Var.setAlpha(0.0f);
        yz3Var.setScaleX(0.0f);
        yz3Var.setScaleY(0.0f);
        f();
        addView(yz3Var);
        d();
    }
}
