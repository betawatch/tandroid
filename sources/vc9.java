// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class vc9 extends FrameLayout implements uv7, tie {
    public static final qy1 p1 = new qy1(Float.class, "transitionProgress", (byte) 3);
    public float A0;
    public b73 B0;
    public ValueAnimator C0;
    public final tc9 D0;
    public boolean E0;
    public float F0;
    public final HashSet G0;
    public float H;
    public final HashSet H0;
    public final float I;
    public boolean I0;
    public final float J;
    public boolean J0;
    public int K;
    public boolean K0;
    public xa7 L;
    public final Paint L0;
    public boolean M;
    public final Paint M0;
    public int N;
    public nf2 N0;
    public long O;
    public boolean O0;
    public boolean P;
    public final cp P0;
    public boolean Q;
    public final byte Q0;
    public boolean R;
    public boolean R0;
    public float S;
    public boolean S0;
    public long T;
    public Runnable T0;
    public ValueAnimator U;
    public boolean U0;
    public FrameLayout V;
    public kd6 V0;
    public u6a W;
    public int W0;
    public int X0;
    public float Y0;
    public float Z0;
    public boolean a;
    public final ArrayList a0;
    public in0 a1;
    public final sc8 b;
    public final ArrayList b0;
    public in0 b1;
    public final float c;
    public final ArrayList c0;
    public in0 c1;
    public final ArrayList d;
    public final ih2 d0;
    public kn0 d1;
    public final ArrayList e;
    public final va3 e0;
    public nn0 e1;
    public final Paint f;
    public final RectF f0;
    public int f1;
    public boolean g0;
    public boolean g1;
    public final Paint h;
    public final HashSet h0;
    public boolean h1;
    public final HashSet i0;
    public nf2 i1;
    public final int[] j0;
    public boolean j1;
    public uc9 k0;
    public boolean k1;
    public final Rect l0;
    public boolean l1;
    public final Drawable m0;
    public Paint m1;
    public final Paint n;
    public final boolean n0;
    public Matrix n1;
    public final wie o0;
    public LinearGradient o1;
    public id9 p0;
    public int q0;
    public float r;
    public float r0;
    public float s;
    public float s0;
    public float t0;
    public float u0;
    public boolean v0;
    public float w;
    public long w0;
    public final RectF x;
    public e x0;
    private Path y;
    public qt8 y0;
    public f73 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public vc9(int i, int i2, wie wieVar, Context context, e eVar) {
        super(context);
        byte b = 0;
        this.a = false;
        this.d = new ArrayList();
        this.e = new ArrayList();
        byte b2 = 1;
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.w = 1.0f;
        this.x = new RectF();
        this.y = new Path();
        this.H = nm.M(72.0f);
        float M = nm.M(8.0f);
        this.I = M;
        this.J = M / 2.0f;
        this.K = nm.M(36.0f);
        this.a0 = new ArrayList(20);
        this.b0 = new ArrayList(10);
        this.c0 = new ArrayList(20);
        this.f0 = new RectF();
        this.g0 = false;
        this.h0 = new HashSet();
        this.i0 = new HashSet();
        byte b3 = 2;
        this.j0 = new int[2];
        Rect rect = new Rect();
        this.l0 = rect;
        this.G0 = new HashSet();
        this.H0 = new HashSet();
        Paint paint2 = new Paint(1);
        this.L0 = paint2;
        Paint paint3 = new Paint(1);
        this.M0 = paint3;
        this.P0 = new cp((int[]) null);
        this.S0 = true;
        this.k1 = false;
        this.Q0 = i;
        this.c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        paint2.setColor(aje.u0(aje.c6, wieVar));
        paint3.setColor(aje.u0(aje.sk, wieVar));
        this.o0 = wieVar;
        this.N = i2;
        this.x0 = eVar;
        tc9 tc9Var = new tc9(this, context);
        this.D0 = tc9Var;
        tc9Var.setVisibility(8);
        tc9Var.S = false;
        tc9Var.c.setVisibility(8);
        addView(tc9Var);
        this.n0 = fna.c() && fna.o() != 0;
        Drawable mutate = context.getDrawable(R.drawable.reactions_bubble_shadow).mutate();
        this.m0 = mutate;
        int M2 = nm.M(7.0f);
        rect.bottom = M2;
        rect.right = M2;
        rect.top = M2;
        rect.left = M2;
        cke.x(this, mutate, aje.Ee, null, PorterDuff.Mode.MULTIPLY);
        sc8 sc8Var = new sc8(b2, context, this);
        this.b = sc8Var;
        sc8Var.setClipChildren(false);
        sc8Var.setClipToPadding(false);
        byte b4 = 4;
        ih2 ih2Var = new ih2((ViewGroup) this, b4);
        this.d0 = ih2Var;
        sc8Var.i(new jc9(this, b));
        sc8Var.setLayoutManager(ih2Var);
        sc8Var.setOverScrollMode(2);
        va3 va3Var = new va3(this, b4);
        this.e0 = va3Var;
        sc8Var.setAdapter(va3Var);
        sc8Var.l(new pc9(this));
        sc8Var.l(new rc7(this, (byte) 13));
        sc8Var.i(new jc9(this, b2));
        sc8Var.setOnItemClickListener(new i79(this, b3));
        sc8Var.setOnItemLongClickListener(new fc3(this, i));
        addView(sc8Var, nqh.c(-1.0f, -1));
        setClipChildren(false);
        setClipToPadding(false);
        h();
        int paddingTop = (sc8Var.getLayoutParams().height - sc8Var.getPaddingTop()) - sc8Var.getPaddingBottom();
        tc9Var.getLayoutParams().width = paddingTop - nm.M(12.0f);
        tc9Var.getLayoutParams().height = paddingTop;
        if (i == 2 || i == 4) {
            paint.setColor(ro2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(aje.u0(aje.A8, wieVar));
        }
        sy6.e0(i2).n1();
    }

    public static HashSet f(ArrayList arrayList) {
        qfc qfcVar;
        LongSparseArray longSparseArray = new LongSparseArray();
        HashSet hashSet = new HashSet();
        boolean z = true;
        int i = 0;
        while (i < arrayList.size()) {
            xa7 xa7Var = (xa7) arrayList.get(i);
            hashSet.clear();
            if (xa7Var != null && (qfcVar = xa7Var.k.reactions) != null && qfcVar.results != null) {
                for (int i2 = 0; i2 < xa7Var.k.reactions.results.size(); i2++) {
                    if (xa7Var.k.reactions.results.get(i2).chosen) {
                        id9 e = id9.e(xa7Var.k.reactions.results.get(i2).reaction);
                        if (z || longSparseArray.indexOfKey(e.h) >= 0) {
                            hashSet.add(Long.valueOf(e.h));
                            longSparseArray.put(e.h, e);
                        }
                    }
                }
            }
            int i3 = 0;
            while (i3 < longSparseArray.size()) {
                if (!hashSet.contains(Long.valueOf(longSparseArray.keyAt(i3)))) {
                    longSparseArray.removeAt(i3);
                    i3--;
                }
                i3++;
            }
            i++;
            z = false;
        }
        HashSet hashSet2 = new HashSet();
        for (int i4 = 0; i4 < longSparseArray.size(); i4++) {
            if (longSparseArray.valueAt(i4) != null) {
                hashSet2.add((id9) longSparseArray.valueAt(i4));
            }
        }
        return hashSet2;
    }

    public final void a(boolean z) {
        b73 b73Var = this.B0;
        if (b73Var != null) {
            if (!b73Var.r || !z) {
                b73Var.r = true;
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    byte b = 0;
                    ofFloat.addUpdateListener(new w63(b73Var, b));
                    ofFloat.addListener(new z63(b73Var, b));
                    ofFloat.setDuration(150L);
                    ofFloat.start();
                } else {
                    b73Var.f();
                }
            }
            this.B0 = null;
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A8));
        hashSet.add(Integer.valueOf(aje.z8));
        hashSet.add(Integer.valueOf(aje.b5));
    }

    public final void b() {
        b73 b73Var = this.B0;
        if (b73Var != null) {
            b73Var.d();
        }
    }

    public final void c(float f, float f2, float f3, int i, Canvas canvas) {
        h63 h63Var;
        RectF rectF;
        Canvas canvas2;
        float f4;
        if (this.Q0 == 1) {
            return;
        }
        canvas.save();
        boolean z = this.P;
        RectF rectF2 = this.x;
        if (z) {
            float measuredWidth = getMeasuredWidth();
            float f5 = rectF2.top;
            float measuredHeight = getMeasuredHeight();
            h63Var = h63.f;
            canvas.clipRect(0.0f, 0.0f, measuredWidth, (nm.V1(f5, measuredHeight, h63Var.getInterpolation(this.S)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) + 1.0f);
        } else {
            float f6 = rectF2.bottom;
            h63Var = h63.f;
            canvas.clipRect(0.0f, (nm.V1(f6, 0.0f, h63Var.getInterpolation(this.S)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) - 1.0f, getMeasuredWidth(), nm.V1(nm.M(8.0f) + getMeasuredHeight(), getPaddingTop() - d(), h63Var.getInterpolation(this.S)));
        }
        float width = ((ki6.a0 || this.Q) ? this.K : getWidth() - this.K) + this.Y0;
        float paddingTop = this.P ? getPaddingTop() - d() : (getHeight() - getPaddingBottom()) + d();
        int M = nm.M(3.0f);
        Drawable drawable = this.m0;
        drawable.setAlpha(i);
        Paint paint = this.f;
        paint.setAlpha(i);
        float f7 = width - f;
        float f8 = M;
        float f9 = f8 * f2;
        int i2 = (int) (f7 - f9);
        float f10 = paddingTop - f;
        int i3 = (int) (f10 - f9);
        float f11 = width + f;
        int i4 = (int) (f11 + f9);
        float f12 = paddingTop + f;
        drawable.setBounds(i2, i3, i4, (int) (f12 + f9));
        drawable.draw(canvas);
        boolean n0 = this.k0.n0();
        float f13 = paddingTop;
        RectF rectF3 = this.f0;
        if (n0) {
            rectF3.set(f7, f10, f11, f12);
            this.k0.Z(canvas, rectF3, f, getX(), getY(), i, false);
            rectF = rectF3;
            f4 = f;
            canvas2 = canvas;
        } else {
            rectF = rectF3;
            canvas2 = canvas;
            f4 = f;
            if (this.b1 != null) {
                RectF rectF4 = nm.P;
                rectF4.set(f7, f10, f11, f12);
                Rect rect = nm.Q;
                rectF4.round(rect);
                rect.inset(-nm.M(8.0f), -nm.M(8.0f));
                this.b1.setBounds(rect);
                this.b1.setAlpha(paint.getAlpha());
                this.b1.draw(canvas2);
            } else {
                canvas2.drawCircle(width, f13, f4, paint);
            }
        }
        boolean z2 = ki6.a0;
        float f14 = this.I;
        float width2 = this.Y0 + this.Z0 + ((z2 || this.Q) ? this.K - f14 : (getWidth() - this.K) + f14);
        boolean z3 = this.P;
        float f15 = this.J;
        float V1 = nm.V1(z3 ? (getPaddingTop() - d()) - nm.M(16.0f) : ((getHeight() - f15) - f8) + d(), (f15 + f8) - d(), h63Var.getInterpolation(this.S));
        float f16 = (-nm.M(1.0f)) * f2;
        drawable.setBounds((int) ((width2 - f4) - f16), (int) ((V1 - f4) - f16), (int) (width2 + f4 + f16), (int) (f4 + V1 + f16));
        drawable.draw(canvas2);
        if (this.k0.n0()) {
            rectF.set(width2 - f3, V1 - f3, width2 + f3, V1 + f3);
            Canvas canvas3 = canvas2;
            this.k0.Z(canvas3, rectF, f3, getX(), getY(), i, false);
            canvas2 = canvas3;
        } else if (this.c1 != null) {
            RectF rectF5 = nm.P;
            rectF5.set(width2 - f3, V1 - f3, width2 + f3, V1 + f3);
            Rect rect2 = nm.Q;
            rectF5.round(rect2);
            rect2.inset(-nm.M(8.0f), -nm.M(8.0f));
            this.c1.setBounds(rect2);
            this.c1.setAlpha(paint.getAlpha());
            this.c1.draw(canvas2);
        } else {
            canvas2.drawCircle(width2, V1, f3, paint);
        }
        canvas2.restore();
        drawable.setAlpha(yv7.d4);
        paint.setAlpha(yv7.d4);
    }

    public final float d() {
        return (int) (getPullingLeftProgress() * nm.M(6.0f));
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            if (vubVar.id != this.O || getVisibility() == 0 || (vubVar.available_reactions instanceof swb)) {
                return;
            }
            m(this.L, null, true);
            setVisibility(0);
            p(false);
            return;
        }
        if (i != yv7.r4) {
            if (i == yv7.A3) {
                m(this.L, null, true);
            }
        } else if (this.Q0 == 4) {
            invalidate();
            sc8 sc8Var = this.b;
            sc8Var.invalidate();
            sc8Var.n1();
            for (int i3 = 0; i3 < sc8Var.getChildCount(); i3++) {
                View childAt = sc8Var.getChildAt(i3);
                if (childAt instanceof tc9) {
                    tc9 tc9Var = (tc9) childAt;
                    tc9Var.a.invalidate();
                    tc9Var.b.invalidate();
                } else {
                    childAt.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x08d9  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float width;
        float f;
        float max;
        float f2;
        float f3;
        byte b;
        float f4;
        RectF rectF;
        int i;
        float f5;
        int i2;
        RectF rectF2;
        float f6;
        boolean n;
        RectF rectF3;
        int i3;
        int i4;
        float f7;
        float f8;
        int U;
        float f9;
        float f10;
        float x;
        float scaleX;
        float f11;
        float f12;
        cn cnVar;
        tm tmVar;
        int i5;
        uc9 uc9Var;
        Canvas canvas2 = canvas;
        long min = Math.min(16L, System.currentTimeMillis() - this.T);
        this.T = System.currentTimeMillis();
        boolean z = this.R;
        float f13 = this.S;
        if (z) {
            if (f13 != 1.0f) {
                this.S = ss6.B(min, 220.0f, f13, 1.0f);
                invalidate();
            }
        } else if (f13 != 0.0f) {
            this.S = mq1.v(min, 220.0f, f13, 0.0f);
            invalidate();
        }
        kd6 kd6Var = this.V0;
        if (kd6Var != null) {
            kd6Var.setTranslationY(-d());
        }
        float max2 = (Math.max(0.25f, Math.min(this.w, 1.0f)) - 0.25f) / 0.75f;
        float f14 = this.I * max2;
        float f15 = this.J * max2;
        HashSet hashSet = this.H0;
        hashSet.clear();
        HashSet hashSet2 = this.G0;
        hashSet.addAll(hashSet2);
        hashSet2.clear();
        if (this.g1) {
            invalidate();
        }
        id9 id9Var = this.p0;
        byte b2 = this.Q0;
        if (id9Var != null && b2 != 5 && ((uc9Var = this.k0) == null || uc9Var.J())) {
            float f16 = this.r0;
            if (f16 != 1.0f) {
                float longPressTimeout = (16.0f / (this.p0.a ? ViewConfiguration.getLongPressTimeout() : 1500.0f)) + f16;
                this.r0 = longPressTimeout;
                if (longPressTimeout >= 1.0f) {
                    this.r0 = 1.0f;
                }
                invalidate();
            }
        }
        id9 id9Var2 = this.p0;
        if (id9Var2 == null || !id9Var2.a) {
            float f17 = this.r0;
            this.t0 = (f17 * 2.0f) + 1.0f;
            this.u0 = 1.0f - (f17 * 0.15f);
        } else {
            this.t0 = 1.0f;
            this.u0 = 1.0f;
        }
        int save = canvas2.save();
        if (ki6.a0 || this.Q) {
            width = getWidth();
            f = 0.125f;
        } else {
            width = getWidth();
            f = 0.875f;
        }
        float f18 = width * f;
        float f19 = this.w;
        if (f19 != 1.0f) {
            canvas2.scale(f19, f19, f18, getHeight() / 2.0f);
        }
        if (ki6.a0 || this.Q) {
            max = Math.max(0.25f, this.w);
            f2 = 0.0f;
        } else {
            f2 = 1.0f - Math.max(0.25f, this.w);
            max = 1.0f;
        }
        float pullingLeftProgress = getPullingLeftProgress();
        float d = d();
        nf2 nf2Var = this.i1;
        if (nf2Var != null) {
            nf2Var.setExpandSize(d);
        }
        float width2 = (getWidth() - getPaddingRight()) * Math.min(1.0f, f2);
        float topOffset = getTopOffset();
        float paddingTop = getPaddingTop();
        sc8 sc8Var = this.b;
        float f20 = f2;
        float f21 = max;
        RectF rectF4 = this.x;
        rectF4.set(getPaddingLeft() + width2, (((1.0f - this.u0) * sc8Var.getMeasuredHeight()) + paddingTop) - d, (getWidth() - getPaddingRight()) * max, (getHeight() - getPaddingBottom()) + d);
        this.H = h50.c(d, 2.0f, rectF4.height() - topOffset, 2.0f);
        if (b2 != 1) {
            f3 = 255.0f;
            int i6 = (int) (Utilities.i(1.0f - (this.A0 / 0.05f), 1.0f, 0.0f) * 255.0f);
            Drawable drawable = this.m0;
            drawable.setAlpha(i6);
            float paddingLeft = getPaddingLeft();
            int width3 = getWidth() - getPaddingRight();
            Rect rect = this.l0;
            int i7 = (int) d;
            drawable.setBounds((int) ((((width3 + rect.right) * f20) + paddingLeft) - rect.left), (getPaddingTop() - rect.top) - i7, (int) (((getWidth() - getPaddingRight()) + rect.right) * f21), (getHeight() - getPaddingBottom()) + rect.bottom + i7);
            if (this.a1 == null) {
                drawable.draw(canvas2);
            }
        } else {
            f3 = 255.0f;
        }
        canvas2.restoreToCount(save);
        if (this.h1) {
            b = b2;
            f4 = f18;
            rectF = rectF4;
            i = 1;
            f5 = 2.0f;
        } else {
            int save2 = canvas2.save();
            float f22 = this.w;
            if (f22 != 1.0f) {
                f5 = 2.0f;
                canvas2.scale(f22, f22, f18, getHeight() / 2.0f);
            } else {
                f5 = 2.0f;
            }
            if (b2 == 1 || this.k0.n0()) {
                i5 = save2;
                b = b2;
                rectF = rectF4;
                f4 = f18;
                i = 1;
                this.k0.Z(canvas, rectF, this.H, getX(), getY(), yv7.d4, false);
                canvas2 = canvas;
            } else {
                in0 in0Var = this.a1;
                Paint paint = this.f;
                if (in0Var != null) {
                    Rect rect2 = nm.Q;
                    rectF4.round(rect2);
                    rect2.inset(-nm.M(8.0f), -nm.M(8.0f));
                    this.a1.setBounds(rect2);
                    this.a1.setAlpha(paint.getAlpha());
                    this.a1.draw(canvas2);
                } else {
                    float f23 = this.H;
                    canvas2.drawRoundRect(rectF4, f23, f23, paint);
                }
                i5 = save2;
                b = b2;
                f4 = f18;
                rectF = rectF4;
                i = 1;
            }
            if (this.g0) {
                Iterator it = this.h0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        float f24 = this.H;
                        float l = Utilities.l(1.0f - getPullingLeftProgress());
                        if (this.m1 == null) {
                            this.m1 = new Paint(i);
                        }
                        if (this.n1 == null) {
                            this.n1 = new Matrix();
                        }
                        if (this.o1 == null) {
                            int u0 = aje.u0(aje.sk, this.o0);
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, nm.M(64.0f), 0.0f, new int[]{u0, aje.q1(0.0f, u0)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            this.o1 = linearGradient;
                            this.m1.setShader(linearGradient);
                        }
                        this.n1.reset();
                        this.n1.postTranslate(rectF.left, rectF.top);
                        this.o1.setLocalMatrix(this.n1);
                        this.m1.setAlpha((int) (l * f3));
                        canvas2.drawRoundRect(rectF, f24, f24, this.m1);
                    } else if (((id9) it.next()).a) {
                        break;
                    }
                }
            }
            canvas2.restoreToCount(i5);
        }
        this.y.rewind();
        Path path = this.y;
        float f25 = this.H;
        path.addRoundRect(rectF, f25, f25, Path.Direction.CW);
        int save3 = canvas2.save();
        float f26 = this.w;
        if (f26 != 1.0f) {
            canvas2.scale(f26, f26, f4, getHeight() / f5);
        }
        if (this.w != 0.0f) {
            byte b3 = b;
            if (getAlpha() == 1.0f || b3 == 5) {
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                while (i8 < sc8Var.getChildCount()) {
                    View childAt = sc8Var.getChildAt(i8);
                    boolean z2 = i;
                    if (this.w != 1.0f && fna.j()) {
                        i10 = (int) (Math.abs((((childAt.getMeasuredWidth() / f5) + childAt.getLeft()) / sc8Var.getMeasuredWidth()) - 0.8f) * 200.0f);
                    }
                    RectF rectF5 = rectF;
                    if (childAt instanceof tc9) {
                        tc9 tc9Var = (tc9) sc8Var.getChildAt(i8);
                        if (this.F0 != 0.0f) {
                            i4 = i8;
                            f10 = nm.M(46.0f) * Utilities.i(tc9Var.getLeft() / (getMeasuredWidth() - nm.M(34.0f)), 1.0f, 0.0f) * getPullingLeftProgress();
                        } else {
                            i4 = i8;
                            f10 = 0.0f;
                        }
                        id9 id9Var3 = tc9Var.e;
                        sc9 sc9Var = tc9Var.a;
                        float f27 = f10;
                        sc9 sc9Var2 = tc9Var.b;
                        sc9 sc9Var3 = tc9Var.c;
                        f7 = f15;
                        if (id9Var3.equals(this.p0)) {
                            sc9 sc9Var4 = sc9Var2.getVisibility() == 0 ? sc9Var2 : sc9Var;
                            tc9Var.setPivotX(tc9Var.getMeasuredWidth() >> 1);
                            tc9Var.setPivotY(sc9Var4.getY() + sc9Var4.getMeasuredHeight());
                            tc9Var.setScaleX(this.t0);
                            tc9Var.setScaleY(this.t0);
                            if (!this.v0) {
                                if (this.U == null) {
                                    sc9Var3.setVisibility(0);
                                    sc9Var3.setAlpha(1.0f);
                                    if (sc9Var3.getImageReceiver().A() || ((cnVar = sc9Var3.e) != null && (tmVar = cnVar.k) != null && tmVar.A())) {
                                        sc9Var4.setAlpha(0.0f);
                                    }
                                    f12 = 1.0f;
                                } else {
                                    f12 = 1.0f;
                                    sc9Var3.setAlpha(1.0f - this.s0);
                                    sc9Var4.setAlpha(this.s0);
                                }
                                if (this.r0 == f12) {
                                    this.v0 = z2;
                                    if (System.currentTimeMillis() - this.w0 > 300) {
                                        this.w0 = System.currentTimeMillis();
                                        i3 = save3;
                                        this.k0.B(tc9Var, tc9Var.e, true, false);
                                        canvas2.save();
                                        x = tc9Var.getX() + sc8Var.getX();
                                        scaleX = ((tc9Var.getScaleX() * tc9Var.getMeasuredWidth()) - tc9Var.getMeasuredWidth()) / f5;
                                        f11 = x - scaleX;
                                        if (f11 >= 0.0f && tc9Var.getTranslationX() >= 0.0f) {
                                            tc9Var.setTranslationX((-f11) - f27);
                                        } else if (tc9Var.getMeasuredWidth() + x + scaleX > getMeasuredWidth() || tc9Var.getTranslationX() > 0.0f) {
                                            tc9Var.setTranslationX(0.0f - f27);
                                        } else {
                                            tc9Var.setTranslationX((((getMeasuredWidth() - x) - tc9Var.getMeasuredWidth()) - scaleX) - f27);
                                        }
                                        canvas2.translate(tc9Var.getX() + sc8Var.getX(), tc9Var.getY() + sc8Var.getY());
                                        canvas2.scale(tc9Var.getScaleX(), tc9Var.getScaleY(), tc9Var.getPivotX(), tc9Var.getPivotY());
                                        tc9Var.draw(canvas2);
                                        canvas2.restore();
                                    }
                                }
                            }
                            i3 = save3;
                            canvas2.save();
                            x = tc9Var.getX() + sc8Var.getX();
                            scaleX = ((tc9Var.getScaleX() * tc9Var.getMeasuredWidth()) - tc9Var.getMeasuredWidth()) / f5;
                            f11 = x - scaleX;
                            if (f11 >= 0.0f) {
                            }
                            if (tc9Var.getMeasuredWidth() + x + scaleX > getMeasuredWidth()) {
                            }
                            tc9Var.setTranslationX(0.0f - f27);
                            canvas2.translate(tc9Var.getX() + sc8Var.getX(), tc9Var.getY() + sc8Var.getY());
                            canvas2.scale(tc9Var.getScaleX(), tc9Var.getScaleY(), tc9Var.getPivotX(), tc9Var.getPivotY());
                            tc9Var.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i3 = save3;
                            int U2 = RecyclerView.U(tc9Var);
                            float measuredWidth = (((this.t0 - 1.0f) * tc9Var.getMeasuredWidth()) / 3.0f) - ((Math.abs(this.q0 - U2) - 1) * ((1.0f - this.u0) * tc9Var.getMeasuredWidth()));
                            if (U2 < this.q0) {
                                tc9Var.setPivotX(0.0f);
                                tc9Var.setTranslationX(-measuredWidth);
                            } else {
                                tc9Var.setPivotX(tc9Var.getMeasuredWidth() - f27);
                                tc9Var.setTranslationX(measuredWidth - f27);
                            }
                            tc9Var.setPivotY(sc9Var.getY() + sc9Var.getMeasuredHeight());
                            tc9Var.setScaleX(this.u0);
                            tc9Var.setScaleY(this.u0);
                            sc9Var3.setVisibility(4);
                            sc9Var.setAlpha(1.0f);
                        }
                        if (childAt.getLeft() > i9) {
                            i9 = childAt.getLeft();
                        }
                        if (!this.R0 && (!tc9Var.r || sc9Var.getImageReceiver().x() != null)) {
                            if ((tc9Var.getMeasuredWidth() / f5) + tc9Var.getX() > 0.0f && (tc9Var.getMeasuredWidth() / f5) + tc9Var.getX() < sc8Var.getWidth()) {
                                if (!hashSet.contains(tc9Var)) {
                                    tc9Var.b(i10);
                                    i10 += 30;
                                }
                                hashSet2.add(tc9Var);
                            } else if (!tc9Var.n) {
                                tc9Var.c();
                            }
                        }
                    } else {
                        i3 = save3;
                        i4 = i8;
                        f7 = f15;
                        if (childAt == this.V) {
                            if ((childAt.getMeasuredWidth() / f5) + childAt.getX() <= 0.0f || (childAt.getMeasuredWidth() / f5) + childAt.getX() >= sc8Var.getWidth()) {
                                qt8 qt8Var = this.y0;
                                f8 = 0.0f;
                                qt8Var.setScaleX(0.0f);
                                qt8Var.setScaleY(0.0f);
                                if (childAt == this.W) {
                                    if ((childAt.getMeasuredWidth() / f5) + childAt.getX() <= f8 || (childAt.getMeasuredWidth() / f5) + childAt.getX() >= sc8Var.getWidth()) {
                                        f73 f73Var = this.z0;
                                        f73Var.setScaleX(0.0f);
                                        f73Var.setScaleY(0.0f);
                                        ((vc9) f73Var.c).W.invalidate();
                                        ValueAnimator valueAnimator = (ValueAnimator) f73Var.b;
                                        if (valueAnimator != null) {
                                            valueAnimator.cancel();
                                        }
                                    } else {
                                        if (!hashSet.contains(childAt)) {
                                            if (this.w != 1.0f) {
                                                f73 f73Var2 = this.z0;
                                                f73Var2.setScaleX(0.0f);
                                                f73Var2.setScaleY(0.0f);
                                                ((vc9) f73Var2.c).W.invalidate();
                                                ValueAnimator valueAnimator2 = (ValueAnimator) f73Var2.b;
                                                if (valueAnimator2 != null) {
                                                    valueAnimator2.cancel();
                                                }
                                            }
                                            f73 f73Var3 = this.z0;
                                            boolean z3 = crh.e(8200) || fna.o() >= 1;
                                            f73Var3.invalidate();
                                            ValueAnimator valueAnimator3 = (ValueAnimator) f73Var3.b;
                                            if (valueAnimator3 != null) {
                                                valueAnimator3.removeAllListeners();
                                                ((ValueAnimator) f73Var3.b).cancel();
                                            }
                                            if (z3) {
                                                ValueAnimator ofFloat = ValueAnimator.ofFloat(f73Var3.getScaleX(), 1.0f);
                                                f73Var3.b = ofFloat;
                                                ofFloat.setInterpolator(nm.H);
                                                ((ValueAnimator) f73Var3.b).addUpdateListener(new py8(f73Var3, (byte) 12));
                                                ((ValueAnimator) f73Var3.b).setStartDelay((long) (i10 * ((vc9) f73Var3.c).c));
                                                ((ValueAnimator) f73Var3.b).setDuration(300L);
                                                ((ValueAnimator) f73Var3.b).start();
                                            } else {
                                                f73Var3.setScaleX(1.0f);
                                                f73Var3.setScaleY(1.0f);
                                            }
                                            i10 += 30;
                                        }
                                        hashSet2.add(childAt);
                                    }
                                }
                                U = RecyclerView.U(childAt);
                                float measuredWidth2 = (((this.t0 - 1.0f) * childAt.getMeasuredWidth()) / 3.0f) - (((1.0f - this.u0) * childAt.getMeasuredWidth()) * (Math.abs(this.q0 - U) - 1));
                                if (U >= this.q0) {
                                    childAt.setPivotX(0.0f);
                                    childAt.setTranslationX(-measuredWidth2);
                                } else {
                                    childAt.setPivotX(childAt.getMeasuredWidth());
                                    childAt.setTranslationX(measuredWidth2);
                                }
                                childAt.setScaleX(this.u0);
                                childAt.setScaleY(this.u0);
                            } else {
                                if (!hashSet.contains(childAt)) {
                                    if (this.w != 1.0f) {
                                        qt8 qt8Var2 = this.y0;
                                        f9 = 0.0f;
                                        qt8Var2.setScaleX(0.0f);
                                        qt8Var2.setScaleY(0.0f);
                                    } else {
                                        f9 = 0.0f;
                                    }
                                    qt8 qt8Var3 = this.y0;
                                    uf1 uf1Var = qt8Var3.N;
                                    if (uf1Var != null) {
                                        uf1Var.g = f9;
                                        uf1Var.j = false;
                                    }
                                    qt8Var3.invalidate();
                                    qt8Var3.animate().scaleX(1.1f).scaleY(1.1f).setStartDelay(i10).setInterpolator(nm.H).setDuration(300L);
                                    i10 += 30;
                                }
                                hashSet2.add(childAt);
                            }
                        }
                        f8 = 0.0f;
                        if (childAt == this.W) {
                        }
                        U = RecyclerView.U(childAt);
                        float measuredWidth22 = (((this.t0 - 1.0f) * childAt.getMeasuredWidth()) / 3.0f) - (((1.0f - this.u0) * childAt.getMeasuredWidth()) * (Math.abs(this.q0 - U) - 1));
                        if (U >= this.q0) {
                        }
                        childAt.setScaleX(this.u0);
                        childAt.setScaleY(this.u0);
                    }
                    i8 = i4 + 1;
                    rectF = rectF5;
                    save3 = i3;
                    f15 = f7;
                    i = 1;
                }
                i2 = save3;
                rectF2 = rectF;
                f6 = f15;
                tc9 tc9Var2 = this.D0;
                if (pullingLeftProgress > 0.0f) {
                    float pullingLeftProgress2 = getPullingLeftProgress();
                    int measuredWidth3 = tc9Var2.getMeasuredWidth() - nm.M(f5);
                    float f28 = i9 + measuredWidth3;
                    float i11 = Utilities.i(f28 / (getMeasuredWidth() - tc9Var2.getMeasuredWidth()), 1.0f, 0.0f) * pullingLeftProgress2 * measuredWidth3;
                    if (tc9Var2.getTag() == null) {
                        tc9Var2.setTag(Float.valueOf(1.0f));
                        tc9Var2.c();
                        tc9Var2.b(0);
                    }
                    float i12 = Utilities.i(pullingLeftProgress2, 1.0f, 0.0f);
                    tc9Var2.setScaleX(i12);
                    tc9Var2.setScaleY(i12);
                    i = 1;
                    tc9Var2.setTranslationX(((sc8Var.getX() + f28) - i11) + (-((b3 == 1 || b3 == 2) ? nm.M(8.0f) : nm.M(20.0f))));
                    if (tc9Var2.getVisibility() != 0) {
                        tc9Var2.setVisibility(0);
                    }
                } else {
                    i = 1;
                    if (tc9Var2.getVisibility() != 8 && this.S0) {
                        tc9Var2.setVisibility(8);
                    }
                    if (tc9Var2.getTag() != null) {
                        tc9Var2.setTag(null);
                    }
                }
                if (!this.h1 && this.B0 != null) {
                    int h = (int) rh4.h(1.0f, this.A0, Utilities.i(1.0f - (this.A0 / 0.2f), 1.0f, 0.0f), f3);
                    canvas2.save();
                    c(f14, max2, f6, h, canvas2);
                    canvas2.restore();
                    return;
                }
                float f29 = f6;
                n = n();
                if (!n) {
                    canvas2.clipPath(this.y);
                }
                canvas2.translate((1.0f - this.w) * getWidth() * ((!ki6.a0 || this.Q) ? -1 : i), 0.0f);
                sc8Var.setTranslationX(-width2);
                super.dispatchDraw(canvas);
                if (!n) {
                    Paint paint2 = this.h;
                    if (paint2 != null) {
                        paint2.setAlpha((int) (Utilities.i(this.r * this.w, 1.0f, 0.0f) * 255.0f));
                        rectF3 = rectF2;
                        canvas2.drawRect(rectF3, paint2);
                    } else {
                        rectF3 = rectF2;
                    }
                    Paint paint3 = this.n;
                    if (paint3 != null) {
                        paint3.setAlpha((int) (Utilities.i(this.s * this.w, 1.0f, 0.0f) * 255.0f));
                        canvas2.drawRect(rectF3, paint3);
                    }
                }
                canvas2.restoreToCount(i2);
                c(f14, max2, f29, yv7.d4, canvas2);
                invalidate();
            }
        }
        i2 = save3;
        rectF2 = rectF;
        f6 = f15;
        if (!this.h1) {
        }
        float f292 = f6;
        n = n();
        if (!n) {
        }
        canvas2.translate((1.0f - this.w) * getWidth() * ((!ki6.a0 || this.Q) ? -1 : i), 0.0f);
        sc8Var.setTranslationX(-width2);
        super.dispatchDraw(canvas);
        if (!n) {
        }
        canvas2.restoreToCount(i2);
        c(f14, max2, f292, yv7.d4, canvas2);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() < 0.5f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(ArrayList arrayList) {
        HashSet hashSet = new HashSet();
        int i = 0;
        byte b = this.Q0;
        if (b == 4) {
            Iterator it = this.h0.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                id9 id9Var = (id9) it.next();
                if (!hashSet.contains(id9Var)) {
                    hashSet.add(id9Var);
                    arrayList.add(id9Var);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
            }
            ArrayList arrayList2 = sy6.e0(this.N).n;
            while (i < arrayList2.size()) {
                id9 b2 = id9.b((dqb) arrayList2.get(i));
                if (!hashSet.contains(b2)) {
                    hashSet.add(b2);
                    arrayList.add(b2);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
                i++;
            }
            return;
        }
        if (!this.I0 || b == 4) {
            int i3 = this.N;
            if (b != 3) {
                ArrayList arrayList3 = sy6.e0(i3).n;
                while (i < arrayList3.size()) {
                    arrayList.add(id9.b((dqb) arrayList3.get(i)));
                    i++;
                }
                return;
            }
            ArrayList arrayList4 = sy6.e0(i3).K1;
            int i4 = 0;
            while (i < arrayList4.size()) {
                id9 e = id9.e((TLRPC.Reaction) arrayList4.get(i));
                if (!hashSet.contains(e)) {
                    hashSet.add(e);
                    arrayList.add(e);
                    i4++;
                }
                if (i4 == 16) {
                    return;
                } else {
                    i++;
                }
            }
            return;
        }
        int i5 = this.N;
        if (b == 5) {
            cad G0 = gj7.w1(i5).G0();
            if (G0 != null) {
                while (i < G0.effects.size()) {
                    id9 d = id9.d(G0.effects.get(i));
                    if (!hashSet.contains(d)) {
                        hashSet.add(d);
                        arrayList.add(d);
                    }
                    i++;
                }
                return;
            }
            return;
        }
        ArrayList arrayList5 = b == 3 ? sy6.e0(i5).K1 : sy6.e0(i5).J1;
        if (b == 3) {
            pdd L1 = gj7.w1(this.N).L1(0L, false);
            if (L1 != null) {
                for (int i6 = 0; i6 < L1.tags.size(); i6++) {
                    id9 e2 = id9.e(L1.tags.get(i6).reaction);
                    if (!hashSet.contains(e2)) {
                        hashSet.add(e2);
                        arrayList.add(e2);
                    }
                }
            }
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                id9 e3 = id9.e((TLRPC.Reaction) arrayList5.get(i7));
                if (!hashSet.contains(e3)) {
                    hashSet.add(e3);
                    arrayList.add(e3);
                }
            }
        } else {
            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                id9 e4 = id9.e((TLRPC.Reaction) arrayList5.get(i8));
                if (!hashSet.contains(e4) && (b == 3 || b6f.h(this.N).p() || e4.g == 0)) {
                    hashSet.add(e4);
                    arrayList.add(e4);
                }
            }
        }
        if (b != 3 || b6f.h(this.N).p()) {
            ArrayList arrayList6 = sy6.e0(this.N).I1;
            for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                id9 e5 = id9.e((TLRPC.Reaction) arrayList6.get(i9));
                if (!hashSet.contains(e5)) {
                    hashSet.add(e5);
                    arrayList.add(e5);
                }
            }
            ArrayList arrayList7 = sy6.e0(this.N).n;
            while (i < arrayList7.size()) {
                id9 b3 = id9.b((dqb) arrayList7.get(i));
                if (!hashSet.contains(b3)) {
                    hashSet.add(b3);
                    arrayList.add(b3);
                }
                i++;
            }
        }
    }

    public void g() {
        int i = 0;
        while (true) {
            sc8 sc8Var = this.b;
            if (i >= sc8Var.getChildCount()) {
                return;
            }
            View childAt = sc8Var.getChildAt(i);
            if (childAt instanceof tc9) {
                ((tc9) childAt).b.invalidate();
            }
            i++;
        }
    }

    public uc9 getDelegate() {
        return this.k0;
    }

    public int getHintTextWidth() {
        return this.W0;
    }

    public int getItemsCount() {
        return (n() ? 1 : 0) + this.a0.size() + 1;
    }

    public float getPullingLeftProgress() {
        return Utilities.i(this.F0 / nm.M(42.0f), 2.0f, 0.0f);
    }

    public b73 getReactionsWindow() {
        return this.B0;
    }

    public String getSelectedEmoji() {
        TLRPC.Document e;
        HashSet hashSet = this.h0;
        if (hashSet.isEmpty()) {
            return "";
        }
        id9 id9Var = (id9) hashSet.iterator().next();
        long j = id9Var.g;
        String str = null;
        if (j != 0 && (e = cn.e(this.N, j)) != null) {
            str = xa7.W(e, null, null);
        }
        if (TextUtils.isEmpty(str)) {
            str = id9Var.f;
        }
        return TextUtils.isEmpty(str) ? "👍" : str;
    }

    public HashSet<id9> getSelectedReactions() {
        return this.h0;
    }

    public float getTopOffset() {
        if (this.U0) {
            return ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin;
        }
        return 0.0f;
    }

    public int getTotalWidth() {
        int itemsCount = getItemsCount();
        if (n()) {
            return (nm.M(36.0f) * itemsCount) - nm.M(4.0f);
        }
        return nm.M(16.0f) + mq1.i(itemsCount, 1, nm.M(2.0f), nm.M(36.0f) * itemsCount);
    }

    public List<id9> getVisibleReactionsList() {
        return this.a0;
    }

    public int getWindowType() {
        byte b = this.Q0;
        if (b == 4) {
            return 13;
        }
        if (b == 3) {
            return 11;
        }
        if (b == 5) {
            return 14;
        }
        return this.J0 ? 8 : 1;
    }

    public View getWindowView() {
        b73 b73Var = this.B0;
        if (b73Var == null) {
            return null;
        }
        return b73Var.c;
    }

    public final void h() {
        int M = nm.M(24.0f);
        float height = getHeight() / 2.0f;
        int v0 = aje.v0(null, aje.A8, false);
        this.f1 = v0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.h.setShader(new LinearGradient(0.0f, height, M, height, v0, 0, tileMode));
        this.n.setShader(new LinearGradient(getWidth(), height, getWidth() - M, height, v0, 0, tileMode));
        invalidate();
    }

    public final void i(View view, id9 id9Var, boolean z) {
        uc9 uc9Var = this.k0;
        if (uc9Var != null) {
            uc9Var.B(view, id9Var, z, true);
        }
        if (this.Q0 == 5) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    public final void k() {
        this.S0 = true;
        this.q0 = 0;
        this.r0 = 0.0f;
        this.F0 = 0.0f;
        this.p0 = null;
        this.v0 = false;
        ic9 ic9Var = new ic9(this, (byte) 1);
        sc8 sc8Var = this.b;
        nm.e0(sc8Var, ic9Var);
        this.G0.clear();
        sc8Var.invalidate();
        u6a u6aVar = this.W;
        if (u6aVar != null) {
            u6aVar.invalidate();
        }
        invalidate();
    }

    public final void l(kn0 kn0Var, nn0 nn0Var) {
        this.d1 = kn0Var;
        this.e1 = nn0Var;
        in0 c = kn0Var.c(this, null, true);
        c.q(nn0Var);
        vs8.s(c, nm.M(24.0f), 8.0f);
        this.a1 = c;
        in0 c2 = kn0Var.c(this, null, true);
        c2.q(nn0Var);
        vs8.s(c2, nm.M(8.0f), 8.0f);
        this.b1 = c2;
        in0 c3 = kn0Var.c(this, null, true);
        c3.q(nn0Var);
        vs8.s(c3, nm.M(4.0f), 8.0f);
        this.c1 = c3;
    }

    public final void m(xa7 xa7Var, vub vubVar, boolean z) {
        int i;
        vub vubVar2;
        qfc qfcVar;
        TLRPC.Message message;
        qfc qfcVar2;
        this.L = xa7Var;
        if (xa7Var == null || (message = xa7Var.k) == null || (qfcVar2 = message.reactions) == null) {
            i = 0;
        } else {
            ArrayList<TLRPC.ReactionCount> arrayList = qfcVar2.results;
            int size = arrayList.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                TLRPC.ReactionCount reactionCount = arrayList.get(i2);
                i2++;
                if (!(reactionCount.reaction instanceof TLRPC.TL_reactionPaid)) {
                    i++;
                }
            }
        }
        byte b = this.Q0;
        this.M = b == 0 && this.L != null && i >= gj7.w1(this.N).Q0(xa7.E0(this.L.k));
        this.E0 = b == 0 && this.L != null && pe2.V(gj7.w1(this.N).O0(Long.valueOf(-xa7.E0(this.L.k))));
        ArrayList arrayList2 = new ArrayList();
        if (xa7Var == null || !xa7Var.x3()) {
            vubVar2 = vubVar;
        } else {
            vubVar2 = gj7.w1(this.N).P0(-xa7Var.d1());
            if (vubVar2 == null) {
                this.O = -xa7Var.d1();
                gj7.w1(this.N).j3(0, -xa7Var.d1(), true);
                setVisibility(4);
                return;
            }
        }
        this.g0 = false;
        if (b == 3) {
            this.I0 = b6f.h(this.N).p();
            e(arrayList2);
        } else if (b == 5) {
            this.I0 = true;
            e(arrayList2);
        } else if (this.M) {
            this.I0 = false;
            if (vubVar2 != null && vubVar2.paid_reactions_available) {
                this.g0 = true;
                id9 id9Var = new id9();
                id9Var.a = true;
                arrayList2.add(id9Var);
            }
            ArrayList<TLRPC.ReactionCount> arrayList3 = this.L.k.reactions.results;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                TLRPC.ReactionCount reactionCount2 = arrayList3.get(i3);
                i3++;
                arrayList2.add(id9.e(reactionCount2.reaction));
            }
        } else if (vubVar2 != null) {
            if (vubVar2.paid_reactions_available) {
                this.g0 = true;
                id9 id9Var2 = new id9();
                id9Var2.a = true;
                arrayList2.add(id9Var2);
            }
            qwb qwbVar = vubVar2.available_reactions;
            if (qwbVar instanceof rwb) {
                tub O0 = gj7.w1(this.N).O0(Long.valueOf(vubVar2.id));
                if (O0 == null || pe2.V(O0)) {
                    this.I0 = false;
                } else {
                    this.I0 = true;
                }
                e(arrayList2);
            } else if (qwbVar instanceof twb) {
                ArrayList<TLRPC.Reaction> arrayList4 = ((twb) qwbVar).reactions;
                int size3 = arrayList4.size();
                int i4 = 0;
                while (i4 < size3) {
                    TLRPC.Reaction reaction = arrayList4.get(i4);
                    i4++;
                    TLRPC.Reaction reaction2 = reaction;
                    ArrayList arrayList5 = sy6.e0(this.N).n;
                    int size4 = arrayList5.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size4) {
                            Object obj = arrayList5.get(i5);
                            i5++;
                            dqb dqbVar = (dqb) obj;
                            if (!(reaction2 instanceof TLRPC.TL_reactionEmoji) || !dqbVar.reaction.equals(((TLRPC.TL_reactionEmoji) reaction2).emoticon)) {
                                if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                    arrayList2.add(id9.e(reaction2));
                                    break;
                                }
                            } else {
                                arrayList2.add(id9.e(reaction2));
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            this.I0 = true;
            e(arrayList2);
        }
        HashSet hashSet = new HashSet();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            if (hashSet.contains(arrayList2.get(i6))) {
                i6--;
                arrayList2.remove(i6);
            } else {
                hashSet.add((id9) arrayList2.get(i6));
            }
            i6++;
        }
        this.J0 = !this.M && ((!this.I0 && arrayList2.size() > 16) || (this.I0 && !b6f.h(this.N).p() && gj7.w1(this.N).T3()));
        if (b == 3 && !b6f.h(this.N).p()) {
            this.J0 = false;
        }
        if (b == 4) {
            this.J0 = true;
        }
        ArrayList arrayList6 = this.a0;
        arrayList6.clear();
        if (n()) {
            int M = (nm.q.x - nm.M(36.0f)) / nm.M(34.0f);
            if (M > 7) {
                M = 7;
            }
            int i7 = 0;
            if (M < 1) {
                M = 1;
            }
            while (i7 < Math.min(arrayList2.size(), M)) {
                arrayList6.add((id9) arrayList2.get(i7));
                i7++;
            }
            if (i7 < arrayList2.size()) {
                this.D0.d(-1, (id9) arrayList2.get(i7));
            }
        } else {
            arrayList6.addAll(arrayList2);
        }
        this.K0 = true;
        for (int i8 = 0; i8 < arrayList6.size(); i8++) {
            if (((id9) arrayList6.get(i8)).g != 0) {
                this.K0 = false;
            }
        }
        ArrayList arrayList7 = this.c0;
        arrayList7.clear();
        arrayList7.addAll(arrayList2);
        if (arrayList2.size() * (((getLayoutParams().height - ((int) getTopOffset())) - getPaddingTop()) - getPaddingBottom()) < nm.M(200.0f)) {
            getLayoutParams().width = -2;
        }
        va3 va3Var = this.e0;
        vc9 vc9Var = (vc9) va3Var.e;
        ArrayList arrayList8 = vc9Var.e;
        ArrayList arrayList9 = vc9Var.a0;
        ArrayList arrayList10 = vc9Var.d;
        arrayList8.clear();
        arrayList8.addAll(arrayList10);
        arrayList10.clear();
        for (int i9 = 0; i9 < arrayList9.size(); i9++) {
            id9 id9Var3 = (id9) arrayList9.get(i9);
            arrayList10.add(new mc9(id9Var3.f == null ? 3 : 0, id9Var3));
        }
        if (!vc9Var.b0.isEmpty() && !gj7.w1(vc9Var.N).T3()) {
            arrayList10.add(new mc9(1, null));
        }
        if (vc9Var.n()) {
            arrayList10.add(new mc9(2, null));
        }
        if (z) {
            va3Var.E(arrayList8, arrayList10);
        } else {
            va3Var.f();
        }
        if (xa7Var == null || (qfcVar = xa7Var.k.reactions) == null || qfcVar.results == null) {
            return;
        }
        for (int i10 = 0; i10 < xa7Var.k.reactions.results.size(); i10++) {
            if (xa7Var.k.reactions.results.get(i10).chosen) {
                this.h0.add(id9.e(xa7Var.k.reactions.results.get(i10).reaction));
            }
        }
    }

    public final boolean n() {
        return this.I0 || this.J0;
    }

    public final void o() {
        if (this.B0 != null) {
            return;
        }
        b73 b73Var = new b73(this.Q0, this.x0, this.c0, this.h0, this, this.o0, this.a);
        this.B0 = b73Var;
        kn0 kn0Var = this.d1;
        boolean z = true;
        if (kn0Var != null) {
            nn0 nn0Var = this.e1;
            n8a n8aVar = b73Var.m.j0;
            n8aVar.y = true;
            n8aVar.setBackground(null);
            n8aVar.updateColors();
            n8aVar.invalidate();
            in0 c = kn0Var.c(b73Var.a, null, true);
            c.q(nn0Var);
            vs8.s(c, nm.M(12.0f), 8.0f);
            b73Var.A = c;
        }
        b73 b73Var2 = this.B0;
        uc9 uc9Var = this.k0;
        if (uc9Var != null && !uc9Var.J()) {
            z = false;
        }
        b73Var2.m.setLongPressEnabled(z);
        g();
        this.B0.q = new qy8(this, (byte) 17);
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.r4);
        yv7.f(this.N).b(this, yv7.V);
        if (this.Q0 == 5) {
            yv7.f(this.N).b(this, yv7.A3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.r4);
        yv7.f(this.N).n(this, yv7.V);
        if (this.Q0 == 5) {
            yv7.f(this.N).n(this, yv7.A3);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        h();
    }

    public final void p(boolean z) {
        ObjectAnimator duration;
        this.O0 = z;
        setTransitionProgress(0.0f);
        setAlpha(1.0f);
        this.P0.d();
        boolean j = fna.j();
        qy1 qy1Var = p1;
        if (j) {
            duration = ObjectAnimator.ofFloat(this, qy1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        } else {
            duration = ObjectAnimator.ofFloat(this, qy1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        }
        duration.addListener(new l58(this, (byte) 1));
        duration.start();
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (getAlpha() != f && f == 0.0f) {
            this.G0.clear();
            int i = 0;
            while (true) {
                sc8 sc8Var = this.b;
                if (i >= sc8Var.getChildCount()) {
                    break;
                }
                if (sc8Var.getChildAt(i) instanceof tc9) {
                    ((tc9) sc8Var.getChildAt(i)).c();
                }
                i++;
            }
        }
        super.setAlpha(f);
    }

    public void setBubbleOffset(float f) {
        this.Y0 = f;
    }

    public void setChatScrimView(nf2 nf2Var) {
        this.i1 = nf2Var;
    }

    public void setCurrentAccount(int i) {
        this.N = i;
    }

    public void setCustomEmojiEnterProgress(float f) {
        this.A0 = f;
        nf2 nf2Var = this.i1;
        if (nf2Var != null) {
            nf2Var.setPopupAlpha(1.0f - f);
        }
        invalidate();
    }

    public void setCustomEmojiReactionsBackground(boolean z) {
        f73 f73Var = this.z0;
        if (!z) {
            f73Var.setBackground(null);
            return;
        }
        int M = nm.M(28.0f);
        int i = aje.c6;
        cke.R(f73Var, aje.g0(M, 0, ro2.p(aje.v0(null, i, false), 40)), null, cke.g(i, 40), null);
    }

    public void setDelegate(uc9 uc9Var) {
        this.k0 = uc9Var;
    }

    public void setFlippedVertically(boolean z) {
        this.R = z;
        invalidate();
    }

    public void setFragment(e eVar) {
        this.x0 = eVar;
    }

    public void setHint(CharSequence charSequence) {
        this.U0 = true;
        if (this.V0 == null) {
            Context context = getContext();
            wie wieVar = this.o0;
            kd6 kd6Var = new kd6(context, wieVar);
            this.V0 = kd6Var;
            kd6Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
            this.V0.setClickable(true);
            this.V0.setTextSize(1, 12.0f);
            byte b = this.Q0;
            if (b == 1 || b == 2 || b == 4) {
                cke.X(this.V0, aje.A6, wieVar);
                this.V0.setAlpha(0.5f);
            } else {
                cke.X(this.V0, aje.t6, wieVar);
            }
            this.V0.setGravity(1);
            addView(this.V0, nqh.d(-1, -2.0f, 0, 0.0f, 6.0f, 0.0f, 0.0f));
        }
        this.V0.setText(charSequence);
        this.j1 = false;
        ((FrameLayout.LayoutParams) this.D0.getLayoutParams()).topMargin = nm.M(20.0f);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin = nm.M(20.0f);
    }

    public void setMiniBubblesOffset(float f) {
        this.Z0 = f;
    }

    public void setMirrorX(boolean z) {
        this.Q = z;
        invalidate();
    }

    public void setOnSwitchedToLoopView(Runnable runnable) {
        this.T0 = runnable;
    }

    public void setParentLayout(nf2 nf2Var) {
        this.N0 = nf2Var;
    }

    public void setSelectedEmojis(ArrayList<String> arrayList) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            id9 c = id9.c(str);
            hashSet.add(c);
            this.i0.add(c);
        }
        nm.e0(this.b, new ic9(this, b));
    }

    public void setSelectedReaction(id9 id9Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (id9Var != null) {
            hashSet.add(id9Var);
        }
        this.e0.f();
    }

    public void setSelectedReactionAnimated(id9 id9Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (id9Var != null) {
            hashSet.add(id9Var);
        }
        nm.e0(this.b, new ic9(this, (byte) 0));
    }

    public void setSelectedReactionInclusive(id9 id9Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (id9Var != null) {
            hashSet.add(id9Var);
        }
        nm.e0(this.b, new ic9(this, (byte) 0));
    }

    public void setSelectedReactions(ArrayList<xa7> arrayList) {
        qfc qfcVar;
        HashSet hashSet = this.h0;
        hashSet.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            xa7 xa7Var = arrayList.get(i);
            if (xa7Var != null && (qfcVar = xa7Var.k.reactions) != null && qfcVar.results != null) {
                for (int i2 = 0; i2 < xa7Var.k.reactions.results.size(); i2++) {
                    if (xa7Var.k.reactions.results.get(i2).chosen) {
                        hashSet.add(id9.e(xa7Var.k.reactions.results.get(i2).reaction));
                    }
                }
            }
        }
        this.e0.f();
    }

    public void setSelectedReactionsInclusive(ArrayList<xa7> arrayList) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        hashSet.addAll(f(arrayList));
        nm.e0(this.b, new ic9(this, (byte) 0));
    }

    public void setSkipDraw(boolean z) {
        if (this.h1 != z) {
            this.h1 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    sc8 sc8Var = this.b;
                    if (i >= sc8Var.getChildCount()) {
                        break;
                    }
                    if (sc8Var.getChildAt(i) instanceof tc9) {
                        tc9 tc9Var = (tc9) sc8Var.getChildAt(i);
                        boolean z2 = tc9Var.r;
                        sc9 sc9Var = tc9Var.b;
                        if (z2 && (sc9Var.getImageReceiver().x() != null || sc9Var.getImageReceiver().l() != null)) {
                            sc9Var.setVisibility(0);
                            tc9Var.a.setVisibility(4);
                            if (tc9Var.s) {
                                tc9Var.w = true;
                            }
                        }
                        tc9Var.invalidate();
                    }
                    i++;
                }
            }
            invalidate();
        }
    }

    public void setStoryItem(TL_stories.StoryItem storyItem) {
        TLRPC.Reaction reaction;
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (storyItem != null && (reaction = storyItem.sent_reaction) != null) {
            hashSet.add(id9.e(reaction));
        }
        this.e0.f();
    }

    public void setTop(boolean z) {
        this.P = z;
    }

    public void setTransitionProgress(float f) {
        this.w = f;
        nf2 nf2Var = this.N0;
        if (nf2Var != null) {
            if (!this.O0 || !fna.j()) {
                f = 1.0f;
            }
            nf2Var.setReactionsTransitionProgress(f);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f != getTranslationX()) {
            super.setTranslationX(f);
        }
    }

    @Override // tie
    public final void updateColors() {
        int u0;
        Paint paint = this.f;
        if (paint != null) {
            try {
                byte b = this.Q0;
                if (b != 2 && b != 4 && paint.getColor() != (u0 = aje.u0(aje.A8, this.o0))) {
                    int alpha = paint.getAlpha();
                    paint.setColor(u0);
                    paint.setAlpha(alpha);
                    invalidate();
                }
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        qt8 qt8Var = this.y0;
        if (qt8Var != null) {
            qt8Var.setColor(ro2.f(0.7f, aje.v0(null, aje.z8, false), aje.v0(null, aje.b5, false)));
        }
        if (getWidth() <= 0 || getHeight() <= 0 || this.f1 == aje.v0(null, aje.A8, false)) {
            return;
        }
        h();
    }

    public void j() {
    }
}
