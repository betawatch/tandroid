// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xu9 {
    public static final Paint C;
    public final int B;
    public final zv9 a;
    public final boolean b;
    public final TL_keyboard.PageButton c;
    public int d;
    public int e;
    public final boolean f;
    public final boolean h;
    public final Drawable i;
    public final int j;
    public final int k;
    public final int l;
    public final PorterDuffColorFilter m;
    public PorterDuffColorFilter n;
    public int o;
    public final aw9 p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final Runnable t;
    public boolean u;
    public float v;
    public ValueAnimator w;
    public ci6 x;
    public boolean y;
    public final Paint g = new Paint(1);
    public final RectF z = new RectF();
    public final RectF A = new RectF();

    static {
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT);
        Paint paint = new Paint();
        C = paint;
        paint.setXfermode(porterDuffXfermode);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x00e3, code lost:
    
        if (jd6.r(((org.telegram.tgnet.tl.TL_keyboard.TL_inlineButtonTypeUrl) r21).url) == false) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xu9(aw9 aw9Var, int i, SpannableStringBuilder spannableStringBuilder, TL_keyboard.PageButton pageButton, TL_keyboard.InlineButtonType inlineButtonType, TL_keyboard.RichButtonStyle richButtonStyle, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Boolean bool, Runnable runnable) {
        i0c i0cVar;
        i0c i0cVar2;
        int i2;
        boolean z6;
        int i3;
        int i4;
        int i5;
        int u0;
        Drawable drawable;
        int u02;
        this.p = aw9Var;
        this.B = Math.max(1, i);
        this.t = runnable;
        this.c = pageButton;
        this.b = z;
        this.q = z2;
        this.r = z3;
        this.f = z5;
        this.s = z4;
        boolean booleanValue = bool != null ? bool.booleanValue() : aw9Var.D();
        i0c i0cVar3 = i0c.h;
        if (richButtonStyle != null) {
            if (richButtonStyle.bg_primary) {
                i0cVar = i0c.n;
            } else if (richButtonStyle.bg_danger) {
                i0cVar = i0c.r;
            } else if (richButtonStyle.bg_success) {
                i0cVar = i0c.s;
            }
            i0cVar2 = i0c.h;
            if (i0cVar == i0cVar2 && z5) {
                i0cVar = i0c.w;
            }
            fs4 fs4Var = new fs4(!booleanValue ? i0cVar.f : i0cVar.c, null);
            fs4Var.c = !z ? 0.5f : 1.0f;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            if (z4) {
                spannableStringBuilder2.setSpan(fs4Var, 0, spannableStringBuilder2.length(), 33);
            } else {
                spannableStringBuilder2.setSpan(new clc("", (gzb) null), 0, spannableStringBuilder2.length(), 33);
            }
            bm.N2(spannableStringBuilder2);
            Layout.getDesiredWidth(spannableStringBuilder2, aw9Var.w);
            zv9 zv9Var = new zv9(aw9Var, spannableStringBuilder2, 100000, Layout.Alignment.ALIGN_CENTER);
            this.a = zv9Var;
            zv9Var.r = true;
            zv9Var.w = true;
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                if (!(inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrlAuth)) {
                    if (!(inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl)) {
                        if (!(inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeWebView)) {
                            i2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeSwitchInline ? R.drawable.mini_inline_switch_16 : inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeBuy ? R.drawable.bot_card : inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? R.drawable.mini_inline_profile_16 : 0;
                        }
                    }
                    i2 = R.drawable.bot_webview;
                }
                i2 = R.drawable.mini_inline_arrow_16;
            } else {
                i2 = R.drawable.mini_inline_copy_16;
            }
            if (i2 != 0) {
                this.i = o40.e(a.b, i2);
            }
            this.e = h();
            k0c k0cVar = aw9Var.D;
            boolean a = k0cVar == null ? k0cVar.a() : p0c.I.o();
            if (booleanValue && a) {
                u02 = p0c.u0(p0c.ob, aw9Var.D);
                int u03 = p0c.u0(p0c.pb, aw9Var.D);
                int u04 = p0c.u0(p0c.qb, aw9Var.D);
                if (u02 == 0 || u03 != 0 || u04 != 0) {
                    z6 = true;
                    if (z6 && i0cVar != i0c.n) {
                        i0cVar = i0cVar2;
                    }
                    i3 = !booleanValue ? i0cVar.d : i0cVar.a;
                    if (booleanValue) {
                        i4 = i0cVar.b;
                        i5 = i0cVar.c;
                    } else {
                        i4 = i0cVar.e;
                        i5 = i0cVar.f;
                    }
                    int u05 = p0c.u0(i5, aw9Var.D);
                    this.h = false;
                    if (z6 || i0cVar != i0c.n) {
                        if (!p0c.d1(i3) || i0cVar == i0c.n) {
                            this.j = p0c.u0(i3, aw9Var.D);
                            if (p0c.d1(i4)) {
                                this.k = fp2.f(0.1f, this.j, u05);
                            } else {
                                this.k = p0c.u0(i4, aw9Var.D);
                            }
                        } else {
                            this.j = p0c.p1(i0cVar == i0cVar2 ? 0.08f : 0.1f, p0c.u0(i5, aw9Var.D));
                            this.k = p0c.p1(0.16f, p0c.u0(i5, aw9Var.D));
                        }
                    } else {
                        int u06 = p0c.u0(i5, aw9Var.D);
                        this.k = u06;
                        this.j = u06;
                        this.h = true;
                    }
                    u0 = p0c.u0(i5, aw9Var.D);
                    u0 = z ? p0c.p1(0.5f, u0) : u0;
                    if (u0 == this.l || this.m == null) {
                        this.l = u0;
                        this.m = new PorterDuffColorFilter(this.l, PorterDuff.Mode.SRC_IN);
                    }
                    fs4Var.b = i5;
                    runnable.run();
                    drawable = this.i;
                    if (drawable == null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(this.l, PorterDuff.Mode.MULTIPLY));
                        return;
                    }
                    return;
                }
            }
            z6 = false;
            if (z6) {
                i0cVar = i0cVar2;
            }
            if (!booleanValue) {
            }
            if (booleanValue) {
            }
            int u052 = p0c.u0(i5, aw9Var.D);
            this.h = false;
            if (z6) {
            }
            if (p0c.d1(i3)) {
            }
            this.j = p0c.u0(i3, aw9Var.D);
            if (p0c.d1(i4)) {
            }
            u0 = p0c.u0(i5, aw9Var.D);
            if (z) {
            }
            if (u0 == this.l) {
            }
            this.l = u0;
            this.m = new PorterDuffColorFilter(this.l, PorterDuff.Mode.SRC_IN);
            fs4Var.b = i5;
            runnable.run();
            drawable = this.i;
            if (drawable == null) {
            }
        }
        i0cVar = i0c.h;
        i0cVar2 = i0c.h;
        if (i0cVar == i0cVar2) {
            i0cVar = i0c.w;
        }
        fs4 fs4Var2 = new fs4(!booleanValue ? i0cVar.f : i0cVar.c, null);
        fs4Var2.c = !z ? 0.5f : 1.0f;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder(spannableStringBuilder);
        if (z4) {
        }
        bm.N2(spannableStringBuilder22);
        Layout.getDesiredWidth(spannableStringBuilder22, aw9Var.w);
        zv9 zv9Var2 = new zv9(aw9Var, spannableStringBuilder22, 100000, Layout.Alignment.ALIGN_CENTER);
        this.a = zv9Var2;
        zv9Var2.r = true;
        zv9Var2.w = true;
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
        }
        if (i2 != 0) {
        }
        this.e = h();
        k0c k0cVar2 = aw9Var.D;
        if (k0cVar2 == null) {
        }
        if (booleanValue) {
            u02 = p0c.u0(p0c.ob, aw9Var.D);
            int u032 = p0c.u0(p0c.pb, aw9Var.D);
            int u042 = p0c.u0(p0c.qb, aw9Var.D);
            if (u02 == 0) {
            }
            z6 = true;
            if (z6) {
            }
            if (!booleanValue) {
            }
            if (booleanValue) {
            }
            int u0522 = p0c.u0(i5, aw9Var.D);
            this.h = false;
            if (z6) {
            }
            if (p0c.d1(i3)) {
            }
            this.j = p0c.u0(i3, aw9Var.D);
            if (p0c.d1(i4)) {
            }
            u0 = p0c.u0(i5, aw9Var.D);
            if (z) {
            }
            if (u0 == this.l) {
            }
            this.l = u0;
            this.m = new PorterDuffColorFilter(this.l, PorterDuff.Mode.SRC_IN);
            fs4Var2.b = i5;
            runnable.run();
            drawable = this.i;
            if (drawable == null) {
            }
        }
        z6 = false;
        if (z6) {
        }
        if (!booleanValue) {
        }
        if (booleanValue) {
        }
        int u05222 = p0c.u0(i5, aw9Var.D);
        this.h = false;
        if (z6) {
        }
        if (p0c.d1(i3)) {
        }
        this.j = p0c.u0(i3, aw9Var.D);
        if (p0c.d1(i4)) {
        }
        u0 = p0c.u0(i5, aw9Var.D);
        if (z) {
        }
        if (u0 == this.l) {
        }
        this.l = u0;
        this.m = new PorterDuffColorFilter(this.l, PorterDuff.Mode.SRC_IN);
        fs4Var2.b = i5;
        runnable.run();
        drawable = this.i;
        if (drawable == null) {
        }
    }

    public final void a(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        Canvas canvas2;
        float f;
        int i5;
        PorterDuffColorFilter porterDuffColorFilter;
        if (this.u) {
            float f2 = this.v;
            if (f2 != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / bm.r) / 100.0f) + f2;
                this.v = min;
                this.v = Utilities.i(min, 1.0f, 0.0f);
                this.t.run();
            }
        }
        boolean z = this.f;
        float f3 = z ? 0.09f : 0.04f;
        float f4 = ((1.0f - this.v) * f3) + (1.0f - f3);
        canvas.save();
        if (f4 != 1.0f) {
            canvas.scale(f4, f4, this.e / 2.0f, c() / 2.0f);
        }
        boolean z2 = this.h;
        boolean z3 = this.s;
        boolean z4 = z2 && !z3;
        int i6 = this.j;
        int i7 = this.k;
        if (z4) {
            canvas.saveLayer(0.0f, 0.0f, this.e, c(), null);
            i4 = i6;
            i3 = i7;
        } else {
            if (this.u) {
                i = i7;
                i2 = i;
            } else {
                i = i6;
                i2 = i7;
            }
            Paint paint = this.g;
            paint.setColor(i);
            if (z3) {
                i3 = i2;
                i4 = i6;
            } else {
                i3 = i2;
                i4 = i6;
                canvas.drawRoundRect(0.0f, 0.0f, this.e, c(), c() / 2.0f, c() / 2.0f, paint);
            }
            b(canvas);
        }
        canvas.save();
        int i8 = i();
        int j = j();
        boolean z5 = k() > Math.max(1, j() - i());
        if (z5) {
            canvas2 = canvas;
            canvas2.saveLayer(i8, -bm.M(10.0f), j, bm.M(10.0f) + c(), null);
        } else {
            canvas2 = canvas;
        }
        canvas2.clipRect(i8, -bm.M(10.0f), j, bm.M(10.0f) + c());
        canvas2.save();
        zv9 zv9Var = this.a;
        StaticLayout staticLayout = zv9Var.b;
        ArrayList arrayList = zv9Var.x;
        StaticLayout staticLayout2 = zv9Var.b;
        int i9 = zv9Var.f;
        int lineBaseline = (staticLayout == null || staticLayout.getLineCount() <= 0) ? -1 : staticLayout.getLineBaseline(0);
        boolean z6 = zv9Var.s > 0;
        if (z6) {
            canvas2.translate(l() - i9, (c() - staticLayout2.getHeight()) / 2.0f);
        } else if (lineBaseline <= 0) {
            canvas2.translate(l() - i9, ((c() - staticLayout2.getHeight()) / 2.0f) - bm.M(1.0f));
        } else if (z) {
            canvas2.translate(l() - i9, (-lineBaseline) + ((c() * 43) / 56));
        } else {
            canvas2.translate(l() - i9, (-lineBaseline) + ((c() * 65) / xw7.m1));
        }
        zv9Var.d(canvas2, zv9Var.T);
        aw9 aw9Var = this.p;
        if (aw9Var.E()) {
            canvas2.translate(0.0f, bm.M(z6 ? 0.0f : z3 ? 0.66f : 2.0f));
            StaticLayout staticLayout3 = zv9Var.b;
            if (z3) {
                int i10 = staticLayout3.getPaint().linkColor;
                if (this.o != i10 || (porterDuffColorFilter = this.n) == null) {
                    this.o = i10;
                    porterDuffColorFilter = new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN);
                    this.n = porterDuffColorFilter;
                }
                f = 2.0f;
                i5 = j;
                bn.drawAnimatedEmojis(canvas2, zv9Var.b, zv9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                canvas2 = canvas;
            } else {
                f = 2.0f;
                i5 = j;
                canvas2 = canvas;
                bn.drawAnimatedEmojis(canvas2, staticLayout3, zv9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, this.m);
            }
        } else {
            f = 2.0f;
            i5 = j;
        }
        canvas2.restore();
        if (z5) {
            float c = c();
            RectF rectF = this.A;
            rectF.set(i5 - bm.M(8.0f), 0.0f, i5, c);
            aw9Var.z.q(canvas2, rectF, 2, 1.0f);
            canvas2.restore();
        }
        canvas2.restore();
        Drawable drawable = this.i;
        if (drawable != null) {
            eu3.d(drawable, this.e - bm.M(12.33f), bm.M(z ? 9.33f : 11.66f), 17);
            drawable.draw(canvas2);
        }
        if (z4) {
            int i11 = this.u ? i3 : i4;
            Paint paint2 = C;
            paint2.setColor(i11);
            canvas2.drawRoundRect(0.0f, 0.0f, this.e, c(), c() / f, c() / f, paint2);
            canvas.restore();
            b(canvas);
        }
        canvas.restore();
    }

    public final void b(Canvas canvas) {
        yd2 yd2Var;
        TL_keyboard.PageButton pageButton = this.c;
        boolean z = (pageButton == null || (yd2Var = this.p.E) == null || !yd2Var.P0(pageButton)) ? false : true;
        boolean z2 = this.y;
        Runnable runnable = this.t;
        if (z2 != z) {
            this.y = z;
            ci6 ci6Var = this.x;
            if (z) {
                if (ci6Var == null) {
                    ci6 ci6Var2 = new ci6();
                    this.x = ci6Var2;
                    ci6Var2.D = true;
                    ci6Var2.x.setStrokeWidth(bm.O(1.25f));
                } else {
                    ci6Var.b = -1L;
                    ci6Var.c = -1L;
                }
            } else if (ci6Var != null) {
                ci6Var.a();
            }
            runnable.run();
        }
        ci6 ci6Var3 = this.x;
        if (ci6Var3 != null) {
            if (z || ci6Var3.d()) {
                float strokeWidth = this.x.x.getStrokeWidth();
                float f = this.e;
                float c = c();
                RectF rectF = this.z;
                rectF.set(0.0f, 0.0f, f, c);
                float f2 = strokeWidth / 2.0f;
                rectF.inset(f2, f2);
                this.x.i((c() / 2.0f) - f2);
                this.x.f(rectF);
                ci6 ci6Var4 = this.x;
                int i = this.l;
                ci6Var4.h(p0c.p1(0.07f, i), p0c.p1(0.175f, i), p0c.p1(0.175f, i), p0c.p1(0.42f, i));
                this.x.setAlpha(xw7.d4);
                this.x.draw(canvas);
                runnable.run();
            }
        }
    }

    public final int c() {
        boolean z = this.f;
        aw9 aw9Var = this.p;
        return bm.M(z ? aw9Var.M * 1.166666f : aw9Var.M + 18);
    }

    public final int d() {
        if (this.i == null) {
            return 0;
        }
        return (bm.M(11.66f) / 2) + bm.M(12.33f);
    }

    public final int e() {
        return Math.min(h(), d() + c());
    }

    public final int f() {
        if (this.s) {
            return 0;
        }
        boolean z = this.q;
        boolean z2 = this.f;
        if (z && z2) {
            return bm.M(4.0f);
        }
        if (z2) {
            return bm.M(7.0f);
        }
        return bm.M(this.i != null ? 26.0f : 20.0f);
    }

    public final int g() {
        if (this.s) {
            return 0;
        }
        boolean z = this.r;
        Drawable drawable = this.i;
        boolean z2 = this.f;
        if (z && z2) {
            return bm.M((drawable != null ? 14 : 0) + 4);
        }
        if (z2) {
            return bm.M((drawable != null ? 14 : 0) + 7);
        }
        return bm.M(drawable != null ? 26.0f : 20.0f);
    }

    public final int h() {
        return Math.min(this.B, g() + f() + k());
    }

    public final int i() {
        if (this.s) {
            return 0;
        }
        return this.f ? f() : bm.M(8.0f);
    }

    public final int j() {
        if (this.s) {
            return this.e;
        }
        return this.e - (this.f ? g() : Math.max(bm.M(8.0f), d()));
    }

    public final int k() {
        zv9 zv9Var = this.a;
        return zv9Var.h - zv9Var.f;
    }

    public final float l() {
        if (this.f) {
            return f();
        }
        if (k() > Math.max(1, j() - i())) {
            return i();
        }
        int i = this.e;
        return this.i == null ? (i - k()) / 2.0f : Math.max(Math.min((i - k()) / 2.0f, (this.e - d()) - k()), bm.M(8.0f));
    }

    public final void m(boolean z) {
        if (this.u != z) {
            this.u = z;
            this.t.run();
            if (z) {
                ValueAnimator valueAnimator = this.w;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.w.cancel();
                    this.w = null;
                    return;
                }
                return;
            }
            float f = this.v;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.w = ofFloat;
                ofFloat.addUpdateListener(new s39(this, (byte) 14));
                this.w.addListener(new o29((Object) this, (byte) 8));
                ValueAnimator valueAnimator2 = this.w;
                boolean z2 = this.f;
                valueAnimator2.setInterpolator(new OvershootInterpolator(z2 ? 3.5f : 2.0f));
                this.w.setDuration(z2 ? 420L : 350L);
                this.w.start();
            }
        }
    }
}
