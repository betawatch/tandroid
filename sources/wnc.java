// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class wnc extends FrameLayout implements vsb {
    public static final /* synthetic */ int t0 = 0;
    public vnc E;
    public final int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public boolean K;
    public float L;
    public int M;
    public int N;
    public int O;
    public final GradientDrawable P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public float a;
    public float a0;
    public mhc b;
    public final q53 b0;
    public final TextPaint c;
    public final SparseIntArray c0;
    public final TextPaint d;
    public final SparseIntArray d0;
    public final TextPaint e;
    public final SparseIntArray e0;
    public final Paint f;
    public final SparseIntArray f0;
    public float g0;
    public final ArrayList h;
    public int h0;
    public int i0;
    public final zoa j0;
    public final ysb k0;
    public ValueAnimator l0;
    public mhc m0;
    public boolean n;
    public boolean n0;
    public ox5 o0;
    public snc p0;
    public float q0;
    public int r;
    public final Paint r0;
    public boolean s;
    public ul0 s0;
    public final b1a w;
    public final rg2 x;
    public final c30 y;

    public wnc(int i, ysb ysbVar, Context context, boolean z) {
        super(context);
        int i2;
        int i3;
        this.a = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.e = textPaint3;
        this.f = new Paint(1);
        this.h = new ArrayList();
        this.r = 16;
        this.H = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.Q = ctb.xi;
        this.R = ctb.wi;
        this.S = ctb.vi;
        this.T = ctb.yi;
        this.U = ctb.s8;
        this.b0 = q53.h;
        this.c0 = new SparseIntArray(5);
        this.d0 = new SparseIntArray(5);
        this.e0 = new SparseIntArray(5);
        this.f0 = new SparseIntArray(5);
        this.j0 = new zoa((Object) this, (byte) 15);
        this.r0 = new Paint(1);
        this.k0 = ysbVar;
        this.F = i;
        mm9.o(textPaint2, gl.M(13.0f));
        byte b = 10;
        byte b2 = 9;
        mm9.o(textPaint, gl.M((i == 9 || i == 10 || i == -2) ? 14.0f : 15.0f));
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(gl.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.P = gradientDrawable;
        gradientDrawable.setColor(ctb.v0(this.Q, ysbVar));
        byte b3 = 7;
        if (i == -2) {
            float O = gl.O(13.0f);
            gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        } else {
            float O2 = gl.O(3.0f);
            gradientDrawable.setCornerRadii(new float[]{O2, O2, O2, O2, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        setHorizontalScrollBarEnabled(false);
        b1a b1aVar = new b1a(b3, context, this);
        this.w = b1aVar;
        b1aVar.setOverScrollMode(2);
        if (z) {
            b1aVar.setItemAnimator(null);
        } else {
            ((fd3) b1aVar.getItemAnimator()).C = false;
        }
        if (i == -2) {
            b1aVar.setSelectorType(9);
            b1aVar.setSelectorRadius(6);
        } else {
            b1aVar.setSelectorType(i == 10 ? 9 : i);
            if (i == 3) {
                b1aVar.setSelectorRadius(0);
            } else {
                b1aVar.setSelectorRadius(6);
            }
        }
        aub.l(b1aVar, 20, this.T, ysbVar);
        rg2 rg2Var = new rg2((ViewGroup) this, b2);
        this.x = rg2Var;
        b1aVar.setLayoutManager(rg2Var);
        b1aVar.setPadding(gl.M(7.0f), 0, gl.M(7.0f), 0);
        b1aVar.setClipToPadding(false);
        b1aVar.setDrawSelectorBehind(true);
        c30 c30Var = new c30(this, context, (byte) 18);
        this.y = c30Var;
        c30Var.C(z);
        b1aVar.setAdapter(c30Var);
        b1aVar.setOnItemClickListener(new qnc(this));
        b1aVar.setOnItemLongClickListener(new qnc(this));
        b1aVar.setOnScrollListener(new w5b(this, b));
        if (i == 9) {
            i2 = -1;
            i3 = 1;
        } else if (i != 10) {
            addView(b1aVar, uxe.c(-1.0f, -1));
            return;
        } else {
            i3 = 1;
            i2 = -1;
        }
        addView(b1aVar, uxe.e(-2, i2, i3));
    }

    public final void a(int i, CharSequence charSequence) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size == 0 && this.H == -1) {
            this.H = i;
        }
        this.c0.put(size, i);
        this.d0.put(i, size);
        int i2 = this.H;
        if (i2 != -1 && i2 == i) {
            this.G = size;
        }
        tnc tncVar = new tnc();
        tncVar.a = i;
        tncVar.b = charSequence;
        this.I = mm9.v(this.r << 1, tncVar.a(this.c), this.I);
        arrayList.add(tncVar);
    }

    public final void b(boolean z, boolean z2) {
        this.W = z;
        int i = 0;
        b1a b1aVar = this.w;
        if (z2) {
            while (i < b1aVar.getChildCount()) {
                b1aVar.getChildAt(i).animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.0f : 1.0f).scaleY(z ? 0.0f : 1.0f).setInterpolator(q53.f).setDuration(220L).start();
                i++;
            }
        } else {
            while (i < b1aVar.getChildCount()) {
                View childAt = b1aVar.getChildAt(i);
                childAt.setScaleX(z ? 0.0f : 1.0f);
                childAt.setScaleY(z ? 0.0f : 1.0f);
                childAt.setAlpha(z ? 0.0f : 1.0f);
                i++;
            }
            this.a0 = z ? 1.0f : 0.0f;
        }
        invalidate();
    }

    public final void c() {
        this.h.clear();
        this.c0.clear();
        this.d0.clear();
        this.e0.clear();
        this.f0.clear();
        this.I = 0;
    }

    public final void d(int i) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty() || this.O == i || i < 0 || i >= arrayList.size()) {
            return;
        }
        this.O = i;
        b1a b1aVar = this.w;
        if (b1aVar.getVisibility() == 8 || b1aVar.getMeasuredWidth() == 0) {
            gl.e3(new zh7((Object) this, i, (byte) 25), 100L);
        } else {
            b1aVar.C0(i);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yc9 L;
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        boolean drawChild = super.drawChild(canvas, view, j);
        b1a b1aVar = this.w;
        if (view == b1aVar) {
            int measuredHeight = getMeasuredHeight();
            boolean z = this.W;
            float f = this.a0;
            if (z) {
                if (f != 1.0f) {
                    float f2 = f + 0.1f;
                    this.a0 = f2;
                    if (f2 > 1.0f) {
                        this.a0 = 1.0f;
                    }
                    invalidate();
                }
            } else if (f != 0.0f) {
                float f3 = f - 0.12f;
                this.a0 = f3;
                if (f3 < 0.0f) {
                    this.a0 = 0.0f;
                }
                invalidate();
            }
            int alpha = (int) (b1aVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.P;
            gradientDrawable.setAlpha(alpha);
            int i5 = 0;
            if (this.K || this.M != -1) {
                int K0 = this.x.K0();
                if (K0 != -1 && (L = b1aVar.L(K0)) != null) {
                    if (this.K) {
                        i = this.h0;
                        i2 = this.G;
                    } else {
                        i = this.G;
                        i2 = this.M;
                    }
                    SparseIntArray sparseIntArray = this.f0;
                    int i6 = sparseIntArray.get(i);
                    int i7 = sparseIntArray.get(i2);
                    SparseIntArray sparseIntArray2 = this.e0;
                    int i8 = sparseIntArray2.get(i);
                    int i9 = sparseIntArray2.get(i2);
                    if (this.J != 0) {
                        M = gl.M(this.r) + ((int) (((i7 - i6) * this.L) + i6));
                    } else {
                        M = gl.M(this.r) + (((int) (((i7 - i6) * this.L) + i6)) - (sparseIntArray.get(K0) - L.a.getLeft()));
                    }
                    i3 = (int) (((i9 - i8) * this.L) + i8);
                    int i10 = i3;
                    i5 = M;
                    i4 = i10;
                }
                i4 = 0;
            } else {
                yc9 L2 = b1aVar.L(this.G);
                if (L2 != null) {
                    unc uncVar = (unc) L2.a;
                    i3 = uncVar.b;
                    M = (int) (uncVar.getX() + ((uncVar.getMeasuredWidth() - i3) / 2));
                    int i102 = i3;
                    i5 = M;
                    i4 = i102;
                }
                i4 = 0;
            }
            int x = (int) (b1aVar.getX() + i5);
            if (i4 != 0) {
                int i11 = this.F;
                if (i11 != 9 && i11 != 10) {
                    float f4 = x;
                    float f5 = i4;
                    this.q0 = f5;
                    float f6 = this.a;
                    if (f6 != 1.0f) {
                        x = (int) gl.S1(f4, f4, f6);
                        i4 = (int) gl.S1(this.q0, f5, this.a);
                    }
                    if (i11 != -2) {
                        gradientDrawable.setBounds(x, (int) ((this.a0 * Math.round(gl.p * 4.0f)) + (measuredHeight - Math.round(gl.p * 4.0f))), i4 + x, (int) ((this.a0 * Math.round(gl.p * 4.0f)) + measuredHeight));
                        gradientDrawable.draw(canvas);
                        return drawChild;
                    }
                    float f7 = this.J / 2.0f;
                    int M2 = (measuredHeight / 2) - gl.M(14.0f);
                    gradientDrawable.setBounds((int) ((x - gl.M(12.5f)) - f7), M2, (int) (gl.M(12.5f) + x + i4 + f7), gl.M(28.0f) + M2);
                    gradientDrawable.setAlpha(31);
                    gradientDrawable.draw(canvas);
                    return drawChild;
                }
                int p1 = ctb.p1(0.15f, this.c.getColor());
                Paint paint = this.r0;
                paint.setColor(p1);
                float f8 = measuredHeight / 2.0f;
                float M3 = gl.M(26.0f);
                RectF rectF = gl.P;
                float f9 = M3 / 2.0f;
                rectF.set(x - gl.M(12.0f), f8 - f9, gl.M(12.0f) + x + i4, f8 + f9);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            }
        }
        return drawChild;
    }

    public final void e(int i, int i2) {
        int i3 = this.G;
        boolean z = i3 < i2;
        this.O = -1;
        this.h0 = i3;
        this.i0 = this.H;
        vnc vncVar = this.E;
        if (vncVar != null) {
            vncVar.d0();
        }
        this.G = i2;
        this.H = i;
        ValueAnimator valueAnimator = this.l0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.K) {
            this.K = false;
        }
        this.g0 = 0.0f;
        this.L = 0.0f;
        this.K = true;
        setEnabled(false);
        vnc vncVar2 = this.E;
        if (vncVar2 != null) {
            vncVar2.c(i2, z);
        }
        d(this.G);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l0 = ofFloat;
        ofFloat.addUpdateListener(new y1c(this, (byte) 10));
        this.l0.setDuration(250L);
        this.l0.setInterpolator(q53.f);
        this.l0.addListener(new qeb(this, (byte) 18));
        this.l0.start();
    }

    public void f(float f, int i, int i2) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        this.G = i;
        SparseIntArray sparseIntArray = this.c0;
        this.H = sparseIntArray.get(i);
        if (f > 0.0f) {
            vnc vncVar = this.E;
            if (vncVar != null) {
                vncVar.d0();
            }
            this.M = i2;
            this.N = sparseIntArray.get(i2);
        } else {
            this.M = -1;
            this.N = -1;
        }
        this.L = f;
        this.w.l1();
        invalidate();
        d(i);
        if (f >= 1.0f) {
            this.M = -1;
            this.N = -1;
            this.G = i2;
            this.H = sparseIntArray.get(i2);
        }
        vnc vncVar2 = this.E;
        if (vncVar2 != null) {
            vncVar2.d();
        }
    }

    public final void g(float f, int i) {
        int i2 = this.d0.get(i, -1);
        if (i2 >= 0) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            if (f > 0.0f) {
                this.M = i2;
                this.N = i;
            } else {
                this.M = -1;
                this.N = -1;
            }
            this.L = f;
            this.w.l1();
            invalidate();
            d(i2);
            if (f >= 1.0f) {
                this.M = -1;
                this.N = -1;
                this.G = i2;
                this.H = i;
            }
        }
    }

    public float getAnimatingIndicatorProgress() {
        return this.L;
    }

    public int getCurrentPosition() {
        return this.G;
    }

    public int getCurrentTabId() {
        return this.H;
    }

    public int getFirstTabId() {
        return this.c0.get(0, 0);
    }

    public int getPreviousPosition() {
        return this.h0;
    }

    public Drawable getSelectorDrawable() {
        return this.P;
    }

    public tb9 getTabsContainer() {
        return this.w;
    }

    public final void h(int i, int i2, int i3, int i4, int i5) {
        this.Q = i;
        this.R = i2;
        this.S = i3;
        this.T = i4;
        this.U = i5;
        this.P.setColor(ctb.v0(i, this.k0));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.V != i5) {
            this.V = i5;
            this.O = -1;
            if (this.K) {
                gl.r(this.j0);
                this.K = false;
                setEnabled(true);
                vnc vncVar = this.E;
                if (vncVar != null) {
                    vncVar.a(1.0f);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            int size = (View.MeasureSpec.getSize(i) - gl.M(7.0f)) - gl.M(7.0f);
            int i5 = this.J;
            if (arrayList.size() == 1 || (i4 = this.F) == 9 || i4 == 10) {
                this.J = 0;
                i3 = 0;
            } else {
                int i6 = this.I;
                i3 = i6 < size ? (size - i6) / arrayList.size() : 0;
                this.J = i3;
            }
            if (i5 != i3) {
                this.s = true;
                this.y.f();
                this.s = false;
            }
            SparseIntArray sparseIntArray = this.f0;
            sparseIntArray.clear();
            SparseIntArray sparseIntArray2 = this.e0;
            sparseIntArray2.clear();
            int M = gl.M(7.0f);
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                int a = ((tnc) arrayList.get(i7)).a(this.c);
                sparseIntArray2.put(i7, a);
                sparseIntArray.put(i7, (this.J / 2) + M);
                M += gl.M(this.r << 1) + a + this.J;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.s) {
            return;
        }
        super.requestLayout();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.L = f;
        this.w.l1();
        invalidate();
        vnc vncVar = this.E;
        if (vncVar != null) {
            vncVar.a(f);
        }
    }

    public void setBlurredBackground(ul0 ul0Var) {
        this.s0 = ul0Var;
        setBackground(ul0Var);
    }

    public void setDelegate(vnc vncVar) {
        this.E = vncVar;
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.w.l1();
        invalidate();
    }

    public void setOnTabLongClick(mhc mhcVar) {
        this.b = mhcVar;
    }

    public void setPreTabClick(mhc mhcVar) {
        this.m0 = mhcVar;
    }

    public void setReordering(boolean z) {
        if (this.n0 == z) {
            return;
        }
        this.n0 = z;
        if (z && this.o0 == null) {
            this.o0 = new ox5(new c20(this, (byte) 9));
        }
        if (this.n0 && this.p0 == null) {
            snc sncVar = new snc(this);
            this.p0 = sncVar;
            sncVar.m = false;
            sncVar.C = false;
            sncVar.o(q53.h);
            this.p0.n(350L);
        }
        ox5 ox5Var = this.o0;
        b1a b1aVar = this.w;
        if (ox5Var != null) {
            ox5Var.h(z ? b1aVar : null);
        }
        b1aVar.setItemAnimator(z ? this.p0 : null);
        gl.e0(b1aVar, new ra((byte) 8, this, z));
    }

    @Override // vsb
    public final void updateColors() {
        ul0 ul0Var = this.s0;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        GradientDrawable gradientDrawable = this.P;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(ctb.v0(this.Q, this.k0));
        }
        b1a b1aVar = this.w;
        if (b1aVar != null) {
            b1aVar.l1();
            b1aVar.invalidate();
        }
        invalidate();
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
