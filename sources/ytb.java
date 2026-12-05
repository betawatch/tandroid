// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.Magnifier;
import androidx.core.widget.NestedScrollView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class ytb {
    public final vv3 A;
    public final Rect B;
    public xtb C;
    public o8f D;
    public td9 E;
    public ViewGroup F;
    public Magnifier G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public final RectF S;
    public final RectF T;
    public float U;
    public float V;
    public ttb W;
    public ttb X;
    public eo4 Y;
    public boolean Z;
    public int a;
    public final sk2 a0;
    public int b;
    public int b0;
    public int c;
    public final OvershootInterpolator c0;
    public int d;
    public int d0;
    public boolean e;
    public final jtb e0;
    public float f;
    public final jtb f0;
    public float g;
    public hvb g0;
    public final int[] h = new int[2];
    public boolean h0;
    public boolean i;
    public boolean i0;
    public boolean j;
    public boolean j0;
    public boolean k;
    public kt k0;
    public final int l;
    public ValueAnimator l0;
    public final int m;
    public final icb m0;
    public final float n;
    public final jtb n0;
    public final Paint o;
    public final stb o0;
    public final Paint p;
    public final gz2 q;
    protected Path r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public boolean y;
    public boolean z;

    public ytb() {
        new qtb(0);
        Paint paint = new Paint(1);
        this.o = paint;
        this.p = new Paint(1);
        gz2 gz2Var = new gz2();
        this.q = gz2Var;
        this.r = new Path();
        new ptb(gz2Var);
        this.u = -1;
        this.v = -1;
        this.A = new vv3(this, new yv3(this), (byte) 2);
        this.B = new Rect();
        this.S = new RectF();
        this.T = new RectF();
        this.a0 = new sk2();
        this.c0 = new OvershootInterpolator();
        this.e0 = new jtb(this, (byte) 0);
        this.f0 = new jtb(this, (byte) 1);
        this.h0 = true;
        this.k0 = null;
        this.m0 = new icb(this, (byte) 26);
        this.n0 = new jtb(this, (byte) 2);
        this.o0 = new stb(0);
        this.l = ViewConfiguration.getLongPressTimeout();
        this.m = ViewConfiguration.get(a.b).getScaledTouchSlop();
        float M = pl.M(6.0f);
        this.n = M;
        paint.setPathEffect(new CornerPathEffect(M));
        gz2Var.d = 1.0f;
    }

    public static boolean x(char c) {
        return Character.isLetter(c) || Character.isDigit(c) || c == '_';
    }

    public final int[] A(int i) {
        sk2 sk2Var = this.a0;
        h(i, sk2Var, false);
        Layout layout = (Layout) sk2Var.d;
        int i2 = i - sk2Var.a;
        int[] iArr = this.h;
        if (layout != null && i2 >= 0 && i2 <= layout.getText().length()) {
            int lineForOffset = layout.getLineForOffset(i2);
            iArr[0] = (int) (layout.getPrimaryHorizontal(i2) + sk2Var.c);
            int lineBottom = layout.getLineBottom(lineForOffset);
            iArr[1] = lineBottom;
            iArr[1] = (int) (lineBottom + sk2Var.b);
        }
        return iArr;
    }

    public boolean B() {
        return false;
    }

    public final void F() {
        xtb xtbVar;
        if (!w() || (xtbVar = this.C) == null) {
            return;
        }
        this.Q = true;
        xtbVar.invalidate();
        t();
    }

    public boolean I() {
        return false;
    }

    public void K(ttb ttbVar, ttb ttbVar2) {
    }

    public final boolean L(MotionEvent motionEvent) {
        ytb ytbVar;
        int action = motionEvent.getAction();
        jtb jtbVar = this.f0;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int y = (int) motionEvent.getY();
                    int x = (int) motionEvent.getX();
                    int i = this.t - y;
                    int i2 = this.s - x;
                    int i3 = (i2 * i2) + (i * i);
                    int i4 = this.m;
                    if (i3 > i4 * i4) {
                        pl.r(jtbVar);
                        this.z = false;
                    }
                    return this.z;
                }
                if (action != 3) {
                    return false;
                }
            }
            pl.r(jtbVar);
            this.z = false;
            return false;
        }
        this.s = (int) motionEvent.getX();
        this.t = (int) motionEvent.getY();
        this.z = false;
        int i5 = -pl.M(8.0f);
        int i6 = -pl.M(8.0f);
        Rect rect = this.B;
        rect.inset(i5, i6);
        if (!rect.contains(this.s, this.t) || this.X == null) {
            ytbVar = this;
        } else {
            rect.inset(pl.M(8.0f), pl.M(8.0f));
            int i7 = this.s;
            int i8 = this.t;
            int i9 = rect.right;
            if (i7 > i9) {
                i7 = i9 - 1;
            }
            int i10 = rect.left;
            if (i7 < i10) {
                i7 = i10 + 1;
            }
            int i11 = i7;
            int i12 = rect.top;
            if (i8 < i12) {
                i8 = i12 + 1;
            }
            int i13 = rect.bottom;
            if (i8 > i13) {
                i8 = i13 - 1;
            }
            ytbVar = this;
            int j = ytbVar.j(i11, i8, this.c, this.d, this.X, true);
            CharSequence r = ytbVar.r(ytbVar.X, true);
            if (j >= r.length()) {
                sk2 sk2Var = ytbVar.a0;
                ytbVar.h(j, sk2Var, true);
                Layout layout = (Layout) sk2Var.d;
                if (layout == null) {
                    ytbVar.z = false;
                    return false;
                }
                int lineCount = layout.getLineCount() - 1;
                float f = i11 - ytbVar.c;
                if (f < ((Layout) sk2Var.d).getLineRight(lineCount) + pl.M(4.0f) && f > ((Layout) sk2Var.d).getLineLeft(lineCount)) {
                    j = r.length() - 1;
                }
            }
            if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                pl.r(jtbVar);
                pl.f3(jtbVar, ytbVar.l);
                ytbVar.z = true;
            }
        }
        return ytbVar.z;
    }

    public boolean O(int i, int i2) {
        return false;
    }

    public final void P() {
        this.i0 = true;
    }

    public final void Q(ViewGroup viewGroup) {
        if (viewGroup instanceof td9) {
            this.E = (td9) viewGroup;
        }
        this.F = viewGroup;
    }

    public final void R() {
        if (this.C == null || this.i || !w() || !c()) {
            return;
        }
        if (!this.P) {
            eo4 eo4Var = this.Y;
            vv3 vv3Var = this.A;
            if (eo4Var == null) {
                eo4 eo4Var2 = new eo4(this.C.getContext(), vv3Var, this.C, new np4(this.C.getContext(), this.C, 1, p(), null));
                this.Y = eo4Var2;
                vv3Var.onCreateActionMode(eo4Var2, eo4Var2.c);
            }
            eo4 eo4Var3 = this.Y;
            vv3Var.onPrepareActionMode(eo4Var3, eo4Var3.c);
            this.Y.hide(1L);
        }
        pl.r(this.n0);
        this.P = true;
    }

    public final void S() {
        if (this.V == 1.0f || this.C == null) {
            return;
        }
        ValueAnimator valueAnimator = this.l0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V, 1.0f);
        this.l0 = ofFloat;
        ofFloat.addUpdateListener(new saa(this, (byte) 29));
        this.l0.setDuration((long) (Math.abs(1.0f - this.V) * 250.0f));
        this.l0.start();
    }

    public final void T(int i) {
        int lineRight;
        int i2;
        if (Build.VERSION.SDK_INT < 28 || this.W == null || this.k || !this.i || this.C == null) {
            return;
        }
        int i3 = this.j ? this.u : this.v;
        sk2 sk2Var = this.a0;
        h(i3, sk2Var, false);
        Layout layout = (Layout) sk2Var.d;
        if (layout != null) {
            int lineForOffset = layout.getLineForOffset(Utilities.j(i3 - sk2Var.a, layout.getText().length(), 0));
            int lineBottom = layout.getLineBottom(lineForOffset) - layout.getLineTop(lineForOffset);
            int[] k = k();
            int lineTop = (int) (((((layout.getLineTop(lineForOffset) + this.b) + k[1]) - lineBottom) - pl.M(8.0f)) + sk2Var.b);
            Object obj = this.W;
            if (obj instanceof hw) {
                i2 = k[0];
                lineRight = ((View) obj).getMeasuredWidth() + i2;
            } else {
                int lineLeft = (int) (layout.getLineLeft(lineForOffset) + k[0] + this.a + sk2Var.c);
                lineRight = (int) (layout.getLineRight(lineForOffset) + k[0] + this.a + sk2Var.c);
                i2 = lineLeft;
            }
            if (i < i2) {
                i = i2;
            } else if (i > lineRight) {
                i = lineRight;
            }
            float f = this.I;
            float f2 = lineTop;
            if (f != f2) {
                this.I = f2;
                this.J = (f2 - this.H) / 200.0f;
                f = f2;
            }
            float f3 = this.L;
            float f4 = i;
            if (f3 != f4) {
                this.L = f4;
                this.M = (f4 - this.K) / 100.0f;
                f3 = f4;
            }
            Magnifier magnifier = this.G;
            if (magnifier == null) {
                Magnifier magnifier2 = new Magnifier(this.C);
                this.G = magnifier2;
                float f5 = this.I;
                this.H = f5;
                f3 = this.L;
                this.K = f3;
                f = f5;
                magnifier = magnifier2;
            }
            float f6 = this.H;
            if (f6 != f) {
                f6 += this.J * 16.0f;
                this.H = f6;
            }
            float f7 = this.J;
            if (f7 > 0.0f && f6 > f) {
                this.H = f;
            } else if (f7 >= 0.0f || f6 >= f) {
                f = f6;
            } else {
                this.H = f;
            }
            float f8 = this.K;
            if (f8 != f3) {
                f8 += this.M * 16.0f;
                this.K = f8;
            }
            float f9 = this.M;
            if (f9 > 0.0f && f8 > f3) {
                this.K = f3;
            } else if (f9 >= 0.0f || f8 >= f3) {
                f3 = f8;
            } else {
                this.K = f3;
            }
            magnifier.show(f3, (lineBottom * 1.5f) + f + pl.M(8.0f));
            this.G.update();
        }
    }

    public final void U() {
        this.Q = false;
        this.C.invalidate();
        icb icbVar = this.m0;
        pl.r(icbVar);
        pl.e3(icbVar);
    }

    public boolean a() {
        return true;
    }

    public boolean b(int i) {
        return (i == this.u || i == this.v) ? false : true;
    }

    public boolean c() {
        return this.W != null;
    }

    public boolean d() {
        return false;
    }

    public void e(boolean z) {
        D(z);
        this.u = -1;
        this.v = -1;
        u();
        t();
        v();
        this.W = null;
        this.w = 0;
        pl.r(this.f0);
        this.z = false;
        xtb xtbVar = this.C;
        if (xtbVar != null) {
            xtbVar.setVisibility(8);
            this.C.c();
        }
        this.V = 0.0f;
        o8f o8fVar = this.D;
        if (o8fVar != null) {
            o8fVar.a(false);
        }
        this.s = -1;
        this.t = -1;
        this.c = -1;
        this.d = -1;
        this.f = 0.0f;
        this.g = 0.0f;
        this.i = false;
    }

    public final void f(Layout layout, int i, int i2, int i3, boolean z, boolean z2, float f) {
        float f2;
        float f3;
        int i4;
        gz2 gz2Var;
        float f4;
        stb stbVar = this.o0;
        stbVar.reset();
        layout.getSelectionPath(i2, i3, stbVar);
        if (stbVar.a < layout.getLineBottom(i)) {
            int lineTop = layout.getLineTop(i);
            float lineBottom = layout.getLineBottom(i) - lineTop;
            f3 = lineTop;
            f2 = lineBottom / (stbVar.a - f3);
        } else {
            f2 = 1.0f;
            f3 = 0.0f;
        }
        int i5 = 0;
        while (true) {
            i4 = stbVar.c;
            gz2Var = this.q;
            f4 = this.n;
            if (i5 >= i4) {
                break;
            }
            RectF rectF = (RectF) stbVar.b.get(i5);
            rectF.set((int) (Math.max(f, rectF.left) - (z ? f4 / 2.0f : 0.0f)), (int) tg4.A(rectF.top, f3, f2, f3), (int) (Math.max(f, rectF.right) + (z2 ? f4 / 2.0f : 0.0f)), (int) tg4.A(rectF.bottom, f3, f2, f3));
            gz2Var.addRect(rectF, Path.Direction.CW);
            i5++;
        }
        if (i4 != 0 || z2) {
            return;
        }
        try {
            gz2Var.addRect(((int) layout.getPrimaryHorizontal(i2)) - (f4 / 2.0f), layout.getLineTop(i), (f4 / 4.0f) + ((int) layout.getPrimaryHorizontal(i3)), layout.getLineBottom(i), Path.Direction.CW);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fb A[LOOP:1: B:66:0x00f9->B:67:0x00fb, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Canvas canvas, Layout layout, int i, int i2, boolean z, boolean z2, float f) {
        int i3;
        Rect rect;
        int i4;
        float f2;
        int i5;
        int i6;
        int i7;
        ytb ytbVar;
        float lineRight;
        if (layout == null || layout.getText() == null) {
            return;
        }
        int j = Utilities.j(i, layout.getText().length(), 0);
        int j2 = Utilities.j(i2, layout.getText().length(), 0);
        gz2 gz2Var = this.q;
        gz2Var.reset();
        this.r.reset();
        float f3 = this.n;
        float f4 = f3 * 1.65f;
        int i8 = (int) (f3 / 2.0f);
        int lineForOffset = layout.getLineForOffset(j);
        int lineForOffset2 = layout.getLineForOffset(j2);
        if (lineForOffset == lineForOffset2) {
            f(layout, lineForOffset, j, j2, !z, !z2, f);
            ytbVar = this;
            i7 = lineForOffset;
            f2 = f4;
            i5 = lineForOffset2;
            i6 = j;
        } else {
            int lineEnd = layout.getLineEnd(lineForOffset);
            if (layout.getParagraphDirection(lineForOffset) == -1 || lineEnd <= 0) {
                i3 = lineEnd;
            } else {
                i3 = lineEnd - 1;
                CharSequence text = layout.getText();
                int primaryHorizontal = (int) layout.getPrimaryHorizontal(i3);
                if (layout.isRtlCharAt(i3)) {
                    int i9 = i3;
                    while (layout.isRtlCharAt(i9) && i9 != 0) {
                        i9--;
                    }
                    lineRight = layout.getLineForOffset(i9) == layout.getLineForOffset(i3) ? layout.getPrimaryHorizontal(i9 + 1) : layout.getLineLeft(lineForOffset);
                } else {
                    lineRight = layout.getLineRight(lineForOffset);
                }
                int i10 = (int) lineRight;
                int min = Math.min(primaryHorizontal, i10);
                int max = Math.max(primaryHorizontal, i10);
                if (i3 > 0 && i3 < text.length() && !Character.isWhitespace(text.charAt(lineEnd - 2))) {
                    rect = new Rect(((int) Math.max(f, min)) - i8, layout.getLineTop(lineForOffset), ((int) Math.max(f, max)) + i8, layout.getLineBottom(lineForOffset));
                    f(layout, lineForOffset, j, i3, !z, true, f);
                    if (rect != null) {
                        RectF rectF = pl.P;
                        rectF.set(rect);
                        gz2Var.addRect(rectF, Path.Direction.CW);
                    }
                    i4 = lineForOffset + 1;
                    while (i4 < lineForOffset2) {
                        int lineLeft = (int) layout.getLineLeft(i4);
                        int lineRight2 = (int) layout.getLineRight(i4);
                        int min2 = Math.min(lineLeft, lineRight2);
                        int max2 = Math.max(lineLeft, lineRight2);
                        float max3 = Math.max(f, min2);
                        float f5 = i8;
                        gz2Var.addRect(max3 - f5, layout.getLineTop(i4), Math.max(f, max2) + f5, layout.getLineBottom(i4) + 1, Path.Direction.CW);
                        i4++;
                        lineForOffset2 = lineForOffset2;
                        i8 = i8;
                        lineForOffset = lineForOffset;
                        f4 = f4;
                    }
                    int i11 = lineForOffset;
                    f2 = f4;
                    i5 = lineForOffset2;
                    i6 = j;
                    i7 = i11;
                    j2 = j2;
                    ytbVar = this;
                    ytbVar.f(layout, i5, layout.getLineStart(i5), j2, true, !z2, f);
                }
            }
            rect = null;
            f(layout, lineForOffset, j, i3, !z, true, f);
            if (rect != null) {
            }
            i4 = lineForOffset + 1;
            while (i4 < lineForOffset2) {
            }
            int i112 = lineForOffset;
            f2 = f4;
            i5 = lineForOffset2;
            i6 = j;
            i7 = i112;
            j2 = j2;
            ytbVar = this;
            ytbVar.f(layout, i5, layout.getLineStart(i5), j2, true, !z2, f);
        }
        int i12 = Build.VERSION.SDK_INT;
        boolean z3 = i12 >= 26;
        if (z3) {
            canvas.save();
        }
        float primaryHorizontal2 = layout.getPrimaryHorizontal(i6);
        float primaryHorizontal3 = layout.getPrimaryHorizontal(j2);
        float lineBottom = layout.getLineBottom(i7);
        float lineBottom2 = layout.getLineBottom(i5);
        if (z && z2 && lineBottom == lineBottom2 && Math.abs(primaryHorizontal3 - primaryHorizontal2) < f2) {
            float min3 = Math.min(primaryHorizontal2, primaryHorizontal3);
            float max4 = Math.max(primaryHorizontal2, primaryHorizontal3);
            Rect rect2 = pl.Q;
            rect2.set((int) min3, (int) (lineBottom - f2), (int) max4, (int) lineBottom);
            RectF rectF2 = pl.P;
            rectF2.set(rect2);
            ytbVar.r.addRect(rectF2, Path.Direction.CW);
            if (i12 >= 26) {
                canvas.clipOutRect(rect2);
            }
        } else {
            if (z && !layout.isRtlCharAt(i6)) {
                Rect rect3 = pl.Q;
                rect3.set((int) primaryHorizontal2, (int) (lineBottom - f2), (int) Math.min(primaryHorizontal2 + f2, layout.getLineRight(i7)), (int) lineBottom);
                RectF rectF3 = pl.P;
                rectF3.set(rect3);
                ytbVar.r.addRect(rectF3, Path.Direction.CW);
                if (i12 >= 26) {
                    rect3.set(rect3.left - ((int) f2), rect3.top, rect3.right, rect3.bottom);
                    canvas.clipOutRect(rect3);
                }
            }
            if (z2 && !layout.isRtlCharAt(j2)) {
                Rect rect4 = pl.Q;
                rect4.set((int) Math.max(primaryHorizontal3 - f2, layout.getLineLeft(i5)), (int) (lineBottom2 - f2), (int) primaryHorizontal3, (int) lineBottom2);
                RectF rectF4 = pl.P;
                rectF4.set(rect4);
                ytbVar.r.addRect(rectF4, Path.Direction.CW);
                if (i12 >= 26) {
                    canvas.clipOutRect(rect4);
                }
            }
        }
        gz2Var.a();
        canvas.drawPath(gz2Var, ytbVar.o);
        if (z3) {
            canvas.restore();
            canvas.drawPath(ytbVar.r, ytbVar.p);
        }
    }

    public abstract void h(int i, sk2 sk2Var, boolean z);

    public boolean i() {
        return false;
    }

    public abstract int j(int i, int i2, int i3, int i4, ttb ttbVar, boolean z);

    public final int[] k() {
        int i;
        View view = (View) this.W;
        int i2 = 0;
        if (view != null && this.F != null) {
            i = 0;
            int i3 = 0;
            while (view != this.F) {
                if (view != null) {
                    i = (int) (view.getY() + i);
                    i3 = (int) (view.getX() + i3);
                    if (view instanceof NestedScrollView) {
                        i -= view.getScrollY();
                        i3 -= view.getScrollX();
                    }
                    if (view.getParent() instanceof View) {
                        view = (View) view.getParent();
                    }
                }
            }
            i2 = i3;
            return new int[]{i2, i};
        }
        i = 0;
        return new int[]{i2, i};
    }

    public abstract int l();

    public final xtb m(Context context) {
        xtb xtbVar = this.C;
        if (xtbVar != null) {
            return xtbVar;
        }
        xtb xtbVar2 = new xtb(this, context);
        this.C = xtbVar2;
        return xtbVar2;
    }

    public int n() {
        return 0;
    }

    public int o() {
        return 0;
    }

    public hvb p() {
        return this.g0;
    }

    public CharSequence q() {
        CharSequence r = r(this.W, false);
        if (r != null) {
            return r.subSequence(this.u, this.v);
        }
        return null;
    }

    public CharSequence r(ttb ttbVar, boolean z) {
        return ((utb) ttbVar).getText();
    }

    public int s(int i) {
        return lvb.v0(i, this.g0);
    }

    public final void t() {
        eo4 eo4Var;
        if (this.Y != null && this.P) {
            this.P = false;
            this.n0.run();
        }
        this.P = false;
        if (w() || (eo4Var = this.Y) == null) {
            return;
        }
        eo4Var.finish();
        this.Y = null;
    }

    public final void u() {
        Magnifier magnifier;
        if (Build.VERSION.SDK_INT < 28 || (magnifier = this.G) == null) {
            return;
        }
        magnifier.dismiss();
        this.G = null;
    }

    public void v() {
        ttb ttbVar = this.W;
        if (ttbVar != null) {
            ttbVar.invalidate();
        }
        xtb xtbVar = this.C;
        if (xtbVar != null) {
            xtbVar.invalidate();
        }
    }

    public final boolean w() {
        return this.u >= 0 && this.v >= 0;
    }

    public boolean y(e97 e97Var) {
        return e97Var != null && this.w == e97Var.f1();
    }

    public void z(int i, int i2, boolean z, float f, float f2, ttb ttbVar) {
        int i3;
        int i4;
        if (this.j) {
            this.u = i2;
            if (!z && i2 > (i4 = this.v)) {
                this.v = i2;
                this.u = i4;
                this.j = false;
            }
            this.y = true;
            return;
        }
        this.v = i2;
        if (!z && (i3 = this.u) > i2) {
            this.v = i3;
            this.u = i2;
            this.j = true;
        }
        this.y = true;
    }

    public void C() {
    }

    public void D(boolean z) {
    }

    public void E() {
    }

    public void G() {
    }

    public void M() {
    }

    public void N() {
    }

    public void J(float f, float f2) {
    }

    public void H(int i, int i2, e97 e97Var) {
    }
}
