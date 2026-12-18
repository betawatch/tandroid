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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class zl3 extends FrameLayout implements r18, df4 {
    public final a43 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final vl3 I;
    public float I0;
    public final vl3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final ed1 M;
    public float M0;
    public pr5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final pp4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final pg3 V;
    public final ug6 W;
    public final fo0 a;
    public final ko a0;
    public final int b;
    public final c6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final ul3 d;
    public final ImageView d0;
    public int e;
    public final pm e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final tl3 h;
    public float h0;
    public final bp3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public gi9 n;
    public ValueAnimator n0;
    public xl3 o0;
    public boolean p0;
    public boolean q0;
    public final tl3 r;
    public float r0;
    public final vnb s;
    public int s0;
    public yl3 t0;
    public a u0;
    public kx0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public zl3(Context context, bp3 bp3Var, int i, int i2) {
        super(context);
        this.a = new fo0(1, this, i83.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        qn3 qn3Var = (qn3) this;
        byte b = 0;
        vl3 vl3Var = new vl3(qn3Var, false);
        this.I = vl3Var;
        byte b2 = 1;
        vl3 vl3Var2 = new vl3(qn3Var, true);
        this.J = vl3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        ed1 ed1Var = new ed1(this);
        this.M = ed1Var;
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
        this.A0 = new a43((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        pp4 pp4Var = new pp4(this);
        this.P0 = pp4Var;
        this.b = i2;
        this.f = i;
        this.i0 = bp3Var;
        this.w0 = cm.M(68.0f);
        this.s = ep7.s1(i).O1();
        tl3 tl3Var = new tl3(qn3Var, context, b);
        this.h = tl3Var;
        tl3Var.setPadding(cm.M(3.0f), 0, cm.M(3.0f), 0);
        tl3Var.setClipToPadding(false);
        tl3Var.setClipChildren(false);
        ed1Var.h = new ql3(qn3Var, b);
        vc vcVar = new vc(qn3Var, (byte) 27);
        ed1Var.l = true;
        ed1Var.j = vcVar;
        tl3Var.l(new gs2(qn3Var, (byte) 6));
        pg3 pg3Var = new pg3();
        this.V = pg3Var;
        pg3Var.C = false;
        pg3Var.n(150L);
        pg3Var.m = false;
        tl3Var.setItemAnimator(pg3Var);
        ug6 ug6Var = new ug6(0, false);
        this.W = ug6Var;
        tl3Var.setLayoutManager(ug6Var);
        byte b3 = 20;
        tl3Var.setOnItemClickListener(new t(qn3Var, b3));
        tl3Var.setOnItemLongClickListener(new lz2(qn3Var, b3));
        tl3Var.setAdapter(vl3Var);
        addView(tl3Var, zdf.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        ko koVar = new ko(getContext(), true, true, false);
        this.a0 = koVar;
        koVar.setGravity(3);
        koVar.setTextColor(getTextLogoColor());
        koVar.setTypeface(cm.o());
        koVar.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        koVar.setTextSize(cm.M((cm.R1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        koVar.setImportantForAccessibility(1);
        koVar.setFocusableInTouchMode(true);
        addView(koVar, zdf.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(on6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, zdf.c(22.0f, 90));
        pm pmVar = new pm(cm.M(26.0f), null);
        this.e0 = pmVar;
        pmVar.a = true;
        pmVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(pmVar);
        addView(imageView2, zdf.c(40.0f, 40));
        c6 c6Var = new c6(qn3Var, context, pp4Var);
        this.b0 = c6Var;
        addView(c6Var, zdf.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        tl3 tl3Var2 = new tl3(qn3Var, getContext(), b2);
        this.r = tl3Var2;
        getContext();
        tl3Var2.setLayoutManager(new ug6(0, false));
        tl3Var2.i(new bt1(b2));
        ul3 ul3Var = new ul3();
        this.d = ul3Var;
        ul3Var.C = false;
        ul3Var.m = false;
        tl3Var2.setItemAnimator(ul3Var);
        tl3Var2.setAdapter(vl3Var2);
        tl3Var2.setClipChildren(false);
        addView(tl3Var2, zdf.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(j6c.u8) : f(j6c.J8);
    }

    private int getTextLogoColor() {
        return f(j6c.Pl);
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        this.R = 1.0f - cm.U1(1.0f - this.g0, 1.0f, 1.0f - this.h0);
        d();
        float f = this.R;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.S != i) {
            this.S = i;
            if (i != 1 && this.O) {
                cm.f3(new ol3(this, b));
            }
            int i2 = this.S;
            tl3 tl3Var = this.r;
            tl3 tl3Var2 = this.h;
            if (i2 == 0) {
                cm.e0(tl3Var2, new ao0((byte) 7));
                tl3Var.setVisibility(4);
                tl3Var2.setVisibility(0);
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
                        if (((wl3) arrayList2.get(i4)).c != ztc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((wl3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    tl3Var.setVisibility(4);
                    tl3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    tl3Var.setVisibility(0);
                    tl3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    do7 do7Var = ep7.s1(i3).O1().K;
                    cm.r(do7Var);
                    do7Var.run();
                    kx0 kx0Var = this.v0;
                    if (kx0Var != null) {
                        kx0Var.a();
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
        ug6 ug6Var = this.W;
        int M02 = ug6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        vnb vnbVar = this.s;
        if (M02 > size || ((M0 = ug6Var.M0() + 9) < arrayList.size() && vnbVar.D(0, ((wl3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!vnbVar.z) {
                    return;
                }
            } else if (!vnbVar.p) {
                return;
            }
            vnbVar.S(z);
        }
    }

    public final void d() {
        float a = dff.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        ko koVar = this.a0;
        if (koVar != null) {
            koVar.setAlpha(f3);
            koVar.setVisibility(f3 > 0.0f ? 0 : 8);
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

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.A5 && this.p0) {
            p(getVisibility() == 0, false);
            cm.f3(new ol3(this, (byte) 2));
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
        tl3 tl3Var;
        float f3;
        float f4;
        tl3 tl3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        tl3 tl3Var3;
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
        int U;
        canvas.save();
        int i3 = this.P;
        if (i3 > 0) {
            canvas.clipRect(0, i3, getMeasuredWidth(), getMeasuredHeight());
        }
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - cm.M(4.0f);
        float f14 = 0.0f;
        float U14 = cm.U1(0.0f, measuredHeight, this.g0);
        tl3 tl3Var4 = this.h;
        tl3Var4.setTranslationY(U14);
        tl3 tl3Var5 = this.r;
        tl3Var5.setTranslationY(U14);
        tl3Var5.setTranslationX(this.w0);
        int i4 = 0;
        while (true) {
            arrayList = this.T;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((yl3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.S;
        int i6 = -1;
        ArrayList arrayList2 = this.U;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < tl3Var4.getChildCount(); i7++) {
                yl3 yl3Var = (yl3) tl3Var4.getChildAt(i7);
                i = yl3Var.I == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.U(yl3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.S == 2 ? 0 : -1;
        }
        int i8 = this.S;
        if (i8 < 0 || i8 == 2) {
            f2 = U14;
            tl3Var = tl3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < tl3Var5.getChildCount(); i9++) {
                float x = ((yl3) tl3Var5.getChildAt(i9)).getX() + tl3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                ug6 ug6Var = this.W;
                i = ug6Var.H0();
                if (i == -1) {
                    i = ug6Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            tl3Var4.setAlpha(1.0f - Utilities.i(this.R / this.F0, 1.0f, 0.0f));
            this.s0 = -1;
            if (this.r0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < tl3Var4.getChildCount()) {
                    View childAt = tl3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (U = RecyclerView.U(childAt)) < 0 || (i10 != i6 && U >= i10)) {
                        f13 = U14;
                    } else {
                        f13 = U14;
                        if (((wl3) this.y.get(U)).c != ztc.h(this.f).n) {
                            this.t0 = (yl3) childAt;
                            i10 = U;
                        }
                    }
                    i11++;
                    U14 = f13;
                    i6 = -1;
                    f14 = 0.0f;
                }
                f2 = U14;
                this.s0 = i10;
            } else {
                f2 = U14;
                f3 = 2.0f;
            }
            float f16 = 0.0f;
            int i12 = 0;
            while (i12 < tl3Var4.getChildCount()) {
                yl3 yl3Var2 = (yl3) tl3Var4.getChildAt(i12);
                yl3Var2.setClipInParent(false);
                job jobVar = yl3Var2.S;
                int U2 = RecyclerView.U(yl3Var2);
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
                        yl3Var2.d(f17, this.h0, this.r0, this.s0 != yl3Var2.b);
                        jobVar.g = 0.0f;
                        RectF rectF = jobVar.F;
                        jobVar.h = 0.0f;
                        jobVar.i = 0.0f;
                        jobVar.j = 0.0f;
                        if (U2 > i || U2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            tl3Var3 = tl3Var4;
                            jobVar.k = false;
                        } else {
                            yl3 yl3Var3 = (yl3) tl3Var4.getChildAt(i12 - 1);
                            if (yl3Var3 != null) {
                                job jobVar2 = yl3Var3.S;
                                float M2 = cm.M(48.0f);
                                float M3 = cm.M(26.33f);
                                z3 = z2;
                                float U15 = (cm.U1(M2, M3, yl3Var3.N) + cm.M(8.0f)) / f3;
                                float U16 = (cm.U1(M2, M3, yl3Var2.N) + cm.M(8.0f)) / f3;
                                float x2 = yl3Var3.getX() + jobVar2.F.centerX();
                                float y = yl3Var3.getY() + jobVar2.F.centerY();
                                float x3 = yl3Var2.getX() + rectF.centerX();
                                float y2 = yl3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < U15 + U16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    tl3Var3 = tl3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    jobVar2.g = degrees2 - f21;
                                    jobVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    jobVar.i = f22;
                                    jobVar.j = abs;
                                } else {
                                    f7 = f17;
                                    tl3Var3 = tl3Var4;
                                    jobVar2.g = 0.0f;
                                    jobVar2.h = 0.0f;
                                    jobVar.i = 0.0f;
                                    jobVar.j = 0.0f;
                                }
                                jobVar2.k = false;
                                jobVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                tl3Var3 = tl3Var4;
                            }
                        }
                        M = cm.M(16.0f) * Utilities.i((this.r0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (U2 > i) {
                            f8 = 0.0f;
                            U1 = 0.0f;
                        } else if (U2 == i + 1) {
                            U1 = cm.U1(cm.M(16.0f), 0.0f, this.R) + ((cm.M(16.0f) * f7) - cm.O(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            U1 = cm.U1(cm.M(32.0f), 0.0f, this.R) + (((cm.M(16.0f) * f7) + cm.M(16.0f)) - cm.O(0.5f));
                        }
                        float f24 = U1 + this.w0;
                        if (this.E0) {
                            if (this.r0 > f8) {
                                int i15 = yl3Var2.b;
                                int i16 = this.s0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                U12 = cm.U1(f24 - yl3Var2.getLeft(), f12, 1.0f - this.M0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            U12 = cm.U1(f24 - yl3Var2.getLeft(), f12, 1.0f - this.M0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            U12 = cm.U1(0.0f, f24 - yl3Var2.getLeft(), this.N0.getInterpolation(this.I0));
                        }
                        float a = dff.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = U2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            U13 = cm.U1(f9, f2 - f5, i83.h.getInterpolation(this.R));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                U13 = cm.U1(f9, (f2 - f5) * 0.65f, i83.h.getInterpolation(this.R));
                            } else {
                                f11 = f9;
                                float f25 = (yl3Var2.b == this.s0 || this.r0 <= f9) ? 0.0f : (-M) / f3;
                                float U17 = cm.U1(i2 == 0 ? cm.U1(f25, f2 - f5, this.K0) : i2 == 1 ? cm.U1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                                if (this.R > 0.0f) {
                                    boolean z4 = U2 >= i && U2 <= i + 2;
                                    if (!z3) {
                                        yl3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        yl3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        yl3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    yl3Var2.a = z4;
                                    yl3Var2.d = U2 == i;
                                    yl3Var2.c = U2 >= (arrayList2.size() + i) + (-1);
                                    yl3Var2.setTranslationX(U12);
                                    yl3Var2.setTranslationY(U17);
                                    if (z4) {
                                        arrayList.add(yl3Var2);
                                    }
                                } else if (tl3Var3.getItemAnimator() == null || !tl3Var3.getItemAnimator().k()) {
                                    if (this.r0 > 0.0f) {
                                        int i17 = yl3Var2.b;
                                        int i18 = this.s0;
                                        if (i17 < i18) {
                                            yl3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            yl3Var2.setAlpha(f23);
                                        } else {
                                            yl3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        yl3Var2.setAlpha(1.0f);
                                    }
                                    yl3Var2.setTranslationX(U12);
                                    yl3Var2.setTranslationY(U17);
                                }
                                if (yl3Var2.a) {
                                    float M4 = (cm.M(70.0f) / f3) + (yl3Var2.getMeasuredWidth() / f3) + yl3Var2.getX() + tl3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        tl3Var4 = tl3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                tl3Var4 = tl3Var3;
                            }
                        }
                        f11 = U13;
                        if (yl3Var2.b == this.s0) {
                        }
                        float U172 = cm.U1(i2 == 0 ? cm.U1(f25, f2 - f5, this.K0) : i2 == 1 ? cm.U1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                        if (this.R > 0.0f) {
                        }
                        if (yl3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        tl3Var4 = tl3Var3;
                    }
                }
                d = 0.25d;
                if (U2 < i) {
                }
                yl3Var2.d(f17, this.h0, this.r0, this.s0 != yl3Var2.b);
                jobVar.g = 0.0f;
                RectF rectF2 = jobVar.F;
                jobVar.h = 0.0f;
                jobVar.i = 0.0f;
                jobVar.j = 0.0f;
                if (U2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                tl3Var3 = tl3Var4;
                jobVar.k = false;
                M = cm.M(16.0f) * Utilities.i((this.r0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (U2 > i) {
                }
                float f242 = U1 + this.w0;
                if (this.E0) {
                }
                float a2 = dff.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = U2 - i;
                if (i2 != 0) {
                }
                f11 = U13;
                if (yl3Var2.b == this.s0) {
                }
                float U1722 = cm.U1(i2 == 0 ? cm.U1(f25, f2 - f5, this.K0) : i2 == 1 ? cm.U1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a2);
                if (this.R > 0.0f) {
                }
                if (yl3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                tl3Var4 = tl3Var3;
            }
            f4 = f16;
            tl3Var = tl3Var4;
        }
        if (this.N != null) {
            float X1 = cm.X1(i83.g.getInterpolation(this.R), 29, 74);
            tl3Var2 = tl3Var;
            z = false;
            if (tl3Var.getChildCount() > 0) {
                X1 += tl3Var2.getChildAt(0).getLeft();
            }
            this.N.p(0.0f, X1);
        } else {
            tl3Var2 = tl3Var;
            z = false;
        }
        float min = Math.min(this.R, this.h0);
        float visibleItemsMeasuredWidthWithAlpha = (this.u0.I.getVisibleItemsMeasuredWidthWithAlpha() * min) - cm.M(6.0f);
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
            float totalVisibility = c6Var.getTotalVisibility() * (-cm.M(10.0f));
            ko koVar = this.a0;
            koVar.setPivotX(0.0f);
            koVar.setScaleX(cm.U1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            koVar.setScaleY(cm.U1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            float M5 = f2 - ((cm.M(56.0f) - a.getCurrentActionBarHeight()) / f3);
            koVar.setTranslationY((((cm.M(14.0f) + M5) - ((koVar.getMeasuredHeight() - koVar.getTextHeight()) / f3)) + cm.M(f)) - (c6Var.getTotalVisibility() * cm.M(6.0f)));
            int M6 = cm.M(72.0f);
            float f26 = this.R;
            float U18 = cm.U1(cm.M(48.0f), cm.M(26.33f), f26) / f3;
            float i19 = xv2.i(U18, f3, cm.U1((M6 / f3) - U18, 0.0f, f26), -M6) + cm.M(12.0f) + f4;
            koVar.setTranslationX(i19);
            jo drawable = koVar.getDrawable();
            drawable.O = (this.u0.I.getVisibleItemsMeasuredWidthWithAlpha() * min) + (i19 - cm.M(12.0f));
            drawable.invalidateSelf();
            float translationX = koVar.getTranslationX() + cm.M(1.0f);
            ImageView imageView = this.c0;
            imageView.setTranslationX(translationX);
            imageView.setTranslationY(cm.M(22.333f) + M5 + totalVisibility);
            float translationX2 = (koVar.getTranslationX() - cm.O(3.33f)) + imageView.getMeasuredWidth();
            ImageView imageView2 = this.d0;
            imageView2.setTranslationX(translationX2);
            imageView2.setTranslationY(cm.M(11.333f) + M5 + totalVisibility);
            c6Var.setTranslationX(koVar.getTranslationX());
            c6Var.setTranslationY(M5 + cm.M(31.333f));
        }
        super.dispatchDraw(canvas);
        int i20 = this.S;
        if (i20 >= 0 && i20 != 2) {
            Collections.sort(arrayList, this.A0);
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                yl3 yl3Var4 = (yl3) arrayList.get(i21);
                canvas2.save();
                canvas2.translate(yl3Var4.getX() + tl3Var2.getX(), yl3Var4.getY() + tl3Var2.getY());
                yl3Var4.draw(canvas2);
                canvas2.restore();
            }
        }
        if (z5) {
            float M7 = cm.M(16.0f);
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
            canvas.drawRect((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f, (getWidth() - visibleItemsMeasuredWidthWithAlpha) + cm.M(1.0f), getHeight(), this.D0);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    public final yl3 e(long j) {
        tl3 tl3Var = this.S == 2 ? this.r : this.h;
        for (int i = 0; i < tl3Var.getChildCount(); i++) {
            View childAt = tl3Var.getChildAt(i);
            if (childAt instanceof yl3) {
                yl3 yl3Var = (yl3) childAt;
                if (yl3Var.I == j) {
                    return yl3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        bp3 bp3Var = this.i0;
        return (bp3Var == null || bp3Var.getResourceProvider() == null) ? j6c.v0(null, i, false) : bp3Var.getThemedColor(i);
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

    public pr5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(ztc.h(this.f).n));
            this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, dob.a(this.r), false);
        }
    }

    public final void i(yl3 yl3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.L0) != null && valueAnimator.isRunning()) || yl3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = yl3Var.J;
        vnb vnbVar = this.s;
        if (z2 && !vnbVar.I()) {
            if (ep7.s1(this.f).l5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (vnbVar.J(yl3Var.I) || vnbVar.L(yl3Var.I)) {
            TL_stories.PeerStories x = vnbVar.x(yl3Var.I);
            long j = yl3Var.I;
            kx0 kx0Var = this.v0;
            if (kx0Var != null) {
                kx0Var.a();
                this.v0 = null;
            }
            ei2 ei2Var = new ei2((Object) this, (Object) yl3Var, j, (byte) 21);
            if (z) {
                ei2Var.run();
                return;
            }
            kx0 n = mob.n(x, ei2Var);
            yl3Var.e = n;
            this.v0 = n;
            if (n != null) {
                vnbVar.g0(yl3Var.I, true);
            }
        }
    }

    public final void j(long j) {
        yl3 yl3Var;
        zy n;
        bp3 bp3Var = this.i0;
        int i = this.f;
        if (j == 0 && (n = ep7.s1(i).O1().n()) != null && n.a(i, 1)) {
            bp3Var.showDialog(new ig6(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i2 = 0;
        while (true) {
            tl3 tl3Var = this.h;
            if (i2 >= tl3Var.getChildCount()) {
                yl3Var = null;
                break;
            }
            yl3Var = (yl3) tl3Var.getChildAt(i2);
            if (j != 0) {
                if (yl3Var.I == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (yl3Var.J) {
                break;
            } else {
                i2++;
            }
        }
        if (yl3Var == null) {
            return;
        }
        if (j == 0) {
            qtb.D(bp3Var.getParentActivity(), i).R(mtb.c(yl3Var));
            return;
        }
        f6c resourceProvider = bp3Var != null ? bp3Var.getResourceProvider() : null;
        ee eeVar = new ee(3, resourceProvider, getContext());
        eeVar.r(500L);
        ep7.s1(i).O1().j(j, new rnc((Object) this, (Object) eeVar, j, (Object) yl3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((wl3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            ug6 ug6Var = this.W;
            if (i < ug6Var.H0()) {
                ug6Var.g1(i, 0);
                return true;
            }
            if (i > ug6Var.L0()) {
                ug6Var.h1(i, 0, true);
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
                    cm.e0(this.h, new ao0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                this.G0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: nl3
                    public final /* synthetic */ zl3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        zl3 zl3Var = this.b;
                        switch (b4) {
                            case 0:
                                zl3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zl3Var.b();
                                break;
                            case 1:
                                zl3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                zl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                zl3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zl3Var.invalidate();
                                break;
                        }
                    }
                });
                this.G0.setInterpolator(i83.h);
                float f2 = this.g0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.J0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: nl3
                    public final /* synthetic */ zl3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        zl3 zl3Var = this.b;
                        switch (b4) {
                            case 0:
                                zl3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zl3Var.b();
                                break;
                            case 1:
                                zl3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                zl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                zl3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zl3Var.invalidate();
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
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: nl3
                        public final /* synthetic */ zl3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            zl3 zl3Var = this.b;
                            switch (b4) {
                                case 0:
                                    zl3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zl3Var.b();
                                    break;
                                case 1:
                                    zl3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    zl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    zl3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zl3Var.invalidate();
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
                    this.L0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: nl3
                        public final /* synthetic */ zl3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            zl3 zl3Var = this.b;
                            switch (b42) {
                                case 0:
                                    zl3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zl3Var.b();
                                    break;
                                case 1:
                                    zl3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    zl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    zl3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    zl3Var.invalidate();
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
        long j = ztc.h(this.f).n;
        vnb vnbVar = this.s;
        if (vnbVar.K(j)) {
            return true;
        }
        return vnbVar.I() && vnbVar.g.size() <= 3;
    }

    public final void n() {
        pr5 pr5Var = this.N;
        if (pr5Var == null) {
            pr5 pr5Var2 = new pr5(getContext(), 1);
            pr5Var2.i(f(j6c.oj));
            pr5Var2.r(true);
            pr5Var2.O = Layout.Alignment.ALIGN_CENTER;
            pr5Var2.p(0.0f, 29.0f);
            this.N = pr5Var2;
            SpannableStringBuilder Q2 = cm.Q2(on6.N0("StoriesPremiumHint2").replace('\n', ' '), j6c.pj, 0, new ol3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) Q2.getSpans(0, Q2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                Q2.setSpan(new wqc(cm.o()), Q2.getSpanStart(clickableSpanArr[0]), Q2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            pr5 pr5Var3 = this.N;
            pr5Var3.h = pr5.a(Q2, pr5Var3.getTextPaint());
            this.N.v(Q2);
            this.N.setPadding(cm.M(8.0f), cm.M(24.0f), cm.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, zdf.e(-1, v18.f2, 51));
            }
            pr5Var = this.N;
        }
        if (pr5Var != null) {
            if (pr5Var.c0) {
                uy0.H.a();
            }
            this.N.x();
        }
    }

    public final void o() {
        ac5 ac5Var = mob.b;
        byte b = 0;
        if (ac5Var != null) {
            ac5Var.d(j6c.v0(null, j6c.Uk, false), j6c.v0(null, j6c.Vk, false), 0, 0);
        }
        ac5 ac5Var2 = mob.c;
        if (ac5Var2 != null) {
            ac5Var2.d(j6c.v0(null, j6c.Wk, false), j6c.v0(null, j6c.Xk, false), 0, 0);
        }
        ac5[] ac5VarArr = mob.a;
        ac5 ac5Var3 = ac5VarArr[0];
        if (ac5Var3 != null) {
            ac5Var3.d(j6c.v0(null, j6c.Sk, false), j6c.v0(null, j6c.Tk, false), 0, 0);
        }
        ac5 ac5Var4 = ac5VarArr[1];
        if (ac5Var4 != null) {
            ac5Var4.d(j6c.v0(null, j6c.Qk, false), j6c.v0(null, j6c.Rk, false), 0, 0);
        }
        if (mob.d != null) {
            int v0 = j6c.v0(null, j6c.gk, false);
            int v02 = j6c.v0(null, j6c.k7, false);
            mob.d.d(lq2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        c6 c6Var = this.b0;
        if (c6Var != null) {
            c6Var.b();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        cm.e0(this.h, new pl3(textColor, b));
        cm.e0(this.r, new ao0((byte) 9));
        try {
            pm pmVar = this.e0;
            if (pmVar != null) {
                pmVar.k(Integer.valueOf(f(j6c.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        v18.f(this.f).b(this, v18.A5);
        pp4 pp4Var = this.P0;
        pp4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) pp4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.f).n(this, v18.A5);
        pp4 pp4Var = this.P0;
        pp4Var.a = false;
        ((AnimatorSet) pp4Var.d).cancel();
        kx0 kx0Var = this.v0;
        if (kx0Var != null) {
            kx0Var.a();
            this.v0 = null;
        }
        this.e0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a0.setTextSize(cm.M((cm.R1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.Q = cm.M(70.0f);
        cm.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.S == 2) {
            int M = cm.M((this.H.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            tl3 tl3Var = this.r;
            int x = (int) tl3Var.getX();
            int y = (int) tl3Var.getY();
            int x2 = (int) (tl3Var.getX() + M);
            int y2 = (int) (tl3Var.getY() + tl3Var.getHeight());
            ed1 ed1Var = this.M;
            ed1Var.getClass();
            RectF rectF = cm.P;
            rectF.set(x, y, x2, y2);
            ed1Var.i = false;
            ed1Var.c = 0;
            ed1Var.a(rectF);
            if (ed1Var.b(motionEvent)) {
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
        vnb vnbVar = this.s;
        if (i != 1) {
            arrayList4.add(new wl3(ztc.h(i2).e()));
            arrayList = vnbVar.g;
        } else {
            arrayList = vnbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = gl3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != ztc.h(i2).e()) {
                arrayList4.add(new wl3(n));
            }
        }
        int size = arrayList4.size();
        if (!vnbVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(vnbVar.C(i == 1), size));
        this.j0 = null;
        boolean H = vnbVar.H();
        ko koVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (vnbVar.L(ztc.h(i2).e())) {
                String M0 = on6.M0(2131743322, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        rtc rtcVar = new rtc();
                        spannableStringBuilder.setSpan(rtcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        rtcVar.a = koVar;
                        rtcVar.n = true;
                        this.m0 = spannableStringBuilder;
                    }
                    this.j0 = spannableStringBuilder;
                } else {
                    this.j0 = M0;
                }
            } else {
                this.j0 = this.w0 < ((float) cm.M(50.0f)) ? null : on6.M0(2131747976, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.j0 = this.w0 < ((float) cm.M(50.0f)) ? null : on6.G(max, "Stories", new Object[0]);
        }
        if (this.k0) {
            z3 = true;
        } else {
            z3 = true;
            koVar.c(this.j0, z && !on6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.j0) || this.k0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((wl3) arrayList2.get(i4)).c != ztc.h(i2).n || m()) {
                arrayList6.add((wl3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        tl3 tl3Var = this.h;
        tl3 tl3Var2 = this.r;
        if (!z) {
            tl3Var.setItemAnimator(null);
            tl3Var2.setItemAnimator(null);
        } else if (this.S == 2) {
            tl3Var2.setItemAnimator(this.d);
            tl3Var.setItemAnimator(null);
        } else {
            tl3Var.setItemAnimator(this.V);
            tl3Var2.setItemAnimator(null);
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
        this.r0 = f / cm.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        pr5 pr5Var = this.N;
        if (pr5Var != null) {
            pr5Var.setTranslationY(f);
        }
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
