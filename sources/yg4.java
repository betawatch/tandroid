// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class yg4 extends FrameLayout {
    public final zq3 A0;
    public float B0;
    public final q30 C0;
    public up0 D0;
    public boolean E0;
    public float F0;
    public ValueAnimator G0;
    public boolean H;
    public uh3 H0;
    public boolean I;
    public uh3 I0;
    public final pv J;
    public zm0 J0;
    public final int K;
    private final Path K0;
    public final bf2 L;
    public final st M;
    public tg4 N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public float U;
    public int V;
    public int W;
    public final ave a;
    public int a0;
    public final TextPaint b;
    public final GradientDrawable b0;
    public final TextPaint c;
    public int c0;
    public final TextPaint d;
    public int d0;
    public final Paint e;
    public int e0;
    public PorterDuffColorFilter f;
    public int f0;
    public int g0;
    public final ArrayList h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public boolean m0;
    public boolean n;
    public final q33 n0;
    public final SparseIntArray o0;
    public final SparseIntArray p0;
    public final SparseIntArray q0;
    public long r;
    public final SparseIntArray r0;
    public boolean s;
    public final SparseIntArray s0;
    public final SparseIntArray t0;
    public float u0;
    public int v0;
    public float w;
    public int w0;
    public float x;
    public final qg4 x0;
    public AnimatorSet y;
    public Drawable y0;
    public int z0;

    public yg4(Context context, ave aveVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.c = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.d = textPaint3;
        this.e = new Paint(1);
        this.f = new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_IN);
        this.h = new ArrayList();
        this.P = -1;
        this.V = -1;
        this.W = -1;
        this.a0 = -1;
        this.c0 = eve.E8;
        this.d0 = eve.C8;
        this.e0 = eve.D8;
        this.f0 = eve.F8;
        this.g0 = eve.m8;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.n0 = q33.h;
        this.o0 = new SparseIntArray(5);
        this.p0 = new SparseIntArray(5);
        this.q0 = new SparseIntArray(5);
        this.r0 = new SparseIntArray(5);
        this.s0 = new SparseIntArray(5);
        this.t0 = new SparseIntArray(5);
        this.A0 = new zq3(this, (byte) 8);
        this.C0 = new q30(this, (byte) 3);
        this.K0 = new Path();
        this.a = aveVar;
        textPaint2.setTextSize(pm.O(11.0f));
        textPaint2.setTypeface(pm.o());
        textPaint.setTextSize(pm.O(14.0f));
        textPaint.setTypeface(pm.o());
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(pm.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.b0 = gradientDrawable;
        float O = pm.O(14.0f);
        gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        gradientDrawable.setColor(eve.u0(this.c0, aveVar));
        setHorizontalScrollBarEnabled(false);
        pv pvVar = new pv((byte) 18, context, (Object) this);
        this.J = pvVar;
        pvVar.setClipChildren(false);
        qg4 qg4Var = new qg4(this);
        this.x0 = qg4Var;
        qg4Var.C = false;
        pvVar.setItemAnimator(qg4Var);
        pvVar.setSelectorType(9);
        pvVar.setSelectorRadius(6);
        fwe.l(pvVar, 20, this.f0, aveVar);
        bf2 bf2Var = new bf2((ViewGroup) this, (byte) 1);
        this.L = bf2Var;
        pvVar.setLayoutManager(bf2Var);
        new zv5(new xg4(this)).h(pvVar);
        int max = Math.max(0, pm.M(11.5f));
        this.K = max;
        pvVar.setPadding(max, 0, max, 0);
        pvVar.setClipToPadding(false);
        pvVar.setDrawSelectorBehind(true);
        st stVar = new st((byte) 6, context, (Object) this);
        this.M = stVar;
        stVar.C(true);
        pvVar.setAdapter(stVar);
        pvVar.setOnItemClickListener(new og4(this));
        pvVar.setOnItemLongClickListener(new og4(this));
        pvVar.setOnScrollListener(new un2(this, (byte) 13));
        pvVar.C2 = true;
        pvVar.setOverScrollMode(2);
        addView(pvVar, f2i.e(-1, 36, 48));
    }

    private void setUnreadOnlyBannerProgress(float f) {
        if (this.F0 != f) {
            this.F0 = f;
            up0 up0Var = this.D0;
            if (up0Var != null) {
                up0Var.setAlpha(f);
                this.D0.setVisibility(f > 0.0f ? 0 : 8);
                this.D0.setClickable(this.E0);
            }
            requestLayout();
            invalidate();
            uh3 uh3Var = this.I0;
            if (uh3Var != null) {
                uh3Var.run();
            }
        }
    }

    public final void a(int i, int i2, String str) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size == 0 && this.P == -1) {
            this.P = i;
        }
        this.o0.put(size, i);
        this.p0.put(size, i2);
        this.q0.put(i, size);
        int i3 = this.P;
        if (i3 != -1 && i3 == i) {
            this.O = size;
        }
        ug4 ug4Var = new ug4(this, i, str, false);
        ug4Var.e = false;
        ug4Var.f = false;
        this.Q = s98.u(24.0f, ug4Var.a(true), this.Q);
        arrayList.add(ug4Var);
    }

    public final void b(int i, int i2, String str, ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        if (size == 0 && this.P == -1) {
            this.P = i;
        }
        this.o0.put(size, i);
        this.p0.put(size, i2);
        this.q0.put(i, size);
        int i3 = this.P;
        if (i3 != -1 && i3 == i) {
            this.O = size;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        TextPaint textPaint = this.b;
        ug4 ug4Var = new ug4(this, i, n57.Q5(lw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), arrayList, textPaint.getFontMetricsInt(), false), z);
        ug4Var.e = z2;
        ug4Var.f = z3;
        this.Q = s98.u(24.0f, ug4Var.a(true), this.Q);
        arrayList2.add(ug4Var);
    }

    public final void c(int i, int i2, int i3, int i4, int i5) {
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.h0 = i;
        this.i0 = i2;
        this.j0 = i3;
        this.k0 = i5;
        this.f0 = i4;
        fwe.J(this.J, i4, this.a);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.y = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.C0, 0.0f, 1.0f));
        this.y.setDuration(320L);
        this.y.addListener(new sg4(this, (byte) 1));
        this.y.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            ug4 ug4Var = (ug4) arrayList.get(i);
            if (ug4Var.d != this.N.y(ug4Var.a) && this.N.y(ug4Var.a) >= 0) {
                if (this.r0.get(i) != ug4Var.a(true) || this.m0) {
                    this.m0 = true;
                    requestLayout();
                    this.Q = 0;
                    ug4 e = e();
                    if (e != null) {
                        e.b(md6.M0(2131750730, null));
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        this.Q = s98.u(24.0f, ((ug4) arrayList.get(i2)).a(true), this.Q);
                    }
                    z = true;
                    if (z) {
                        return;
                    }
                    this.J.setItemAnimator(this.x0);
                    this.M.f();
                    return;
                }
                z = true;
            }
        }
        if (z) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.clipPath(this.K0);
        super.dispatchDraw(canvas);
        if (this.F0 <= 0.0f || this.D0 == null) {
            canvas2 = canvas;
        } else {
            int alpha = eve.h0.getAlpha();
            eve.h0.setAlpha((int) (alpha * this.F0));
            float top = this.D0.getTop();
            canvas2 = canvas;
            canvas2.drawLine(pm.M(9.0f), top, getMeasuredWidth() - pm.M(9.0f), top, eve.h0);
            eve.h0.setAlpha(alpha);
        }
        canvas2.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        float f2;
        float f3;
        z89 N;
        int i;
        int i2;
        boolean drawChild = super.drawChild(canvas, view, j);
        pv pvVar = this.J;
        if (view == pvVar) {
            getMeasuredHeight();
            int alpha = (int) (pvVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.b0;
            gradientDrawable.setAlpha(alpha);
            if (this.T || this.V != -1) {
                int K0 = this.L.K0();
                if (K0 == -1 || (N = pvVar.N(K0)) == null) {
                    f = 2.0f;
                    f2 = 0.0f;
                    f3 = 0.0f;
                } else {
                    if (this.T) {
                        i = this.v0;
                        i2 = this.O;
                    } else {
                        i = this.O;
                        i2 = this.V;
                    }
                    SparseIntArray sparseIntArray = this.t0;
                    int i3 = sparseIntArray.get(i);
                    int i4 = sparseIntArray.get(i2);
                    SparseIntArray sparseIntArray2 = this.r0;
                    f = 2.0f;
                    int i5 = sparseIntArray2.get(i);
                    int i6 = sparseIntArray2.get(i2);
                    SparseIntArray sparseIntArray3 = this.s0;
                    sparseIntArray3.get(i);
                    sparseIntArray3.get(i2);
                    float M = this.R != 0 ? pm.M(12.0f) + pm.Y1(this.U, i3, i4) : pm.M(12.0f) + (pm.Y1(this.U, i3, i4) - (sparseIntArray.get(K0) - N.a.getLeft()));
                    f3 = pm.Y1(this.U, i5, i6);
                    f2 = M;
                }
            } else {
                z89 N2 = pvVar.N(this.O);
                if (N2 != null) {
                    wg4 wg4Var = (wg4) N2.a;
                    f3 = Math.max(pm.M(16.0f), wg4Var.d0 ? pm.V1(wg4Var.m0, wg4Var.d, wg4Var.y) : wg4Var.d);
                    f2 = (int) op1.x(wg4Var.d0 ? pm.V1(wg4Var.m0 + pm.M(20.0f), wg4Var.getMeasuredWidth(), wg4Var.y) : wg4Var.getMeasuredWidth(), f3, 2.0f, wg4Var.getX());
                } else {
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
                f = 2.0f;
            }
            if (f3 != 0.0f) {
                canvas.save();
                canvas.translate(pvVar.getTranslationX(), 0.0f);
                canvas.scale(pvVar.getScaleX(), 1.0f, pvVar.getX() + pvVar.getPivotX(), pvVar.getPivotY());
                float f4 = this.R / f;
                int measuredHeight = ((pvVar.getMeasuredHeight() / 2) + pvVar.getTop()) - pm.M(14.0f);
                gradientDrawable.setBounds((int) ((f2 - pm.M(12.5f)) - f4), measuredHeight, (int) (f2 + f3 + pm.M(12.5f) + f4), pm.M(28.0f) + measuredHeight);
                gradientDrawable.setAlpha(31);
                gradientDrawable.draw(canvas);
                canvas.restore();
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long min = Math.min(17L, elapsedRealtime - this.r);
        this.r = elapsedRealtime;
        boolean z = this.n;
        boolean z2 = true;
        if (z || this.w != 0.0f) {
            boolean z3 = this.s;
            float f5 = this.w;
            if (z3) {
                boolean z4 = f5 <= 0.0f;
                float f6 = (min / 420.0f) + f5;
                this.w = f6;
                if (!z && z4 && f6 >= 0.0f) {
                    this.w = 0.0f;
                    f6 = 0.0f;
                }
                if (f6 >= 1.0f) {
                    this.w = 1.0f;
                    this.s = false;
                }
            } else {
                r3 = f5 >= 0.0f;
                float f7 = f5 - (min / 420.0f);
                this.w = f7;
                if (!z && r3 && f7 <= 0.0f) {
                    this.w = 0.0f;
                    f7 = 0.0f;
                }
                if (f7 <= -1.0f) {
                    this.w = -1.0f;
                    this.s = true;
                }
            }
            r3 = true;
        }
        if (z) {
            float f8 = this.x;
            if (f8 < 1.0f) {
                float f9 = (min / 180.0f) + f8;
                this.x = f9;
                if (f9 > 1.0f) {
                    this.x = 1.0f;
                }
            }
            z2 = r3;
        } else {
            if (!z) {
                float f10 = this.x;
                if (f10 > 0.0f) {
                    float f11 = f10 - (min / 180.0f);
                    this.x = f11;
                    if (f11 < 0.0f) {
                        this.x = 0.0f;
                    }
                }
            }
            z2 = r3;
        }
        if (z2) {
            pvVar.n1();
            pvVar.invalidate();
            invalidate();
        }
        return drawChild;
    }

    public final ug4 e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((ug4) arrayList.get(i)).e) {
                return (ug4) arrayList.get(i);
            }
            i++;
        }
    }

    public final /* synthetic */ void f(ValueAnimator valueAnimator) {
        setUnreadOnlyBannerProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public int getCurrentTabId() {
        return this.P;
    }

    public int getCurrentTabStableId() {
        return this.p0.get(this.O, -1);
    }

    public int getDefaultTabId() {
        ug4 e = e();
        if (e == null) {
            return -1;
        }
        return e.a;
    }

    public int getFirstTabId() {
        return this.o0.get(0, 0);
    }

    public int getLastTabId() {
        return this.o0.get(getTabsCount() - 1, 0);
    }

    public a89 getListView() {
        return this.J;
    }

    public int getSelectorColorKey() {
        return this.f0;
    }

    public Drawable getSelectorDrawable() {
        return this.b0;
    }

    public a89 getTabsContainer() {
        return this.J;
    }

    public int getTabsCount() {
        return this.h.size();
    }

    public float getUnreadOnlyBannerHeight() {
        return pm.M(48.0f) * this.F0;
    }

    public final void h(int i) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty() || this.a0 == i || i < 0 || i >= arrayList.size()) {
            return;
        }
        this.a0 = i;
        this.J.E0(i);
    }

    public final void i(ug4 ug4Var, int i) {
        if (ug4Var.f) {
            tg4 tg4Var = this.N;
            if (tg4Var != null) {
                tg4Var.F(ug4Var, false);
                return;
            }
            return;
        }
        int i2 = this.O;
        boolean z = i2 < i;
        this.a0 = -1;
        this.v0 = i2;
        this.w0 = this.P;
        this.O = i;
        this.P = ug4Var.a;
        boolean z2 = this.T;
        zq3 zq3Var = this.A0;
        if (z2) {
            pm.r(zq3Var);
            this.T = false;
        }
        this.u0 = 0.0f;
        this.U = 0.0f;
        this.T = true;
        setEnabled(false);
        pm.i3(zq3Var, 16L);
        tg4 tg4Var2 = this.N;
        if (tg4Var2 != null) {
            tg4Var2.F(ug4Var, z);
        }
        h(i);
    }

    public final void j(float f, int i) {
        int i2 = this.q0.get(i, -1);
        if (i2 >= 0) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            if (f > 0.0f) {
                this.V = i2;
                this.W = i;
            } else {
                this.V = -1;
                this.W = -1;
            }
            this.U = f;
            pv pvVar = this.J;
            pvVar.n1();
            pvVar.invalidate();
            invalidate();
            h(i2);
            if (f >= 1.0f) {
                this.V = -1;
                this.W = -1;
                this.O = i2;
                this.P = i;
            }
        }
    }

    public final boolean k(int i) {
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            if (this.p0.get(i2, -1) == i) {
                this.O = i2;
                this.P = this.o0.get(i2);
                return true;
            }
        }
        return false;
    }

    public final void l(uh3 uh3Var, uh3 uh3Var2) {
        this.H0 = uh3Var;
        this.I0 = uh3Var2;
    }

    public final void m(boolean z, boolean z2) {
        if (this.E0 == z && (z2 || this.G0 == null)) {
            return;
        }
        this.E0 = z;
        if (z && this.D0 == null) {
            up0 up0Var = new up0(this, getContext());
            this.D0 = up0Var;
            addView(up0Var, f2i.d(-1, 48.0f, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        ValueAnimator valueAnimator = this.G0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G0 = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (z2) {
            float f2 = this.F0;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.G0 = ofFloat;
                ofFloat.addUpdateListener(new v94((Object) this, (byte) 6));
                this.G0.addListener(new sg4(this, (byte) 0));
                this.G0.setDuration(320L);
                this.G0.setInterpolator(q33.h);
                this.G0.start();
                return;
            }
        }
        setUnreadOnlyBannerProgress(f);
    }

    public final void n(int i) {
        int i2 = 0;
        while (true) {
            pv pvVar = this.J;
            if (i2 >= pvVar.getChildCount()) {
                return;
            }
            if (pvVar.getChildAt(i2) instanceof wg4) {
                wg4 wg4Var = (wg4) pvVar.getChildAt(i2);
                if (wg4Var.b.a == i) {
                    wg4Var.b(1.0f, 0);
                    try {
                        wg4Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
            i2++;
        }
    }

    public final void o() {
        SparseIntArray sparseIntArray = this.t0;
        sparseIntArray.clear();
        SparseIntArray sparseIntArray2 = this.r0;
        sparseIntArray2.clear();
        SparseIntArray sparseIntArray3 = this.s0;
        sparseIntArray3.clear();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = this.K;
        for (int i2 = 0; i2 < size; i2++) {
            int a = ((ug4) arrayList.get(i2)).a(false);
            sparseIntArray2.put(i2, a);
            sparseIntArray3.put(i2, ((ug4) arrayList.get(i2)).d);
            sparseIntArray.put(i2, (this.R / 2) + i);
            i += pm.M(24.0f) + a + this.R;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.l0 != i5) {
            this.l0 = i5;
            this.a0 = -1;
            if (this.T) {
                pm.r(this.A0);
                this.T = false;
                setEnabled(true);
                tg4 tg4Var = this.N;
                if (tg4Var != null) {
                    tg4Var.e(1.0f);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            int size = View.MeasureSpec.getSize(i) - (this.K << 1);
            ug4 e = e();
            st stVar = this.M;
            pv pvVar = this.J;
            if (e != null) {
                e.b(md6.M0(2131750730, null));
                int a = e.a(false);
                e.b(md6.M0(this.Q > size ? 2131750729 : 2131750730, null));
                int a2 = e.a(false) + (this.Q - a);
                int i3 = this.R;
                int size2 = a2 < size ? (size - a2) / arrayList.size() : 0;
                this.R = size2;
                if (i3 != size2) {
                    this.I = true;
                    i89 itemAnimator = pvVar.getItemAnimator();
                    pvVar.setItemAnimator(null);
                    stVar.f();
                    pvVar.setItemAnimator(itemAnimator);
                    this.I = false;
                }
                o();
                this.m0 = false;
            } else {
                int i4 = this.R;
                int i5 = this.S;
                if (i4 != i5) {
                    this.R = i5;
                    this.I = true;
                    i89 itemAnimator2 = pvVar.getItemAnimator();
                    pvVar.setItemAnimator(null);
                    stVar.f();
                    pvVar.setItemAnimator(itemAnimator2);
                    this.I = false;
                }
                o();
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + pm.M(36.0f) + getPaddingTop() + ((int) getUnreadOnlyBannerHeight()), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.K0.rewind();
        this.K0.addRoundRect(pm.M(9.0f), pm.M(9.0f), i - pm.M(9.0f), i2 - pm.M(9.0f), pm.M(16.0f), pm.M(16.0f), Path.Direction.CW);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.U = f;
        pv pvVar = this.J;
        pvVar.n1();
        pvVar.invalidate();
        invalidate();
        tg4 tg4Var = this.N;
        if (tg4Var != null) {
            tg4Var.e(f);
        }
    }

    public void setBlurredBackground(zm0 zm0Var) {
        this.J0 = zm0Var;
        setBackground(zm0Var);
    }

    public void setDelegate(tg4 tg4Var) {
        this.N = tg4Var;
    }

    public void setExtraTabWidth(int i) {
        if (this.S != i) {
            this.S = i;
            requestLayout();
        }
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.s = true;
        pv pvVar = this.J;
        pvVar.n1();
        pvVar.invalidate();
        this.M.f();
        invalidate();
        if (this.n || !this.H) {
            return;
        }
        hg7.c0(yhf.w0).E1();
        mge mgeVar = new mge();
        ArrayList V0 = rd7.w1(yhf.w0).V0();
        int size = V0.size();
        for (int i = 0; i < size; i++) {
            xc7 xc7Var = (xc7) V0.get(i);
            boolean d = xc7Var.d();
            ArrayList<Integer> arrayList = mgeVar.order;
            if (d) {
                arrayList.add(0);
            } else {
                arrayList.add(Integer.valueOf(xc7Var.a));
            }
        }
        rd7.w1(yhf.w0).t3();
        ConnectionsManager.getInstance(yhf.w0).sendRequest(mgeVar, new gf1((byte) 2));
        this.H = false;
    }

    public void g() {
    }
}
