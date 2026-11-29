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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class yh3 extends FrameLayout implements kp7, v94 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final uh3 F;
    public float F0;
    public final uh3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final bc1 J;
    public float J0;
    public ei5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final bj4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final hd3 S;
    public final v66 T;
    public final jo U;
    public final c6 V;
    public final ImageView W;
    public final fn0 a;
    public final ImageView a0;
    public final int b;
    public final um b0;
    public final Drawable c;
    public final ArrayList c0;
    public final th3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final bl3 f0;
    public CharSequence g0;
    public final sh3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public wh3 l0;
    public boolean m0;
    public v49 n;
    public boolean n0;
    public float o0;
    public int p0;
    public xh3 q0;
    public final sh3 r;
    public a r0;
    public final z8b s;
    public ow0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final k13 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public yh3(Context context, bl3 bl3Var, int i, int i2) {
        super(context);
        this.a = new fn0(1, this, r53.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        pj3 pj3Var = (pj3) this;
        byte b = 0;
        uh3 uh3Var = new uh3(pj3Var, false);
        this.F = uh3Var;
        byte b2 = 1;
        uh3 uh3Var2 = new uh3(pj3Var, true);
        this.G = uh3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        bc1 bc1Var = new bc1(this);
        this.J = bc1Var;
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
        this.x0 = new k13((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        bj4 bj4Var = new bj4(this);
        this.M0 = bj4Var;
        this.b = i2;
        this.f = i;
        this.f0 = bl3Var;
        this.t0 = hm.L(68.0f);
        this.s = ye7.t1(i).P1();
        sh3 sh3Var = new sh3(pj3Var, context, b);
        this.h = sh3Var;
        sh3Var.setPadding(hm.L(3.0f), 0, hm.L(3.0f), 0);
        sh3Var.setClipToPadding(false);
        sh3Var.setClipChildren(false);
        bc1Var.h = new ph3(pj3Var, b);
        kd kdVar = new kd(pj3Var, (byte) 27);
        bc1Var.l = true;
        bc1Var.j = kdVar;
        sh3Var.j(new wp2(pj3Var, (byte) 6));
        hd3 hd3Var = new hd3();
        this.S = hd3Var;
        hd3Var.C = false;
        hd3Var.n(150L);
        hd3Var.m = false;
        sh3Var.setItemAnimator(hd3Var);
        v66 v66Var = new v66(0, false);
        this.T = v66Var;
        sh3Var.setLayoutManager(v66Var);
        sh3Var.setOnItemClickListener(new u(pj3Var, (byte) 21));
        sh3Var.setOnItemLongClickListener(new uh2(pj3Var, (byte) 24));
        sh3Var.setAdapter(uh3Var);
        addView(sh3Var, dve.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        jo joVar = new jo(getContext(), true, true, false);
        this.U = joVar;
        joVar.setGravity(3);
        joVar.setTextColor(getTextLogoColor());
        joVar.setTypeface(hm.o());
        joVar.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        joVar.setTextSize(hm.L((hm.O1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        joVar.setImportantForAccessibility(1);
        joVar.setFocusableInTouchMode(true);
        addView(joVar, dve.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(nd6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, dve.c(22.0f, 90));
        um umVar = new um(hm.L(26.0f), null);
        this.b0 = umVar;
        umVar.a = true;
        umVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(umVar);
        addView(imageView2, dve.c(40.0f, 40));
        c6 c6Var = new c6(pj3Var, context, bj4Var);
        this.V = c6Var;
        addView(c6Var, dve.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.L(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        sh3 sh3Var2 = new sh3(pj3Var, getContext(), b2);
        this.r = sh3Var2;
        getContext();
        sh3Var2.setLayoutManager(new v66(0, false));
        sh3Var2.i(new bs1(b2));
        th3 th3Var = new th3();
        this.d = th3Var;
        th3Var.C = false;
        th3Var.m = false;
        sh3Var2.setItemAnimator(th3Var);
        sh3Var2.setAdapter(uh3Var2);
        sh3Var2.setClipChildren(false);
        addView(sh3Var2, dve.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(brb.A8) : f(brb.P8);
    }

    private int getTextLogoColor() {
        return f(brb.Xl);
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        this.O = 1.0f - hm.R1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
        d();
        float f = this.O;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.P != i) {
            this.P = i;
            if (i != 1 && this.L) {
                hm.c3(new nh3(this, b));
            }
            int i2 = this.P;
            sh3 sh3Var = this.r;
            sh3 sh3Var2 = this.h;
            if (i2 == 0) {
                hm.d0(sh3Var2, new bn0((byte) 7));
                sh3Var.setVisibility(4);
                sh3Var2.setVisibility(0);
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
                        if (((vh3) arrayList2.get(i4)).c != aec.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((vh3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    sh3Var.setVisibility(4);
                    sh3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    sh3Var.setVisibility(0);
                    sh3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    rg7 rg7Var = ye7.t1(i3).P1().K;
                    hm.r(rg7Var);
                    rg7Var.run();
                    ow0 ow0Var = this.s0;
                    if (ow0Var != null) {
                        ow0Var.a();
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
        v66 v66Var = this.T;
        int M02 = v66Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        z8b z8bVar = this.s;
        if (M02 > size || ((M0 = v66Var.M0() + 9) < arrayList.size() && z8bVar.D(0, ((vh3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!z8bVar.z) {
                    return;
                }
            } else if (!z8bVar.p) {
                return;
            }
            z8bVar.S(z);
        }
    }

    public final void d() {
        float a = owe.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        jo joVar = this.U;
        if (joVar != null) {
            joVar.setAlpha(f3);
            joVar.setVisibility(f3 > 0.0f ? 0 : 8);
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

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.y5 && this.m0) {
            p(getVisibility() == 0, false);
            hm.c3(new nh3(this, (byte) 2));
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
        sh3 sh3Var;
        float f3;
        float f4;
        sh3 sh3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        sh3 sh3Var3;
        float L;
        float f8;
        float R1;
        float f9;
        float R12;
        int i2;
        float f10;
        float f11;
        float R13;
        float f12;
        float f13;
        int S;
        canvas.save();
        int i3 = this.M;
        if (i3 > 0) {
            canvas.clipRect(0, i3, getMeasuredWidth(), getMeasuredHeight());
        }
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - hm.L(4.0f);
        float f14 = 0.0f;
        float R14 = hm.R1(0.0f, measuredHeight, this.d0);
        sh3 sh3Var4 = this.h;
        sh3Var4.setTranslationY(R14);
        sh3 sh3Var5 = this.r;
        sh3Var5.setTranslationY(R14);
        sh3Var5.setTranslationX(this.t0);
        int i4 = 0;
        while (true) {
            arrayList = this.Q;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((xh3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.P;
        int i6 = -1;
        ArrayList arrayList2 = this.R;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < sh3Var4.getChildCount(); i7++) {
                xh3 xh3Var = (xh3) sh3Var4.getChildAt(i7);
                i = xh3Var.F == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.S(xh3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.P == 2 ? 0 : -1;
        }
        int i8 = this.P;
        if (i8 < 0 || i8 == 2) {
            f2 = R14;
            sh3Var = sh3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < sh3Var5.getChildCount(); i9++) {
                float x = ((xh3) sh3Var5.getChildAt(i9)).getX() + sh3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                v66 v66Var = this.T;
                i = v66Var.H0();
                if (i == -1) {
                    i = v66Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            sh3Var4.setAlpha(1.0f - Utilities.i(this.O / this.C0, 1.0f, 0.0f));
            this.p0 = -1;
            if (this.o0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < sh3Var4.getChildCount()) {
                    View childAt = sh3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (S = RecyclerView.S(childAt)) < 0 || (i10 != i6 && S >= i10)) {
                        f13 = R14;
                    } else {
                        f13 = R14;
                        if (((vh3) this.y.get(S)).c != aec.h(this.f).n) {
                            this.q0 = (xh3) childAt;
                            i10 = S;
                        }
                    }
                    i11++;
                    R14 = f13;
                    i6 = -1;
                    f14 = 0.0f;
                }
                f2 = R14;
                this.p0 = i10;
            } else {
                f2 = R14;
                f3 = 2.0f;
            }
            float f16 = 0.0f;
            int i12 = 0;
            while (i12 < sh3Var4.getChildCount()) {
                xh3 xh3Var2 = (xh3) sh3Var4.getChildAt(i12);
                xh3Var2.setClipInParent(false);
                n9b n9bVar = xh3Var2.P;
                int S2 = RecyclerView.S(xh3Var2);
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
                        xh3Var2.d(f17, this.e0, this.o0, this.p0 != xh3Var2.b);
                        n9bVar.g = 0.0f;
                        RectF rectF = n9bVar.F;
                        n9bVar.h = 0.0f;
                        n9bVar.i = 0.0f;
                        n9bVar.j = 0.0f;
                        if (S2 > i || S2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            sh3Var3 = sh3Var4;
                            n9bVar.k = false;
                        } else {
                            xh3 xh3Var3 = (xh3) sh3Var4.getChildAt(i12 - 1);
                            if (xh3Var3 != null) {
                                n9b n9bVar2 = xh3Var3.P;
                                float L2 = hm.L(48.0f);
                                float L3 = hm.L(26.33f);
                                z3 = z2;
                                float R15 = (hm.R1(L2, L3, xh3Var3.K) + hm.L(8.0f)) / f3;
                                float R16 = (hm.R1(L2, L3, xh3Var2.K) + hm.L(8.0f)) / f3;
                                float x2 = xh3Var3.getX() + n9bVar2.F.centerX();
                                float y = xh3Var3.getY() + n9bVar2.F.centerY();
                                float x3 = xh3Var2.getX() + rectF.centerX();
                                float y2 = xh3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < R15 + R16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    sh3Var3 = sh3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    n9bVar2.g = degrees2 - f21;
                                    n9bVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    n9bVar.i = f22;
                                    n9bVar.j = abs;
                                } else {
                                    f7 = f17;
                                    sh3Var3 = sh3Var4;
                                    n9bVar2.g = 0.0f;
                                    n9bVar2.h = 0.0f;
                                    n9bVar.i = 0.0f;
                                    n9bVar.j = 0.0f;
                                }
                                n9bVar2.k = false;
                                n9bVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                sh3Var3 = sh3Var4;
                            }
                        }
                        L = hm.L(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (S2 > i) {
                            f8 = 0.0f;
                            R1 = 0.0f;
                        } else if (S2 == i + 1) {
                            R1 = hm.R1(hm.L(16.0f), 0.0f, this.O) + ((hm.L(16.0f) * f7) - hm.N(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            R1 = hm.R1(hm.L(32.0f), 0.0f, this.O) + (((hm.L(16.0f) * f7) + hm.L(16.0f)) - hm.N(0.5f));
                        }
                        float f24 = R1 + this.t0;
                        if (this.B0) {
                            if (this.o0 > f8) {
                                int i15 = xh3Var2.b;
                                int i16 = this.p0;
                                if (i15 < i16) {
                                    f12 = -L;
                                } else if (i15 > i16) {
                                    f12 = L;
                                }
                                R12 = hm.R1(f24 - xh3Var2.getLeft(), f12, 1.0f - this.J0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            R12 = hm.R1(f24 - xh3Var2.getLeft(), f12, 1.0f - this.J0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            R12 = hm.R1(0.0f, f24 - xh3Var2.getLeft(), this.K0.getInterpolation(this.F0));
                        }
                        float a = owe.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = S2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            R13 = hm.R1(f9, f2 - f5, r53.h.getInterpolation(this.O));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                R13 = hm.R1(f9, (f2 - f5) * 0.65f, r53.h.getInterpolation(this.O));
                            } else {
                                f11 = f9;
                                float f25 = (xh3Var2.b == this.p0 || this.o0 <= f9) ? 0.0f : (-L) / f3;
                                float R17 = hm.R1(i2 == 0 ? hm.R1(f25, f2 - f5, this.H0) : i2 == 1 ? hm.R1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                                if (this.O > 0.0f) {
                                    boolean z4 = S2 >= i && S2 <= i + 2;
                                    if (!z3) {
                                        xh3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        xh3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        xh3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    xh3Var2.a = z4;
                                    xh3Var2.d = S2 == i;
                                    xh3Var2.c = S2 >= (arrayList2.size() + i) + (-1);
                                    xh3Var2.setTranslationX(R12);
                                    xh3Var2.setTranslationY(R17);
                                    if (z4) {
                                        arrayList.add(xh3Var2);
                                    }
                                } else if (sh3Var3.getItemAnimator() == null || !sh3Var3.getItemAnimator().k()) {
                                    if (this.o0 > 0.0f) {
                                        int i17 = xh3Var2.b;
                                        int i18 = this.p0;
                                        if (i17 < i18) {
                                            xh3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            xh3Var2.setAlpha(f23);
                                        } else {
                                            xh3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        xh3Var2.setAlpha(1.0f);
                                    }
                                    xh3Var2.setTranslationX(R12);
                                    xh3Var2.setTranslationY(R17);
                                }
                                if (xh3Var2.a) {
                                    float L4 = (hm.L(70.0f) / f3) + (xh3Var2.getMeasuredWidth() / f3) + xh3Var2.getX() + sh3Var3.getX();
                                    if (f6 == 0.0f || L4 > f6) {
                                        f16 = L4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        sh3Var4 = sh3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                sh3Var4 = sh3Var3;
                            }
                        }
                        f11 = R13;
                        if (xh3Var2.b == this.p0) {
                        }
                        float R172 = hm.R1(i2 == 0 ? hm.R1(f25, f2 - f5, this.H0) : i2 == 1 ? hm.R1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                        if (this.O > 0.0f) {
                        }
                        if (xh3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        sh3Var4 = sh3Var3;
                    }
                }
                d = 0.25d;
                if (S2 < i) {
                }
                xh3Var2.d(f17, this.e0, this.o0, this.p0 != xh3Var2.b);
                n9bVar.g = 0.0f;
                RectF rectF2 = n9bVar.F;
                n9bVar.h = 0.0f;
                n9bVar.i = 0.0f;
                n9bVar.j = 0.0f;
                if (S2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                sh3Var3 = sh3Var4;
                n9bVar.k = false;
                L = hm.L(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (S2 > i) {
                }
                float f242 = R1 + this.t0;
                if (this.B0) {
                }
                float a2 = owe.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = S2 - i;
                if (i2 != 0) {
                }
                f11 = R13;
                if (xh3Var2.b == this.p0) {
                }
                float R1722 = hm.R1(i2 == 0 ? hm.R1(f25, f2 - f5, this.H0) : i2 == 1 ? hm.R1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a2);
                if (this.O > 0.0f) {
                }
                if (xh3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                sh3Var4 = sh3Var3;
            }
            f4 = f16;
            sh3Var = sh3Var4;
        }
        if (this.K != null) {
            float U1 = hm.U1(r53.g.getInterpolation(this.O), 29, 74);
            sh3Var2 = sh3Var;
            z = false;
            if (sh3Var.getChildCount() > 0) {
                U1 += sh3Var2.getChildAt(0).getLeft();
            }
            this.K.o(0.0f, U1);
        } else {
            sh3Var2 = sh3Var;
            z = false;
        }
        float min = Math.min(this.O, this.e0);
        float visibleItemsMeasuredWidthWithAlpha = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) - hm.L(6.0f);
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
            float totalVisibility = c6Var.getTotalVisibility() * (-hm.L(10.0f));
            jo joVar = this.U;
            joVar.setPivotX(0.0f);
            joVar.setScaleX(hm.R1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            joVar.setScaleY(hm.R1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            float L5 = f2 - ((hm.L(56.0f) - a.getCurrentActionBarHeight()) / f3);
            joVar.setTranslationY((((hm.L(14.0f) + L5) - ((joVar.getMeasuredHeight() - joVar.getTextHeight()) / f3)) + hm.L(f)) - (c6Var.getTotalVisibility() * hm.L(6.0f)));
            int L6 = hm.L(72.0f);
            float f26 = this.O;
            float R18 = hm.R1(hm.L(48.0f), hm.L(26.33f), f26) / f3;
            float i19 = ht2.i(R18, f3, hm.R1((L6 / f3) - R18, 0.0f, f26), -L6) + hm.L(12.0f) + f4;
            joVar.setTranslationX(i19);
            io drawable = joVar.getDrawable();
            drawable.O = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) + (i19 - hm.L(12.0f));
            drawable.invalidateSelf();
            float translationX = joVar.getTranslationX() + hm.L(1.0f);
            ImageView imageView = this.W;
            imageView.setTranslationX(translationX);
            imageView.setTranslationY(hm.L(22.333f) + L5 + totalVisibility);
            float translationX2 = (joVar.getTranslationX() - hm.N(3.33f)) + imageView.getMeasuredWidth();
            ImageView imageView2 = this.a0;
            imageView2.setTranslationX(translationX2);
            imageView2.setTranslationY(hm.L(11.333f) + L5 + totalVisibility);
            c6Var.setTranslationX(joVar.getTranslationX());
            c6Var.setTranslationY(L5 + hm.L(31.333f));
        }
        super.dispatchDraw(canvas);
        int i20 = this.P;
        if (i20 >= 0 && i20 != 2) {
            Collections.sort(arrayList, this.x0);
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                xh3 xh3Var4 = (xh3) arrayList.get(i21);
                canvas2.save();
                canvas2.translate(xh3Var4.getX() + sh3Var2.getX(), xh3Var4.getY() + sh3Var2.getY());
                xh3Var4.draw(canvas2);
                canvas2.restore();
            }
        }
        if (z5) {
            float L7 = hm.L(16.0f);
            if (this.y0 == null) {
                this.y0 = new LinearGradient(0.0f, 0.0f, L7, 0.0f, new int[]{16711680, -65536}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.z0 = new Matrix();
                Paint paint = new Paint(1);
                this.A0 = paint;
                paint.setShader(this.y0);
                this.A0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            this.z0.reset();
            this.z0.postTranslate((getWidth() - visibleItemsMeasuredWidthWithAlpha) - L7, 0.0f);
            this.y0.setLocalMatrix(this.z0);
            canvas.drawRect((getWidth() - visibleItemsMeasuredWidthWithAlpha) - L7, 0.0f, (getWidth() - visibleItemsMeasuredWidthWithAlpha) + hm.L(1.0f), getHeight(), this.A0);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    public final xh3 e(long j) {
        sh3 sh3Var = this.P == 2 ? this.r : this.h;
        for (int i = 0; i < sh3Var.getChildCount(); i++) {
            View childAt = sh3Var.getChildAt(i);
            if (childAt instanceof xh3) {
                xh3 xh3Var = (xh3) childAt;
                if (xh3Var.F == j) {
                    return xh3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        bl3 bl3Var = this.f0;
        return (bl3Var == null || bl3Var.getResourceProvider() == null) ? brb.w0(null, i, false) : bl3Var.getThemedColor(i);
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

    public ei5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(aec.h(this.f).n));
            this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, i9b.a(this.r), false);
        }
    }

    public final void i(xh3 xh3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.I0) != null && valueAnimator.isRunning()) || xh3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = xh3Var.G;
        z8b z8bVar = this.s;
        if (z2 && !z8bVar.I()) {
            if (ye7.t1(this.f).l5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (z8bVar.J(xh3Var.F) || z8bVar.L(xh3Var.F)) {
            TL_stories.PeerStories x = z8bVar.x(xh3Var.F);
            long j = xh3Var.F;
            ow0 ow0Var = this.s0;
            if (ow0Var != null) {
                ow0Var.a();
                this.s0 = null;
            }
            ag2 ag2Var = new ag2((Object) this, (Object) xh3Var, j, (byte) 20);
            if (z) {
                ag2Var.run();
                return;
            }
            ow0 n = q9b.n(x, ag2Var);
            xh3Var.e = n;
            this.s0 = n;
            if (n != null) {
                z8bVar.g0(xh3Var.F, true);
            }
        }
    }

    public final void j(long j) {
        xh3 xh3Var;
        xy n;
        bl3 bl3Var = this.f0;
        int i = this.f;
        if (j == 0 && (n = ye7.t1(i).P1().n()) != null && n.a(i, 1)) {
            bl3Var.showDialog(new j66(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i2 = 0;
        while (true) {
            sh3 sh3Var = this.h;
            if (i2 >= sh3Var.getChildCount()) {
                xh3Var = null;
                break;
            }
            xh3Var = (xh3) sh3Var.getChildAt(i2);
            if (j != 0) {
                if (xh3Var.F == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (xh3Var.G) {
                break;
            } else {
                i2++;
            }
        }
        if (xh3Var == null) {
            return;
        }
        if (j == 0) {
            seb.D(bl3Var.getParentActivity(), i).R(neb.c(xh3Var));
            return;
        }
        wqb resourceProvider = bl3Var != null ? bl3Var.getResourceProvider() : null;
        ie ieVar = new ie(3, resourceProvider, getContext());
        ieVar.q(500L);
        ye7.t1(i).P1().j(j, new s7c((Object) this, (Object) ieVar, j, (Object) xh3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((vh3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            v66 v66Var = this.T;
            if (i < v66Var.H0()) {
                v66Var.g1(i, 0);
                return true;
            }
            if (i > v66Var.L0()) {
                v66Var.h1(i, 0, true);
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
                    hm.d0(this.h, new bn0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                this.D0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mh3
                    public final /* synthetic */ yh3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        yh3 yh3Var = this.b;
                        switch (b4) {
                            case 0:
                                yh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yh3Var.b();
                                break;
                            case 1:
                                yh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                yh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                yh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yh3Var.invalidate();
                                break;
                        }
                    }
                });
                this.D0.setInterpolator(r53.h);
                float f2 = this.d0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.G0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mh3
                    public final /* synthetic */ yh3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        yh3 yh3Var = this.b;
                        switch (b4) {
                            case 0:
                                yh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yh3Var.b();
                                break;
                            case 1:
                                yh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                yh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                yh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yh3Var.invalidate();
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
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mh3
                        public final /* synthetic */ yh3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            yh3 yh3Var = this.b;
                            switch (b4) {
                                case 0:
                                    yh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yh3Var.b();
                                    break;
                                case 1:
                                    yh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    yh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    yh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yh3Var.invalidate();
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
                    this.I0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mh3
                        public final /* synthetic */ yh3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            yh3 yh3Var = this.b;
                            switch (b42) {
                                case 0:
                                    yh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yh3Var.b();
                                    break;
                                case 1:
                                    yh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    yh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    yh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yh3Var.invalidate();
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
        long j = aec.h(this.f).n;
        z8b z8bVar = this.s;
        if (z8bVar.K(j)) {
            return true;
        }
        return z8bVar.I() && z8bVar.g.size() <= 3;
    }

    public final void n() {
        ei5 ei5Var = this.K;
        if (ei5Var == null) {
            ei5 ei5Var2 = new ei5(getContext(), 1);
            ei5Var2.i(f(brb.wj));
            ei5Var2.q(true);
            ei5Var2.L = Layout.Alignment.ALIGN_CENTER;
            ei5Var2.o(0.0f, 29.0f);
            this.K = ei5Var2;
            SpannableStringBuilder N2 = hm.N2(nd6.N0("StoriesPremiumHint2").replace('\n', ' '), brb.xj, 0, new nh3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) N2.getSpans(0, N2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                N2.setSpan(new bbc(hm.o()), N2.getSpanStart(clickableSpanArr[0]), N2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            ei5 ei5Var3 = this.K;
            ei5Var3.h = ei5.a(N2, ei5Var3.getTextPaint());
            this.K.u(N2);
            this.K.setPadding(hm.L(8.0f), hm.L(24.0f), hm.L(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, dve.e(-1, op7.f2, 51));
            }
            ei5Var = this.K;
        }
        if (ei5Var != null) {
            if (ei5Var.W) {
                xx0.E.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        g35 g35Var = q9b.b;
        byte b = 0;
        if (g35Var != null) {
            g35Var.d(brb.w0(null, brb.cl, false), brb.w0(null, brb.dl, false), 0, 0);
        }
        g35 g35Var2 = q9b.c;
        if (g35Var2 != null) {
            g35Var2.d(brb.w0(null, brb.el, false), brb.w0(null, brb.fl, false), 0, 0);
        }
        g35[] g35VarArr = q9b.a;
        g35 g35Var3 = g35VarArr[0];
        if (g35Var3 != null) {
            g35Var3.d(brb.w0(null, brb.al, false), brb.w0(null, brb.bl, false), 0, 0);
        }
        g35 g35Var4 = g35VarArr[1];
        if (g35Var4 != null) {
            g35Var4.d(brb.w0(null, brb.Yk, false), brb.w0(null, brb.Zk, false), 0, 0);
        }
        if (q9b.d != null) {
            int w0 = brb.w0(null, brb.ok, false);
            int w02 = brb.w0(null, brb.q7, false);
            q9b.d.d(co2.f(0.25f, w0, w02), w02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.b();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        hm.d0(this.h, new oh3(textColor, b));
        hm.d0(this.r, new bn0((byte) 9));
        try {
            um umVar = this.b0;
            if (umVar != null) {
                umVar.k(Integer.valueOf(f(brb.qi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        op7.f(this.f).b(this, op7.y5);
        bj4 bj4Var = this.M0;
        bj4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) bj4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.f).n(this, op7.y5);
        bj4 bj4Var = this.M0;
        bj4Var.a = false;
        ((AnimatorSet) bj4Var.d).cancel();
        ow0 ow0Var = this.s0;
        if (ow0Var != null) {
            ow0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.U.setTextSize(hm.L((hm.O1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.N = hm.L(70.0f);
        hm.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int L = hm.L((this.E.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            sh3 sh3Var = this.r;
            int x = (int) sh3Var.getX();
            int y = (int) sh3Var.getY();
            int x2 = (int) (sh3Var.getX() + L);
            int y2 = (int) (sh3Var.getY() + sh3Var.getHeight());
            bc1 bc1Var = this.J;
            bc1Var.getClass();
            RectF rectF = hm.P;
            rectF.set(x, y, x2, y2);
            bc1Var.i = false;
            bc1Var.c = 0;
            bc1Var.a(rectF);
            if (bc1Var.b(motionEvent)) {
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
        z8b z8bVar = this.s;
        if (i != 1) {
            arrayList4.add(new vh3(aec.h(i2).e()));
            arrayList = z8bVar.g;
        } else {
            arrayList = z8bVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = fh3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != aec.h(i2).e()) {
                arrayList4.add(new vh3(n));
            }
        }
        int size = arrayList4.size();
        if (!z8bVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(z8bVar.C(i == 1), size));
        this.g0 = null;
        boolean H = z8bVar.H();
        jo joVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (z8bVar.L(aec.h(i2).e())) {
                String M0 = nd6.M0(2131743423, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        sdc sdcVar = new sdc();
                        spannableStringBuilder.setSpan(sdcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        sdcVar.a = joVar;
                        sdcVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M0;
                }
            } else {
                this.g0 = this.t0 < ((float) hm.L(50.0f)) ? null : nd6.M0(2131748023, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.g0 = this.t0 < ((float) hm.L(50.0f)) ? null : nd6.G(max, "Stories", new Object[0]);
        }
        if (this.h0) {
            z3 = true;
        } else {
            z3 = true;
            joVar.c(this.g0, z && !nd6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.g0) || this.h0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((vh3) arrayList2.get(i4)).c != aec.h(i2).n || m()) {
                arrayList6.add((vh3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        sh3 sh3Var = this.h;
        sh3 sh3Var2 = this.r;
        if (!z) {
            sh3Var.setItemAnimator(null);
            sh3Var2.setItemAnimator(null);
        } else if (this.P == 2) {
            sh3Var2.setItemAnimator(this.d);
            sh3Var.setItemAnimator(null);
        } else {
            sh3Var.setItemAnimator(this.S);
            sh3Var2.setItemAnimator(null);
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
        this.o0 = f / hm.L(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        ei5 ei5Var = this.K;
        if (ei5Var != null) {
            ei5Var.setTranslationY(f);
        }
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
