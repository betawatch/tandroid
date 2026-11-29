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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class x69 extends FrameLayout implements kp7, tqb {
    public static final qy1 m1 = new qy1(Float.class, "transitionProgress", (byte) 3);
    public final v69 A0;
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
    public s67 I;
    public final Paint I0;
    public boolean J;
    public final Paint J0;
    public int K;
    public ye2 K0;
    public long L;
    public boolean L0;
    public boolean M;
    public final qo M0;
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
    public n86 S0;
    public su T;
    public int T0;
    public final ArrayList U;
    public int U0;
    public final ArrayList V;
    public float V0;
    public final ArrayList W;
    public float W0;
    public jm0 X0;
    public jm0 Y0;
    public jm0 Z0;
    public boolean a;
    public final ug2 a0;
    public lm0 a1;
    public final fv b;
    public final da3 b0;
    public om0 b1;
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
    public ye2 f1;
    public final int[] g0;
    public boolean g1;
    public final Paint h;
    public w69 h0;
    public boolean h1;
    public final Rect i0;
    public boolean i1;
    public final Drawable j0;
    public Paint j1;
    public final boolean k0;
    public Matrix k1;
    public final wqb l0;
    public LinearGradient l1;
    public l79 m0;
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
    public on8 v0;
    public float w;
    public p63 w0;
    public final RectF x;
    public float x0;
    private Path y;
    public l63 y0;
    public ValueAnimator z0;

    /* JADX WARN: Multi-variable type inference failed */
    public x69(int i, int i2, wqb wqbVar, Context context, e eVar) {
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
        this.E = hm.L(72.0f);
        float L = hm.L(8.0f);
        this.F = L;
        this.G = L / 2.0f;
        this.H = hm.L(36.0f);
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
        this.M0 = new qo((int[]) null);
        this.P0 = true;
        this.h1 = false;
        this.N0 = i;
        this.c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        paint2.setColor(brb.v0(brb.i6, wqbVar));
        paint3.setColor(brb.v0(brb.Ak, wqbVar));
        this.l0 = wqbVar;
        this.K = i2;
        this.u0 = eVar;
        v69 v69Var = new v69(this, context);
        this.A0 = v69Var;
        v69Var.setVisibility(8);
        v69Var.P = false;
        v69Var.c.setVisibility(8);
        addView(v69Var);
        this.k0 = rha.c() && rha.o() != 0;
        Drawable mutate = context.getDrawable(R.drawable.reactions_bubble_shadow).mutate();
        this.j0 = mutate;
        int L2 = hm.L(7.0f);
        rect.bottom = L2;
        rect.right = L2;
        rect.top = L2;
        rect.left = L2;
        asb.x(this, mutate, brb.Ke, null, PorterDuff.Mode.MULTIPLY);
        fv fvVar = new fv((byte) 28, context, (Object) this);
        this.b = fvVar;
        fvVar.setClipChildren(false);
        fvVar.setClipToPadding(false);
        ug2 ug2Var = new ug2((ViewGroup) this, (byte) 4);
        this.a0 = ug2Var;
        fvVar.i(new k69(this, b));
        fvVar.setLayoutManager(ug2Var);
        fvVar.setOverScrollMode(2);
        da3 da3Var = new da3(this, b3);
        this.b0 = da3Var;
        fvVar.setAdapter(da3Var);
        fvVar.j(new r69(this));
        fvVar.j(new ur7(this, (byte) 9));
        fvVar.i(new k69(this, b2));
        fvVar.setOnItemClickListener(new u59(this, b2));
        fvVar.setOnItemLongClickListener(new jb3(this, i));
        addView(fvVar, dve.c(-1.0f, -1));
        setClipChildren(false);
        setClipToPadding(false);
        h();
        int paddingTop = (fvVar.getLayoutParams().height - fvVar.getPaddingTop()) - fvVar.getPaddingBottom();
        v69Var.getLayoutParams().width = paddingTop - hm.L(12.0f);
        v69Var.getLayoutParams().height = paddingTop;
        if (i == 2 || i == 4) {
            paint.setColor(co2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(brb.v0(brb.G8, wqbVar));
        }
        iu6.d0(i2).m1();
    }

    public static HashSet f(ArrayList arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        LongSparseArray longSparseArray = new LongSparseArray();
        HashSet hashSet = new HashSet();
        boolean z = true;
        int i = 0;
        while (i < arrayList.size()) {
            s67 s67Var = (s67) arrayList.get(i);
            hashSet.clear();
            if (s67Var != null && (tL_messageReactions = s67Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < s67Var.k.reactions.results.size(); i2++) {
                    if (s67Var.k.reactions.results.get(i2).chosen) {
                        l79 d = l79.d(s67Var.k.reactions.results.get(i2).reaction);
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
                hashSet2.add((l79) longSparseArray.valueAt(i4));
            }
        }
        return hashSet2;
    }

    public final void a(boolean z) {
        l63 l63Var = this.y0;
        if (l63Var != null) {
            if (!l63Var.r || !z) {
                l63Var.r = true;
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    byte b = 0;
                    ofFloat.addUpdateListener(new g63(l63Var, b));
                    ofFloat.addListener(new j63(l63Var, b));
                    ofFloat.setDuration(150L);
                    ofFloat.start();
                } else {
                    l63Var.f();
                }
            }
            this.y0 = null;
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G8));
        hashSet.add(Integer.valueOf(brb.F8));
        hashSet.add(Integer.valueOf(brb.h5));
    }

    public final void b() {
        l63 l63Var = this.y0;
        if (l63Var != null) {
            l63Var.d();
        }
    }

    public final void c(float f, float f2, float f3, int i, Canvas canvas) {
        r53 r53Var;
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
            r53Var = r53.f;
            canvas.clipRect(0.0f, 0.0f, measuredWidth, (hm.R1(f5, measuredHeight, r53Var.getInterpolation(this.P)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) + 1.0f);
        } else {
            float f6 = rectF2.bottom;
            r53Var = r53.f;
            canvas.clipRect(0.0f, (hm.R1(f6, 0.0f, r53Var.getInterpolation(this.P)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) - 1.0f, getMeasuredWidth(), hm.R1(hm.L(8.0f) + getMeasuredHeight(), getPaddingTop() - d(), r53Var.getInterpolation(this.P)));
        }
        float width = ((nd6.a0 || this.N) ? this.H : getWidth() - this.H) + this.V0;
        float paddingTop = this.M ? getPaddingTop() - d() : (getHeight() - getPaddingBottom()) + d();
        int L = hm.L(3.0f);
        Drawable drawable = this.j0;
        drawable.setAlpha(i);
        Paint paint = this.f;
        paint.setAlpha(i);
        float f7 = width - f;
        float f8 = L;
        float f9 = f8 * f2;
        int i2 = (int) (f7 - f9);
        float f10 = paddingTop - f;
        int i3 = (int) (f10 - f9);
        float f11 = width + f;
        int i4 = (int) (f11 + f9);
        float f12 = paddingTop + f;
        drawable.setBounds(i2, i3, i4, (int) (f12 + f9));
        drawable.draw(canvas);
        boolean n = this.h0.n();
        float f13 = paddingTop;
        RectF rectF3 = this.c0;
        if (n) {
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
                RectF rectF4 = hm.P;
                rectF4.set(f7, f10, f11, f12);
                Rect rect = hm.Q;
                rectF4.round(rect);
                rect.inset(-hm.L(8.0f), -hm.L(8.0f));
                this.Y0.setBounds(rect);
                this.Y0.setAlpha(paint.getAlpha());
                this.Y0.draw(canvas2);
            } else {
                canvas2.drawCircle(width, f13, f4, paint);
            }
        }
        boolean z2 = nd6.a0;
        float f14 = this.F;
        float width2 = this.V0 + this.W0 + ((z2 || this.N) ? this.H - f14 : (getWidth() - this.H) + f14);
        boolean z3 = this.M;
        float f15 = this.G;
        float R1 = hm.R1(z3 ? (getPaddingTop() - d()) - hm.L(16.0f) : ((getHeight() - f15) - f8) + d(), (f15 + f8) - d(), r53Var.getInterpolation(this.P));
        float f16 = (-hm.L(1.0f)) * f2;
        drawable.setBounds((int) ((width2 - f4) - f16), (int) ((R1 - f4) - f16), (int) (width2 + f4 + f16), (int) (f4 + R1 + f16));
        drawable.draw(canvas2);
        if (this.h0.n()) {
            rectF.set(width2 - f3, R1 - f3, width2 + f3, R1 + f3);
            Canvas canvas3 = canvas2;
            this.h0.j(canvas3, rectF, f3, getX(), getY(), i, false);
            canvas2 = canvas3;
        } else if (this.Z0 != null) {
            RectF rectF5 = hm.P;
            rectF5.set(width2 - f3, R1 - f3, width2 + f3, R1 + f3);
            Rect rect2 = hm.Q;
            rectF5.round(rect2);
            rect2.inset(-hm.L(8.0f), -hm.L(8.0f));
            this.Z0.setBounds(rect2);
            this.Z0.setAlpha(paint.getAlpha());
            this.Z0.draw(canvas2);
        } else {
            canvas2.drawCircle(width2, R1, f3, paint);
        }
        canvas2.restore();
        drawable.setAlpha(op7.d4);
        paint.setAlpha(op7.d4);
    }

    public final float d() {
        return (int) (getPullingLeftProgress() * hm.L(6.0f));
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id != this.L || getVisibility() == 0 || (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) {
                return;
            }
            m(this.I, null, true);
            setVisibility(0);
            p(false);
            return;
        }
        if (i != op7.l4) {
            if (i == op7.v3) {
                m(this.I, null, true);
            }
        } else if (this.N0 == 4) {
            invalidate();
            fv fvVar = this.b;
            fvVar.invalidate();
            fvVar.j1();
            for (int i3 = 0; i3 < fvVar.getChildCount(); i3++) {
                View childAt = fvVar.getChildAt(i3);
                if (childAt instanceof v69) {
                    v69 v69Var = (v69) childAt;
                    v69Var.a.invalidate();
                    v69Var.b.invalidate();
                } else {
                    childAt.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x08d6  */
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
        wm wmVar;
        nm nmVar;
        int i5;
        w69 w69Var;
        Canvas canvas2 = canvas;
        long min = Math.min(16L, System.currentTimeMillis() - this.Q);
        this.Q = System.currentTimeMillis();
        boolean z = this.O;
        float f13 = this.P;
        if (z) {
            if (f13 != 1.0f) {
                this.P = ow6.z(min, 220.0f, f13, 1.0f);
                invalidate();
            }
        } else if (f13 != 0.0f) {
            this.P = bq1.x(min, 220.0f, f13, 0.0f);
            invalidate();
        }
        n86 n86Var = this.S0;
        if (n86Var != null) {
            n86Var.setTranslationY(-d());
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
        l79 l79Var = this.m0;
        byte b2 = this.N0;
        if (l79Var != null && b2 != 5 && ((w69Var = this.h0) == null || w69Var.b())) {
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
        l79 l79Var2 = this.m0;
        if (l79Var2 == null || !l79Var2.a) {
            float f17 = this.o0;
            this.q0 = (f17 * 2.0f) + 1.0f;
            this.r0 = 1.0f - (f17 * 0.15f);
        } else {
            this.q0 = 1.0f;
            this.r0 = 1.0f;
        }
        int save = canvas2.save();
        if (nd6.a0 || this.N) {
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
        if (nd6.a0 || this.N) {
            max = Math.max(0.25f, this.w);
            f2 = 0.0f;
        } else {
            f2 = 1.0f - Math.max(0.25f, this.w);
            max = 1.0f;
        }
        float pullingLeftProgress = getPullingLeftProgress();
        float d = d();
        ye2 ye2Var = this.f1;
        if (ye2Var != null) {
            ye2Var.setExpandSize(d);
        }
        float width2 = (getWidth() - getPaddingRight()) * Math.min(1.0f, f2);
        float topOffset = getTopOffset();
        float paddingTop = getPaddingTop();
        fv fvVar = this.b;
        float f20 = f2;
        float f21 = max;
        RectF rectF4 = this.x;
        rectF4.set(getPaddingLeft() + width2, (((1.0f - this.r0) * fvVar.getMeasuredHeight()) + paddingTop) - d, (getWidth() - getPaddingRight()) * max, (getHeight() - getPaddingBottom()) + d);
        this.E = b10.c(d, 2.0f, rectF4.height() - topOffset, 2.0f);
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
            if (b2 == 1 || this.h0.n()) {
                i5 = save2;
                b = b2;
                rectF = rectF4;
                f4 = f18;
                i = 1;
                this.h0.j(canvas, rectF, this.E, getX(), getY(), op7.d4, false);
                canvas2 = canvas;
            } else {
                jm0 jm0Var = this.X0;
                Paint paint = this.f;
                if (jm0Var != null) {
                    Rect rect2 = hm.Q;
                    rectF4.round(rect2);
                    rect2.inset(-hm.L(8.0f), -hm.L(8.0f));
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
                            int v0 = brb.v0(brb.Ak, this.l0);
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, hm.L(64.0f), 0.0f, new int[]{v0, brb.p1(0.0f, v0)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            this.l1 = linearGradient;
                            this.j1.setShader(linearGradient);
                        }
                        this.k1.reset();
                        this.k1.postTranslate(rectF.left, rectF.top);
                        this.l1.setLocalMatrix(this.k1);
                        this.j1.setAlpha((int) (l * f3));
                        canvas2.drawRoundRect(rectF, f24, f24, this.j1);
                    } else if (((l79) it.next()).a) {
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
                while (i8 < fvVar.getChildCount()) {
                    View childAt = fvVar.getChildAt(i8);
                    boolean z2 = i;
                    if (this.w != 1.0f && rha.j()) {
                        i10 = (int) (Math.abs((((childAt.getMeasuredWidth() / f5) + childAt.getLeft()) / fvVar.getMeasuredWidth()) - 0.8f) * 200.0f);
                    }
                    RectF rectF5 = rectF;
                    if (childAt instanceof v69) {
                        v69 v69Var = (v69) fvVar.getChildAt(i8);
                        if (this.C0 != 0.0f) {
                            i4 = i8;
                            f10 = hm.L(46.0f) * Utilities.i(v69Var.getLeft() / (getMeasuredWidth() - hm.L(34.0f)), 1.0f, 0.0f) * getPullingLeftProgress();
                        } else {
                            i4 = i8;
                            f10 = 0.0f;
                        }
                        l79 l79Var3 = v69Var.e;
                        u69 u69Var = v69Var.a;
                        float f27 = f10;
                        u69 u69Var2 = v69Var.b;
                        u69 u69Var3 = v69Var.c;
                        f7 = f15;
                        if (l79Var3.equals(this.m0)) {
                            u69 u69Var4 = u69Var2.getVisibility() == 0 ? u69Var2 : u69Var;
                            v69Var.setPivotX(v69Var.getMeasuredWidth() >> 1);
                            v69Var.setPivotY(u69Var4.getY() + u69Var4.getMeasuredHeight());
                            v69Var.setScaleX(this.q0);
                            v69Var.setScaleY(this.q0);
                            if (!this.s0) {
                                if (this.R == null) {
                                    u69Var3.setVisibility(0);
                                    u69Var3.setAlpha(1.0f);
                                    if (u69Var3.getImageReceiver().B() || ((wmVar = u69Var3.e) != null && (nmVar = wmVar.k) != null && nmVar.B())) {
                                        u69Var4.setAlpha(0.0f);
                                    }
                                    f12 = 1.0f;
                                } else {
                                    f12 = 1.0f;
                                    u69Var3.setAlpha(1.0f - this.p0);
                                    u69Var4.setAlpha(this.p0);
                                }
                                if (this.o0 == f12) {
                                    this.s0 = z2;
                                    if (System.currentTimeMillis() - this.t0 > 300) {
                                        this.t0 = System.currentTimeMillis();
                                        i3 = save3;
                                        this.h0.a(v69Var, v69Var.e, true, false);
                                        canvas2.save();
                                        x = v69Var.getX() + fvVar.getX();
                                        scaleX = ((v69Var.getScaleX() * v69Var.getMeasuredWidth()) - v69Var.getMeasuredWidth()) / f5;
                                        f11 = x - scaleX;
                                        if (f11 >= 0.0f && v69Var.getTranslationX() >= 0.0f) {
                                            v69Var.setTranslationX((-f11) - f27);
                                        } else if (v69Var.getMeasuredWidth() + x + scaleX > getMeasuredWidth() || v69Var.getTranslationX() > 0.0f) {
                                            v69Var.setTranslationX(0.0f - f27);
                                        } else {
                                            v69Var.setTranslationX((((getMeasuredWidth() - x) - v69Var.getMeasuredWidth()) - scaleX) - f27);
                                        }
                                        canvas2.translate(v69Var.getX() + fvVar.getX(), v69Var.getY() + fvVar.getY());
                                        canvas2.scale(v69Var.getScaleX(), v69Var.getScaleY(), v69Var.getPivotX(), v69Var.getPivotY());
                                        v69Var.draw(canvas2);
                                        canvas2.restore();
                                    }
                                }
                            }
                            i3 = save3;
                            canvas2.save();
                            x = v69Var.getX() + fvVar.getX();
                            scaleX = ((v69Var.getScaleX() * v69Var.getMeasuredWidth()) - v69Var.getMeasuredWidth()) / f5;
                            f11 = x - scaleX;
                            if (f11 >= 0.0f) {
                            }
                            if (v69Var.getMeasuredWidth() + x + scaleX > getMeasuredWidth()) {
                            }
                            v69Var.setTranslationX(0.0f - f27);
                            canvas2.translate(v69Var.getX() + fvVar.getX(), v69Var.getY() + fvVar.getY());
                            canvas2.scale(v69Var.getScaleX(), v69Var.getScaleY(), v69Var.getPivotX(), v69Var.getPivotY());
                            v69Var.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i3 = save3;
                            int S2 = RecyclerView.S(v69Var);
                            float measuredWidth = (((this.q0 - 1.0f) * v69Var.getMeasuredWidth()) / 3.0f) - ((Math.abs(this.n0 - S2) - 1) * ((1.0f - this.r0) * v69Var.getMeasuredWidth()));
                            if (S2 < this.n0) {
                                v69Var.setPivotX(0.0f);
                                v69Var.setTranslationX(-measuredWidth);
                            } else {
                                v69Var.setPivotX(v69Var.getMeasuredWidth() - f27);
                                v69Var.setTranslationX(measuredWidth - f27);
                            }
                            v69Var.setPivotY(u69Var.getY() + u69Var.getMeasuredHeight());
                            v69Var.setScaleX(this.r0);
                            v69Var.setScaleY(this.r0);
                            u69Var3.setVisibility(4);
                            u69Var.setAlpha(1.0f);
                        }
                        if (childAt.getLeft() > i9) {
                            i9 = childAt.getLeft();
                        }
                        if (!this.O0 && (!v69Var.r || u69Var.getImageReceiver().y() != null)) {
                            if ((v69Var.getMeasuredWidth() / f5) + v69Var.getX() > 0.0f && (v69Var.getMeasuredWidth() / f5) + v69Var.getX() < fvVar.getWidth()) {
                                if (!hashSet.contains(v69Var)) {
                                    v69Var.b(i10);
                                    i10 += 30;
                                }
                                hashSet2.add(v69Var);
                            } else if (!v69Var.n) {
                                v69Var.c();
                            }
                        }
                    } else {
                        i3 = save3;
                        i4 = i8;
                        f7 = f15;
                        if (childAt == this.S) {
                            if ((childAt.getMeasuredWidth() / f5) + childAt.getX() <= 0.0f || (childAt.getMeasuredWidth() / f5) + childAt.getX() >= fvVar.getWidth()) {
                                on8 on8Var = this.v0;
                                f8 = 0.0f;
                                on8Var.setScaleX(0.0f);
                                on8Var.setScaleY(0.0f);
                                if (childAt == this.T) {
                                    if ((childAt.getMeasuredWidth() / f5) + childAt.getX() <= f8 || (childAt.getMeasuredWidth() / f5) + childAt.getX() >= fvVar.getWidth()) {
                                        p63 p63Var = this.w0;
                                        p63Var.setScaleX(0.0f);
                                        p63Var.setScaleY(0.0f);
                                        ((x69) p63Var.c).T.invalidate();
                                        ValueAnimator valueAnimator = (ValueAnimator) p63Var.b;
                                        if (valueAnimator != null) {
                                            valueAnimator.cancel();
                                        }
                                    } else {
                                        if (!hashSet.contains(childAt)) {
                                            if (this.w != 1.0f) {
                                                p63 p63Var2 = this.w0;
                                                p63Var2.setScaleX(0.0f);
                                                p63Var2.setScaleY(0.0f);
                                                ((x69) p63Var2.c).T.invalidate();
                                                ValueAnimator valueAnimator2 = (ValueAnimator) p63Var2.b;
                                                if (valueAnimator2 != null) {
                                                    valueAnimator2.cancel();
                                                }
                                            }
                                            p63 p63Var3 = this.w0;
                                            boolean z3 = ga6.e(8200) || rha.o() >= 1;
                                            p63Var3.invalidate();
                                            ValueAnimator valueAnimator3 = (ValueAnimator) p63Var3.b;
                                            if (valueAnimator3 != null) {
                                                valueAnimator3.removeAllListeners();
                                                ((ValueAnimator) p63Var3.b).cancel();
                                            }
                                            if (z3) {
                                                ValueAnimator ofFloat = ValueAnimator.ofFloat(p63Var3.getScaleX(), 1.0f);
                                                p63Var3.b = ofFloat;
                                                ofFloat.setInterpolator(hm.H);
                                                ((ValueAnimator) p63Var3.b).addUpdateListener(new o69(p63Var3, (byte) 0));
                                                ((ValueAnimator) p63Var3.b).setStartDelay((long) (i10 * ((x69) p63Var3.c).c));
                                                ((ValueAnimator) p63Var3.b).setDuration(300L);
                                                ((ValueAnimator) p63Var3.b).start();
                                            } else {
                                                p63Var3.setScaleX(1.0f);
                                                p63Var3.setScaleY(1.0f);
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
                                        on8 on8Var2 = this.v0;
                                        f9 = 0.0f;
                                        on8Var2.setScaleX(0.0f);
                                        on8Var2.setScaleY(0.0f);
                                    } else {
                                        f9 = 0.0f;
                                    }
                                    on8 on8Var3 = this.v0;
                                    ff1 ff1Var = on8Var3.K;
                                    if (ff1Var != null) {
                                        ff1Var.g = f9;
                                        ff1Var.j = false;
                                    }
                                    on8Var3.invalidate();
                                    on8Var3.animate().scaleX(1.1f).scaleY(1.1f).setStartDelay(i10).setInterpolator(hm.H).setDuration(300L);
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
                v69 v69Var2 = this.A0;
                if (pullingLeftProgress > 0.0f) {
                    float pullingLeftProgress2 = getPullingLeftProgress();
                    int measuredWidth3 = v69Var2.getMeasuredWidth() - hm.L(f5);
                    float f28 = i9 + measuredWidth3;
                    float i11 = Utilities.i(f28 / (getMeasuredWidth() - v69Var2.getMeasuredWidth()), 1.0f, 0.0f) * pullingLeftProgress2 * measuredWidth3;
                    if (v69Var2.getTag() == null) {
                        v69Var2.setTag(Float.valueOf(1.0f));
                        v69Var2.c();
                        v69Var2.b(0);
                    }
                    float i12 = Utilities.i(pullingLeftProgress2, 1.0f, 0.0f);
                    v69Var2.setScaleX(i12);
                    v69Var2.setScaleY(i12);
                    i = 1;
                    v69Var2.setTranslationX(((fvVar.getX() + f28) - i11) + (-((b3 == 1 || b3 == 2) ? hm.L(8.0f) : hm.L(20.0f))));
                    if (v69Var2.getVisibility() != 0) {
                        v69Var2.setVisibility(0);
                    }
                } else {
                    i = 1;
                    if (v69Var2.getVisibility() != 8 && this.P0) {
                        v69Var2.setVisibility(8);
                    }
                    if (v69Var2.getTag() != null) {
                        v69Var2.setTag(null);
                    }
                }
                if (!this.e1 && this.y0 != null) {
                    int z4 = (int) te4.z(1.0f, this.x0, Utilities.i(1.0f - (this.x0 / 0.2f), 1.0f, 0.0f), f3);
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
                canvas2.translate((1.0f - this.w) * getWidth() * ((!nd6.a0 || this.N) ? -1 : i), 0.0f);
                fvVar.setTranslationX(-width2);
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
                c(f14, max2, f29, op7.d4, canvas2);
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
        canvas2.translate((1.0f - this.w) * getWidth() * ((!nd6.a0 || this.N) ? -1 : i), 0.0f);
        fvVar.setTranslationX(-width2);
        super.dispatchDraw(canvas);
        if (!n) {
        }
        canvas2.restoreToCount(i2);
        c(f14, max2, f292, op7.d4, canvas2);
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
                l79 l79Var = (l79) it.next();
                if (!hashSet.contains(l79Var)) {
                    hashSet.add(l79Var);
                    arrayList.add(l79Var);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
            }
            ArrayList arrayList2 = iu6.d0(this.K).n;
            while (i < arrayList2.size()) {
                l79 c = l79.c((TLRPC.TL_availableReaction) arrayList2.get(i));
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
                ArrayList arrayList3 = iu6.d0(i3).n;
                while (i < arrayList3.size()) {
                    arrayList.add(l79.c((TLRPC.TL_availableReaction) arrayList3.get(i)));
                    i++;
                }
                return;
            }
            ArrayList arrayList4 = iu6.d0(i3).H1;
            int i4 = 0;
            while (i < arrayList4.size()) {
                l79 d = l79.d((TLRPC.Reaction) arrayList4.get(i));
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
            TLRPC.messages_AvailableEffects F0 = ye7.t1(i5).F0();
            if (F0 != null) {
                while (i < F0.effects.size()) {
                    l79 e = l79.e(F0.effects.get(i));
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
        ArrayList arrayList5 = b == 3 ? iu6.d0(i5).H1 : iu6.d0(i5).G1;
        if (b == 3) {
            TLRPC.TL_messages_savedReactionsTags I1 = ye7.t1(this.K).I1(0L, false);
            if (I1 != null) {
                for (int i6 = 0; i6 < I1.tags.size(); i6++) {
                    l79 d2 = l79.d(I1.tags.get(i6).reaction);
                    if (!hashSet.contains(d2)) {
                        hashSet.add(d2);
                        arrayList.add(d2);
                    }
                }
            }
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                l79 d3 = l79.d((TLRPC.Reaction) arrayList5.get(i7));
                if (!hashSet.contains(d3)) {
                    hashSet.add(d3);
                    arrayList.add(d3);
                }
            }
        } else {
            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                l79 d4 = l79.d((TLRPC.Reaction) arrayList5.get(i8));
                if (!hashSet.contains(d4) && (b == 3 || aec.h(this.K).p() || d4.g == 0)) {
                    hashSet.add(d4);
                    arrayList.add(d4);
                }
            }
        }
        if (b != 3 || aec.h(this.K).p()) {
            ArrayList arrayList6 = iu6.d0(this.K).F1;
            for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                l79 d5 = l79.d((TLRPC.Reaction) arrayList6.get(i9));
                if (!hashSet.contains(d5)) {
                    hashSet.add(d5);
                    arrayList.add(d5);
                }
            }
            ArrayList arrayList7 = iu6.d0(this.K).n;
            while (i < arrayList7.size()) {
                l79 c2 = l79.c((TLRPC.TL_availableReaction) arrayList7.get(i));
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
            fv fvVar = this.b;
            if (i >= fvVar.getChildCount()) {
                return;
            }
            View childAt = fvVar.getChildAt(i);
            if (childAt instanceof v69) {
                ((v69) childAt).b.invalidate();
            }
            i++;
        }
    }

    public w69 getDelegate() {
        return this.h0;
    }

    public int getHintTextWidth() {
        return this.T0;
    }

    public int getItemsCount() {
        return (n() ? 1 : 0) + this.U.size() + 1;
    }

    public float getPullingLeftProgress() {
        return Utilities.i(this.C0 / hm.L(42.0f), 2.0f, 0.0f);
    }

    public l63 getReactionsWindow() {
        return this.y0;
    }

    public String getSelectedEmoji() {
        TLRPC.Document e;
        HashSet hashSet = this.e0;
        if (hashSet.isEmpty()) {
            return "";
        }
        l79 l79Var = (l79) hashSet.iterator().next();
        long j = l79Var.g;
        String str = null;
        if (j != 0 && (e = wm.e(this.K, j)) != null) {
            str = s67.V(e, null, null);
        }
        if (TextUtils.isEmpty(str)) {
            str = l79Var.f;
        }
        return TextUtils.isEmpty(str) ? "👍" : str;
    }

    public HashSet<l79> getSelectedReactions() {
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
            return (hm.L(36.0f) * itemsCount) - hm.L(4.0f);
        }
        return hm.L(16.0f) + bq1.h(itemsCount, 1, hm.L(2.0f), hm.L(36.0f) * itemsCount);
    }

    public List<l79> getVisibleReactionsList() {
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
        l63 l63Var = this.y0;
        if (l63Var == null) {
            return null;
        }
        return l63Var.c;
    }

    public final void h() {
        int L = hm.L(24.0f);
        float height = getHeight() / 2.0f;
        int w0 = brb.w0(null, brb.G8, false);
        this.c1 = w0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.h.setShader(new LinearGradient(0.0f, height, L, height, w0, 0, tileMode));
        this.n.setShader(new LinearGradient(getWidth(), height, getWidth() - L, height, w0, 0, tileMode));
        invalidate();
    }

    public final void i(View view, l79 l79Var, boolean z) {
        w69 w69Var = this.h0;
        if (w69Var != null) {
            w69Var.a(view, l79Var, z, true);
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
        j69 j69Var = new j69(this, (byte) 1);
        fv fvVar = this.b;
        hm.d0(fvVar, j69Var);
        this.D0.clear();
        fvVar.invalidate();
        su suVar = this.T;
        if (suVar != null) {
            suVar.invalidate();
        }
        invalidate();
    }

    public final void l(lm0 lm0Var, om0 om0Var) {
        this.a1 = lm0Var;
        this.b1 = om0Var;
        jm0 c = lm0Var.c(this, null, true);
        c.q(om0Var);
        um8.r(c, hm.L(24.0f), 8.0f);
        this.X0 = c;
        jm0 c2 = lm0Var.c(this, null, true);
        c2.q(om0Var);
        um8.r(c2, hm.L(8.0f), 8.0f);
        this.Y0 = c2;
        jm0 c3 = lm0Var.c(this, null, true);
        c3.q(om0Var);
        um8.r(c3, hm.L(4.0f), 8.0f);
        this.Z0 = c3;
    }

    public final void m(s67 s67Var, TLRPC.ChatFull chatFull, boolean z) {
        int i;
        TLRPC.ChatFull chatFull2;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions2;
        this.I = s67Var;
        if (s67Var == null || (message = s67Var.k) == null || (tL_messageReactions2 = message.reactions) == null) {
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
        this.J = b == 0 && this.I != null && i >= ye7.t1(this.K).P0(s67.B0(this.I.k));
        this.B0 = b == 0 && this.I != null && de2.V(ye7.t1(this.K).N0(Long.valueOf(-s67.B0(this.I.k))));
        ArrayList arrayList2 = new ArrayList();
        if (s67Var == null || !s67Var.k3()) {
            chatFull2 = chatFull;
        } else {
            chatFull2 = ye7.t1(this.K).O0(-s67Var.Z0());
            if (chatFull2 == null) {
                this.L = -s67Var.Z0();
                ye7.t1(this.K).f3(0, -s67Var.Z0(), true);
                setVisibility(4);
                return;
            }
        }
        this.d0 = false;
        if (b == 3) {
            this.F0 = aec.h(this.K).p();
            e(arrayList2);
        } else if (b == 5) {
            this.F0 = true;
            e(arrayList2);
        } else if (this.J) {
            this.F0 = false;
            if (chatFull2 != null && chatFull2.paid_reactions_available) {
                this.d0 = true;
                l79 l79Var = new l79();
                l79Var.a = true;
                arrayList2.add(l79Var);
            }
            ArrayList<TLRPC.ReactionCount> arrayList3 = this.I.k.reactions.results;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                TLRPC.ReactionCount reactionCount2 = arrayList3.get(i3);
                i3++;
                arrayList2.add(l79.d(reactionCount2.reaction));
            }
        } else if (chatFull2 != null) {
            if (chatFull2.paid_reactions_available) {
                this.d0 = true;
                l79 l79Var2 = new l79();
                l79Var2.a = true;
                arrayList2.add(l79Var2);
            }
            TLRPC.ChatReactions chatReactions = chatFull2.available_reactions;
            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                TLRPC.Chat N0 = ye7.t1(this.K).N0(Long.valueOf(chatFull2.id));
                if (N0 == null || de2.V(N0)) {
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
                    ArrayList arrayList5 = iu6.d0(this.K).n;
                    int size4 = arrayList5.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size4) {
                            Object obj = arrayList5.get(i5);
                            i5++;
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                            if (!(reaction2 instanceof TLRPC.TL_reactionEmoji) || !tL_availableReaction.reaction.equals(((TLRPC.TL_reactionEmoji) reaction2).emoticon)) {
                                if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                    arrayList2.add(l79.d(reaction2));
                                    break;
                                }
                            } else {
                                arrayList2.add(l79.d(reaction2));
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
                hashSet.add((l79) arrayList2.get(i6));
            }
            i6++;
        }
        this.G0 = !this.J && ((!this.F0 && arrayList2.size() > 16) || (this.F0 && !aec.h(this.K).p() && ye7.t1(this.K).N3()));
        if (b == 3 && !aec.h(this.K).p()) {
            this.G0 = false;
        }
        if (b == 4) {
            this.G0 = true;
        }
        ArrayList arrayList6 = this.U;
        arrayList6.clear();
        if (n()) {
            int L = (hm.q.x - hm.L(36.0f)) / hm.L(34.0f);
            if (L > 7) {
                L = 7;
            }
            int i7 = 0;
            if (L < 1) {
                L = 1;
            }
            while (i7 < Math.min(arrayList2.size(), L)) {
                arrayList6.add((l79) arrayList2.get(i7));
                i7++;
            }
            if (i7 < arrayList2.size()) {
                this.A0.d(-1, (l79) arrayList2.get(i7));
            }
        } else {
            arrayList6.addAll(arrayList2);
        }
        this.H0 = true;
        for (int i8 = 0; i8 < arrayList6.size(); i8++) {
            if (((l79) arrayList6.get(i8)).g != 0) {
                this.H0 = false;
            }
        }
        ArrayList arrayList7 = this.W;
        arrayList7.clear();
        arrayList7.addAll(arrayList2);
        if (arrayList2.size() * (((getLayoutParams().height - ((int) getTopOffset())) - getPaddingTop()) - getPaddingBottom()) < hm.L(200.0f)) {
            getLayoutParams().width = -2;
        }
        da3 da3Var = this.b0;
        x69 x69Var = (x69) da3Var.e;
        ArrayList arrayList8 = x69Var.e;
        ArrayList arrayList9 = x69Var.U;
        ArrayList arrayList10 = x69Var.d;
        arrayList8.clear();
        arrayList8.addAll(arrayList10);
        arrayList10.clear();
        for (int i9 = 0; i9 < arrayList9.size(); i9++) {
            l79 l79Var3 = (l79) arrayList9.get(i9);
            arrayList10.add(new n69(l79Var3.f == null ? 3 : 0, l79Var3));
        }
        if (!x69Var.V.isEmpty() && !ye7.t1(x69Var.K).N3()) {
            arrayList10.add(new n69(1, null));
        }
        if (x69Var.n()) {
            arrayList10.add(new n69(2, null));
        }
        if (z) {
            da3Var.E(arrayList8, arrayList10);
        } else {
            da3Var.f();
        }
        if (s67Var == null || (tL_messageReactions = s67Var.k.reactions) == null || tL_messageReactions.results == null) {
            return;
        }
        for (int i10 = 0; i10 < s67Var.k.reactions.results.size(); i10++) {
            if (s67Var.k.reactions.results.get(i10).chosen) {
                this.e0.add(l79.d(s67Var.k.reactions.results.get(i10).reaction));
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
        l63 l63Var = new l63(this.N0, this.u0, this.W, this.e0, this, this.l0, this.a);
        this.y0 = l63Var;
        lm0 lm0Var = this.a1;
        boolean z = true;
        if (lm0Var != null) {
            om0 om0Var = this.b1;
            x2a x2aVar = l63Var.m.g0;
            x2aVar.y = true;
            x2aVar.setBackground(null);
            x2aVar.updateColors();
            x2aVar.invalidate();
            jm0 c = lm0Var.c(l63Var.a, null, true);
            c.q(om0Var);
            um8.r(c, hm.L(12.0f), 8.0f);
            l63Var.A = c;
        }
        l63 l63Var2 = this.y0;
        w69 w69Var = this.h0;
        if (w69Var != null && !w69Var.b()) {
            z = false;
        }
        l63Var2.m.setLongPressEnabled(z);
        g();
        this.y0.q = new aj8(this, (byte) 26);
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.l4);
        op7.f(this.K).b(this, op7.T);
        if (this.N0 == 5) {
            op7.f(this.K).b(this, op7.v3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.l4);
        op7.f(this.K).n(this, op7.T);
        if (this.N0 == 5) {
            op7.f(this.K).n(this, op7.v3);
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
        boolean j = rha.j();
        qy1 qy1Var = m1;
        if (j) {
            duration = ObjectAnimator.ofFloat(this, qy1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        } else {
            duration = ObjectAnimator.ofFloat(this, qy1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        }
        duration.addListener(new xy7(this, (byte) 1));
        duration.start();
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (getAlpha() != f && f == 0.0f) {
            this.D0.clear();
            int i = 0;
            while (true) {
                fv fvVar = this.b;
                if (i >= fvVar.getChildCount()) {
                    break;
                }
                if (fvVar.getChildAt(i) instanceof v69) {
                    ((v69) fvVar.getChildAt(i)).c();
                }
                i++;
            }
        }
        super.setAlpha(f);
    }

    public void setBubbleOffset(float f) {
        this.V0 = f;
    }

    public void setChatScrimView(ye2 ye2Var) {
        this.f1 = ye2Var;
    }

    public void setCurrentAccount(int i) {
        this.K = i;
    }

    public void setCustomEmojiEnterProgress(float f) {
        this.x0 = f;
        ye2 ye2Var = this.f1;
        if (ye2Var != null) {
            ye2Var.setPopupAlpha(1.0f - f);
        }
        invalidate();
    }

    public void setCustomEmojiReactionsBackground(boolean z) {
        p63 p63Var = this.w0;
        if (!z) {
            p63Var.setBackground(null);
            return;
        }
        int L = hm.L(28.0f);
        int i = brb.i6;
        asb.R(p63Var, brb.h0(L, 0, co2.p(brb.w0(null, i, false), 40)), null, asb.g(i, 40), null);
    }

    public void setDelegate(w69 w69Var) {
        this.h0 = w69Var;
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
            wqb wqbVar = this.l0;
            n86 n86Var = new n86(context, wqbVar);
            this.S0 = n86Var;
            n86Var.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
            this.S0.setClickable(true);
            this.S0.setTextSize(1, 12.0f);
            byte b = this.N0;
            if (b == 1 || b == 2 || b == 4) {
                asb.X(this.S0, brb.G6, wqbVar);
                this.S0.setAlpha(0.5f);
            } else {
                asb.X(this.S0, brb.z6, wqbVar);
            }
            this.S0.setGravity(1);
            addView(this.S0, dve.d(-1, -2.0f, 0, 0.0f, 6.0f, 0.0f, 0.0f));
        }
        this.S0.setText(charSequence);
        this.g1 = false;
        ((FrameLayout.LayoutParams) this.A0.getLayoutParams()).topMargin = hm.L(20.0f);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin = hm.L(20.0f);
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

    public void setParentLayout(ye2 ye2Var) {
        this.K0 = ye2Var;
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
            l79 b2 = l79.b(str);
            hashSet.add(b2);
            this.f0.add(b2);
        }
        hm.d0(this.b, new j69(this, b));
    }

    public void setSelectedReaction(l79 l79Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (l79Var != null) {
            hashSet.add(l79Var);
        }
        this.b0.f();
    }

    public void setSelectedReactionAnimated(l79 l79Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (l79Var != null) {
            hashSet.add(l79Var);
        }
        hm.d0(this.b, new j69(this, (byte) 0));
    }

    public void setSelectedReactionInclusive(l79 l79Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (l79Var != null) {
            hashSet.add(l79Var);
        }
        hm.d0(this.b, new j69(this, (byte) 0));
    }

    public void setSelectedReactions(ArrayList<s67> arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        HashSet hashSet = this.e0;
        hashSet.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            s67 s67Var = arrayList.get(i);
            if (s67Var != null && (tL_messageReactions = s67Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < s67Var.k.reactions.results.size(); i2++) {
                    if (s67Var.k.reactions.results.get(i2).chosen) {
                        hashSet.add(l79.d(s67Var.k.reactions.results.get(i2).reaction));
                    }
                }
            }
        }
        this.b0.f();
    }

    public void setSelectedReactionsInclusive(ArrayList<s67> arrayList) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        hashSet.addAll(f(arrayList));
        hm.d0(this.b, new j69(this, (byte) 0));
    }

    public void setSkipDraw(boolean z) {
        if (this.e1 != z) {
            this.e1 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    fv fvVar = this.b;
                    if (i >= fvVar.getChildCount()) {
                        break;
                    }
                    if (fvVar.getChildAt(i) instanceof v69) {
                        v69 v69Var = (v69) fvVar.getChildAt(i);
                        boolean z2 = v69Var.r;
                        u69 u69Var = v69Var.b;
                        if (z2 && (u69Var.getImageReceiver().y() != null || u69Var.getImageReceiver().m() != null)) {
                            u69Var.setVisibility(0);
                            v69Var.a.setVisibility(4);
                            if (v69Var.s) {
                                v69Var.w = true;
                            }
                        }
                        v69Var.invalidate();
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
            hashSet.add(l79.d(reaction));
        }
        this.b0.f();
    }

    public void setTop(boolean z) {
        this.M = z;
    }

    public void setTransitionProgress(float f) {
        this.w = f;
        ye2 ye2Var = this.K0;
        if (ye2Var != null) {
            if (!this.L0 || !rha.j()) {
                f = 1.0f;
            }
            ye2Var.setReactionsTransitionProgress(f);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f != getTranslationX()) {
            super.setTranslationX(f);
        }
    }

    @Override // tqb
    public final void updateColors() {
        int v0;
        Paint paint = this.f;
        if (paint != null) {
            try {
                byte b = this.N0;
                if (b != 2 && b != 4 && paint.getColor() != (v0 = brb.v0(brb.G8, this.l0))) {
                    int alpha = paint.getAlpha();
                    paint.setColor(v0);
                    paint.setAlpha(alpha);
                    invalidate();
                }
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        on8 on8Var = this.v0;
        if (on8Var != null) {
            on8Var.setColor(co2.f(0.7f, brb.w0(null, brb.F8, false), brb.w0(null, brb.h5, false)));
        }
        if (getWidth() <= 0 || getHeight() <= 0 || this.c1 == brb.w0(null, brb.G8, false)) {
            return;
        }
        h();
    }

    public void j() {
    }
}
