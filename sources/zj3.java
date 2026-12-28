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
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class zj3 extends FrameLayout implements uv7, kc4 {
    public final a23 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final vj3 I;
    public float I0;
    public final vj3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final pc1 M;
    public float M0;
    public ym5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final sm4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final qe3 V;
    public final tb6 W;
    public final fo0 a;
    public final vo a0;
    public final int b;
    public final b6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final uj3 d;
    public final ImageView d0;
    public int e;
    public final an e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final sj3 h;
    public float h0;
    public final zm3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public ua9 n;
    public ValueAnimator n0;
    public xj3 o0;
    public boolean p0;
    public boolean q0;
    public final sj3 r;
    public float r0;
    public final deb s;
    public int s0;
    public yj3 t0;
    public a u0;
    public ex0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public zj3(Context context, zm3 zm3Var, int i, int i2) {
        super(context);
        this.a = new fo0(1, this, h63.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        ql3 ql3Var = (ql3) this;
        byte b = 0;
        vj3 vj3Var = new vj3(ql3Var, false);
        this.I = vj3Var;
        byte b2 = 1;
        vj3 vj3Var2 = new vj3(ql3Var, true);
        this.J = vj3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        pc1 pc1Var = new pc1(this);
        this.M = pc1Var;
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
        this.A0 = new a23((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        sm4 sm4Var = new sm4(this);
        this.P0 = sm4Var;
        this.b = i2;
        this.f = i;
        this.i0 = zm3Var;
        this.w0 = nm.M(68.0f);
        this.s = gj7.w1(i).S1();
        sj3 sj3Var = new sj3(ql3Var, context, b);
        this.h = sj3Var;
        sj3Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        sj3Var.setClipToPadding(false);
        sj3Var.setClipChildren(false);
        pc1Var.h = new pj3(ql3Var, b);
        sd sdVar = new sd(ql3Var, (byte) 26);
        pc1Var.l = true;
        pc1Var.j = sdVar;
        sj3Var.l(new eq2(ql3Var, (byte) 7));
        qe3 qe3Var = new qe3();
        this.V = qe3Var;
        qe3Var.C = false;
        qe3Var.n(150L);
        qe3Var.m = false;
        sj3Var.setItemAnimator(qe3Var);
        tb6 tb6Var = new tb6(0, false);
        this.W = tb6Var;
        sj3Var.setLayoutManager(tb6Var);
        sj3Var.setOnItemClickListener(new t(ql3Var, (byte) 21));
        sj3Var.setOnItemLongClickListener(new zn2(ql3Var, (byte) 23));
        sj3Var.setAdapter(vj3Var);
        addView(sj3Var, nqh.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        vo voVar = new vo(getContext(), true, true, false);
        this.a0 = voVar;
        voVar.setGravity(3);
        voVar.setTextColor(getTextLogoColor());
        voVar.setTypeface(nm.o());
        voVar.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        voVar.setTextSize(nm.M((nm.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        voVar.setImportantForAccessibility(1);
        voVar.setFocusableInTouchMode(true);
        addView(voVar, nqh.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(ki6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, nqh.c(22.0f, 90));
        an anVar = new an(nm.M(26.0f), null);
        this.e0 = anVar;
        anVar.a = true;
        anVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(anVar);
        addView(imageView2, nqh.c(40.0f, 40));
        b6 b6Var = new b6(ql3Var, context, sm4Var);
        this.b0 = b6Var;
        addView(b6Var, nqh.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        sj3 sj3Var2 = new sj3(ql3Var, getContext(), b2);
        this.r = sj3Var2;
        getContext();
        sj3Var2.setLayoutManager(new tb6(0, false));
        sj3Var2.i(new tj3(b));
        uj3 uj3Var = new uj3();
        this.d = uj3Var;
        uj3Var.C = false;
        uj3Var.m = false;
        sj3Var2.setItemAnimator(uj3Var);
        sj3Var2.setAdapter(vj3Var2);
        sj3Var2.setClipChildren(false);
        addView(sj3Var2, nqh.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(aje.u8) : f(aje.J8);
    }

    private int getTextLogoColor() {
        return f(aje.Pl);
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        this.R = 1.0f - nm.V1(1.0f - this.g0, 1.0f, 1.0f - this.h0);
        d();
        float f = this.R;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.S != i) {
            this.S = i;
            if (i != 1 && this.O) {
                nm.h3(new nj3(this, b));
            }
            int i2 = this.S;
            sj3 sj3Var = this.r;
            sj3 sj3Var2 = this.h;
            if (i2 == 0) {
                nm.e0(sj3Var2, new ao0((byte) 7));
                sj3Var.setVisibility(4);
                sj3Var2.setVisibility(0);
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
                        if (((wj3) arrayList2.get(i4)).c != b6f.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((wj3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    sj3Var.setVisibility(4);
                    sj3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    sj3Var.setVisibility(0);
                    sj3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    sk7 sk7Var = gj7.w1(i3).S1().K;
                    nm.r(sk7Var);
                    sk7Var.run();
                    ex0 ex0Var = this.v0;
                    if (ex0Var != null) {
                        ex0Var.a();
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
        tb6 tb6Var = this.W;
        int M02 = tb6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        deb debVar = this.s;
        if (M02 > size || ((M0 = tb6Var.M0() + 9) < arrayList.size() && debVar.D(0, ((wj3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!debVar.z) {
                    return;
                }
            } else if (!debVar.p) {
                return;
            }
            debVar.S(z);
        }
    }

    public final void d() {
        float a = trh.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        vo voVar = this.a0;
        if (voVar != null) {
            voVar.setAlpha(f3);
            voVar.setVisibility(f3 > 0.0f ? 0 : 8);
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
        b6 b6Var = this.b0;
        if (b6Var != null) {
            b6Var.setAlpha(a);
            b6Var.setVisibility(a > 0.0f ? 0 : 8);
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.E5 && this.p0) {
            p(getVisibility() == 0, false);
            nm.h3(new nj3(this, (byte) 2));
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
        sj3 sj3Var;
        float f3;
        float f4;
        sj3 sj3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        sj3 sj3Var3;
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
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - nm.M(4.0f);
        float f14 = 0.0f;
        float V14 = nm.V1(0.0f, measuredHeight, this.g0);
        sj3 sj3Var4 = this.h;
        sj3Var4.setTranslationY(V14);
        sj3 sj3Var5 = this.r;
        sj3Var5.setTranslationY(V14);
        sj3Var5.setTranslationX(this.w0);
        int i4 = 0;
        while (true) {
            arrayList = this.T;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((yj3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.S;
        int i6 = -1;
        ArrayList arrayList2 = this.U;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < sj3Var4.getChildCount(); i7++) {
                yj3 yj3Var = (yj3) sj3Var4.getChildAt(i7);
                i = yj3Var.I == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.U(yj3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.S == 2 ? 0 : -1;
        }
        int i8 = this.S;
        if (i8 < 0 || i8 == 2) {
            f2 = V14;
            sj3Var = sj3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < sj3Var5.getChildCount(); i9++) {
                float x = ((yj3) sj3Var5.getChildAt(i9)).getX() + sj3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                tb6 tb6Var = this.W;
                i = tb6Var.H0();
                if (i == -1) {
                    i = tb6Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            sj3Var4.setAlpha(1.0f - Utilities.i(this.R / this.F0, 1.0f, 0.0f));
            this.s0 = -1;
            if (this.r0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < sj3Var4.getChildCount()) {
                    View childAt = sj3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (U = RecyclerView.U(childAt)) < 0 || (i10 != i6 && U >= i10)) {
                        f13 = V14;
                    } else {
                        f13 = V14;
                        if (((wj3) this.y.get(U)).c != b6f.h(this.f).n) {
                            this.t0 = (yj3) childAt;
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
            while (i12 < sj3Var4.getChildCount()) {
                yj3 yj3Var2 = (yj3) sj3Var4.getChildAt(i12);
                yj3Var2.setClipInParent(false);
                qeb qebVar = yj3Var2.S;
                int U2 = RecyclerView.U(yj3Var2);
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
                        yj3Var2.d(f17, this.h0, this.r0, this.s0 != yj3Var2.b);
                        qebVar.g = 0.0f;
                        RectF rectF = qebVar.F;
                        qebVar.h = 0.0f;
                        qebVar.i = 0.0f;
                        qebVar.j = 0.0f;
                        if (U2 > i || U2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            sj3Var3 = sj3Var4;
                            qebVar.k = false;
                        } else {
                            yj3 yj3Var3 = (yj3) sj3Var4.getChildAt(i12 - 1);
                            if (yj3Var3 != null) {
                                qeb qebVar2 = yj3Var3.S;
                                float M2 = nm.M(48.0f);
                                float M3 = nm.M(26.33f);
                                z3 = z2;
                                float V15 = (nm.V1(M2, M3, yj3Var3.N) + nm.M(8.0f)) / f3;
                                float V16 = (nm.V1(M2, M3, yj3Var2.N) + nm.M(8.0f)) / f3;
                                float x2 = yj3Var3.getX() + qebVar2.F.centerX();
                                float y = yj3Var3.getY() + qebVar2.F.centerY();
                                float x3 = yj3Var2.getX() + rectF.centerX();
                                float y2 = yj3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < V15 + V16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    sj3Var3 = sj3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    qebVar2.g = degrees2 - f21;
                                    qebVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    qebVar.i = f22;
                                    qebVar.j = abs;
                                } else {
                                    f7 = f17;
                                    sj3Var3 = sj3Var4;
                                    qebVar2.g = 0.0f;
                                    qebVar2.h = 0.0f;
                                    qebVar.i = 0.0f;
                                    qebVar.j = 0.0f;
                                }
                                qebVar2.k = false;
                                qebVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                sj3Var3 = sj3Var4;
                            }
                        }
                        M = nm.M(16.0f) * Utilities.i((this.r0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (U2 > i) {
                            f8 = 0.0f;
                            V1 = 0.0f;
                        } else if (U2 == i + 1) {
                            V1 = nm.V1(nm.M(16.0f), 0.0f, this.R) + ((nm.M(16.0f) * f7) - nm.O(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            V1 = nm.V1(nm.M(32.0f), 0.0f, this.R) + (((nm.M(16.0f) * f7) + nm.M(16.0f)) - nm.O(0.5f));
                        }
                        float f24 = V1 + this.w0;
                        if (this.E0) {
                            if (this.r0 > f8) {
                                int i15 = yj3Var2.b;
                                int i16 = this.s0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                V12 = nm.V1(f24 - yj3Var2.getLeft(), f12, 1.0f - this.M0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            V12 = nm.V1(f24 - yj3Var2.getLeft(), f12, 1.0f - this.M0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            V12 = nm.V1(0.0f, f24 - yj3Var2.getLeft(), this.N0.getInterpolation(this.I0));
                        }
                        float a = trh.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = U2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            V13 = nm.V1(f9, f2 - f5, h63.h.getInterpolation(this.R));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                V13 = nm.V1(f9, (f2 - f5) * 0.65f, h63.h.getInterpolation(this.R));
                            } else {
                                f11 = f9;
                                float f25 = (yj3Var2.b == this.s0 || this.r0 <= f9) ? 0.0f : (-M) / f3;
                                float V17 = nm.V1(i2 == 0 ? nm.V1(f25, f2 - f5, this.K0) : i2 == 1 ? nm.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                                if (this.R > 0.0f) {
                                    boolean z4 = U2 >= i && U2 <= i + 2;
                                    if (!z3) {
                                        yj3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        yj3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        yj3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    yj3Var2.a = z4;
                                    yj3Var2.d = U2 == i;
                                    yj3Var2.c = U2 >= (arrayList2.size() + i) + (-1);
                                    yj3Var2.setTranslationX(V12);
                                    yj3Var2.setTranslationY(V17);
                                    if (z4) {
                                        arrayList.add(yj3Var2);
                                    }
                                } else if (sj3Var3.getItemAnimator() == null || !sj3Var3.getItemAnimator().k()) {
                                    if (this.r0 > 0.0f) {
                                        int i17 = yj3Var2.b;
                                        int i18 = this.s0;
                                        if (i17 < i18) {
                                            yj3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            yj3Var2.setAlpha(f23);
                                        } else {
                                            yj3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        yj3Var2.setAlpha(1.0f);
                                    }
                                    yj3Var2.setTranslationX(V12);
                                    yj3Var2.setTranslationY(V17);
                                }
                                if (yj3Var2.a) {
                                    float M4 = (nm.M(70.0f) / f3) + (yj3Var2.getMeasuredWidth() / f3) + yj3Var2.getX() + sj3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        sj3Var4 = sj3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                sj3Var4 = sj3Var3;
                            }
                        }
                        f11 = V13;
                        if (yj3Var2.b == this.s0) {
                        }
                        float V172 = nm.V1(i2 == 0 ? nm.V1(f25, f2 - f5, this.K0) : i2 == 1 ? nm.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                        if (this.R > 0.0f) {
                        }
                        if (yj3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        sj3Var4 = sj3Var3;
                    }
                }
                d = 0.25d;
                if (U2 < i) {
                }
                yj3Var2.d(f17, this.h0, this.r0, this.s0 != yj3Var2.b);
                qebVar.g = 0.0f;
                RectF rectF2 = qebVar.F;
                qebVar.h = 0.0f;
                qebVar.i = 0.0f;
                qebVar.j = 0.0f;
                if (U2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                sj3Var3 = sj3Var4;
                qebVar.k = false;
                M = nm.M(16.0f) * Utilities.i((this.r0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (U2 > i) {
                }
                float f242 = V1 + this.w0;
                if (this.E0) {
                }
                float a2 = trh.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = U2 - i;
                if (i2 != 0) {
                }
                f11 = V13;
                if (yj3Var2.b == this.s0) {
                }
                float V1722 = nm.V1(i2 == 0 ? nm.V1(f25, f2 - f5, this.K0) : i2 == 1 ? nm.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a2);
                if (this.R > 0.0f) {
                }
                if (yj3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                sj3Var4 = sj3Var3;
            }
            f4 = f16;
            sj3Var = sj3Var4;
        }
        if (this.N != null) {
            float Y1 = nm.Y1(h63.g.getInterpolation(this.R), 29, 74);
            sj3Var2 = sj3Var;
            z = false;
            if (sj3Var.getChildCount() > 0) {
                Y1 += sj3Var2.getChildAt(0).getLeft();
            }
            this.N.p(0.0f, Y1);
        } else {
            sj3Var2 = sj3Var;
            z = false;
        }
        float min = Math.min(this.R, this.h0);
        float visibleItemsMeasuredWidthWithAlpha = (this.u0.I.getVisibleItemsMeasuredWidthWithAlpha() * min) - nm.M(6.0f);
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
            b6 b6Var = this.b0;
            float totalVisibility = b6Var.getTotalVisibility() * (-nm.M(10.0f));
            vo voVar = this.a0;
            voVar.setPivotX(0.0f);
            voVar.setScaleX(nm.V1(1.0f, 0.95f, b6Var.getTotalVisibility()));
            voVar.setScaleY(nm.V1(1.0f, 0.95f, b6Var.getTotalVisibility()));
            float M5 = f2 - ((nm.M(56.0f) - a.getCurrentActionBarHeight()) / f3);
            voVar.setTranslationY((((nm.M(14.0f) + M5) - ((voVar.getMeasuredHeight() - voVar.getTextHeight()) / f3)) + nm.M(f)) - (b6Var.getTotalVisibility() * nm.M(6.0f)));
            int M6 = nm.M(72.0f);
            float f26 = this.R;
            float V18 = nm.V1(nm.M(48.0f), nm.M(26.33f), f26) / f3;
            float i19 = du2.i(V18, f3, nm.V1((M6 / f3) - V18, 0.0f, f26), -M6) + nm.M(12.0f) + f4;
            voVar.setTranslationX(i19);
            uo drawable = voVar.getDrawable();
            drawable.O = (this.u0.I.getVisibleItemsMeasuredWidthWithAlpha() * min) + (i19 - nm.M(12.0f));
            drawable.invalidateSelf();
            float translationX = voVar.getTranslationX() + nm.M(1.0f);
            ImageView imageView = this.c0;
            imageView.setTranslationX(translationX);
            imageView.setTranslationY(nm.M(22.333f) + M5 + totalVisibility);
            float translationX2 = (voVar.getTranslationX() - nm.O(3.33f)) + imageView.getMeasuredWidth();
            ImageView imageView2 = this.d0;
            imageView2.setTranslationX(translationX2);
            imageView2.setTranslationY(nm.M(11.333f) + M5 + totalVisibility);
            b6Var.setTranslationX(voVar.getTranslationX());
            b6Var.setTranslationY(M5 + nm.M(31.333f));
        }
        super.dispatchDraw(canvas);
        int i20 = this.S;
        if (i20 >= 0 && i20 != 2) {
            Collections.sort(arrayList, this.A0);
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                yj3 yj3Var4 = (yj3) arrayList.get(i21);
                canvas2.save();
                canvas2.translate(yj3Var4.getX() + sj3Var2.getX(), yj3Var4.getY() + sj3Var2.getY());
                yj3Var4.draw(canvas2);
                canvas2.restore();
            }
        }
        if (z5) {
            float M7 = nm.M(16.0f);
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
            canvas.drawRect((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f, (getWidth() - visibleItemsMeasuredWidthWithAlpha) + nm.M(1.0f), getHeight(), this.D0);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    public final yj3 e(long j) {
        sj3 sj3Var = this.S == 2 ? this.r : this.h;
        for (int i = 0; i < sj3Var.getChildCount(); i++) {
            View childAt = sj3Var.getChildAt(i);
            if (childAt instanceof yj3) {
                yj3 yj3Var = (yj3) childAt;
                if (yj3Var.I == j) {
                    return yj3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        zm3 zm3Var = this.i0;
        return (zm3Var == null || zm3Var.getResourceProvider() == null) ? aje.v0(null, i, false) : zm3Var.getThemedColor(i);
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

    public ym5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(b6f.h(this.f).n));
            this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, leb.a(this.r), false);
        }
    }

    public final void i(yj3 yj3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.L0) != null && valueAnimator.isRunning()) || yj3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = yj3Var.J;
        deb debVar = this.s;
        if (z2 && !debVar.I()) {
            if (gj7.w1(this.f).r5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (debVar.J(yj3Var.I) || debVar.L(yj3Var.I)) {
            nic x = debVar.x(yj3Var.I);
            long j = yj3Var.I;
            ex0 ex0Var = this.v0;
            if (ex0Var != null) {
                ex0Var.a();
                this.v0 = null;
            }
            ng2 ng2Var = new ng2((Object) this, (Object) yj3Var, j, (byte) 21);
            if (z) {
                ng2Var.run();
                return;
            }
            ex0 n = teb.n(x, ng2Var);
            yj3Var.e = n;
            this.v0 = n;
            if (n != null) {
                debVar.g0(yj3Var.I, true);
            }
        }
    }

    public final void j(long j) {
        yj3 yj3Var;
        iz n;
        zm3 zm3Var = this.i0;
        int i = this.f;
        if (j == 0 && (n = gj7.w1(i).S1().n()) != null && n.a(i, 1)) {
            zm3Var.showDialog(new gb6(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i2 = 0;
        while (true) {
            sj3 sj3Var = this.h;
            if (i2 >= sj3Var.getChildCount()) {
                yj3Var = null;
                break;
            }
            yj3Var = (yj3) sj3Var.getChildAt(i2);
            if (j != 0) {
                if (yj3Var.I == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (yj3Var.J) {
                break;
            } else {
                i2++;
            }
        }
        if (yj3Var == null) {
            return;
        }
        if (j == 0) {
            xjb.D(zm3Var.getParentActivity(), i).R(sjb.c(yj3Var));
            return;
        }
        wie resourceProvider = zm3Var != null ? zm3Var.getResourceProvider() : null;
        ze zeVar = new ze(3, resourceProvider, getContext());
        zeVar.r(500L);
        gj7.w1(i).S1().j(j, new yze((Object) this, (Object) zeVar, j, (Object) yj3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((wj3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            tb6 tb6Var = this.W;
            if (i < tb6Var.H0()) {
                tb6Var.g1(i, 0);
                return true;
            }
            if (i > tb6Var.L0()) {
                tb6Var.h1(i, 0, true);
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
                    nm.e0(this.h, new ao0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                this.G0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mj3
                    public final /* synthetic */ zj3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        zj3 zj3Var = this.b;
                        switch (b4) {
                            case 0:
                                zj3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zj3Var.b();
                                break;
                            case 1:
                                zj3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                zj3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                zj3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zj3Var.invalidate();
                                break;
                        }
                    }
                });
                this.G0.setInterpolator(h63.h);
                float f2 = this.g0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.J0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mj3
                    public final /* synthetic */ zj3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        zj3 zj3Var = this.b;
                        switch (b4) {
                            case 0:
                                zj3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zj3Var.b();
                                break;
                            case 1:
                                zj3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                zj3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                zj3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zj3Var.invalidate();
                                break;
                        }
                    }
                });
                this.J0.setDuration(100L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.O0 = animatorSet2;
                animatorSet2.addListener(new y7((Object) this, z2, (byte) 27));
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.G0);
                arrayList.add(this.J0);
                if (this.E0) {
                    this.O0.setDuration(1000L);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                    this.H0 = ofFloat3;
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mj3
                        public final /* synthetic */ zj3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            zj3 zj3Var = this.b;
                            switch (b4) {
                                case 0:
                                    zj3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zj3Var.b();
                                    break;
                                case 1:
                                    zj3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    zj3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    zj3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zj3Var.invalidate();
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
                    this.L0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mj3
                        public final /* synthetic */ zj3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            zj3 zj3Var = this.b;
                            switch (b42) {
                                case 0:
                                    zj3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zj3Var.b();
                                    break;
                                case 1:
                                    zj3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    zj3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    zj3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zj3Var.invalidate();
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
        long j = b6f.h(this.f).n;
        deb debVar = this.s;
        if (debVar.K(j)) {
            return true;
        }
        return debVar.I() && debVar.g.size() <= 3;
    }

    public final void n() {
        ym5 ym5Var = this.N;
        if (ym5Var == null) {
            ym5 ym5Var2 = new ym5(getContext(), 1);
            ym5Var2.i(f(aje.oj));
            ym5Var2.r(true);
            ym5Var2.O = Layout.Alignment.ALIGN_CENTER;
            ym5Var2.p(0.0f, 29.0f);
            this.N = ym5Var2;
            SpannableStringBuilder S2 = nm.S2(ki6.N0("StoriesPremiumHint2").replace('\n', ' '), aje.pj, 0, new nj3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) S2.getSpans(0, S2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                S2.setSpan(new a3f(nm.o()), S2.getSpanStart(clickableSpanArr[0]), S2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            ym5 ym5Var3 = this.N;
            ym5Var3.h = ym5.a(S2, ym5Var3.getTextPaint());
            this.N.v(S2);
            this.N.setPadding(nm.M(8.0f), nm.M(24.0f), nm.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, nqh.e(-1, yv7.f2, 51));
            }
            ym5Var = this.N;
        }
        if (ym5Var != null) {
            if (ym5Var.c0) {
                oy0.H.a();
            }
            this.N.y();
        }
    }

    public final void o() {
        a95 a95Var = teb.b;
        byte b = 0;
        if (a95Var != null) {
            a95Var.d(aje.v0(null, aje.Uk, false), aje.v0(null, aje.Vk, false), 0, 0);
        }
        a95 a95Var2 = teb.c;
        if (a95Var2 != null) {
            a95Var2.d(aje.v0(null, aje.Wk, false), aje.v0(null, aje.Xk, false), 0, 0);
        }
        a95[] a95VarArr = teb.a;
        a95 a95Var3 = a95VarArr[0];
        if (a95Var3 != null) {
            a95Var3.d(aje.v0(null, aje.Sk, false), aje.v0(null, aje.Tk, false), 0, 0);
        }
        a95 a95Var4 = a95VarArr[1];
        if (a95Var4 != null) {
            a95Var4.d(aje.v0(null, aje.Qk, false), aje.v0(null, aje.Rk, false), 0, 0);
        }
        if (teb.d != null) {
            int v0 = aje.v0(null, aje.gk, false);
            int v02 = aje.v0(null, aje.k7, false);
            teb.d.d(ro2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        b6 b6Var = this.b0;
        if (b6Var != null) {
            b6Var.c();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        nm.e0(this.h, new oj3(textColor, b));
        nm.e0(this.r, new ao0((byte) 9));
        try {
            an anVar = this.e0;
            if (anVar != null) {
                anVar.k(Integer.valueOf(f(aje.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        yv7.f(this.f).b(this, yv7.E5);
        sm4 sm4Var = this.P0;
        sm4Var.b = true;
        AnimatorSet animatorSet = (AnimatorSet) sm4Var.e;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.f).n(this, yv7.E5);
        sm4 sm4Var = this.P0;
        sm4Var.b = false;
        ((AnimatorSet) sm4Var.e).cancel();
        ex0 ex0Var = this.v0;
        if (ex0Var != null) {
            ex0Var.a();
            this.v0 = null;
        }
        this.e0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a0.setTextSize(nm.M((nm.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.Q = nm.M(70.0f);
        nm.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.S == 2) {
            int M = nm.M((this.H.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            sj3 sj3Var = this.r;
            int x = (int) sj3Var.getX();
            int y = (int) sj3Var.getY();
            int x2 = (int) (sj3Var.getX() + M);
            int y2 = (int) (sj3Var.getY() + sj3Var.getHeight());
            pc1 pc1Var = this.M;
            pc1Var.getClass();
            RectF rectF = nm.P;
            rectF.set(x, y, x2, y2);
            pc1Var.i = false;
            pc1Var.c = 0;
            pc1Var.a(rectF);
            if (pc1Var.b(motionEvent)) {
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
        deb debVar = this.s;
        if (i != 1) {
            arrayList4.add(new wj3(b6f.h(i2).e()));
            arrayList = debVar.g;
        } else {
            arrayList = debVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = fj3.n(((nic) arrayList.get(i3)).peer);
            if (n != b6f.h(i2).e()) {
                arrayList4.add(new wj3(n));
            }
        }
        int size = arrayList4.size();
        if (!debVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(debVar.C(i == 1), size));
        this.j0 = null;
        boolean H = debVar.H();
        vo voVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (debVar.L(b6f.h(i2).e())) {
                String M0 = ki6.M0(2131743249, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        u5f u5fVar = new u5f();
                        spannableStringBuilder.setSpan(u5fVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        u5fVar.a = voVar;
                        u5fVar.n = true;
                        this.m0 = spannableStringBuilder;
                    }
                    this.j0 = spannableStringBuilder;
                } else {
                    this.j0 = M0;
                }
            } else {
                this.j0 = this.w0 < ((float) nm.M(50.0f)) ? null : ki6.M0(2131747935, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.j0 = this.w0 < ((float) nm.M(50.0f)) ? null : ki6.G(max, "Stories", new Object[0]);
        }
        if (this.k0) {
            z3 = true;
        } else {
            z3 = true;
            voVar.c(this.j0, z && !ki6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.j0) || this.k0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((wj3) arrayList2.get(i4)).c != b6f.h(i2).n || m()) {
                arrayList6.add((wj3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        sj3 sj3Var = this.h;
        sj3 sj3Var2 = this.r;
        if (!z) {
            sj3Var.setItemAnimator(null);
            sj3Var2.setItemAnimator(null);
        } else if (this.S == 2) {
            sj3Var2.setItemAnimator(this.d);
            sj3Var.setItemAnimator(null);
        } else {
            sj3Var.setItemAnimator(this.V);
            sj3Var2.setItemAnimator(null);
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
        this.r0 = f / nm.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        ym5 ym5Var = this.N;
        if (ym5Var != null) {
            ym5Var.setTranslationY(f);
        }
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
