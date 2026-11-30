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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class yg3 extends FrameLayout implements ap7, b94 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final ug3 F;
    public float F0;
    public final ug3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final bb1 J;
    public float J0;
    public jh5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final si4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final ic3 S;
    public final a66 T;
    public final hn U;
    public final c6 V;
    public final ImageView W;
    public final fm0 a;
    public final ImageView a0;
    public final int b;
    public final tl b0;
    public final Drawable c;
    public final ArrayList c0;
    public final tg3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final dk3 f0;
    public CharSequence g0;
    public final sg3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public wg3 l0;
    public boolean m0;
    public o49 n;
    public boolean n0;
    public float o0;
    public int p0;
    public xg3 q0;
    public final sg3 r;
    public a r0;
    public final s8b s;
    public pv0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final o03 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public yg3(Context context, dk3 dk3Var, int i, int i2) {
        super(context);
        this.a = new fm0(1, this, t43.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        ri3 ri3Var = (ri3) this;
        byte b = 0;
        ug3 ug3Var = new ug3(ri3Var, false);
        this.F = ug3Var;
        byte b2 = 1;
        ug3 ug3Var2 = new ug3(ri3Var, true);
        this.G = ug3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        bb1 bb1Var = new bb1(this);
        this.J = bb1Var;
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
        this.x0 = new o03((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        si4 si4Var = new si4(this);
        this.M0 = si4Var;
        this.b = i2;
        this.f = i;
        this.f0 = dk3Var;
        this.t0 = gl.M(68.0f);
        this.s = ce7.s1(i).O1();
        sg3 sg3Var = new sg3(ri3Var, context, b);
        this.h = sg3Var;
        sg3Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        sg3Var.setClipToPadding(false);
        sg3Var.setClipChildren(false);
        bb1Var.h = new pg3(ri3Var, b);
        jc jcVar = new jc(ri3Var, (byte) 27);
        bb1Var.l = true;
        bb1Var.j = jcVar;
        sg3Var.j(new cp2(ri3Var, (byte) 5));
        ic3 ic3Var = new ic3();
        this.S = ic3Var;
        ic3Var.C = false;
        ic3Var.n(150L);
        ic3Var.m = false;
        sg3Var.setItemAnimator(ic3Var);
        a66 a66Var = new a66(0, false);
        this.T = a66Var;
        sg3Var.setLayoutManager(a66Var);
        sg3Var.setOnItemClickListener(new u(ri3Var, (byte) 20));
        sg3Var.setOnItemLongClickListener(new qt2(ri3Var, (byte) 22));
        sg3Var.setAdapter(ug3Var);
        addView(sg3Var, que.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        hn hnVar = new hn(getContext(), true, true, false);
        this.U = hnVar;
        hnVar.setGravity(3);
        hnVar.setTextColor(getTextLogoColor());
        hnVar.setTypeface(gl.o());
        hnVar.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        hnVar.setTextSize(gl.M((gl.P1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        hnVar.setImportantForAccessibility(1);
        hnVar.setFocusableInTouchMode(true);
        addView(hnVar, que.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(sc6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, que.c(22.0f, 90));
        tl tlVar = new tl(gl.M(26.0f), null);
        this.b0 = tlVar;
        tlVar.a = true;
        tlVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(tlVar);
        addView(imageView2, que.c(40.0f, 40));
        c6 c6Var = new c6(ri3Var, context, si4Var);
        this.V = c6Var;
        addView(c6Var, que.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        sg3 sg3Var2 = new sg3(ri3Var, getContext(), b2);
        this.r = sg3Var2;
        getContext();
        sg3Var2.setLayoutManager(new a66(0, false));
        sg3Var2.i(new dr1(b2));
        tg3 tg3Var = new tg3();
        this.d = tg3Var;
        tg3Var.C = false;
        tg3Var.m = false;
        sg3Var2.setItemAnimator(tg3Var);
        sg3Var2.setAdapter(ug3Var2);
        sg3Var2.setClipChildren(false);
        addView(sg3Var2, que.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(pqb.A8) : f(pqb.P8);
    }

    private int getTextLogoColor() {
        return f(pqb.Xl);
    }

    public final void b() {
        this.O = 1.0f - gl.S1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
        d();
        float f = this.O;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.P != i) {
            this.P = i;
            if (i != 1 && this.L) {
                gl.d3(new ng3(this, b));
            }
            int i2 = this.P;
            sg3 sg3Var = this.r;
            sg3 sg3Var2 = this.h;
            if (i2 == 0) {
                gl.e0(sg3Var2, new bm0((byte) 7));
                sg3Var.setVisibility(4);
                sg3Var2.setVisibility(0);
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
                        if (((vg3) arrayList2.get(i4)).c != pdc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((vg3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    sg3Var.setVisibility(4);
                    sg3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    sg3Var.setVisibility(0);
                    sg3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    vf7 vf7Var = ce7.s1(i3).O1().K;
                    gl.r(vf7Var);
                    vf7Var.run();
                    pv0 pv0Var = this.s0;
                    if (pv0Var != null) {
                        pv0Var.a();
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
        a66 a66Var = this.T;
        int M02 = a66Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        s8b s8bVar = this.s;
        if (M02 > size || ((M0 = a66Var.M0() + 9) < arrayList.size() && s8bVar.D(0, ((vg3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!s8bVar.z) {
                    return;
                }
            } else if (!s8bVar.p) {
                return;
            }
            s8bVar.S(z);
        }
    }

    public final void d() {
        float a = bwe.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        hn hnVar = this.U;
        if (hnVar != null) {
            hnVar.setAlpha(f3);
            hnVar.setVisibility(f3 > 0.0f ? 0 : 8);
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

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.y5 && this.m0) {
            p(getVisibility() == 0, false);
            gl.d3(new ng3(this, (byte) 2));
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
        sg3 sg3Var;
        float f3;
        float f4;
        sg3 sg3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        sg3 sg3Var3;
        float M;
        float f8;
        float S1;
        float f9;
        float S12;
        int i2;
        float f10;
        float f11;
        float S13;
        float f12;
        float f13;
        int S;
        canvas.save();
        int i3 = this.M;
        if (i3 > 0) {
            canvas.clipRect(0, i3, getMeasuredWidth(), getMeasuredHeight());
        }
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - gl.M(4.0f);
        float f14 = 0.0f;
        float S14 = gl.S1(0.0f, measuredHeight, this.d0);
        sg3 sg3Var4 = this.h;
        sg3Var4.setTranslationY(S14);
        sg3 sg3Var5 = this.r;
        sg3Var5.setTranslationY(S14);
        sg3Var5.setTranslationX(this.t0);
        int i4 = 0;
        while (true) {
            arrayList = this.Q;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((xg3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.P;
        int i6 = -1;
        ArrayList arrayList2 = this.R;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < sg3Var4.getChildCount(); i7++) {
                xg3 xg3Var = (xg3) sg3Var4.getChildAt(i7);
                i = xg3Var.F == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.S(xg3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.P == 2 ? 0 : -1;
        }
        int i8 = this.P;
        if (i8 < 0 || i8 == 2) {
            f2 = S14;
            sg3Var = sg3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < sg3Var5.getChildCount(); i9++) {
                float x = ((xg3) sg3Var5.getChildAt(i9)).getX() + sg3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                a66 a66Var = this.T;
                i = a66Var.H0();
                if (i == -1) {
                    i = a66Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            sg3Var4.setAlpha(1.0f - Utilities.i(this.O / this.C0, 1.0f, 0.0f));
            this.p0 = -1;
            if (this.o0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < sg3Var4.getChildCount()) {
                    View childAt = sg3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (S = RecyclerView.S(childAt)) < 0 || (i10 != i6 && S >= i10)) {
                        f13 = S14;
                    } else {
                        f13 = S14;
                        if (((vg3) this.y.get(S)).c != pdc.h(this.f).n) {
                            this.q0 = (xg3) childAt;
                            i10 = S;
                        }
                    }
                    i11++;
                    S14 = f13;
                    i6 = -1;
                    f14 = 0.0f;
                }
                f2 = S14;
                this.p0 = i10;
            } else {
                f2 = S14;
                f3 = 2.0f;
            }
            float f16 = 0.0f;
            int i12 = 0;
            while (i12 < sg3Var4.getChildCount()) {
                xg3 xg3Var2 = (xg3) sg3Var4.getChildAt(i12);
                xg3Var2.setClipInParent(false);
                f9b f9bVar = xg3Var2.P;
                int S2 = RecyclerView.S(xg3Var2);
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
                        xg3Var2.d(f17, this.e0, this.o0, this.p0 != xg3Var2.b);
                        f9bVar.g = 0.0f;
                        RectF rectF = f9bVar.F;
                        f9bVar.h = 0.0f;
                        f9bVar.i = 0.0f;
                        f9bVar.j = 0.0f;
                        if (S2 > i || S2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            sg3Var3 = sg3Var4;
                            f9bVar.k = false;
                        } else {
                            xg3 xg3Var3 = (xg3) sg3Var4.getChildAt(i12 - 1);
                            if (xg3Var3 != null) {
                                f9b f9bVar2 = xg3Var3.P;
                                float M2 = gl.M(48.0f);
                                float M3 = gl.M(26.33f);
                                z3 = z2;
                                float S15 = (gl.S1(M2, M3, xg3Var3.K) + gl.M(8.0f)) / f3;
                                float S16 = (gl.S1(M2, M3, xg3Var2.K) + gl.M(8.0f)) / f3;
                                float x2 = xg3Var3.getX() + f9bVar2.F.centerX();
                                float y = xg3Var3.getY() + f9bVar2.F.centerY();
                                float x3 = xg3Var2.getX() + rectF.centerX();
                                float y2 = xg3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < S15 + S16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    sg3Var3 = sg3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    f9bVar2.g = degrees2 - f21;
                                    f9bVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    f9bVar.i = f22;
                                    f9bVar.j = abs;
                                } else {
                                    f7 = f17;
                                    sg3Var3 = sg3Var4;
                                    f9bVar2.g = 0.0f;
                                    f9bVar2.h = 0.0f;
                                    f9bVar.i = 0.0f;
                                    f9bVar.j = 0.0f;
                                }
                                f9bVar2.k = false;
                                f9bVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                sg3Var3 = sg3Var4;
                            }
                        }
                        M = gl.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (S2 > i) {
                            f8 = 0.0f;
                            S1 = 0.0f;
                        } else if (S2 == i + 1) {
                            S1 = gl.S1(gl.M(16.0f), 0.0f, this.O) + ((gl.M(16.0f) * f7) - gl.O(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            S1 = gl.S1(gl.M(32.0f), 0.0f, this.O) + (((gl.M(16.0f) * f7) + gl.M(16.0f)) - gl.O(0.5f));
                        }
                        float f24 = S1 + this.t0;
                        if (this.B0) {
                            if (this.o0 > f8) {
                                int i15 = xg3Var2.b;
                                int i16 = this.p0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                S12 = gl.S1(f24 - xg3Var2.getLeft(), f12, 1.0f - this.J0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            S12 = gl.S1(f24 - xg3Var2.getLeft(), f12, 1.0f - this.J0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            S12 = gl.S1(0.0f, f24 - xg3Var2.getLeft(), this.K0.getInterpolation(this.F0));
                        }
                        float a = bwe.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = S2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            S13 = gl.S1(f9, f2 - f5, t43.h.getInterpolation(this.O));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                S13 = gl.S1(f9, (f2 - f5) * 0.65f, t43.h.getInterpolation(this.O));
                            } else {
                                f11 = f9;
                                float f25 = (xg3Var2.b == this.p0 || this.o0 <= f9) ? 0.0f : (-M) / f3;
                                float S17 = gl.S1(i2 == 0 ? gl.S1(f25, f2 - f5, this.H0) : i2 == 1 ? gl.S1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                                if (this.O > 0.0f) {
                                    boolean z4 = S2 >= i && S2 <= i + 2;
                                    if (!z3) {
                                        xg3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        xg3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        xg3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    xg3Var2.a = z4;
                                    xg3Var2.d = S2 == i;
                                    xg3Var2.c = S2 >= (arrayList2.size() + i) + (-1);
                                    xg3Var2.setTranslationX(S12);
                                    xg3Var2.setTranslationY(S17);
                                    if (z4) {
                                        arrayList.add(xg3Var2);
                                    }
                                } else if (sg3Var3.getItemAnimator() == null || !sg3Var3.getItemAnimator().k()) {
                                    if (this.o0 > 0.0f) {
                                        int i17 = xg3Var2.b;
                                        int i18 = this.p0;
                                        if (i17 < i18) {
                                            xg3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            xg3Var2.setAlpha(f23);
                                        } else {
                                            xg3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        xg3Var2.setAlpha(1.0f);
                                    }
                                    xg3Var2.setTranslationX(S12);
                                    xg3Var2.setTranslationY(S17);
                                }
                                if (xg3Var2.a) {
                                    float M4 = (gl.M(70.0f) / f3) + (xg3Var2.getMeasuredWidth() / f3) + xg3Var2.getX() + sg3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        sg3Var4 = sg3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                sg3Var4 = sg3Var3;
                            }
                        }
                        f11 = S13;
                        if (xg3Var2.b == this.p0) {
                        }
                        float S172 = gl.S1(i2 == 0 ? gl.S1(f25, f2 - f5, this.H0) : i2 == 1 ? gl.S1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                        if (this.O > 0.0f) {
                        }
                        if (xg3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        sg3Var4 = sg3Var3;
                    }
                }
                d = 0.25d;
                if (S2 < i) {
                }
                xg3Var2.d(f17, this.e0, this.o0, this.p0 != xg3Var2.b);
                f9bVar.g = 0.0f;
                RectF rectF2 = f9bVar.F;
                f9bVar.h = 0.0f;
                f9bVar.i = 0.0f;
                f9bVar.j = 0.0f;
                if (S2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                sg3Var3 = sg3Var4;
                f9bVar.k = false;
                M = gl.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (S2 > i) {
                }
                float f242 = S1 + this.t0;
                if (this.B0) {
                }
                float a2 = bwe.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = S2 - i;
                if (i2 != 0) {
                }
                f11 = S13;
                if (xg3Var2.b == this.p0) {
                }
                float S1722 = gl.S1(i2 == 0 ? gl.S1(f25, f2 - f5, this.H0) : i2 == 1 ? gl.S1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a2);
                if (this.O > 0.0f) {
                }
                if (xg3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                sg3Var4 = sg3Var3;
            }
            f4 = f16;
            sg3Var = sg3Var4;
        }
        if (this.K != null) {
            float V1 = gl.V1(t43.g.getInterpolation(this.O), 29, 74);
            sg3Var2 = sg3Var;
            z = false;
            if (sg3Var.getChildCount() > 0) {
                V1 += sg3Var2.getChildAt(0).getLeft();
            }
            this.K.o(0.0f, V1);
        } else {
            sg3Var2 = sg3Var;
            z = false;
        }
        float min = Math.min(this.O, this.e0);
        float visibleItemsMeasuredWidthWithAlpha = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) - gl.M(6.0f);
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
            float totalVisibility = c6Var.getTotalVisibility() * (-gl.M(10.0f));
            hn hnVar = this.U;
            hnVar.setPivotX(0.0f);
            hnVar.setScaleX(gl.S1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            hnVar.setScaleY(gl.S1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            float M5 = f2 - ((gl.M(56.0f) - a.getCurrentActionBarHeight()) / f3);
            hnVar.setTranslationY((((gl.M(14.0f) + M5) - ((hnVar.getMeasuredHeight() - hnVar.getTextHeight()) / f3)) + gl.M(f)) - (c6Var.getTotalVisibility() * gl.M(6.0f)));
            int M6 = gl.M(72.0f);
            float f26 = this.O;
            float S18 = gl.S1(gl.M(48.0f), gl.M(26.33f), f26) / f3;
            float i19 = ks2.i(S18, f3, gl.S1((M6 / f3) - S18, 0.0f, f26), -M6) + gl.M(12.0f) + f4;
            hnVar.setTranslationX(i19);
            gn drawable = hnVar.getDrawable();
            drawable.O = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) + (i19 - gl.M(12.0f));
            drawable.invalidateSelf();
            float translationX = hnVar.getTranslationX() + gl.M(1.0f);
            ImageView imageView = this.W;
            imageView.setTranslationX(translationX);
            imageView.setTranslationY(gl.M(22.333f) + M5 + totalVisibility);
            float translationX2 = (hnVar.getTranslationX() - gl.O(3.33f)) + imageView.getMeasuredWidth();
            ImageView imageView2 = this.a0;
            imageView2.setTranslationX(translationX2);
            imageView2.setTranslationY(gl.M(11.333f) + M5 + totalVisibility);
            c6Var.setTranslationX(hnVar.getTranslationX());
            c6Var.setTranslationY(M5 + gl.M(31.333f));
        }
        super.dispatchDraw(canvas);
        int i20 = this.P;
        if (i20 >= 0 && i20 != 2) {
            Collections.sort(arrayList, this.x0);
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                xg3 xg3Var4 = (xg3) arrayList.get(i21);
                canvas2.save();
                canvas2.translate(xg3Var4.getX() + sg3Var2.getX(), xg3Var4.getY() + sg3Var2.getY());
                xg3Var4.draw(canvas2);
                canvas2.restore();
            }
        }
        if (z5) {
            float M7 = gl.M(16.0f);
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
            canvas.drawRect((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f, (getWidth() - visibleItemsMeasuredWidthWithAlpha) + gl.M(1.0f), getHeight(), this.A0);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    public final xg3 e(long j) {
        sg3 sg3Var = this.P == 2 ? this.r : this.h;
        for (int i = 0; i < sg3Var.getChildCount(); i++) {
            View childAt = sg3Var.getChildAt(i);
            if (childAt instanceof xg3) {
                xg3 xg3Var = (xg3) childAt;
                if (xg3Var.F == j) {
                    return xg3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        dk3 dk3Var = this.f0;
        return (dk3Var == null || dk3Var.getResourceProvider() == null) ? pqb.w0(null, i, false) : dk3Var.getThemedColor(i);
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

    public jh5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(pdc.h(this.f).n));
            this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, a9b.a(this.r), false);
        }
    }

    public final void i(xg3 xg3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.I0) != null && valueAnimator.isRunning()) || xg3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = xg3Var.G;
        s8b s8bVar = this.s;
        if (z2 && !s8bVar.I()) {
            if (ce7.s1(this.f).k5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (s8bVar.J(xg3Var.F) || s8bVar.L(xg3Var.F)) {
            TL_stories.PeerStories x = s8bVar.x(xg3Var.F);
            long j = xg3Var.F;
            pv0 pv0Var = this.s0;
            if (pv0Var != null) {
                pv0Var.a();
                this.s0 = null;
            }
            df2 df2Var = new df2((Object) this, (Object) xg3Var, j, (byte) 20);
            if (z) {
                df2Var.run();
                return;
            }
            pv0 n = i9b.n(x, df2Var);
            xg3Var.e = n;
            this.s0 = n;
            if (n != null) {
                s8bVar.g0(xg3Var.F, true);
            }
        }
    }

    public final void j(long j) {
        xg3 xg3Var;
        wx n;
        dk3 dk3Var = this.f0;
        int i = this.f;
        if (j == 0 && (n = ce7.s1(i).O1().n()) != null && n.a(i, 1)) {
            dk3Var.showDialog(new o56(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i2 = 0;
        while (true) {
            sg3 sg3Var = this.h;
            if (i2 >= sg3Var.getChildCount()) {
                xg3Var = null;
                break;
            }
            xg3Var = (xg3) sg3Var.getChildAt(i2);
            if (j != 0) {
                if (xg3Var.F == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (xg3Var.G) {
                break;
            } else {
                i2++;
            }
        }
        if (xg3Var == null) {
            return;
        }
        if (j == 0) {
            jeb.D(dk3Var.getParentActivity(), i).R(eeb.c(xg3Var));
            return;
        }
        kqb resourceProvider = dk3Var != null ? dk3Var.getResourceProvider() : null;
        hd hdVar = new hd(3, resourceProvider, getContext());
        hdVar.q(500L);
        ce7.s1(i).O1().j(j, new i7c((Object) this, (Object) hdVar, j, (Object) xg3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((vg3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            a66 a66Var = this.T;
            if (i < a66Var.H0()) {
                a66Var.g1(i, 0);
                return true;
            }
            if (i > a66Var.L0()) {
                a66Var.h1(i, 0, true);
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
                    gl.e0(this.h, new bm0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                this.D0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mg3
                    public final /* synthetic */ yg3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        yg3 yg3Var = this.b;
                        switch (b4) {
                            case 0:
                                yg3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yg3Var.b();
                                break;
                            case 1:
                                yg3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                yg3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                yg3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yg3Var.invalidate();
                                break;
                        }
                    }
                });
                this.D0.setInterpolator(t43.h);
                float f2 = this.d0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.G0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mg3
                    public final /* synthetic */ yg3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        yg3 yg3Var = this.b;
                        switch (b4) {
                            case 0:
                                yg3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yg3Var.b();
                                break;
                            case 1:
                                yg3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                yg3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                yg3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yg3Var.invalidate();
                                break;
                        }
                    }
                });
                this.G0.setDuration(100L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.L0 = animatorSet2;
                animatorSet2.addListener(new y7((byte) 28, (Object) this, z2));
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.D0);
                arrayList.add(this.G0);
                if (this.B0) {
                    this.L0.setDuration(1000L);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                    this.E0 = ofFloat3;
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mg3
                        public final /* synthetic */ yg3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            yg3 yg3Var = this.b;
                            switch (b4) {
                                case 0:
                                    yg3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yg3Var.b();
                                    break;
                                case 1:
                                    yg3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    yg3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    yg3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yg3Var.invalidate();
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
                    this.I0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mg3
                        public final /* synthetic */ yg3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            yg3 yg3Var = this.b;
                            switch (b42) {
                                case 0:
                                    yg3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yg3Var.b();
                                    break;
                                case 1:
                                    yg3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    yg3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    yg3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yg3Var.invalidate();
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
        long j = pdc.h(this.f).n;
        s8b s8bVar = this.s;
        if (s8bVar.K(j)) {
            return true;
        }
        return s8bVar.I() && s8bVar.g.size() <= 3;
    }

    public final void n() {
        jh5 jh5Var = this.K;
        if (jh5Var == null) {
            jh5 jh5Var2 = new jh5(getContext(), 1);
            jh5Var2.i(f(pqb.wj));
            jh5Var2.q(true);
            jh5Var2.L = Layout.Alignment.ALIGN_CENTER;
            jh5Var2.o(0.0f, 29.0f);
            this.K = jh5Var2;
            SpannableStringBuilder O2 = gl.O2(sc6.N0("StoriesPremiumHint2").replace('\n', ' '), pqb.xj, 0, new ng3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) O2.getSpans(0, O2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                O2.setSpan(new qac(gl.o()), O2.getSpanStart(clickableSpanArr[0]), O2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            jh5 jh5Var3 = this.K;
            jh5Var3.h = jh5.a(O2, jh5Var3.getTextPaint());
            this.K.u(O2);
            this.K.setPadding(gl.M(8.0f), gl.M(24.0f), gl.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, que.e(-1, ep7.f2, 51));
            }
            jh5Var = this.K;
        }
        if (jh5Var != null) {
            if (jh5Var.W) {
                yw0.E.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        l25 l25Var = i9b.b;
        byte b = 0;
        if (l25Var != null) {
            l25Var.d(pqb.w0(null, pqb.cl, false), pqb.w0(null, pqb.dl, false), 0, 0);
        }
        l25 l25Var2 = i9b.c;
        if (l25Var2 != null) {
            l25Var2.d(pqb.w0(null, pqb.el, false), pqb.w0(null, pqb.fl, false), 0, 0);
        }
        l25[] l25VarArr = i9b.a;
        l25 l25Var3 = l25VarArr[0];
        if (l25Var3 != null) {
            l25Var3.d(pqb.w0(null, pqb.al, false), pqb.w0(null, pqb.bl, false), 0, 0);
        }
        l25 l25Var4 = l25VarArr[1];
        if (l25Var4 != null) {
            l25Var4.d(pqb.w0(null, pqb.Yk, false), pqb.w0(null, pqb.Zk, false), 0, 0);
        }
        if (i9b.d != null) {
            int w0 = pqb.w0(null, pqb.ok, false);
            int w02 = pqb.w0(null, pqb.q7, false);
            i9b.d.d(en2.f(0.25f, w0, w02), w02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.b();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        gl.e0(this.h, new og3(textColor, b));
        gl.e0(this.r, new bm0((byte) 9));
        try {
            tl tlVar = this.b0;
            if (tlVar != null) {
                tlVar.k(Integer.valueOf(f(pqb.qi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        ep7.f(this.f).b(this, ep7.y5);
        si4 si4Var = this.M0;
        si4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) si4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.f).n(this, ep7.y5);
        si4 si4Var = this.M0;
        si4Var.a = false;
        ((AnimatorSet) si4Var.d).cancel();
        pv0 pv0Var = this.s0;
        if (pv0Var != null) {
            pv0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.U.setTextSize(gl.M((gl.P1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.N = gl.M(70.0f);
        gl.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int M = gl.M((this.E.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            sg3 sg3Var = this.r;
            int x = (int) sg3Var.getX();
            int y = (int) sg3Var.getY();
            int x2 = (int) (sg3Var.getX() + M);
            int y2 = (int) (sg3Var.getY() + sg3Var.getHeight());
            bb1 bb1Var = this.J;
            bb1Var.getClass();
            RectF rectF = gl.P;
            rectF.set(x, y, x2, y2);
            bb1Var.i = false;
            bb1Var.c = 0;
            bb1Var.a(rectF);
            if (bb1Var.b(motionEvent)) {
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
        s8b s8bVar = this.s;
        if (i != 1) {
            arrayList4.add(new vg3(pdc.h(i2).e()));
            arrayList = s8bVar.g;
        } else {
            arrayList = s8bVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = fg3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != pdc.h(i2).e()) {
                arrayList4.add(new vg3(n));
            }
        }
        int size = arrayList4.size();
        if (!s8bVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(s8bVar.C(i == 1), size));
        this.g0 = null;
        boolean H = s8bVar.H();
        hn hnVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (s8bVar.L(pdc.h(i2).e())) {
                String M0 = sc6.M0(2131743447, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        hdc hdcVar = new hdc();
                        spannableStringBuilder.setSpan(hdcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        hdcVar.a = hnVar;
                        hdcVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M0;
                }
            } else {
                this.g0 = this.t0 < ((float) gl.M(50.0f)) ? null : sc6.M0(2131748047, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.g0 = this.t0 < ((float) gl.M(50.0f)) ? null : sc6.G(max, "Stories", new Object[0]);
        }
        if (this.h0) {
            z3 = true;
        } else {
            z3 = true;
            hnVar.c(this.g0, z && !sc6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.g0) || this.h0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((vg3) arrayList2.get(i4)).c != pdc.h(i2).n || m()) {
                arrayList6.add((vg3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        sg3 sg3Var = this.h;
        sg3 sg3Var2 = this.r;
        if (!z) {
            sg3Var.setItemAnimator(null);
            sg3Var2.setItemAnimator(null);
        } else if (this.P == 2) {
            sg3Var2.setItemAnimator(this.d);
            sg3Var.setItemAnimator(null);
        } else {
            sg3Var.setItemAnimator(this.S);
            sg3Var2.setItemAnimator(null);
        }
        this.F.E(arrayList3, arrayList2);
        this.G.E(arrayList5, arrayList6);
        arrayList3.clear();
        invalidate();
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
        this.o0 = f / gl.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        jh5 jh5Var = this.K;
        if (jh5Var != null) {
            jh5Var.setTranslationY(f);
        }
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 1) {
            d();
        }
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
