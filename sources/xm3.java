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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class xm3 extends FrameLayout implements a38, ag4 {
    public final v43 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final tm3 I;
    public float I0;
    public final tm3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final xd1 M;
    public float M0;
    public ns5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final mq4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final lh3 V;
    public final xh6 W;
    public final bp0 a;
    public final ip a0;
    public final int b;
    public final c6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final sm3 d;
    public final ImageView d0;
    public int e;
    public final nn e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final qm3 h;
    public float h0;
    public final zp3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public vj9 n;
    public ValueAnimator n0;
    public vm3 o0;
    public boolean p0;
    public boolean q0;
    public final qm3 r;
    public float r0;
    public final npb s;
    public int s0;
    public wm3 t0;
    public a u0;
    public ey0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public xm3(Context context, zp3 zp3Var, int i, int i2) {
        super(context);
        this.a = new bp0(1, this, d93.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        oo3 oo3Var = (oo3) this;
        byte b = 0;
        tm3 tm3Var = new tm3(oo3Var, false);
        this.I = tm3Var;
        byte b2 = 1;
        tm3 tm3Var2 = new tm3(oo3Var, true);
        this.J = tm3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        xd1 xd1Var = new xd1(this);
        this.M = xd1Var;
        this.R = -1.0f;
        this.S = -1;
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = -1.0f;
        this.p0 = true;
        this.x0 = 1.0f;
        this.y0 = 0.95f;
        this.z0 = 0.9f;
        this.A0 = new v43((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        mq4 mq4Var = new mq4(this);
        this.P0 = mq4Var;
        this.b = i2;
        this.f = i;
        this.i0 = zp3Var;
        this.w0 = an.M(68.0f);
        this.s = kq7.w1(i).S1();
        qm3 qm3Var = new qm3(oo3Var, context, b);
        this.h = qm3Var;
        qm3Var.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
        qm3Var.setClipToPadding(false);
        qm3Var.setClipChildren(false);
        xd1Var.h = new nm3(oo3Var, b);
        wd wdVar = new wd(oo3Var, (byte) 26);
        xd1Var.l = true;
        xd1Var.j = wdVar;
        qm3Var.l(new ts2(oo3Var, (byte) 7));
        lh3 lh3Var = new lh3();
        this.V = lh3Var;
        lh3Var.C = false;
        lh3Var.n(150L);
        lh3Var.m = false;
        qm3Var.setItemAnimator(lh3Var);
        xh6 xh6Var = new xh6(0, false);
        this.W = xh6Var;
        qm3Var.setLayoutManager(xh6Var);
        qm3Var.setOnItemClickListener(new t(oo3Var, (byte) 21));
        qm3Var.setOnItemLongClickListener(new oq2(oo3Var, (byte) 23));
        qm3Var.setAdapter(tm3Var);
        addView(qm3Var, tzg.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        ip ipVar = new ip(getContext(), true, true, false);
        this.a0 = ipVar;
        ipVar.setGravity(3);
        ipVar.setTextColor(getTextLogoColor());
        ipVar.setTypeface(an.o());
        ipVar.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        ipVar.setTextSize(an.M((an.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        ipVar.setImportantForAccessibility(1);
        ipVar.setFocusableInTouchMode(true);
        addView(ipVar, tzg.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(qo6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, tzg.c(22.0f, 90));
        nn nnVar = new nn(an.M(26.0f), null);
        this.e0 = nnVar;
        nnVar.a = true;
        nnVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(nnVar);
        addView(imageView2, tzg.c(40.0f, 40));
        c6 c6Var = new c6(oo3Var, context, mq4Var);
        this.b0 = c6Var;
        addView(c6Var, tzg.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        qm3 qm3Var2 = new qm3(oo3Var, getContext(), b2);
        this.r = qm3Var2;
        getContext();
        qm3Var2.setLayoutManager(new xh6(0, false));
        qm3Var2.i(new rm3(b));
        sm3 sm3Var = new sm3();
        this.d = sm3Var;
        sm3Var.C = false;
        sm3Var.m = false;
        qm3Var2.setItemAnimator(sm3Var);
        qm3Var2.setAdapter(tm3Var2);
        qm3Var2.setClipChildren(false);
        addView(qm3Var2, tzg.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(ord.u8) : f(ord.J8);
    }

    private int getTextLogoColor() {
        return f(ord.Pl);
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        this.R = 1.0f - an.V1(1.0f - this.g0, 1.0f, 1.0f - this.h0);
        d();
        float f = this.R;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.S != i) {
            this.S = i;
            if (i != 1 && this.O) {
                an.h3(new lm3(this, b));
            }
            int i2 = this.S;
            qm3 qm3Var = this.r;
            qm3 qm3Var2 = this.h;
            if (i2 == 0) {
                an.e0(qm3Var2, new wo0((byte) 7));
                qm3Var.setVisibility(4);
                qm3Var2.setVisibility(0);
                if (System.currentTimeMillis() >= this.Q0) {
                    this.Q0 = System.currentTimeMillis() + 60000;
                }
            } else {
                int i3 = this.f;
                if (i2 == 1) {
                    ArrayList arrayList = this.U;
                    arrayList.clear();
                    int i4 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.y;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        if (((um3) arrayList2.get(i4)).c != mfe.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((um3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    qm3Var.setVisibility(4);
                    qm3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    qm3Var.setVisibility(0);
                    qm3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    xr7 xr7Var = kq7.w1(i3).S1().K;
                    an.r(xr7Var);
                    xr7Var.run();
                    ey0 ey0Var = this.v0;
                    if (ey0Var != null) {
                        ey0Var.a();
                        this.v0 = null;
                    }
                }
            }
            invalidate();
        }
        invalidate();
    }

    public final void c() {
        int M0;
        xh6 xh6Var = this.W;
        int M02 = xh6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        npb npbVar = this.s;
        if (M02 > size || ((M0 = xh6Var.M0() + 9) < arrayList.size() && npbVar.D(0, ((um3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!npbVar.z) {
                    return;
                }
            } else if (!npbVar.p) {
                return;
            }
            npbVar.S(z);
        }
    }

    public final void d() {
        float a = x0h.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        ip ipVar = this.a0;
        if (ipVar != null) {
            ipVar.setAlpha(f3);
            ipVar.setVisibility(f3 > 0.0f ? 0 : 8);
        }
        ImageView imageView = this.c0;
        if (imageView != null) {
            imageView.setAlpha(f4);
            imageView.setVisibility(f4 > 0.0f ? 0 : 8);
        }
        ImageView imageView2 = this.d0;
        if (imageView2 != null) {
            imageView2.setAlpha(f4);
            imageView2.setVisibility(f4 > 0.0f ? 0 : 8);
        }
        c6 c6Var = this.b0;
        if (c6Var != null) {
            c6Var.setAlpha(a);
            c6Var.setVisibility(a > 0.0f ? 0 : 8);
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.E5 && this.p0) {
            p(getVisibility() == 0, false);
            an.h3(new lm3(this, (byte) 2));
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
        qm3 qm3Var;
        float f3;
        float f4;
        qm3 qm3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        qm3 qm3Var3;
        float M;
        float f8;
        float V1;
        float f9;
        float V12;
        int i2;
        float f10;
        float f11;
        float V13;
        float f12;
        float f13;
        int U;
        canvas.save();
        int i3 = this.P;
        if (i3 > 0) {
            canvas.clipRect(0, i3, getMeasuredWidth(), getMeasuredHeight());
        }
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - an.M(4.0f);
        float f14 = 0.0f;
        float V14 = an.V1(0.0f, measuredHeight, this.g0);
        qm3 qm3Var4 = this.h;
        qm3Var4.setTranslationY(V14);
        qm3 qm3Var5 = this.r;
        qm3Var5.setTranslationY(V14);
        qm3Var5.setTranslationX(this.w0);
        int i4 = 0;
        while (true) {
            arrayList = this.T;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((wm3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.S;
        int i6 = -1;
        ArrayList arrayList2 = this.U;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < qm3Var4.getChildCount(); i7++) {
                wm3 wm3Var = (wm3) qm3Var4.getChildAt(i7);
                i = wm3Var.I == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.U(wm3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.S == 2 ? 0 : -1;
        }
        int i8 = this.S;
        if (i8 < 0 || i8 == 2) {
            f2 = V14;
            qm3Var = qm3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < qm3Var5.getChildCount(); i9++) {
                float x = ((wm3) qm3Var5.getChildAt(i9)).getX() + qm3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                xh6 xh6Var = this.W;
                i = xh6Var.H0();
                if (i == -1) {
                    i = xh6Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            qm3Var4.setAlpha(1.0f - Utilities.i(this.R / this.F0, 1.0f, 0.0f));
            this.s0 = -1;
            if (this.r0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < qm3Var4.getChildCount()) {
                    View childAt = qm3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (U = RecyclerView.U(childAt)) < 0 || (i10 != i6 && U >= i10)) {
                        f13 = V14;
                    } else {
                        f13 = V14;
                        if (((um3) this.y.get(U)).c != mfe.h(this.f).n) {
                            this.t0 = (wm3) childAt;
                            i10 = U;
                        }
                    }
                    i11++;
                    V14 = f13;
                    i6 = -1;
                    f14 = 0.0f;
                }
                f2 = V14;
                this.s0 = i10;
            } else {
                f2 = V14;
                f3 = 2.0f;
            }
            float f16 = 0.0f;
            int i12 = 0;
            while (i12 < qm3Var4.getChildCount()) {
                wm3 wm3Var2 = (wm3) qm3Var4.getChildAt(i12);
                wm3Var2.setClipInParent(false);
                aqb aqbVar = wm3Var2.S;
                int U2 = RecyclerView.U(wm3Var2);
                float f17 = this.R;
                if (U2 < i || U2 >= arrayList2.size() + i) {
                    f5 = measuredHeight;
                } else {
                    int i13 = U2 - i;
                    int i14 = i + 2;
                    float f18 = this.R;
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
                        if (U2 < i) {
                            f17 = (float) Math.pow(this.R, d);
                        }
                        wm3Var2.d(f17, this.h0, this.r0, this.s0 != wm3Var2.b);
                        aqbVar.g = 0.0f;
                        RectF rectF = aqbVar.F;
                        aqbVar.h = 0.0f;
                        aqbVar.i = 0.0f;
                        aqbVar.j = 0.0f;
                        if (U2 > i || U2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            qm3Var3 = qm3Var4;
                            aqbVar.k = false;
                        } else {
                            wm3 wm3Var3 = (wm3) qm3Var4.getChildAt(i12 - 1);
                            if (wm3Var3 != null) {
                                aqb aqbVar2 = wm3Var3.S;
                                float M2 = an.M(48.0f);
                                float M3 = an.M(26.33f);
                                z3 = z2;
                                float V15 = (an.V1(M2, M3, wm3Var3.N) + an.M(8.0f)) / f3;
                                float V16 = (an.V1(M2, M3, wm3Var2.N) + an.M(8.0f)) / f3;
                                float x2 = wm3Var3.getX() + aqbVar2.F.centerX();
                                float y = wm3Var3.getY() + aqbVar2.F.centerY();
                                float x3 = wm3Var2.getX() + rectF.centerX();
                                float y2 = wm3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < V15 + V16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    qm3Var3 = qm3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    aqbVar2.g = degrees2 - f21;
                                    aqbVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    aqbVar.i = f22;
                                    aqbVar.j = abs;
                                } else {
                                    f7 = f17;
                                    qm3Var3 = qm3Var4;
                                    aqbVar2.g = 0.0f;
                                    aqbVar2.h = 0.0f;
                                    aqbVar.i = 0.0f;
                                    aqbVar.j = 0.0f;
                                }
                                aqbVar2.k = false;
                                aqbVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                qm3Var3 = qm3Var4;
                            }
                        }
                        M = an.M(16.0f) * Utilities.i((this.r0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (U2 > i) {
                            f8 = 0.0f;
                            V1 = 0.0f;
                        } else if (U2 == i + 1) {
                            V1 = an.V1(an.M(16.0f), 0.0f, this.R) + ((an.M(16.0f) * f7) - an.O(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            V1 = an.V1(an.M(32.0f), 0.0f, this.R) + (((an.M(16.0f) * f7) + an.M(16.0f)) - an.O(0.5f));
                        }
                        float f24 = V1 + this.w0;
                        if (this.E0) {
                            if (this.r0 > f8) {
                                int i15 = wm3Var2.b;
                                int i16 = this.s0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                V12 = an.V1(f24 - wm3Var2.getLeft(), f12, 1.0f - this.M0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            V12 = an.V1(f24 - wm3Var2.getLeft(), f12, 1.0f - this.M0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            V12 = an.V1(0.0f, f24 - wm3Var2.getLeft(), this.N0.getInterpolation(this.I0));
                        }
                        float a = x0h.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = U2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            V13 = an.V1(f9, f2 - f5, d93.h.getInterpolation(this.R));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                V13 = an.V1(f9, (f2 - f5) * 0.65f, d93.h.getInterpolation(this.R));
                            } else {
                                f11 = f9;
                                float f25 = (wm3Var2.b == this.s0 || this.r0 <= f9) ? 0.0f : (-M) / f3;
                                float V17 = an.V1(i2 == 0 ? an.V1(f25, f2 - f5, this.K0) : i2 == 1 ? an.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                                if (this.R > 0.0f) {
                                    boolean z4 = U2 >= i && U2 <= i + 2;
                                    if (!z3) {
                                        wm3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        wm3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        wm3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    wm3Var2.a = z4;
                                    wm3Var2.d = U2 == i;
                                    wm3Var2.c = U2 >= (arrayList2.size() + i) + (-1);
                                    wm3Var2.setTranslationX(V12);
                                    wm3Var2.setTranslationY(V17);
                                    if (z4) {
                                        arrayList.add(wm3Var2);
                                    }
                                } else if (qm3Var3.getItemAnimator() == null || !qm3Var3.getItemAnimator().k()) {
                                    if (this.r0 > 0.0f) {
                                        int i17 = wm3Var2.b;
                                        int i18 = this.s0;
                                        if (i17 < i18) {
                                            wm3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            wm3Var2.setAlpha(f23);
                                        } else {
                                            wm3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        wm3Var2.setAlpha(1.0f);
                                    }
                                    wm3Var2.setTranslationX(V12);
                                    wm3Var2.setTranslationY(V17);
                                }
                                if (wm3Var2.a) {
                                    float M4 = (an.M(70.0f) / f3) + (wm3Var2.getMeasuredWidth() / f3) + wm3Var2.getX() + qm3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        qm3Var4 = qm3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                qm3Var4 = qm3Var3;
                            }
                        }
                        f11 = V13;
                        if (wm3Var2.b == this.s0) {
                        }
                        float V172 = an.V1(i2 == 0 ? an.V1(f25, f2 - f5, this.K0) : i2 == 1 ? an.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                        if (this.R > 0.0f) {
                        }
                        if (wm3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        qm3Var4 = qm3Var3;
                    }
                }
                d = 0.25d;
                if (U2 < i) {
                }
                wm3Var2.d(f17, this.h0, this.r0, this.s0 != wm3Var2.b);
                aqbVar.g = 0.0f;
                RectF rectF2 = aqbVar.F;
                aqbVar.h = 0.0f;
                aqbVar.i = 0.0f;
                aqbVar.j = 0.0f;
                if (U2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                qm3Var3 = qm3Var4;
                aqbVar.k = false;
                M = an.M(16.0f) * Utilities.i((this.r0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (U2 > i) {
                }
                float f242 = V1 + this.w0;
                if (this.E0) {
                }
                float a2 = x0h.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = U2 - i;
                if (i2 != 0) {
                }
                f11 = V13;
                if (wm3Var2.b == this.s0) {
                }
                float V1722 = an.V1(i2 == 0 ? an.V1(f25, f2 - f5, this.K0) : i2 == 1 ? an.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a2);
                if (this.R > 0.0f) {
                }
                if (wm3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                qm3Var4 = qm3Var3;
            }
            f4 = f16;
            qm3Var = qm3Var4;
        }
        if (this.N != null) {
            float Y1 = an.Y1(d93.g.getInterpolation(this.R), 29, 74);
            qm3Var2 = qm3Var;
            z = false;
            if (qm3Var.getChildCount() > 0) {
                Y1 += qm3Var2.getChildAt(0).getLeft();
            }
            this.N.p(0.0f, Y1);
        } else {
            qm3Var2 = qm3Var;
            z = false;
        }
        float min = Math.min(this.R, this.h0);
        float visibleItemsMeasuredWidthWithAlpha = (this.u0.I.getVisibleItemsMeasuredWidthWithAlpha() * min) - an.M(6.0f);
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
            c6 c6Var = this.b0;
            float totalVisibility = c6Var.getTotalVisibility() * (-an.M(10.0f));
            ip ipVar = this.a0;
            ipVar.setPivotX(0.0f);
            ipVar.setScaleX(an.V1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            ipVar.setScaleY(an.V1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            float M5 = f2 - ((an.M(56.0f) - a.getCurrentActionBarHeight()) / f3);
            ipVar.setTranslationY((((an.M(14.0f) + M5) - ((ipVar.getMeasuredHeight() - ipVar.getTextHeight()) / f3)) + an.M(f)) - (c6Var.getTotalVisibility() * an.M(6.0f)));
            int M6 = an.M(72.0f);
            float f26 = this.R;
            float V18 = an.V1(an.M(48.0f), an.M(26.33f), f26) / f3;
            float i19 = sw2.i(V18, f3, an.V1((M6 / f3) - V18, 0.0f, f26), -M6) + an.M(12.0f) + f4;
            ipVar.setTranslationX(i19);
            hp drawable = ipVar.getDrawable();
            drawable.O = (this.u0.I.getVisibleItemsMeasuredWidthWithAlpha() * min) + (i19 - an.M(12.0f));
            drawable.invalidateSelf();
            float translationX = ipVar.getTranslationX() + an.M(1.0f);
            ImageView imageView = this.c0;
            imageView.setTranslationX(translationX);
            imageView.setTranslationY(an.M(22.333f) + M5 + totalVisibility);
            float translationX2 = (ipVar.getTranslationX() - an.O(3.33f)) + imageView.getMeasuredWidth();
            ImageView imageView2 = this.d0;
            imageView2.setTranslationX(translationX2);
            imageView2.setTranslationY(an.M(11.333f) + M5 + totalVisibility);
            c6Var.setTranslationX(ipVar.getTranslationX());
            c6Var.setTranslationY(M5 + an.M(31.333f));
        }
        super.dispatchDraw(canvas);
        int i20 = this.S;
        if (i20 >= 0 && i20 != 2) {
            Collections.sort(arrayList, this.A0);
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                wm3 wm3Var4 = (wm3) arrayList.get(i21);
                canvas2.save();
                canvas2.translate(wm3Var4.getX() + qm3Var2.getX(), wm3Var4.getY() + qm3Var2.getY());
                wm3Var4.draw(canvas2);
                canvas2.restore();
            }
        }
        if (z5) {
            float M7 = an.M(16.0f);
            if (this.B0 == null) {
                this.B0 = new LinearGradient(0.0f, 0.0f, M7, 0.0f, new int[]{16711680, -65536}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.C0 = new Matrix();
                Paint paint = new Paint(1);
                this.D0 = paint;
                paint.setShader(this.B0);
                this.D0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            this.C0.reset();
            this.C0.postTranslate((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f);
            this.B0.setLocalMatrix(this.C0);
            canvas.drawRect((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f, (getWidth() - visibleItemsMeasuredWidthWithAlpha) + an.M(1.0f), getHeight(), this.D0);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    public final wm3 e(long j) {
        qm3 qm3Var = this.S == 2 ? this.r : this.h;
        for (int i = 0; i < qm3Var.getChildCount(); i++) {
            View childAt = qm3Var.getChildAt(i);
            if (childAt instanceof wm3) {
                wm3 wm3Var = (wm3) childAt;
                if (wm3Var.I == j) {
                    return wm3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        zp3 zp3Var = this.i0;
        return (zp3Var == null || zp3Var.getResourceProvider() == null) ? ord.v0(null, i, false) : zp3Var.getThemedColor(i);
    }

    public final boolean g() {
        int i = this.S;
        return i == 0 || i == 1;
    }

    public float getCollapsedProgress() {
        return this.R;
    }

    public float getOverScrollCoef() {
        return this.x0;
    }

    public ns5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(mfe.h(this.f).n));
            this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, vpb.a(this.r), false);
        }
    }

    public final void i(wm3 wm3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.L0) != null && valueAnimator.isRunning()) || wm3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = wm3Var.J;
        npb npbVar = this.s;
        if (z2 && !npbVar.I()) {
            if (kq7.w1(this.f).r5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (npbVar.J(wm3Var.I) || npbVar.L(wm3Var.I)) {
            TL_stories.PeerStories x = npbVar.x(wm3Var.I);
            long j = wm3Var.I;
            ey0 ey0Var = this.v0;
            if (ey0Var != null) {
                ey0Var.a();
                this.v0 = null;
            }
            zi2 zi2Var = new zi2((Object) this, (Object) wm3Var, j, (byte) 21);
            if (z) {
                zi2Var.run();
                return;
            }
            ey0 n = dqb.n(x, zi2Var);
            wm3Var.e = n;
            this.v0 = n;
            if (n != null) {
                npbVar.g0(wm3Var.I, true);
            }
        }
    }

    public final void j(long j) {
        wm3 wm3Var;
        xz n;
        zp3 zp3Var = this.i0;
        int i = this.f;
        if (j == 0 && (n = kq7.w1(i).S1().n()) != null && n.a(i, 1)) {
            zp3Var.showDialog(new kh6(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i2 = 0;
        while (true) {
            qm3 qm3Var = this.h;
            if (i2 >= qm3Var.getChildCount()) {
                wm3Var = null;
                break;
            }
            wm3Var = (wm3) qm3Var.getChildAt(i2);
            if (j != 0) {
                if (wm3Var.I == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (wm3Var.J) {
                break;
            } else {
                i2++;
            }
        }
        if (wm3Var == null) {
            return;
        }
        if (j == 0) {
            lvb.D(zp3Var.getParentActivity(), i).R(hvb.c(wm3Var));
            return;
        }
        krd resourceProvider = zp3Var != null ? zp3Var.getResourceProvider() : null;
        df dfVar = new df(3, resourceProvider, getContext());
        dfVar.r(500L);
        kq7.w1(i).S1().j(j, new b9e((Object) this, (Object) dfVar, j, (Object) wm3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((um3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            xh6 xh6Var = this.W;
            if (i < xh6Var.H0()) {
                xh6Var.g1(i, 0);
                return true;
            }
            if (i > xh6Var.L0()) {
                xh6Var.h1(i, 0, true);
                return true;
            }
        }
        return false;
    }

    public final void l(boolean z, float f) {
        if (this.g0 != f) {
            this.g0 = f;
            b();
            final byte b = 0;
            final byte b2 = 1;
            boolean z2 = f > this.F0;
            if (z2 != this.E0) {
                this.E0 = z2;
                AnimatorSet animatorSet = this.O0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    this.O0.cancel();
                    this.O0 = null;
                }
                if (!z) {
                    this.h0 = z2 ? 1.0f : 0.0f;
                    b();
                    an.e0(this.h, new wo0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                this.G0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: km3
                    public final /* synthetic */ xm3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        xm3 xm3Var = this.b;
                        switch (b4) {
                            case 0:
                                xm3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                xm3Var.b();
                                break;
                            case 1:
                                xm3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                xm3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                xm3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                xm3Var.invalidate();
                                break;
                        }
                    }
                });
                this.G0.setInterpolator(d93.h);
                float f2 = this.g0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.J0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: km3
                    public final /* synthetic */ xm3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        xm3 xm3Var = this.b;
                        switch (b4) {
                            case 0:
                                xm3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                xm3Var.b();
                                break;
                            case 1:
                                xm3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                xm3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                xm3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                xm3Var.invalidate();
                                break;
                        }
                    }
                });
                this.J0.setDuration(100L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.O0 = animatorSet2;
                animatorSet2.addListener(new a8((byte) 27, (Object) this, z2));
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.G0);
                arrayList.add(this.J0);
                if (this.E0) {
                    this.O0.setDuration(1000L);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                    this.H0 = ofFloat3;
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: km3
                        public final /* synthetic */ xm3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            xm3 xm3Var = this.b;
                            switch (b4) {
                                case 0:
                                    xm3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    xm3Var.b();
                                    break;
                                case 1:
                                    xm3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    xm3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    xm3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    xm3Var.invalidate();
                                    break;
                            }
                        }
                    });
                    OvershootInterpolator overshootInterpolator = new OvershootInterpolator(this.y0);
                    this.N0 = overshootInterpolator;
                    this.H0.setInterpolator(overshootInterpolator);
                    this.H0.setDuration(750L);
                    arrayList.add(this.H0);
                } else {
                    this.L0 = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                    this.L0.setInterpolator(new OvershootInterpolator(this.z0));
                    this.L0.setDuration(350L);
                    final byte b4 = 3;
                    this.L0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: km3
                        public final /* synthetic */ xm3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            xm3 xm3Var = this.b;
                            switch (b42) {
                                case 0:
                                    xm3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    xm3Var.b();
                                    break;
                                case 1:
                                    xm3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    xm3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    xm3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    xm3Var.invalidate();
                                    break;
                            }
                        }
                    });
                    arrayList.add(this.L0);
                }
                this.O0.playTogether(arrayList);
                this.O0.start();
            }
        }
    }

    public final boolean m() {
        long j = mfe.h(this.f).n;
        npb npbVar = this.s;
        if (npbVar.K(j)) {
            return true;
        }
        return npbVar.I() && npbVar.g.size() <= 3;
    }

    public final void n() {
        ns5 ns5Var = this.N;
        if (ns5Var == null) {
            ns5 ns5Var2 = new ns5(getContext(), 1);
            ns5Var2.i(f(ord.oj));
            ns5Var2.r(true);
            ns5Var2.O = Layout.Alignment.ALIGN_CENTER;
            ns5Var2.p(0.0f, 29.0f);
            this.N = ns5Var2;
            SpannableStringBuilder S2 = an.S2(qo6.N0("StoriesPremiumHint2").replace('\n', ' '), ord.pj, 0, new lm3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) S2.getSpans(0, S2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                S2.setSpan(new ice(an.o()), S2.getSpanStart(clickableSpanArr[0]), S2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            ns5 ns5Var3 = this.N;
            ns5Var3.h = ns5.a(S2, ns5Var3.getTextPaint());
            this.N.v(S2);
            this.N.setPadding(an.M(8.0f), an.M(24.0f), an.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, tzg.e(-1, e38.f2, 51));
            }
            ns5Var = this.N;
        }
        if (ns5Var != null) {
            if (ns5Var.c0) {
                oz0.H.a();
            }
            this.N.y();
        }
    }

    public final void o() {
        dd5 dd5Var = dqb.b;
        byte b = 0;
        if (dd5Var != null) {
            dd5Var.d(ord.v0(null, ord.Uk, false), ord.v0(null, ord.Vk, false), 0, 0);
        }
        dd5 dd5Var2 = dqb.c;
        if (dd5Var2 != null) {
            dd5Var2.d(ord.v0(null, ord.Wk, false), ord.v0(null, ord.Xk, false), 0, 0);
        }
        dd5[] dd5VarArr = dqb.a;
        dd5 dd5Var3 = dd5VarArr[0];
        if (dd5Var3 != null) {
            dd5Var3.d(ord.v0(null, ord.Sk, false), ord.v0(null, ord.Tk, false), 0, 0);
        }
        dd5 dd5Var4 = dd5VarArr[1];
        if (dd5Var4 != null) {
            dd5Var4.d(ord.v0(null, ord.Qk, false), ord.v0(null, ord.Rk, false), 0, 0);
        }
        if (dqb.d != null) {
            int v0 = ord.v0(null, ord.gk, false);
            int v02 = ord.v0(null, ord.k7, false);
            dqb.d.d(gr2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        c6 c6Var = this.b0;
        if (c6Var != null) {
            c6Var.c();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        an.e0(this.h, new mm3(textColor, b));
        an.e0(this.r, new wo0((byte) 9));
        try {
            nn nnVar = this.e0;
            if (nnVar != null) {
                nnVar.k(Integer.valueOf(f(ord.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        e38.f(this.f).b(this, e38.E5);
        mq4 mq4Var = this.P0;
        mq4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) mq4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.f).n(this, e38.E5);
        mq4 mq4Var = this.P0;
        mq4Var.a = false;
        ((AnimatorSet) mq4Var.d).cancel();
        ey0 ey0Var = this.v0;
        if (ey0Var != null) {
            ey0Var.a();
            this.v0 = null;
        }
        this.e0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a0.setTextSize(an.M((an.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.Q = an.M(70.0f);
        an.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.S == 2) {
            int M = an.M((this.H.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            qm3 qm3Var = this.r;
            int x = (int) qm3Var.getX();
            int y = (int) qm3Var.getY();
            int x2 = (int) (qm3Var.getX() + M);
            int y2 = (int) (qm3Var.getY() + qm3Var.getHeight());
            xd1 xd1Var = this.M;
            xd1Var.getClass();
            RectF rectF = an.P;
            rectF.set(x, y, x2, y2);
            xd1Var.i = false;
            xd1Var.c = 0;
            xd1Var.a(rectF);
            if (xd1Var.b(motionEvent)) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z3;
        if ((this.S == 1 || this.r0 != 0.0f) && !z2) {
            this.O = true;
            return;
        }
        ArrayList arrayList3 = this.w;
        arrayList3.clear();
        ArrayList arrayList4 = this.y;
        arrayList3.addAll(arrayList4);
        ArrayList arrayList5 = this.x;
        arrayList5.clear();
        ArrayList arrayList6 = this.H;
        arrayList5.addAll(arrayList6);
        arrayList4.clear();
        int i = this.b;
        int i2 = this.f;
        npb npbVar = this.s;
        if (i != 1) {
            arrayList4.add(new um3(mfe.h(i2).e()));
            arrayList = npbVar.g;
        } else {
            arrayList = npbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = dm3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != mfe.h(i2).e()) {
                arrayList4.add(new um3(n));
            }
        }
        int size = arrayList4.size();
        if (!npbVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(npbVar.C(i == 1), size));
        this.j0 = null;
        boolean H = npbVar.H();
        ip ipVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (npbVar.L(mfe.h(i2).e())) {
                String M0 = qo6.M0(2131743249, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        efe efeVar = new efe();
                        spannableStringBuilder.setSpan(efeVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        efeVar.a = ipVar;
                        efeVar.n = true;
                        this.m0 = spannableStringBuilder;
                    }
                    this.j0 = spannableStringBuilder;
                } else {
                    this.j0 = M0;
                }
            } else {
                this.j0 = this.w0 < ((float) an.M(50.0f)) ? null : qo6.M0(2131747935, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.j0 = this.w0 < ((float) an.M(50.0f)) ? null : qo6.G(max, "Stories", new Object[0]);
        }
        if (this.k0) {
            z3 = true;
        } else {
            z3 = true;
            ipVar.c(this.j0, z && !qo6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.j0) || this.k0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((um3) arrayList2.get(i4)).c != mfe.h(i2).n || m()) {
                arrayList6.add((um3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        qm3 qm3Var = this.h;
        qm3 qm3Var2 = this.r;
        if (!z) {
            qm3Var.setItemAnimator(null);
            qm3Var2.setItemAnimator(null);
        } else if (this.S == 2) {
            qm3Var2.setItemAnimator(this.d);
            qm3Var.setItemAnimator(null);
        } else {
            qm3Var.setItemAnimator(this.V);
            qm3Var2.setItemAnimator(null);
        }
        this.I.E(arrayList3, arrayList2);
        this.J.E(arrayList5, arrayList6);
        arrayList3.clear();
        invalidate();
    }

    public void setActionBar(a aVar) {
        this.u0 = aVar;
    }

    public void setClipTop(int i) {
        if (i < 0) {
            i = 0;
        }
        if (this.P != i) {
            this.P = i;
            invalidate();
        }
    }

    public void setMenuItemsOffset(float f) {
        this.w0 = f;
    }

    public void setOverscroll(float f) {
        this.r0 = f / an.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        ns5 ns5Var = this.N;
        if (ns5Var != null) {
            ns5Var.setTranslationY(f);
        }
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }
}
