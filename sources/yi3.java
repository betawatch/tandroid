// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class yi3 extends FrameLayout implements nu7, za4 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final ui3 F;
    public float F0;
    public final ui3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final kc1 J;
    public float J0;
    public xl5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final hl4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final he3 S;
    public final pa6 T;
    public final io U;
    public final c6 V;
    public final ImageView W;
    public final on0 a;
    public final ImageView a0;
    public final int b;
    public final nm b0;
    public final Drawable c;
    public final ArrayList c0;
    public final ti3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final am3 f0;
    public CharSequence g0;
    public final si3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public wi3 l0;
    public boolean m0;
    public ea9 n;
    public boolean n0;
    public float o0;
    public int p0;
    public xi3 q0;
    public final si3 r;
    public a r0;
    public final meb s;
    public ww0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final j23 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public yi3(Context context, am3 am3Var, int i, int i2) {
        super(context);
        this.a = new on0(1, this, r63.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        pk3 pk3Var = (pk3) this;
        byte b = 0;
        ui3 ui3Var = new ui3(pk3Var, false);
        this.F = ui3Var;
        byte b2 = 1;
        ui3 ui3Var2 = new ui3(pk3Var, true);
        this.G = ui3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        kc1 kc1Var = new kc1(this);
        this.J = kc1Var;
        this.O = -1.0f;
        this.P = -1;
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = -1.0f;
        this.m0 = true;
        this.u0 = 1.0f;
        this.v0 = 0.95f;
        this.w0 = 0.9f;
        this.x0 = new j23((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        hl4 hl4Var = new hl4(this);
        this.M0 = hl4Var;
        this.b = i2;
        this.f = i;
        this.f0 = am3Var;
        this.t0 = am.M(68.0f);
        this.s = li7.s1(i).O1();
        si3 si3Var = new si3(pk3Var, context, b);
        this.h = si3Var;
        si3Var.setPadding(am.M(3.0f), 0, am.M(3.0f), 0);
        si3Var.setClipToPadding(false);
        si3Var.setClipChildren(false);
        kc1Var.h = new pi3(pk3Var, b);
        uc ucVar = new uc(pk3Var, (byte) 27);
        kc1Var.l = true;
        kc1Var.j = ucVar;
        si3Var.j(new pq2(pk3Var, (byte) 6));
        he3 he3Var = new he3();
        this.S = he3Var;
        he3Var.C = false;
        he3Var.n(150L);
        he3Var.m = false;
        si3Var.setItemAnimator(he3Var);
        pa6 pa6Var = new pa6(0, false);
        this.T = pa6Var;
        si3Var.setLayoutManager(pa6Var);
        si3Var.setOnItemClickListener(new u(pk3Var, (byte) 20));
        si3Var.setOnItemLongClickListener(new lv2(pk3Var, (byte) 22));
        si3Var.setAdapter(ui3Var);
        addView(si3Var, b1f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        io ioVar = new io(getContext(), true, true, false);
        this.U = ioVar;
        ioVar.setGravity(3);
        ioVar.setTextColor(getTextLogoColor());
        ioVar.setTypeface(am.o());
        ioVar.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        ioVar.setTextSize(am.M((am.R1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        ioVar.setImportantForAccessibility(1);
        ioVar.setFocusableInTouchMode(true);
        addView(ioVar, b1f.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(jh6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, b1f.c(22.0f, 90));
        nm nmVar = new nm(am.M(26.0f), null);
        this.b0 = nmVar;
        nmVar.a = true;
        nmVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(nmVar);
        addView(imageView2, b1f.c(40.0f, 40));
        c6 c6Var = new c6(pk3Var, context, hl4Var);
        this.V = c6Var;
        addView(c6Var, b1f.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(am.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        si3 si3Var2 = new si3(pk3Var, getContext(), b2);
        this.r = si3Var2;
        getContext();
        si3Var2.setLayoutManager(new pa6(0, false));
        si3Var2.i(new ks1(b2));
        ti3 ti3Var = new ti3();
        this.d = ti3Var;
        ti3Var.C = false;
        ti3Var.m = false;
        si3Var2.setItemAnimator(ti3Var);
        si3Var2.setAdapter(ui3Var2);
        si3Var2.setClipChildren(false);
        addView(si3Var2, b1f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(jwb.A8) : f(jwb.P8);
    }

    private int getTextLogoColor() {
        return f(jwb.Vl);
    }

    public final void b() {
        this.O = 1.0f - am.U1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
        d();
        float f = this.O;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.P != i) {
            this.P = i;
            if (i != 1 && this.L) {
                am.f3(new ni3(this, b));
            }
            int i2 = this.P;
            si3 si3Var = this.r;
            si3 si3Var2 = this.h;
            if (i2 == 0) {
                am.e0(si3Var2, new jn0((byte) 7));
                si3Var.setVisibility(4);
                si3Var2.setVisibility(0);
                if (System.currentTimeMillis() >= this.N0) {
                    this.N0 = System.currentTimeMillis() + 60000;
                }
            } else {
                int i3 = this.f;
                if (i2 == 1) {
                    ArrayList arrayList = this.R;
                    arrayList.clear();
                    int i4 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.y;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        if (((vi3) arrayList2.get(i4)).c != djc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((vi3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    si3Var.setVisibility(4);
                    si3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    si3Var.setVisibility(0);
                    si3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    jh7 jh7Var = li7.s1(i3).O1().K;
                    am.r(jh7Var);
                    jh7Var.run();
                    ww0 ww0Var = this.s0;
                    if (ww0Var != null) {
                        ww0Var.a();
                        this.s0 = null;
                    }
                }
            }
            invalidate();
        }
        invalidate();
    }

    public final void c() {
        int M0;
        pa6 pa6Var = this.T;
        int M02 = pa6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        meb mebVar = this.s;
        if (M02 > size || ((M0 = pa6Var.M0() + 9) < arrayList.size() && mebVar.D(0, ((vi3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!mebVar.z) {
                    return;
                }
            } else if (!mebVar.p) {
                return;
            }
            mebVar.S(z);
        }
    }

    public final void d() {
        float a = i2f.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        io ioVar = this.U;
        if (ioVar != null) {
            ioVar.setAlpha(f3);
            ioVar.setVisibility(f3 > 0.0f ? 0 : 8);
        }
        ImageView imageView = this.W;
        if (imageView != null) {
            imageView.setAlpha(f4);
            imageView.setVisibility(f4 > 0.0f ? 0 : 8);
        }
        ImageView imageView2 = this.a0;
        if (imageView2 != null) {
            imageView2.setAlpha(f4);
            imageView2.setVisibility(f4 > 0.0f ? 0 : 8);
        }
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.setAlpha(a);
            c6Var.setVisibility(a > 0.0f ? 0 : 8);
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.A5 && this.m0) {
            p(getVisibility() == 0, false);
            am.f3(new ni3(this, (byte) 2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03bf  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        float f;
        float f2;
        si3 si3Var;
        float f3;
        float f4;
        si3 si3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        si3 si3Var3;
        float M;
        float f8;
        float U1;
        float f9;
        float U12;
        int i2;
        float f10;
        float f11;
        float U13;
        float f12;
        float f13;
        int S;
        canvas.save();
        int i3 = this.M;
        if (i3 > 0) {
            canvas.clipRect(0, i3, getMeasuredWidth(), getMeasuredHeight());
        }
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - am.M(4.0f);
        float f14 = 0.0f;
        float U14 = am.U1(0.0f, measuredHeight, this.d0);
        si3 si3Var4 = this.h;
        si3Var4.setTranslationY(U14);
        si3 si3Var5 = this.r;
        si3Var5.setTranslationY(U14);
        si3Var5.setTranslationX(this.t0);
        int i4 = 0;
        while (true) {
            arrayList = this.Q;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((xi3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.P;
        int i6 = -1;
        ArrayList arrayList2 = this.R;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < si3Var4.getChildCount(); i7++) {
                xi3 xi3Var = (xi3) si3Var4.getChildAt(i7);
                i = xi3Var.F == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.S(xi3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.P == 2 ? 0 : -1;
        }
        int i8 = this.P;
        if (i8 < 0 || i8 == 2) {
            f2 = U14;
            si3Var = si3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < si3Var5.getChildCount(); i9++) {
                float x = ((xi3) si3Var5.getChildAt(i9)).getX() + si3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                pa6 pa6Var = this.T;
                i = pa6Var.H0();
                if (i == -1) {
                    i = pa6Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            si3Var4.setAlpha(1.0f - Utilities.i(this.O / this.C0, 1.0f, 0.0f));
            this.p0 = -1;
            if (this.o0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < si3Var4.getChildCount()) {
                    View childAt = si3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (S = RecyclerView.S(childAt)) < 0 || (i10 != i6 && S >= i10)) {
                        f13 = U14;
                    } else {
                        f13 = U14;
                        if (((vi3) this.y.get(S)).c != djc.h(this.f).n) {
                            this.q0 = (xi3) childAt;
                            i10 = S;
                        }
                    }
                    i11++;
                    U14 = f13;
                    i6 = -1;
                    f14 = 0.0f;
                }
                f2 = U14;
                this.p0 = i10;
            } else {
                f2 = U14;
                f3 = 2.0f;
            }
            float f16 = 0.0f;
            int i12 = 0;
            while (i12 < si3Var4.getChildCount()) {
                xi3 xi3Var2 = (xi3) si3Var4.getChildAt(i12);
                xi3Var2.setClipInParent(false);
                zeb zebVar = xi3Var2.P;
                int S2 = RecyclerView.S(xi3Var2);
                float f17 = this.O;
                if (S2 < i || S2 >= arrayList2.size() + i) {
                    f5 = measuredHeight;
                } else {
                    int i13 = S2 - i;
                    int i14 = i + 2;
                    float f18 = this.O;
                    if (i13 == i14) {
                        f5 = measuredHeight;
                        f17 = f18;
                    } else if (i13 == i + 1) {
                        f5 = measuredHeight;
                        f17 = (float) Math.pow(f18, 0.5d);
                    } else {
                        f5 = measuredHeight;
                        d = 0.25d;
                        f17 = (float) Math.pow(f18, 0.25d);
                        if (S2 < i) {
                            f17 = (float) Math.pow(this.O, d);
                        }
                        xi3Var2.d(f17, this.e0, this.o0, this.p0 != xi3Var2.b);
                        zebVar.g = 0.0f;
                        RectF rectF = zebVar.F;
                        zebVar.h = 0.0f;
                        zebVar.i = 0.0f;
                        zebVar.j = 0.0f;
                        if (S2 > i || S2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            si3Var3 = si3Var4;
                            zebVar.k = false;
                        } else {
                            xi3 xi3Var3 = (xi3) si3Var4.getChildAt(i12 - 1);
                            if (xi3Var3 != null) {
                                zeb zebVar2 = xi3Var3.P;
                                float M2 = am.M(48.0f);
                                float M3 = am.M(26.33f);
                                z3 = z2;
                                float U15 = (am.U1(M2, M3, xi3Var3.K) + am.M(8.0f)) / f3;
                                float U16 = (am.U1(M2, M3, xi3Var2.K) + am.M(8.0f)) / f3;
                                float x2 = xi3Var3.getX() + zebVar2.F.centerX();
                                float y = xi3Var3.getY() + zebVar2.F.centerY();
                                float x3 = xi3Var2.getX() + rectF.centerX();
                                float y2 = xi3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < U15 + U16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    si3Var3 = si3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    zebVar2.g = degrees2 - f21;
                                    zebVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    zebVar.i = f22;
                                    zebVar.j = abs;
                                } else {
                                    f7 = f17;
                                    si3Var3 = si3Var4;
                                    zebVar2.g = 0.0f;
                                    zebVar2.h = 0.0f;
                                    zebVar.i = 0.0f;
                                    zebVar.j = 0.0f;
                                }
                                zebVar2.k = false;
                                zebVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                si3Var3 = si3Var4;
                            }
                        }
                        M = am.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (S2 > i) {
                            f8 = 0.0f;
                            U1 = 0.0f;
                        } else if (S2 == i + 1) {
                            U1 = am.U1(am.M(16.0f), 0.0f, this.O) + ((am.M(16.0f) * f7) - am.O(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            U1 = am.U1(am.M(32.0f), 0.0f, this.O) + (((am.M(16.0f) * f7) + am.M(16.0f)) - am.O(0.5f));
                        }
                        float f24 = U1 + this.t0;
                        if (this.B0) {
                            if (this.o0 > f8) {
                                int i15 = xi3Var2.b;
                                int i16 = this.p0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                U12 = am.U1(f24 - xi3Var2.getLeft(), f12, 1.0f - this.J0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            U12 = am.U1(f24 - xi3Var2.getLeft(), f12, 1.0f - this.J0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            U12 = am.U1(0.0f, f24 - xi3Var2.getLeft(), this.K0.getInterpolation(this.F0));
                        }
                        float a = i2f.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = S2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            U13 = am.U1(f9, f2 - f5, r63.h.getInterpolation(this.O));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                U13 = am.U1(f9, (f2 - f5) * 0.65f, r63.h.getInterpolation(this.O));
                            } else {
                                f11 = f9;
                                float f25 = (xi3Var2.b == this.p0 || this.o0 <= f9) ? 0.0f : (-M) / f3;
                                float U17 = am.U1(i2 == 0 ? am.U1(f25, f2 - f5, this.H0) : i2 == 1 ? am.U1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                                if (this.O > 0.0f) {
                                    boolean z4 = S2 >= i && S2 <= i + 2;
                                    if (!z3) {
                                        xi3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        xi3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        xi3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    xi3Var2.a = z4;
                                    xi3Var2.d = S2 == i;
                                    xi3Var2.c = S2 >= (arrayList2.size() + i) + (-1);
                                    xi3Var2.setTranslationX(U12);
                                    xi3Var2.setTranslationY(U17);
                                    if (z4) {
                                        arrayList.add(xi3Var2);
                                    }
                                } else if (si3Var3.getItemAnimator() == null || !si3Var3.getItemAnimator().k()) {
                                    if (this.o0 > 0.0f) {
                                        int i17 = xi3Var2.b;
                                        int i18 = this.p0;
                                        if (i17 < i18) {
                                            xi3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            xi3Var2.setAlpha(f23);
                                        } else {
                                            xi3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        xi3Var2.setAlpha(1.0f);
                                    }
                                    xi3Var2.setTranslationX(U12);
                                    xi3Var2.setTranslationY(U17);
                                }
                                if (xi3Var2.a) {
                                    float M4 = (am.M(70.0f) / f3) + (xi3Var2.getMeasuredWidth() / f3) + xi3Var2.getX() + si3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        si3Var4 = si3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                si3Var4 = si3Var3;
                            }
                        }
                        f11 = U13;
                        if (xi3Var2.b == this.p0) {
                        }
                        float U172 = am.U1(i2 == 0 ? am.U1(f25, f2 - f5, this.H0) : i2 == 1 ? am.U1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                        if (this.O > 0.0f) {
                        }
                        if (xi3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        si3Var4 = si3Var3;
                    }
                }
                d = 0.25d;
                if (S2 < i) {
                }
                xi3Var2.d(f17, this.e0, this.o0, this.p0 != xi3Var2.b);
                zebVar.g = 0.0f;
                RectF rectF2 = zebVar.F;
                zebVar.h = 0.0f;
                zebVar.i = 0.0f;
                zebVar.j = 0.0f;
                if (S2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                si3Var3 = si3Var4;
                zebVar.k = false;
                M = am.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (S2 > i) {
                }
                float f242 = U1 + this.t0;
                if (this.B0) {
                }
                float a2 = i2f.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = S2 - i;
                if (i2 != 0) {
                }
                f11 = U13;
                if (xi3Var2.b == this.p0) {
                }
                float U1722 = am.U1(i2 == 0 ? am.U1(f25, f2 - f5, this.H0) : i2 == 1 ? am.U1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a2);
                if (this.O > 0.0f) {
                }
                if (xi3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                si3Var4 = si3Var3;
            }
            f4 = f16;
            si3Var = si3Var4;
        }
        if (this.K != null) {
            float X1 = am.X1(r63.g.getInterpolation(this.O), 29, 74);
            si3Var2 = si3Var;
            z = false;
            if (si3Var.getChildCount() > 0) {
                X1 += si3Var2.getChildAt(0).getLeft();
            }
            this.K.o(0.0f, X1);
        } else {
            si3Var2 = si3Var;
            z = false;
        }
        float min = Math.min(this.O, this.e0);
        float visibleItemsMeasuredWidthWithAlpha = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) - am.M(6.0f);
        boolean z5 = (min == 0.0f || visibleItemsMeasuredWidthWithAlpha <= 0.0f) ? z : true;
        if (z5) {
            canvas2 = canvas;
            canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
            canvas2.save();
            canvas2.clipRect(0.0f, 0.0f, getWidth() - visibleItemsMeasuredWidthWithAlpha, getHeight());
        } else {
            canvas2 = canvas;
        }
        if (min != 0.0f) {
            c6 c6Var = this.V;
            float totalVisibility = c6Var.getTotalVisibility() * (-am.M(10.0f));
            io ioVar = this.U;
            ioVar.setPivotX(0.0f);
            ioVar.setScaleX(am.U1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            ioVar.setScaleY(am.U1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            float M5 = f2 - ((am.M(56.0f) - a.getCurrentActionBarHeight()) / f3);
            ioVar.setTranslationY((((am.M(14.0f) + M5) - ((ioVar.getMeasuredHeight() - ioVar.getTextHeight()) / f3)) + am.M(f)) - (c6Var.getTotalVisibility() * am.M(6.0f)));
            int M6 = am.M(72.0f);
            float f26 = this.O;
            float U18 = am.U1(am.M(48.0f), am.M(26.33f), f26) / f3;
            float g = ku2.g(U18, f3, am.U1((M6 / f3) - U18, 0.0f, f26), -M6) + am.M(12.0f) + f4;
            ioVar.setTranslationX(g);
            ho drawable = ioVar.getDrawable();
            drawable.O = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) + (g - am.M(12.0f));
            drawable.invalidateSelf();
            float translationX = ioVar.getTranslationX() + am.M(1.0f);
            ImageView imageView = this.W;
            imageView.setTranslationX(translationX);
            imageView.setTranslationY(am.M(22.333f) + M5 + totalVisibility);
            float translationX2 = (ioVar.getTranslationX() - am.O(3.33f)) + imageView.getMeasuredWidth();
            ImageView imageView2 = this.a0;
            imageView2.setTranslationX(translationX2);
            imageView2.setTranslationY(am.M(11.333f) + M5 + totalVisibility);
            c6Var.setTranslationX(ioVar.getTranslationX());
            c6Var.setTranslationY(M5 + am.M(31.333f));
        }
        super.dispatchDraw(canvas);
        int i19 = this.P;
        if (i19 >= 0 && i19 != 2) {
            Collections.sort(arrayList, this.x0);
            for (int i20 = 0; i20 < arrayList.size(); i20++) {
                xi3 xi3Var4 = (xi3) arrayList.get(i20);
                canvas2.save();
                canvas2.translate(xi3Var4.getX() + si3Var2.getX(), xi3Var4.getY() + si3Var2.getY());
                xi3Var4.draw(canvas2);
                canvas2.restore();
            }
        }
        if (z5) {
            float M7 = am.M(16.0f);
            if (this.y0 == null) {
                this.y0 = new LinearGradient(0.0f, 0.0f, M7, 0.0f, new int[]{16711680, -65536}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.z0 = new Matrix();
                Paint paint = new Paint(1);
                this.A0 = paint;
                paint.setShader(this.y0);
                this.A0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            this.z0.reset();
            this.z0.postTranslate((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f);
            this.y0.setLocalMatrix(this.z0);
            canvas.drawRect((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f, (getWidth() - visibleItemsMeasuredWidthWithAlpha) + am.M(1.0f), getHeight(), this.A0);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    public final xi3 e(long j) {
        si3 si3Var = this.P == 2 ? this.r : this.h;
        for (int i = 0; i < si3Var.getChildCount(); i++) {
            View childAt = si3Var.getChildAt(i);
            if (childAt instanceof xi3) {
                xi3 xi3Var = (xi3) childAt;
                if (xi3Var.F == j) {
                    return xi3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        am3 am3Var = this.f0;
        return (am3Var == null || am3Var.getResourceProvider() == null) ? jwb.x0(null, i, false) : am3Var.getThemedColor(i);
    }

    public final boolean g() {
        int i = this.P;
        return i == 0 || i == 1;
    }

    public float getCollapsedProgress() {
        return this.O;
    }

    public float getOverScrollCoef() {
        return this.u0;
    }

    public xl5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(djc.h(this.f).n));
            this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, ueb.a(this.r), false);
        }
    }

    public final void i(xi3 xi3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.I0) != null && valueAnimator.isRunning()) || xi3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = xi3Var.G;
        meb mebVar = this.s;
        if (z2 && !mebVar.I()) {
            if (li7.s1(this.f).l5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (mebVar.J(xi3Var.F) || mebVar.L(xi3Var.F)) {
            TL_stories.PeerStories x = mebVar.x(xi3Var.F);
            long j = xi3Var.F;
            ww0 ww0Var = this.s0;
            if (ww0Var != null) {
                ww0Var.a();
                this.s0 = null;
            }
            sg2 sg2Var = new sg2((Object) this, (Object) xi3Var, j, (byte) 20);
            if (z) {
                sg2Var.run();
                return;
            }
            ww0 n = cfb.n(x, sg2Var);
            xi3Var.e = n;
            this.s0 = n;
            if (n != null) {
                mebVar.g0(xi3Var.F, true);
            }
        }
    }

    public final void j(long j) {
        xi3 xi3Var;
        ty n;
        am3 am3Var = this.f0;
        int i = this.f;
        if (j == 0 && (n = li7.s1(i).O1().n()) != null && n.a(i, 1)) {
            am3Var.showDialog(new da6(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i2 = 0;
        while (true) {
            si3 si3Var = this.h;
            if (i2 >= si3Var.getChildCount()) {
                xi3Var = null;
                break;
            }
            xi3Var = (xi3) si3Var.getChildAt(i2);
            if (j != 0) {
                if (xi3Var.F == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (xi3Var.G) {
                break;
            } else {
                i2++;
            }
        }
        if (xi3Var == null) {
            return;
        }
        if (j == 0) {
            bkb.D(am3Var.getParentActivity(), i).R(wjb.c(xi3Var));
            return;
        }
        ewb resourceProvider = am3Var != null ? am3Var.getResourceProvider() : null;
        ce ceVar = new ce(3, resourceProvider, getContext());
        ceVar.r(500L);
        li7.s1(i).O1().j(j, new xcc((Object) this, (Object) ceVar, j, (Object) xi3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((vi3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            pa6 pa6Var = this.T;
            if (i < pa6Var.H0()) {
                pa6Var.g1(i, 0);
                return true;
            }
            if (i > pa6Var.L0()) {
                pa6Var.h1(i, 0, true);
                return true;
            }
        }
        return false;
    }

    public final void l(boolean z, float f) {
        if (this.d0 != f) {
            this.d0 = f;
            b();
            final byte b = 0;
            final byte b2 = 1;
            boolean z2 = f > this.C0;
            if (z2 != this.B0) {
                this.B0 = z2;
                AnimatorSet animatorSet = this.L0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    this.L0.cancel();
                    this.L0 = null;
                }
                if (!z) {
                    this.e0 = z2 ? 1.0f : 0.0f;
                    b();
                    am.e0(this.h, new jn0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                this.D0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mi3
                    public final /* synthetic */ yi3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        yi3 yi3Var = this.b;
                        switch (b4) {
                            case 0:
                                yi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yi3Var.b();
                                break;
                            case 1:
                                yi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                yi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                yi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yi3Var.invalidate();
                                break;
                        }
                    }
                });
                this.D0.setInterpolator(r63.h);
                float f2 = this.d0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.G0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mi3
                    public final /* synthetic */ yi3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        yi3 yi3Var = this.b;
                        switch (b4) {
                            case 0:
                                yi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yi3Var.b();
                                break;
                            case 1:
                                yi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                yi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                yi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yi3Var.invalidate();
                                break;
                        }
                    }
                });
                this.G0.setDuration(100L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.L0 = animatorSet2;
                animatorSet2.addListener(new a8((byte) 28, (Object) this, z2));
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.D0);
                arrayList.add(this.G0);
                if (this.B0) {
                    this.L0.setDuration(1000L);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                    this.E0 = ofFloat3;
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mi3
                        public final /* synthetic */ yi3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            yi3 yi3Var = this.b;
                            switch (b4) {
                                case 0:
                                    yi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yi3Var.b();
                                    break;
                                case 1:
                                    yi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    yi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    yi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yi3Var.invalidate();
                                    break;
                            }
                        }
                    });
                    OvershootInterpolator overshootInterpolator = new OvershootInterpolator(this.v0);
                    this.K0 = overshootInterpolator;
                    this.E0.setInterpolator(overshootInterpolator);
                    this.E0.setDuration(750L);
                    arrayList.add(this.E0);
                } else {
                    this.I0 = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                    this.I0.setInterpolator(new OvershootInterpolator(this.w0));
                    this.I0.setDuration(350L);
                    final byte b4 = 3;
                    this.I0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mi3
                        public final /* synthetic */ yi3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            yi3 yi3Var = this.b;
                            switch (b42) {
                                case 0:
                                    yi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yi3Var.b();
                                    break;
                                case 1:
                                    yi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    yi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    yi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yi3Var.invalidate();
                                    break;
                            }
                        }
                    });
                    arrayList.add(this.I0);
                }
                this.L0.playTogether(arrayList);
                this.L0.start();
            }
        }
    }

    public final boolean m() {
        long j = djc.h(this.f).n;
        meb mebVar = this.s;
        if (mebVar.K(j)) {
            return true;
        }
        return mebVar.I() && mebVar.g.size() <= 3;
    }

    public final void n() {
        xl5 xl5Var = this.K;
        if (xl5Var == null) {
            xl5 xl5Var2 = new xl5(getContext(), 1);
            xl5Var2.i(f(jwb.uj));
            xl5Var2.q(true);
            xl5Var2.L = Layout.Alignment.ALIGN_CENTER;
            xl5Var2.o(0.0f, 29.0f);
            this.K = xl5Var2;
            SpannableStringBuilder Q2 = am.Q2(jh6.N0("StoriesPremiumHint2").replace('\n', ' '), jwb.vj, 0, new ni3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) Q2.getSpans(0, Q2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                Q2.setSpan(new dgc(am.o()), Q2.getSpanStart(clickableSpanArr[0]), Q2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            xl5 xl5Var3 = this.K;
            xl5Var3.h = xl5.a(Q2, xl5Var3.getTextPaint());
            this.K.u(Q2);
            this.K.setPadding(am.M(8.0f), am.M(24.0f), am.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, b1f.e(-1, ru7.f2, 51));
            }
            xl5Var = this.K;
        }
        if (xl5Var != null) {
            if (xl5Var.W) {
                gy0.E.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        r65 r65Var = cfb.b;
        byte b = 0;
        if (r65Var != null) {
            r65Var.d(jwb.x0(null, jwb.al, false), jwb.x0(null, jwb.bl, false), 0, 0);
        }
        r65 r65Var2 = cfb.c;
        if (r65Var2 != null) {
            r65Var2.d(jwb.x0(null, jwb.cl, false), jwb.x0(null, jwb.dl, false), 0, 0);
        }
        r65[] r65VarArr = cfb.a;
        r65 r65Var3 = r65VarArr[0];
        if (r65Var3 != null) {
            r65Var3.d(jwb.x0(null, jwb.Yk, false), jwb.x0(null, jwb.Zk, false), 0, 0);
        }
        r65 r65Var4 = r65VarArr[1];
        if (r65Var4 != null) {
            r65Var4.d(jwb.x0(null, jwb.Wk, false), jwb.x0(null, jwb.Xk, false), 0, 0);
        }
        if (cfb.d != null) {
            int x0 = jwb.x0(null, jwb.mk, false);
            int x02 = jwb.x0(null, jwb.q7, false);
            cfb.d.d(vo2.f(0.25f, x0, x02), x02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.c();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        am.e0(this.h, new oi3(textColor, b));
        am.e0(this.r, new jn0((byte) 9));
        try {
            nm nmVar = this.b0;
            if (nmVar != null) {
                nmVar.k(Integer.valueOf(f(jwb.oi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        ru7.f(this.f).b(this, ru7.A5);
        hl4 hl4Var = this.M0;
        hl4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) hl4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.f).n(this, ru7.A5);
        hl4 hl4Var = this.M0;
        hl4Var.a = false;
        ((AnimatorSet) hl4Var.d).cancel();
        ww0 ww0Var = this.s0;
        if (ww0Var != null) {
            ww0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.U.setTextSize(am.M((am.R1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.N = am.M(70.0f);
        am.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int M = am.M((this.E.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            si3 si3Var = this.r;
            int x = (int) si3Var.getX();
            int y = (int) si3Var.getY();
            int x2 = (int) (si3Var.getX() + M);
            int y2 = (int) (si3Var.getY() + si3Var.getHeight());
            kc1 kc1Var = this.J;
            kc1Var.getClass();
            RectF rectF = am.P;
            rectF.set(x, y, x2, y2);
            kc1Var.i = false;
            kc1Var.c = 0;
            kc1Var.a(rectF);
            if (kc1Var.b(motionEvent)) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z3;
        if ((this.P == 1 || this.o0 != 0.0f) && !z2) {
            this.L = true;
            return;
        }
        ArrayList arrayList3 = this.w;
        arrayList3.clear();
        ArrayList arrayList4 = this.y;
        arrayList3.addAll(arrayList4);
        ArrayList arrayList5 = this.x;
        arrayList5.clear();
        ArrayList arrayList6 = this.E;
        arrayList5.addAll(arrayList6);
        arrayList4.clear();
        int i = this.b;
        int i2 = this.f;
        meb mebVar = this.s;
        if (i != 1) {
            arrayList4.add(new vi3(djc.h(i2).e()));
            arrayList = mebVar.g;
        } else {
            arrayList = mebVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = fi3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != djc.h(i2).e()) {
                arrayList4.add(new vi3(n));
            }
        }
        int size = arrayList4.size();
        if (!mebVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(mebVar.C(i == 1), size));
        this.g0 = null;
        boolean H = mebVar.H();
        io ioVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (mebVar.L(djc.h(i2).e())) {
                String M0 = jh6.M0(2131743374, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        vic vicVar = new vic();
                        spannableStringBuilder.setSpan(vicVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        vicVar.a = ioVar;
                        vicVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M0;
                }
            } else {
                this.g0 = this.t0 < ((float) am.M(50.0f)) ? null : jh6.M0(2131748028, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.g0 = this.t0 < ((float) am.M(50.0f)) ? null : jh6.G(max, "Stories", new Object[0]);
        }
        if (this.h0) {
            z3 = true;
        } else {
            z3 = true;
            ioVar.c(this.g0, z && !jh6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.g0) || this.h0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((vi3) arrayList2.get(i4)).c != djc.h(i2).n || m()) {
                arrayList6.add((vi3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        si3 si3Var = this.h;
        si3 si3Var2 = this.r;
        if (!z) {
            si3Var.setItemAnimator(null);
            si3Var2.setItemAnimator(null);
        } else if (this.P == 2) {
            si3Var2.setItemAnimator(this.d);
            si3Var.setItemAnimator(null);
        } else {
            si3Var.setItemAnimator(this.S);
            si3Var2.setItemAnimator(null);
        }
        this.F.E(arrayList3, arrayList2);
        this.G.E(arrayList5, arrayList6);
        arrayList3.clear();
        invalidate();
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 1) {
            d();
        }
    }

    public void setActionBar(a aVar) {
        this.r0 = aVar;
    }

    public void setClipTop(int i) {
        if (i < 0) {
            i = 0;
        }
        if (this.M != i) {
            this.M = i;
            invalidate();
        }
    }

    public void setMenuItemsOffset(float f) {
        this.t0 = f;
    }

    public void setOverscroll(float f) {
        this.o0 = f / am.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        xl5 xl5Var = this.K;
        if (xl5Var != null) {
            xl5Var.setTranslationY(f);
        }
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
