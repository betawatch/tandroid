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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class w79 extends FrameLayout implements hq7, qrb {
    public static final sx1 m1 = new sx1(Float.class, "transitionProgress", (byte) 3);
    public final u79 A0;
    public boolean B0;
    public float C0;
    public final HashSet D0;
    public float E;
    public final HashSet E0;
    public final float F;
    public boolean F0;
    public final float G;
    public boolean G0;
    public int H;
    public boolean H0;
    public a77 I;
    public final Paint I0;
    public boolean J;
    public final Paint J0;
    public int K;
    public be2 K0;
    public long L;
    public boolean L0;
    public boolean M;
    public final pn M0;
    public boolean N;
    public final byte N0;
    public boolean O;
    public boolean O0;
    public float P;
    public boolean P0;
    public long Q;
    public Runnable Q0;
    public ValueAnimator R;
    public boolean R0;
    public FrameLayout S;
    public v86 S0;
    public st T;
    public int T0;
    public final ArrayList U;
    public int U0;
    public final ArrayList V;
    public float V0;
    public final ArrayList W;
    public float W0;
    public jl0 X0;
    public jl0 Y0;
    public jl0 Z0;
    public boolean a;
    public final yf2 a0;
    public ll0 a1;
    public final fu b;
    public final h93 b0;
    public ol0 b1;
    public final float c;
    public final RectF c0;
    public int c1;
    public final ArrayList d;
    public boolean d0;
    public boolean d1;
    public final ArrayList e;
    public final HashSet e0;
    public boolean e1;
    public final Paint f;
    public final HashSet f0;
    public be2 f1;
    public final int[] g0;
    public boolean g1;
    public final Paint h;
    public v79 h0;
    public boolean h1;
    public final Rect i0;
    public boolean i1;
    public final Drawable j0;
    public Paint j1;
    public final boolean k0;
    public Matrix k1;
    public final trb l0;
    public LinearGradient l1;
    public k89 m0;
    public final Paint n;
    public int n0;
    public float o0;
    public float p0;
    public float q0;
    public float r;
    public float r0;
    public float s;
    public boolean s0;
    public long t0;
    public e u0;
    public no8 v0;
    public float w;
    public t53 w0;
    public final RectF x;
    public float x0;
    private Path y;
    public p53 y0;
    public ValueAnimator z0;

    /* JADX WARN: Multi-variable type inference failed */
    public w79(int i, int i2, trb trbVar, Context context, e eVar) {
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
        this.E = hl.M(72.0f);
        float M = hl.M(8.0f);
        this.F = M;
        this.G = M / 2.0f;
        this.H = hl.M(36.0f);
        this.U = new ArrayList(20);
        this.V = new ArrayList(10);
        this.W = new ArrayList(20);
        this.c0 = new RectF();
        this.d0 = false;
        this.e0 = new HashSet();
        this.f0 = new HashSet();
        byte b3 = 2;
        this.g0 = new int[2];
        Rect rect = new Rect();
        this.i0 = rect;
        this.D0 = new HashSet();
        this.E0 = new HashSet();
        Paint paint2 = new Paint(1);
        this.I0 = paint2;
        Paint paint3 = new Paint(1);
        this.J0 = paint3;
        this.M0 = new pn((int[]) null);
        this.P0 = true;
        this.h1 = false;
        this.N0 = i;
        this.c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        paint2.setColor(xrb.v0(xrb.i6, trbVar));
        paint3.setColor(xrb.v0(xrb.Ak, trbVar));
        this.l0 = trbVar;
        this.K = i2;
        this.u0 = eVar;
        u79 u79Var = new u79(this, context);
        this.A0 = u79Var;
        byte b4 = 8;
        u79Var.setVisibility(8);
        u79Var.P = false;
        u79Var.c.setVisibility(8);
        addView(u79Var);
        this.k0 = qia.c() && qia.o() != 0;
        Drawable mutate = context.getDrawable(R.drawable.reactions_bubble_shadow).mutate();
        this.j0 = mutate;
        int M2 = hl.M(7.0f);
        rect.bottom = M2;
        rect.right = M2;
        rect.top = M2;
        rect.left = M2;
        vsb.x(this, mutate, xrb.Ke, null, PorterDuff.Mode.MULTIPLY);
        fu fuVar = new fu((byte) 28, context, (Object) this);
        this.b = fuVar;
        fuVar.setClipChildren(false);
        fuVar.setClipToPadding(false);
        yf2 yf2Var = new yf2((ViewGroup) this, (byte) 4);
        this.a0 = yf2Var;
        fuVar.i(new j79(this, b));
        fuVar.setLayoutManager(yf2Var);
        fuVar.setOverScrollMode(2);
        h93 h93Var = new h93(this, b3);
        this.b0 = h93Var;
        fuVar.setAdapter(h93Var);
        fuVar.j(new p79(this));
        fuVar.j(new jc8(this, b4));
        fuVar.i(new j79(this, b2));
        fuVar.setOnItemClickListener(new h79(this, b));
        fuVar.setOnItemLongClickListener(new na3(this, i));
        addView(fuVar, rwe.c(-1.0f, -1));
        setClipChildren(false);
        setClipToPadding(false);
        h();
        int paddingTop = (fuVar.getLayoutParams().height - fuVar.getPaddingTop()) - fuVar.getPaddingBottom();
        u79Var.getLayoutParams().width = paddingTop - hl.M(12.0f);
        u79Var.getLayoutParams().height = paddingTop;
        if (i == 2 || i == 4) {
            paint.setColor(fn2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(xrb.v0(xrb.G8, trbVar));
        }
        qu6.d0(i2).m1();
    }

    public static HashSet f(ArrayList arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        LongSparseArray longSparseArray = new LongSparseArray();
        HashSet hashSet = new HashSet();
        boolean z = true;
        int i = 0;
        while (i < arrayList.size()) {
            a77 a77Var = (a77) arrayList.get(i);
            hashSet.clear();
            if (a77Var != null && (tL_messageReactions = a77Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < a77Var.k.reactions.results.size(); i2++) {
                    if (a77Var.k.reactions.results.get(i2).chosen) {
                        k89 d = k89.d(a77Var.k.reactions.results.get(i2).reaction);
                        if (z || longSparseArray.indexOfKey(d.h) >= 0) {
                            hashSet.add(Long.valueOf(d.h));
                            longSparseArray.put(d.h, d);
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
                hashSet2.add((k89) longSparseArray.valueAt(i4));
            }
        }
        return hashSet2;
    }

    public final void a(boolean z) {
        p53 p53Var = this.y0;
        if (p53Var != null) {
            if (!p53Var.r || !z) {
                p53Var.r = true;
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    byte b = 0;
                    ofFloat.addUpdateListener(new k53(p53Var, b));
                    ofFloat.addListener(new n53(p53Var, b));
                    ofFloat.setDuration(150L);
                    ofFloat.start();
                } else {
                    p53Var.f();
                }
            }
            this.y0 = null;
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G8));
        hashSet.add(Integer.valueOf(xrb.F8));
        hashSet.add(Integer.valueOf(xrb.h5));
    }

    public final void b() {
        p53 p53Var = this.y0;
        if (p53Var != null) {
            p53Var.d();
        }
    }

    public final void c(float f, float f2, float f3, int i, Canvas canvas) {
        v43 v43Var;
        RectF rectF;
        Canvas canvas2;
        float f4;
        if (this.N0 == 1) {
            return;
        }
        canvas.save();
        boolean z = this.M;
        RectF rectF2 = this.x;
        if (z) {
            float measuredWidth = getMeasuredWidth();
            float f5 = rectF2.top;
            float measuredHeight = getMeasuredHeight();
            v43Var = v43.f;
            canvas.clipRect(0.0f, 0.0f, measuredWidth, (hl.S1(f5, measuredHeight, v43Var.getInterpolation(this.P)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) + 1.0f);
        } else {
            float f6 = rectF2.bottom;
            v43Var = v43.f;
            canvas.clipRect(0.0f, (hl.S1(f6, 0.0f, v43Var.getInterpolation(this.P)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) - 1.0f, getMeasuredWidth(), hl.S1(hl.M(8.0f) + getMeasuredHeight(), getPaddingTop() - d(), v43Var.getInterpolation(this.P)));
        }
        float width = ((xd6.a0 || this.N) ? this.H : getWidth() - this.H) + this.V0;
        float paddingTop = this.M ? getPaddingTop() - d() : (getHeight() - getPaddingBottom()) + d();
        int M = hl.M(3.0f);
        Drawable drawable = this.j0;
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
        boolean q = this.h0.q();
        float f13 = paddingTop;
        RectF rectF3 = this.c0;
        if (q) {
            rectF3.set(f7, f10, f11, f12);
            this.h0.j(canvas, rectF3, f, getX(), getY(), i, false);
            rectF = rectF3;
            f4 = f;
            canvas2 = canvas;
        } else {
            rectF = rectF3;
            canvas2 = canvas;
            f4 = f;
            if (this.Y0 != null) {
                RectF rectF4 = hl.P;
                rectF4.set(f7, f10, f11, f12);
                Rect rect = hl.Q;
                rectF4.round(rect);
                rect.inset(-hl.M(8.0f), -hl.M(8.0f));
                this.Y0.setBounds(rect);
                this.Y0.setAlpha(paint.getAlpha());
                this.Y0.draw(canvas2);
            } else {
                canvas2.drawCircle(width, f13, f4, paint);
            }
        }
        boolean z2 = xd6.a0;
        float f14 = this.F;
        float width2 = this.V0 + this.W0 + ((z2 || this.N) ? this.H - f14 : (getWidth() - this.H) + f14);
        boolean z3 = this.M;
        float f15 = this.G;
        float S1 = hl.S1(z3 ? (getPaddingTop() - d()) - hl.M(16.0f) : ((getHeight() - f15) - f8) + d(), (f15 + f8) - d(), v43Var.getInterpolation(this.P));
        float f16 = (-hl.M(1.0f)) * f2;
        drawable.setBounds((int) ((width2 - f4) - f16), (int) ((S1 - f4) - f16), (int) (width2 + f4 + f16), (int) (f4 + S1 + f16));
        drawable.draw(canvas2);
        if (this.h0.q()) {
            rectF.set(width2 - f3, S1 - f3, width2 + f3, S1 + f3);
            Canvas canvas3 = canvas2;
            this.h0.j(canvas3, rectF, f3, getX(), getY(), i, false);
            canvas2 = canvas3;
        } else if (this.Z0 != null) {
            RectF rectF5 = hl.P;
            rectF5.set(width2 - f3, S1 - f3, width2 + f3, S1 + f3);
            Rect rect2 = hl.Q;
            rectF5.round(rect2);
            rect2.inset(-hl.M(8.0f), -hl.M(8.0f));
            this.Z0.setBounds(rect2);
            this.Z0.setAlpha(paint.getAlpha());
            this.Z0.draw(canvas2);
        } else {
            canvas2.drawCircle(width2, S1, f3, paint);
        }
        canvas2.restore();
        drawable.setAlpha(lq7.d4);
        paint.setAlpha(lq7.d4);
    }

    public final float d() {
        return (int) (getPullingLeftProgress() * hl.M(6.0f));
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id != this.L || getVisibility() == 0 || (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) {
                return;
            }
            m(this.I, null, true);
            setVisibility(0);
            p(false);
            return;
        }
        if (i != lq7.l4) {
            if (i == lq7.v3) {
                m(this.I, null, true);
            }
        } else if (this.N0 == 4) {
            invalidate();
            fu fuVar = this.b;
            fuVar.invalidate();
            fuVar.k1();
            for (int i3 = 0; i3 < fuVar.getChildCount(); i3++) {
                View childAt = fuVar.getChildAt(i3);
                if (childAt instanceof u79) {
                    u79 u79Var = (u79) childAt;
                    u79Var.a.invalidate();
                    u79Var.b.invalidate();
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
        int S;
        float f9;
        float f10;
        float x;
        float scaleX;
        float f11;
        float f12;
        wl wlVar;
        nl nlVar;
        int i5;
        v79 v79Var;
        Canvas canvas2 = canvas;
        long min = Math.min(16L, System.currentTimeMillis() - this.Q);
        this.Q = System.currentTimeMillis();
        boolean z = this.O;
        float f13 = this.P;
        if (z) {
            if (f13 != 1.0f) {
                this.P = uv6.A(min, 220.0f, f13, 1.0f);
                invalidate();
            }
        } else if (f13 != 0.0f) {
            this.P = dp1.x(min, 220.0f, f13, 0.0f);
            invalidate();
        }
        v86 v86Var = this.S0;
        if (v86Var != null) {
            v86Var.setTranslationY(-d());
        }
        float max2 = (Math.max(0.25f, Math.min(this.w, 1.0f)) - 0.25f) / 0.75f;
        float f14 = this.F * max2;
        float f15 = this.G * max2;
        HashSet hashSet = this.E0;
        hashSet.clear();
        HashSet hashSet2 = this.D0;
        hashSet.addAll(hashSet2);
        hashSet2.clear();
        if (this.d1) {
            invalidate();
        }
        k89 k89Var = this.m0;
        byte b2 = this.N0;
        if (k89Var != null && b2 != 5 && ((v79Var = this.h0) == null || v79Var.b())) {
            float f16 = this.o0;
            if (f16 != 1.0f) {
                float longPressTimeout = (16.0f / (this.m0.a ? ViewConfiguration.getLongPressTimeout() : 1500.0f)) + f16;
                this.o0 = longPressTimeout;
                if (longPressTimeout >= 1.0f) {
                    this.o0 = 1.0f;
                }
                invalidate();
            }
        }
        k89 k89Var2 = this.m0;
        if (k89Var2 == null || !k89Var2.a) {
            float f17 = this.o0;
            this.q0 = (f17 * 2.0f) + 1.0f;
            this.r0 = 1.0f - (f17 * 0.15f);
        } else {
            this.q0 = 1.0f;
            this.r0 = 1.0f;
        }
        int save = canvas2.save();
        if (xd6.a0 || this.N) {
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
        if (xd6.a0 || this.N) {
            max = Math.max(0.25f, this.w);
            f2 = 0.0f;
        } else {
            f2 = 1.0f - Math.max(0.25f, this.w);
            max = 1.0f;
        }
        float pullingLeftProgress = getPullingLeftProgress();
        float d = d();
        be2 be2Var = this.f1;
        if (be2Var != null) {
            be2Var.setExpandSize(d);
        }
        float width2 = (getWidth() - getPaddingRight()) * Math.min(1.0f, f2);
        float topOffset = getTopOffset();
        float paddingTop = getPaddingTop();
        fu fuVar = this.b;
        float f20 = f2;
        float f21 = max;
        RectF rectF4 = this.x;
        rectF4.set(getPaddingLeft() + width2, (((1.0f - this.r0) * fuVar.getMeasuredHeight()) + paddingTop) - d, (getWidth() - getPaddingRight()) * max, (getHeight() - getPaddingBottom()) + d);
        this.E = b00.c(d, 2.0f, rectF4.height() - topOffset, 2.0f);
        if (b2 != 1) {
            f3 = 255.0f;
            int i6 = (int) (Utilities.i(1.0f - (this.x0 / 0.05f), 1.0f, 0.0f) * 255.0f);
            Drawable drawable = this.j0;
            drawable.setAlpha(i6);
            float paddingLeft = getPaddingLeft();
            int width3 = getWidth() - getPaddingRight();
            Rect rect = this.i0;
            int i7 = (int) d;
            drawable.setBounds((int) ((((width3 + rect.right) * f20) + paddingLeft) - rect.left), (getPaddingTop() - rect.top) - i7, (int) (((getWidth() - getPaddingRight()) + rect.right) * f21), (getHeight() - getPaddingBottom()) + rect.bottom + i7);
            if (this.X0 == null) {
                drawable.draw(canvas2);
            }
        } else {
            f3 = 255.0f;
        }
        canvas2.restoreToCount(save);
        if (this.e1) {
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
            if (b2 == 1 || this.h0.q()) {
                i5 = save2;
                b = b2;
                rectF = rectF4;
                f4 = f18;
                i = 1;
                this.h0.j(canvas, rectF, this.E, getX(), getY(), lq7.d4, false);
                canvas2 = canvas;
            } else {
                jl0 jl0Var = this.X0;
                Paint paint = this.f;
                if (jl0Var != null) {
                    Rect rect2 = hl.Q;
                    rectF4.round(rect2);
                    rect2.inset(-hl.M(8.0f), -hl.M(8.0f));
                    this.X0.setBounds(rect2);
                    this.X0.setAlpha(paint.getAlpha());
                    this.X0.draw(canvas2);
                } else {
                    float f23 = this.E;
                    canvas2.drawRoundRect(rectF4, f23, f23, paint);
                }
                i5 = save2;
                b = b2;
                f4 = f18;
                rectF = rectF4;
                i = 1;
            }
            if (this.d0) {
                Iterator it = this.e0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        float f24 = this.E;
                        float l = Utilities.l(1.0f - getPullingLeftProgress());
                        if (this.j1 == null) {
                            this.j1 = new Paint(i);
                        }
                        if (this.k1 == null) {
                            this.k1 = new Matrix();
                        }
                        if (this.l1 == null) {
                            int v0 = xrb.v0(xrb.Ak, this.l0);
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, hl.M(64.0f), 0.0f, new int[]{v0, xrb.p1(0.0f, v0)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            this.l1 = linearGradient;
                            this.j1.setShader(linearGradient);
                        }
                        this.k1.reset();
                        this.k1.postTranslate(rectF.left, rectF.top);
                        this.l1.setLocalMatrix(this.k1);
                        this.j1.setAlpha((int) (l * f3));
                        canvas2.drawRoundRect(rectF, f24, f24, this.j1);
                    } else if (((k89) it.next()).a) {
                        break;
                    }
                }
            }
            canvas2.restoreToCount(i5);
        }
        this.y.rewind();
        Path path = this.y;
        float f25 = this.E;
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
                while (i8 < fuVar.getChildCount()) {
                    View childAt = fuVar.getChildAt(i8);
                    boolean z2 = i;
                    if (this.w != 1.0f && qia.j()) {
                        i10 = (int) (Math.abs((((childAt.getMeasuredWidth() / f5) + childAt.getLeft()) / fuVar.getMeasuredWidth()) - 0.8f) * 200.0f);
                    }
                    RectF rectF5 = rectF;
                    if (childAt instanceof u79) {
                        u79 u79Var = (u79) fuVar.getChildAt(i8);
                        if (this.C0 != 0.0f) {
                            i4 = i8;
                            f10 = hl.M(46.0f) * Utilities.i(u79Var.getLeft() / (getMeasuredWidth() - hl.M(34.0f)), 1.0f, 0.0f) * getPullingLeftProgress();
                        } else {
                            i4 = i8;
                            f10 = 0.0f;
                        }
                        k89 k89Var3 = u79Var.e;
                        t79 t79Var = u79Var.a;
                        float f27 = f10;
                        t79 t79Var2 = u79Var.b;
                        t79 t79Var3 = u79Var.c;
                        f7 = f15;
                        if (k89Var3.equals(this.m0)) {
                            t79 t79Var4 = t79Var2.getVisibility() == 0 ? t79Var2 : t79Var;
                            u79Var.setPivotX(u79Var.getMeasuredWidth() >> 1);
                            u79Var.setPivotY(t79Var4.getY() + t79Var4.getMeasuredHeight());
                            u79Var.setScaleX(this.q0);
                            u79Var.setScaleY(this.q0);
                            if (!this.s0) {
                                if (this.R == null) {
                                    t79Var3.setVisibility(0);
                                    t79Var3.setAlpha(1.0f);
                                    if (t79Var3.getImageReceiver().B() || ((wlVar = t79Var3.e) != null && (nlVar = wlVar.k) != null && nlVar.B())) {
                                        t79Var4.setAlpha(0.0f);
                                    }
                                    f12 = 1.0f;
                                } else {
                                    f12 = 1.0f;
                                    t79Var3.setAlpha(1.0f - this.p0);
                                    t79Var4.setAlpha(this.p0);
                                }
                                if (this.o0 == f12) {
                                    this.s0 = z2;
                                    if (System.currentTimeMillis() - this.t0 > 300) {
                                        this.t0 = System.currentTimeMillis();
                                        i3 = save3;
                                        this.h0.a(u79Var, u79Var.e, true, false);
                                        canvas2.save();
                                        x = u79Var.getX() + fuVar.getX();
                                        scaleX = ((u79Var.getScaleX() * u79Var.getMeasuredWidth()) - u79Var.getMeasuredWidth()) / f5;
                                        f11 = x - scaleX;
                                        if (f11 >= 0.0f && u79Var.getTranslationX() >= 0.0f) {
                                            u79Var.setTranslationX((-f11) - f27);
                                        } else if (u79Var.getMeasuredWidth() + x + scaleX > getMeasuredWidth() || u79Var.getTranslationX() > 0.0f) {
                                            u79Var.setTranslationX(0.0f - f27);
                                        } else {
                                            u79Var.setTranslationX((((getMeasuredWidth() - x) - u79Var.getMeasuredWidth()) - scaleX) - f27);
                                        }
                                        canvas2.translate(u79Var.getX() + fuVar.getX(), u79Var.getY() + fuVar.getY());
                                        canvas2.scale(u79Var.getScaleX(), u79Var.getScaleY(), u79Var.getPivotX(), u79Var.getPivotY());
                                        u79Var.draw(canvas2);
                                        canvas2.restore();
                                    }
                                }
                            }
                            i3 = save3;
                            canvas2.save();
                            x = u79Var.getX() + fuVar.getX();
                            scaleX = ((u79Var.getScaleX() * u79Var.getMeasuredWidth()) - u79Var.getMeasuredWidth()) / f5;
                            f11 = x - scaleX;
                            if (f11 >= 0.0f) {
                            }
                            if (u79Var.getMeasuredWidth() + x + scaleX > getMeasuredWidth()) {
                            }
                            u79Var.setTranslationX(0.0f - f27);
                            canvas2.translate(u79Var.getX() + fuVar.getX(), u79Var.getY() + fuVar.getY());
                            canvas2.scale(u79Var.getScaleX(), u79Var.getScaleY(), u79Var.getPivotX(), u79Var.getPivotY());
                            u79Var.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i3 = save3;
                            int S2 = RecyclerView.S(u79Var);
                            float measuredWidth = (((this.q0 - 1.0f) * u79Var.getMeasuredWidth()) / 3.0f) - ((Math.abs(this.n0 - S2) - 1) * ((1.0f - this.r0) * u79Var.getMeasuredWidth()));
                            if (S2 < this.n0) {
                                u79Var.setPivotX(0.0f);
                                u79Var.setTranslationX(-measuredWidth);
                            } else {
                                u79Var.setPivotX(u79Var.getMeasuredWidth() - f27);
                                u79Var.setTranslationX(measuredWidth - f27);
                            }
                            u79Var.setPivotY(t79Var.getY() + t79Var.getMeasuredHeight());
                            u79Var.setScaleX(this.r0);
                            u79Var.setScaleY(this.r0);
                            t79Var3.setVisibility(4);
                            t79Var.setAlpha(1.0f);
                        }
                        if (childAt.getLeft() > i9) {
                            i9 = childAt.getLeft();
                        }
                        if (!this.O0 && (!u79Var.r || t79Var.getImageReceiver().y() != null)) {
                            if ((u79Var.getMeasuredWidth() / f5) + u79Var.getX() > 0.0f && (u79Var.getMeasuredWidth() / f5) + u79Var.getX() < fuVar.getWidth()) {
                                if (!hashSet.contains(u79Var)) {
                                    u79Var.b(i10);
                                    i10 += 30;
                                }
                                hashSet2.add(u79Var);
                            } else if (!u79Var.n) {
                                u79Var.c();
                            }
                        }
                    } else {
                        i3 = save3;
                        i4 = i8;
                        f7 = f15;
                        if (childAt == this.S) {
                            if ((childAt.getMeasuredWidth() / f5) + childAt.getX() <= 0.0f || (childAt.getMeasuredWidth() / f5) + childAt.getX() >= fuVar.getWidth()) {
                                no8 no8Var = this.v0;
                                f8 = 0.0f;
                                no8Var.setScaleX(0.0f);
                                no8Var.setScaleY(0.0f);
                                if (childAt == this.T) {
                                    if ((childAt.getMeasuredWidth() / f5) + childAt.getX() <= f8 || (childAt.getMeasuredWidth() / f5) + childAt.getX() >= fuVar.getWidth()) {
                                        t53 t53Var = this.w0;
                                        t53Var.setScaleX(0.0f);
                                        t53Var.setScaleY(0.0f);
                                        ((w79) t53Var.c).T.invalidate();
                                        ValueAnimator valueAnimator = (ValueAnimator) t53Var.b;
                                        if (valueAnimator != null) {
                                            valueAnimator.cancel();
                                        }
                                    } else {
                                        if (!hashSet.contains(childAt)) {
                                            if (this.w != 1.0f) {
                                                t53 t53Var2 = this.w0;
                                                t53Var2.setScaleX(0.0f);
                                                t53Var2.setScaleY(0.0f);
                                                ((w79) t53Var2.c).T.invalidate();
                                                ValueAnimator valueAnimator2 = (ValueAnimator) t53Var2.b;
                                                if (valueAnimator2 != null) {
                                                    valueAnimator2.cancel();
                                                }
                                            }
                                            t53 t53Var3 = this.w0;
                                            boolean z3 = oa6.e(8200) || qia.o() >= 1;
                                            t53Var3.invalidate();
                                            ValueAnimator valueAnimator3 = (ValueAnimator) t53Var3.b;
                                            if (valueAnimator3 != null) {
                                                valueAnimator3.removeAllListeners();
                                                ((ValueAnimator) t53Var3.b).cancel();
                                            }
                                            if (z3) {
                                                ValueAnimator ofFloat = ValueAnimator.ofFloat(t53Var3.getScaleX(), 1.0f);
                                                t53Var3.b = ofFloat;
                                                ofFloat.setInterpolator(hl.H);
                                                ((ValueAnimator) t53Var3.b).addUpdateListener(new p18(t53Var3, (byte) 28));
                                                ((ValueAnimator) t53Var3.b).setStartDelay((long) (i10 * ((w79) t53Var3.c).c));
                                                ((ValueAnimator) t53Var3.b).setDuration(300L);
                                                ((ValueAnimator) t53Var3.b).start();
                                            } else {
                                                t53Var3.setScaleX(1.0f);
                                                t53Var3.setScaleY(1.0f);
                                            }
                                            i10 += 30;
                                        }
                                        hashSet2.add(childAt);
                                    }
                                }
                                S = RecyclerView.S(childAt);
                                float measuredWidth2 = (((this.q0 - 1.0f) * childAt.getMeasuredWidth()) / 3.0f) - (((1.0f - this.r0) * childAt.getMeasuredWidth()) * (Math.abs(this.n0 - S) - 1));
                                if (S >= this.n0) {
                                    childAt.setPivotX(0.0f);
                                    childAt.setTranslationX(-measuredWidth2);
                                } else {
                                    childAt.setPivotX(childAt.getMeasuredWidth());
                                    childAt.setTranslationX(measuredWidth2);
                                }
                                childAt.setScaleX(this.r0);
                                childAt.setScaleY(this.r0);
                            } else {
                                if (!hashSet.contains(childAt)) {
                                    if (this.w != 1.0f) {
                                        no8 no8Var2 = this.v0;
                                        f9 = 0.0f;
                                        no8Var2.setScaleX(0.0f);
                                        no8Var2.setScaleY(0.0f);
                                    } else {
                                        f9 = 0.0f;
                                    }
                                    no8 no8Var3 = this.v0;
                                    he1 he1Var = no8Var3.K;
                                    if (he1Var != null) {
                                        he1Var.g = f9;
                                        he1Var.j = false;
                                    }
                                    no8Var3.invalidate();
                                    no8Var3.animate().scaleX(1.1f).scaleY(1.1f).setStartDelay(i10).setInterpolator(hl.H).setDuration(300L);
                                    i10 += 30;
                                }
                                hashSet2.add(childAt);
                            }
                        }
                        f8 = 0.0f;
                        if (childAt == this.T) {
                        }
                        S = RecyclerView.S(childAt);
                        float measuredWidth22 = (((this.q0 - 1.0f) * childAt.getMeasuredWidth()) / 3.0f) - (((1.0f - this.r0) * childAt.getMeasuredWidth()) * (Math.abs(this.n0 - S) - 1));
                        if (S >= this.n0) {
                        }
                        childAt.setScaleX(this.r0);
                        childAt.setScaleY(this.r0);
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
                u79 u79Var2 = this.A0;
                if (pullingLeftProgress > 0.0f) {
                    float pullingLeftProgress2 = getPullingLeftProgress();
                    int measuredWidth3 = u79Var2.getMeasuredWidth() - hl.M(f5);
                    float f28 = i9 + measuredWidth3;
                    float i11 = Utilities.i(f28 / (getMeasuredWidth() - u79Var2.getMeasuredWidth()), 1.0f, 0.0f) * pullingLeftProgress2 * measuredWidth3;
                    if (u79Var2.getTag() == null) {
                        u79Var2.setTag(Float.valueOf(1.0f));
                        u79Var2.c();
                        u79Var2.b(0);
                    }
                    float i12 = Utilities.i(pullingLeftProgress2, 1.0f, 0.0f);
                    u79Var2.setScaleX(i12);
                    u79Var2.setScaleY(i12);
                    i = 1;
                    u79Var2.setTranslationX(((fuVar.getX() + f28) - i11) + (-((b3 == 1 || b3 == 2) ? hl.M(8.0f) : hl.M(20.0f))));
                    if (u79Var2.getVisibility() != 0) {
                        u79Var2.setVisibility(0);
                    }
                } else {
                    i = 1;
                    if (u79Var2.getVisibility() != 8 && this.P0) {
                        u79Var2.setVisibility(8);
                    }
                    if (u79Var2.getTag() != null) {
                        u79Var2.setTag(null);
                    }
                }
                if (!this.e1 && this.y0 != null) {
                    int z4 = (int) se4.z(1.0f, this.x0, Utilities.i(1.0f - (this.x0 / 0.2f), 1.0f, 0.0f), f3);
                    canvas2.save();
                    c(f14, max2, f6, z4, canvas2);
                    canvas2.restore();
                    return;
                }
                float f29 = f6;
                n = n();
                if (!n) {
                    canvas2.clipPath(this.y);
                }
                canvas2.translate((1.0f - this.w) * getWidth() * ((!xd6.a0 || this.N) ? -1 : i), 0.0f);
                fuVar.setTranslationX(-width2);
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
                c(f14, max2, f29, lq7.d4, canvas2);
                invalidate();
            }
        }
        i2 = save3;
        rectF2 = rectF;
        f6 = f15;
        if (!this.e1) {
        }
        float f292 = f6;
        n = n();
        if (!n) {
        }
        canvas2.translate((1.0f - this.w) * getWidth() * ((!xd6.a0 || this.N) ? -1 : i), 0.0f);
        fuVar.setTranslationX(-width2);
        super.dispatchDraw(canvas);
        if (!n) {
        }
        canvas2.restoreToCount(i2);
        c(f14, max2, f292, lq7.d4, canvas2);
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
        byte b = this.N0;
        if (b == 4) {
            Iterator it = this.e0.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                k89 k89Var = (k89) it.next();
                if (!hashSet.contains(k89Var)) {
                    hashSet.add(k89Var);
                    arrayList.add(k89Var);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
            }
            ArrayList arrayList2 = qu6.d0(this.K).n;
            while (i < arrayList2.size()) {
                k89 c = k89.c((TLRPC.TL_availableReaction) arrayList2.get(i));
                if (!hashSet.contains(c)) {
                    hashSet.add(c);
                    arrayList.add(c);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
                i++;
            }
            return;
        }
        if (!this.F0 || b == 4) {
            int i3 = this.K;
            if (b != 3) {
                ArrayList arrayList3 = qu6.d0(i3).n;
                while (i < arrayList3.size()) {
                    arrayList.add(k89.c((TLRPC.TL_availableReaction) arrayList3.get(i)));
                    i++;
                }
                return;
            }
            ArrayList arrayList4 = qu6.d0(i3).H1;
            int i4 = 0;
            while (i < arrayList4.size()) {
                k89 d = k89.d((TLRPC.Reaction) arrayList4.get(i));
                if (!hashSet.contains(d)) {
                    hashSet.add(d);
                    arrayList.add(d);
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
        int i5 = this.K;
        if (b == 5) {
            TLRPC.messages_AvailableEffects E0 = ef7.s1(i5).E0();
            if (E0 != null) {
                while (i < E0.effects.size()) {
                    k89 e = k89.e(E0.effects.get(i));
                    if (!hashSet.contains(e)) {
                        hashSet.add(e);
                        arrayList.add(e);
                    }
                    i++;
                }
                return;
            }
            return;
        }
        ArrayList arrayList5 = b == 3 ? qu6.d0(i5).H1 : qu6.d0(i5).G1;
        if (b == 3) {
            TLRPC.TL_messages_savedReactionsTags H1 = ef7.s1(this.K).H1(0L, false);
            if (H1 != null) {
                for (int i6 = 0; i6 < H1.tags.size(); i6++) {
                    k89 d2 = k89.d(H1.tags.get(i6).reaction);
                    if (!hashSet.contains(d2)) {
                        hashSet.add(d2);
                        arrayList.add(d2);
                    }
                }
            }
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                k89 d3 = k89.d((TLRPC.Reaction) arrayList5.get(i7));
                if (!hashSet.contains(d3)) {
                    hashSet.add(d3);
                    arrayList.add(d3);
                }
            }
        } else {
            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                k89 d4 = k89.d((TLRPC.Reaction) arrayList5.get(i8));
                if (!hashSet.contains(d4) && (b == 3 || wec.h(this.K).p() || d4.g == 0)) {
                    hashSet.add(d4);
                    arrayList.add(d4);
                }
            }
        }
        if (b != 3 || wec.h(this.K).p()) {
            ArrayList arrayList6 = qu6.d0(this.K).F1;
            for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                k89 d5 = k89.d((TLRPC.Reaction) arrayList6.get(i9));
                if (!hashSet.contains(d5)) {
                    hashSet.add(d5);
                    arrayList.add(d5);
                }
            }
            ArrayList arrayList7 = qu6.d0(this.K).n;
            while (i < arrayList7.size()) {
                k89 c2 = k89.c((TLRPC.TL_availableReaction) arrayList7.get(i));
                if (!hashSet.contains(c2)) {
                    hashSet.add(c2);
                    arrayList.add(c2);
                }
                i++;
            }
        }
    }

    public void g() {
        int i = 0;
        while (true) {
            fu fuVar = this.b;
            if (i >= fuVar.getChildCount()) {
                return;
            }
            View childAt = fuVar.getChildAt(i);
            if (childAt instanceof u79) {
                ((u79) childAt).b.invalidate();
            }
            i++;
        }
    }

    public v79 getDelegate() {
        return this.h0;
    }

    public int getHintTextWidth() {
        return this.T0;
    }

    public int getItemsCount() {
        return (n() ? 1 : 0) + this.U.size() + 1;
    }

    public float getPullingLeftProgress() {
        return Utilities.i(this.C0 / hl.M(42.0f), 2.0f, 0.0f);
    }

    public p53 getReactionsWindow() {
        return this.y0;
    }

    public String getSelectedEmoji() {
        TLRPC.Document e;
        HashSet hashSet = this.e0;
        if (hashSet.isEmpty()) {
            return "";
        }
        k89 k89Var = (k89) hashSet.iterator().next();
        long j = k89Var.g;
        String str = null;
        if (j != 0 && (e = wl.e(this.K, j)) != null) {
            str = a77.V(e, null, null);
        }
        if (TextUtils.isEmpty(str)) {
            str = k89Var.f;
        }
        return TextUtils.isEmpty(str) ? "👍" : str;
    }

    public HashSet<k89> getSelectedReactions() {
        return this.e0;
    }

    public float getTopOffset() {
        if (this.R0) {
            return ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin;
        }
        return 0.0f;
    }

    public int getTotalWidth() {
        int itemsCount = getItemsCount();
        if (n()) {
            return (hl.M(36.0f) * itemsCount) - hl.M(4.0f);
        }
        return hl.M(16.0f) + dp1.h(itemsCount, 1, hl.M(2.0f), hl.M(36.0f) * itemsCount);
    }

    public List<k89> getVisibleReactionsList() {
        return this.U;
    }

    public int getWindowType() {
        byte b = this.N0;
        if (b == 4) {
            return 13;
        }
        if (b == 3) {
            return 11;
        }
        if (b == 5) {
            return 14;
        }
        return this.G0 ? 8 : 1;
    }

    public View getWindowView() {
        p53 p53Var = this.y0;
        if (p53Var == null) {
            return null;
        }
        return p53Var.c;
    }

    public final void h() {
        int M = hl.M(24.0f);
        float height = getHeight() / 2.0f;
        int w0 = xrb.w0(null, xrb.G8, false);
        this.c1 = w0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.h.setShader(new LinearGradient(0.0f, height, M, height, w0, 0, tileMode));
        this.n.setShader(new LinearGradient(getWidth(), height, getWidth() - M, height, w0, 0, tileMode));
        invalidate();
    }

    public final void i(View view, k89 k89Var, boolean z) {
        v79 v79Var = this.h0;
        if (v79Var != null) {
            v79Var.a(view, k89Var, z, true);
        }
        if (this.N0 == 5) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    public final void k() {
        this.P0 = true;
        this.n0 = 0;
        this.o0 = 0.0f;
        this.C0 = 0.0f;
        this.m0 = null;
        this.s0 = false;
        i79 i79Var = new i79(this, (byte) 1);
        fu fuVar = this.b;
        hl.e0(fuVar, i79Var);
        this.D0.clear();
        fuVar.invalidate();
        st stVar = this.T;
        if (stVar != null) {
            stVar.invalidate();
        }
        invalidate();
    }

    public final void l(ll0 ll0Var, ol0 ol0Var) {
        this.a1 = ll0Var;
        this.b1 = ol0Var;
        jl0 c = ll0Var.c(this, null, true);
        c.q(ol0Var);
        tn8.r(c, hl.M(24.0f), 8.0f);
        this.X0 = c;
        jl0 c2 = ll0Var.c(this, null, true);
        c2.q(ol0Var);
        tn8.r(c2, hl.M(8.0f), 8.0f);
        this.Y0 = c2;
        jl0 c3 = ll0Var.c(this, null, true);
        c3.q(ol0Var);
        tn8.r(c3, hl.M(4.0f), 8.0f);
        this.Z0 = c3;
    }

    public final void m(a77 a77Var, TLRPC.ChatFull chatFull, boolean z) {
        int i;
        TLRPC.ChatFull chatFull2;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions2;
        this.I = a77Var;
        if (a77Var == null || (message = a77Var.k) == null || (tL_messageReactions2 = message.reactions) == null) {
            i = 0;
        } else {
            ArrayList<TLRPC.ReactionCount> arrayList = tL_messageReactions2.results;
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
        byte b = this.N0;
        this.J = b == 0 && this.I != null && i >= ef7.s1(this.K).O0(a77.B0(this.I.k));
        this.B0 = b == 0 && this.I != null && gd2.V(ef7.s1(this.K).M0(Long.valueOf(-a77.B0(this.I.k))));
        ArrayList arrayList2 = new ArrayList();
        if (a77Var == null || !a77Var.k3()) {
            chatFull2 = chatFull;
        } else {
            chatFull2 = ef7.s1(this.K).N0(-a77Var.Z0());
            if (chatFull2 == null) {
                this.L = -a77Var.Z0();
                ef7.s1(this.K).e3(0, -a77Var.Z0(), true);
                setVisibility(4);
                return;
            }
        }
        this.d0 = false;
        if (b == 3) {
            this.F0 = wec.h(this.K).p();
            e(arrayList2);
        } else if (b == 5) {
            this.F0 = true;
            e(arrayList2);
        } else if (this.J) {
            this.F0 = false;
            if (chatFull2 != null && chatFull2.paid_reactions_available) {
                this.d0 = true;
                k89 k89Var = new k89();
                k89Var.a = true;
                arrayList2.add(k89Var);
            }
            ArrayList<TLRPC.ReactionCount> arrayList3 = this.I.k.reactions.results;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                TLRPC.ReactionCount reactionCount2 = arrayList3.get(i3);
                i3++;
                arrayList2.add(k89.d(reactionCount2.reaction));
            }
        } else if (chatFull2 != null) {
            if (chatFull2.paid_reactions_available) {
                this.d0 = true;
                k89 k89Var2 = new k89();
                k89Var2.a = true;
                arrayList2.add(k89Var2);
            }
            TLRPC.ChatReactions chatReactions = chatFull2.available_reactions;
            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                TLRPC.Chat M0 = ef7.s1(this.K).M0(Long.valueOf(chatFull2.id));
                if (M0 == null || gd2.V(M0)) {
                    this.F0 = false;
                } else {
                    this.F0 = true;
                }
                e(arrayList2);
            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                ArrayList<TLRPC.Reaction> arrayList4 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
                int size3 = arrayList4.size();
                int i4 = 0;
                while (i4 < size3) {
                    TLRPC.Reaction reaction = arrayList4.get(i4);
                    i4++;
                    TLRPC.Reaction reaction2 = reaction;
                    ArrayList arrayList5 = qu6.d0(this.K).n;
                    int size4 = arrayList5.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size4) {
                            Object obj = arrayList5.get(i5);
                            i5++;
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                            if (!(reaction2 instanceof TLRPC.TL_reactionEmoji) || !tL_availableReaction.reaction.equals(((TLRPC.TL_reactionEmoji) reaction2).emoticon)) {
                                if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                    arrayList2.add(k89.d(reaction2));
                                    break;
                                }
                            } else {
                                arrayList2.add(k89.d(reaction2));
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            this.F0 = true;
            e(arrayList2);
        }
        HashSet hashSet = new HashSet();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            if (hashSet.contains(arrayList2.get(i6))) {
                i6--;
                arrayList2.remove(i6);
            } else {
                hashSet.add((k89) arrayList2.get(i6));
            }
            i6++;
        }
        this.G0 = !this.J && ((!this.F0 && arrayList2.size() > 16) || (this.F0 && !wec.h(this.K).p() && ef7.s1(this.K).M3()));
        if (b == 3 && !wec.h(this.K).p()) {
            this.G0 = false;
        }
        if (b == 4) {
            this.G0 = true;
        }
        ArrayList arrayList6 = this.U;
        arrayList6.clear();
        if (n()) {
            int M = (hl.q.x - hl.M(36.0f)) / hl.M(34.0f);
            if (M > 7) {
                M = 7;
            }
            int i7 = 0;
            if (M < 1) {
                M = 1;
            }
            while (i7 < Math.min(arrayList2.size(), M)) {
                arrayList6.add((k89) arrayList2.get(i7));
                i7++;
            }
            if (i7 < arrayList2.size()) {
                this.A0.d(-1, (k89) arrayList2.get(i7));
            }
        } else {
            arrayList6.addAll(arrayList2);
        }
        this.H0 = true;
        for (int i8 = 0; i8 < arrayList6.size(); i8++) {
            if (((k89) arrayList6.get(i8)).g != 0) {
                this.H0 = false;
            }
        }
        ArrayList arrayList7 = this.W;
        arrayList7.clear();
        arrayList7.addAll(arrayList2);
        if (arrayList2.size() * (((getLayoutParams().height - ((int) getTopOffset())) - getPaddingTop()) - getPaddingBottom()) < hl.M(200.0f)) {
            getLayoutParams().width = -2;
        }
        h93 h93Var = this.b0;
        w79 w79Var = (w79) h93Var.e;
        ArrayList arrayList8 = w79Var.e;
        ArrayList arrayList9 = w79Var.U;
        ArrayList arrayList10 = w79Var.d;
        arrayList8.clear();
        arrayList8.addAll(arrayList10);
        arrayList10.clear();
        for (int i9 = 0; i9 < arrayList9.size(); i9++) {
            k89 k89Var3 = (k89) arrayList9.get(i9);
            arrayList10.add(new m79(k89Var3.f == null ? 3 : 0, k89Var3));
        }
        if (!w79Var.V.isEmpty() && !ef7.s1(w79Var.K).M3()) {
            arrayList10.add(new m79(1, null));
        }
        if (w79Var.n()) {
            arrayList10.add(new m79(2, null));
        }
        if (z) {
            h93Var.E(arrayList8, arrayList10);
        } else {
            h93Var.f();
        }
        if (a77Var == null || (tL_messageReactions = a77Var.k.reactions) == null || tL_messageReactions.results == null) {
            return;
        }
        for (int i10 = 0; i10 < a77Var.k.reactions.results.size(); i10++) {
            if (a77Var.k.reactions.results.get(i10).chosen) {
                this.e0.add(k89.d(a77Var.k.reactions.results.get(i10).reaction));
            }
        }
    }

    public final boolean n() {
        return this.F0 || this.G0;
    }

    public final void o() {
        if (this.y0 != null) {
            return;
        }
        p53 p53Var = new p53(this.N0, this.u0, this.W, this.e0, this, this.l0, this.a);
        this.y0 = p53Var;
        ll0 ll0Var = this.a1;
        boolean z = true;
        if (ll0Var != null) {
            ol0 ol0Var = this.b1;
            w3a w3aVar = p53Var.m.g0;
            w3aVar.y = true;
            w3aVar.setBackground(null);
            w3aVar.updateColors();
            w3aVar.invalidate();
            jl0 c = ll0Var.c(p53Var.a, null, true);
            c.q(ol0Var);
            tn8.r(c, hl.M(12.0f), 8.0f);
            p53Var.A = c;
        }
        p53 p53Var2 = this.y0;
        v79 v79Var = this.h0;
        if (v79Var != null && !v79Var.b()) {
            z = false;
        }
        p53Var2.m.setLongPressEnabled(z);
        g();
        this.y0.q = new hk8(this, (byte) 25);
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.l4);
        lq7.f(this.K).b(this, lq7.T);
        if (this.N0 == 5) {
            lq7.f(this.K).b(this, lq7.v3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.l4);
        lq7.f(this.K).n(this, lq7.T);
        if (this.N0 == 5) {
            lq7.f(this.K).n(this, lq7.v3);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        h();
    }

    public final void p(boolean z) {
        ObjectAnimator duration;
        this.L0 = z;
        setTransitionProgress(0.0f);
        setAlpha(1.0f);
        this.M0.d();
        boolean j = qia.j();
        sx1 sx1Var = m1;
        if (j) {
            duration = ObjectAnimator.ofFloat(this, sx1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        } else {
            duration = ObjectAnimator.ofFloat(this, sx1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        }
        duration.addListener(new tz7(this, (byte) 1));
        duration.start();
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (getAlpha() != f && f == 0.0f) {
            this.D0.clear();
            int i = 0;
            while (true) {
                fu fuVar = this.b;
                if (i >= fuVar.getChildCount()) {
                    break;
                }
                if (fuVar.getChildAt(i) instanceof u79) {
                    ((u79) fuVar.getChildAt(i)).c();
                }
                i++;
            }
        }
        super.setAlpha(f);
    }

    public void setBubbleOffset(float f) {
        this.V0 = f;
    }

    public void setChatScrimView(be2 be2Var) {
        this.f1 = be2Var;
    }

    public void setCurrentAccount(int i) {
        this.K = i;
    }

    public void setCustomEmojiEnterProgress(float f) {
        this.x0 = f;
        be2 be2Var = this.f1;
        if (be2Var != null) {
            be2Var.setPopupAlpha(1.0f - f);
        }
        invalidate();
    }

    public void setCustomEmojiReactionsBackground(boolean z) {
        t53 t53Var = this.w0;
        if (!z) {
            t53Var.setBackground(null);
            return;
        }
        int M = hl.M(28.0f);
        int i = xrb.i6;
        vsb.R(t53Var, xrb.h0(M, 0, fn2.o(xrb.w0(null, i, false), 40)), null, vsb.g(i, 40), null);
    }

    public void setDelegate(v79 v79Var) {
        this.h0 = v79Var;
    }

    public void setFlippedVertically(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setFragment(e eVar) {
        this.u0 = eVar;
    }

    public void setHint(CharSequence charSequence) {
        this.R0 = true;
        if (this.S0 == null) {
            Context context = getContext();
            trb trbVar = this.l0;
            v86 v86Var = new v86(context, trbVar);
            this.S0 = v86Var;
            v86Var.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
            this.S0.setClickable(true);
            this.S0.setTextSize(1, 12.0f);
            byte b = this.N0;
            if (b == 1 || b == 2 || b == 4) {
                vsb.X(this.S0, xrb.G6, trbVar);
                this.S0.setAlpha(0.5f);
            } else {
                vsb.X(this.S0, xrb.z6, trbVar);
            }
            this.S0.setGravity(1);
            addView(this.S0, rwe.d(-1, -2.0f, 0, 0.0f, 6.0f, 0.0f, 0.0f));
        }
        this.S0.setText(charSequence);
        this.g1 = false;
        ((FrameLayout.LayoutParams) this.A0.getLayoutParams()).topMargin = hl.M(20.0f);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin = hl.M(20.0f);
    }

    public void setMiniBubblesOffset(float f) {
        this.W0 = f;
    }

    public void setMirrorX(boolean z) {
        this.N = z;
        invalidate();
    }

    public void setOnSwitchedToLoopView(Runnable runnable) {
        this.Q0 = runnable;
    }

    public void setParentLayout(be2 be2Var) {
        this.K0 = be2Var;
    }

    public void setSelectedEmojis(ArrayList<String> arrayList) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            k89 b2 = k89.b(str);
            hashSet.add(b2);
            this.f0.add(b2);
        }
        hl.e0(this.b, new i79(this, b));
    }

    public void setSelectedReaction(k89 k89Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (k89Var != null) {
            hashSet.add(k89Var);
        }
        this.b0.f();
    }

    public void setSelectedReactionAnimated(k89 k89Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (k89Var != null) {
            hashSet.add(k89Var);
        }
        hl.e0(this.b, new i79(this, (byte) 0));
    }

    public void setSelectedReactionInclusive(k89 k89Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (k89Var != null) {
            hashSet.add(k89Var);
        }
        hl.e0(this.b, new i79(this, (byte) 0));
    }

    public void setSelectedReactions(ArrayList<a77> arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        HashSet hashSet = this.e0;
        hashSet.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            a77 a77Var = arrayList.get(i);
            if (a77Var != null && (tL_messageReactions = a77Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < a77Var.k.reactions.results.size(); i2++) {
                    if (a77Var.k.reactions.results.get(i2).chosen) {
                        hashSet.add(k89.d(a77Var.k.reactions.results.get(i2).reaction));
                    }
                }
            }
        }
        this.b0.f();
    }

    public void setSelectedReactionsInclusive(ArrayList<a77> arrayList) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        hashSet.addAll(f(arrayList));
        hl.e0(this.b, new i79(this, (byte) 0));
    }

    public void setSkipDraw(boolean z) {
        if (this.e1 != z) {
            this.e1 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    fu fuVar = this.b;
                    if (i >= fuVar.getChildCount()) {
                        break;
                    }
                    if (fuVar.getChildAt(i) instanceof u79) {
                        u79 u79Var = (u79) fuVar.getChildAt(i);
                        boolean z2 = u79Var.r;
                        t79 t79Var = u79Var.b;
                        if (z2 && (t79Var.getImageReceiver().y() != null || t79Var.getImageReceiver().m() != null)) {
                            t79Var.setVisibility(0);
                            u79Var.a.setVisibility(4);
                            if (u79Var.s) {
                                u79Var.w = true;
                            }
                        }
                        u79Var.invalidate();
                    }
                    i++;
                }
            }
            invalidate();
        }
    }

    public void setStoryItem(TL_stories.StoryItem storyItem) {
        TLRPC.Reaction reaction;
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (storyItem != null && (reaction = storyItem.sent_reaction) != null) {
            hashSet.add(k89.d(reaction));
        }
        this.b0.f();
    }

    public void setTop(boolean z) {
        this.M = z;
    }

    public void setTransitionProgress(float f) {
        this.w = f;
        be2 be2Var = this.K0;
        if (be2Var != null) {
            if (!this.L0 || !qia.j()) {
                f = 1.0f;
            }
            be2Var.setReactionsTransitionProgress(f);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f != getTranslationX()) {
            super.setTranslationX(f);
        }
    }

    @Override // qrb
    public final void updateColors() {
        int v0;
        Paint paint = this.f;
        if (paint != null) {
            try {
                byte b = this.N0;
                if (b != 2 && b != 4 && paint.getColor() != (v0 = xrb.v0(xrb.G8, this.l0))) {
                    int alpha = paint.getAlpha();
                    paint.setColor(v0);
                    paint.setAlpha(alpha);
                    invalidate();
                }
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        no8 no8Var = this.v0;
        if (no8Var != null) {
            no8Var.setColor(fn2.f(0.7f, xrb.w0(null, xrb.F8, false), xrb.w0(null, xrb.h5, false)));
        }
        if (getWidth() <= 0 || getHeight() <= 0 || this.c1 == xrb.w0(null, xrb.G8, false)) {
            return;
        }
        h();
    }

    public void j() {
    }
}
