// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xtb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ ytb r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xtb(ytb ytbVar, Context context) {
        super(context);
        this.r = ytbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.d = 0L;
        this.e = new Path();
        this.f = new ArrayList();
        paint.setStyle(Paint.Style.FILL);
    }

    public final void a(RectF rectF) {
        if (rectF.isEmpty()) {
            return;
        }
        this.f.add(new Rect((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom)));
    }

    public final boolean b(MotionEvent motionEvent) {
        ytb ytbVar = this.r;
        if (ytbVar.w() && !ytbVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && o1f.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < ytbVar.m) {
                ytbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                ytbVar.t();
                ytbVar.e(false);
                return true;
            }
        }
        return false;
    }

    public final void c() {
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.f;
            if (arrayList.isEmpty()) {
                return;
            }
            arrayList.clear();
            setSystemGestureExclusionRects(arrayList);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        ViewGroup viewGroup;
        super.invalidate();
        ytb ytbVar = this.r;
        if (!ytbVar.i0 || (viewGroup = ytbVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, xtb] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        icb icbVar;
        int i;
        char c;
        ?? r19;
        float f;
        float f2;
        int i2;
        boolean isRtlCharAt;
        boolean z;
        boolean z2;
        boolean isRtlCharAt2;
        ytb ytbVar = this.r;
        icb icbVar2 = ytbVar.m0;
        OvershootInterpolator overshootInterpolator = ytbVar.c0;
        RectF rectF = ytbVar.S;
        RectF rectF2 = ytbVar.T;
        sk2 sk2Var = ytbVar.a0;
        if (ytbVar.w()) {
            int M = pl.M(22.0f);
            int i3 = ytbVar.x;
            ytbVar.M();
            ttb ttbVar = ytbVar.W;
            Paint paint = this.a;
            if (ttbVar != null) {
                canvas.save();
                int[] k = ytbVar.k();
                f = 2.0f;
                float f3 = k[1] + ytbVar.b;
                c = 1;
                float f4 = k[0] + ytbVar.a;
                canvas.translate(f4, f3);
                ttb ttbVar2 = ytbVar.W;
                f2 = 8.0f;
                e97 messageObject = ttbVar2 instanceof ld2 ? ((ld2) ttbVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.P3()) {
                    paint.setColor(ytbVar.s(lvb.mg));
                } else {
                    paint.setColor(ytbVar.s(lvb.Nc));
                }
                int length = ytbVar.r(ytbVar.W, false).length();
                int i4 = ytbVar.v;
                if (i4 >= 0 && i4 <= length) {
                    ytbVar.h(i4, sk2Var, false);
                    Layout layout = (Layout) sk2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = ytbVar.v - sk2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        icbVar = icbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + sk2Var.b);
                        float f5 = primaryHorizontal + sk2Var.c;
                        Rect rect = (Rect) sk2Var.e;
                        if (rect != null) {
                            f5 = rect.right - ytbVar.a;
                            lineBottom = rect.bottom - ytbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(ytbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= ytbVar.d0 + i3 || f7 >= ytbVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(ytbVar.V);
                            float f9 = f8 / 2.0f;
                            canvas.scale(interpolation, interpolation, f9, f9);
                            this.e.reset();
                            Path path = this.e;
                            Path.Direction direction = Path.Direction.CCW;
                            path.addCircle(f9, f9, f9, direction);
                            this.e.addRect(f9, 0.0f, f8, f9, direction);
                            canvas.drawPath(this.e, paint);
                            canvas.restore();
                            float f10 = f4 + f5;
                            rectF2.set(f10 - f8, f7 - f8, f10, f7 + f8);
                            rectF2.inset(-pl.M(8.0f), -pl.M(8.0f));
                            z = z3;
                        } else {
                            canvas.save();
                            canvas.translate(f5, f6);
                            float interpolation2 = overshootInterpolator.getInterpolation(ytbVar.V);
                            float f11 = M;
                            float f12 = f11 / 2.0f;
                            canvas.scale(interpolation2, interpolation2, f12, f12);
                            this.e.reset();
                            Path path2 = this.e;
                            i = i3;
                            Path.Direction direction2 = Path.Direction.CCW;
                            path2.addCircle(f12, f12, f12, direction2);
                            this.e.addRect(0.0f, 0.0f, f12, f12, direction2);
                            canvas.drawPath(this.e, paint);
                            canvas.restore();
                            float f13 = f4 + f5;
                            rectF2.set(f13, f7 - f11, f13 + f11, f7 + f11);
                            rectF2.inset(-pl.M(8.0f), -pl.M(8.0f));
                            i2 = 1;
                            z2 = z3;
                            canvas.restore();
                            r19 = z2;
                        }
                        i2 = z ? 1 : 0;
                        z2 = z;
                        canvas.restore();
                        r19 = z2;
                    }
                }
                icbVar = icbVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                icbVar = icbVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            ytbVar.N();
            if (ytbVar.W != null) {
                canvas.save();
                int[] k2 = ytbVar.k();
                float f14 = k2[c] + ytbVar.b;
                float f15 = k2[r19] + ytbVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = ytbVar.r(ytbVar.W, z4).length();
                int i6 = ytbVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    ytbVar.h(i6, sk2Var, z4);
                    Layout layout2 = (Layout) sk2Var.d;
                    if (layout2 != null) {
                        int i7 = ytbVar.u - sk2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + sk2Var.b);
                        float f16 = primaryHorizontal2 + sk2Var.c;
                        Rect rect2 = (Rect) sk2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - ytbVar.a;
                            lineBottom2 = rect2.bottom - ytbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(ytbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + ytbVar.d0 || f18 >= ytbVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - ytbVar.l() < ytbVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(ytbVar.V);
                            float f19 = M;
                            float f20 = f19 / f;
                            canvas.scale(interpolation3, interpolation3, f20, f20);
                            this.e.reset();
                            Path path3 = this.e;
                            Path.Direction direction3 = Path.Direction.CCW;
                            path3.addCircle(f20, f20, f20, direction3);
                            this.e.addRect(0.0f, 0.0f, f20, f20, direction3);
                            canvas.drawPath(this.e, paint);
                            canvas.restore();
                            float f21 = f15 + f16;
                            rectF.set(f21, f18 - f19, f21 + f19, f18 + f19);
                            rectF.inset(-pl.M(f2), -pl.M(f2));
                        } else {
                            canvas.save();
                            float f22 = M;
                            canvas.translate(f16 - f22, f17);
                            float interpolation4 = overshootInterpolator.getInterpolation(ytbVar.V);
                            float f23 = f22 / f;
                            canvas.scale(interpolation4, interpolation4, f23, f23);
                            this.e.reset();
                            Path path4 = this.e;
                            Path.Direction direction4 = Path.Direction.CCW;
                            path4.addCircle(f23, f23, f23, direction4);
                            this.e.addRect(f23, 0.0f, f22, f23, direction4);
                            canvas.drawPath(this.e, paint);
                            canvas.restore();
                            float f24 = f15 + f16;
                            rectF.set(f24 - f22, f18 - f22, f24, f18 + f22);
                            rectF.inset(-pl.M(f2), -pl.M(f2));
                            i2++;
                        }
                    }
                }
                canvas.restore();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ArrayList arrayList = this.f;
                arrayList.clear();
                a(rectF);
                a(rectF2);
                setSystemGestureExclusionRects(arrayList);
            }
            if (i2 != 0 && ytbVar.i) {
                if (!ytbVar.j) {
                    ytbVar.M();
                }
                ytbVar.T(ytbVar.b0);
                if (ytbVar.I != ytbVar.H || ytbVar.L != ytbVar.K) {
                    invalidate();
                }
            }
            if (!ytbVar.Q) {
                pl.r(icbVar);
                pl.e3(icbVar);
            }
            eo4 eo4Var = ytbVar.Y;
            if (eo4Var != null) {
                eo4Var.invalidateContentRect();
                eo4 eo4Var2 = ytbVar.Y;
                if (eo4Var2 != null) {
                    eo4Var2.c();
                }
            }
            if (ytbVar.k) {
                invalidate();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (r15 != 3) goto L288;
     */
    /* JADX WARN: Removed duplicated region for block: B:248:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        boolean z;
        float f;
        float f2;
        int j;
        char charAt;
        char charAt2;
        ytb ytbVar = this.r;
        icb icbVar = ytbVar.m0;
        jtb jtbVar = ytbVar.e0;
        sk2 sk2Var = ytbVar.a0;
        boolean z2 = false;
        if (ytbVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return ytbVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = ytbVar.b0 - x;
            ytbVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!ytbVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (ytbVar.S.contains(f3, f4)) {
                        ytbVar.N();
                        if (ytbVar.W != null) {
                            ytbVar.i = true;
                            ytbVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = ytbVar.A(ytbVar.u);
                            float l = ytbVar.l() / 2;
                            int[] k = ytbVar.k();
                            if (ytbVar.h0) {
                                ytbVar.f = ((A[0] + ytbVar.a) + k[0]) - x;
                            } else {
                                ytbVar.f = 0.0f;
                            }
                            ytbVar.g = (((A[1] + ytbVar.b) + k[1]) - y) - l;
                            ytbVar.t();
                            ytbVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!ytbVar.T.contains(f3, f4)) {
                            ytbVar.i = false;
                            ytbVar.e = true;
                            return ytbVar.i;
                        }
                        ytbVar.M();
                        if (ytbVar.W != null) {
                            ytbVar.i = true;
                            ytbVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = ytbVar.A(ytbVar.v);
                            float l2 = ytbVar.l() / 2;
                            int[] k2 = ytbVar.k();
                            ytbVar.f = ((A2[0] + ytbVar.a) + k2[0]) - x;
                            ytbVar.g = (((A2[1] + ytbVar.b) + k2[1]) - y) - l2;
                            ytbVar.T(ytbVar.b0);
                            ytbVar.t();
                            ytbVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (ytbVar.i) {
                        if (ytbVar.j) {
                            ytbVar.N();
                        } else {
                            ytbVar.M();
                        }
                        if (ytbVar.W == null) {
                            return ytbVar.i;
                        }
                        int i2 = (int) (x + ytbVar.f);
                        int i3 = (int) (y + ytbVar.g);
                        boolean O = ytbVar.O(i2, i3);
                        if (ytbVar.W != null) {
                            if (ytbVar.j) {
                                ytbVar.h(ytbVar.u, sk2Var, false);
                            } else {
                                ytbVar.h(ytbVar.v, sk2Var, false);
                            }
                            if (((Layout) sk2Var.d) != null) {
                                float f5 = sk2Var.b;
                                ttb ttbVar = ytbVar.W;
                                int[] k3 = ytbVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = ytbVar.E != null;
                                boolean z4 = z3 && y - ytbVar.m > ytbVar.F.getMeasuredHeight() - ytbVar.n() && (ytbVar.j0 || ytbVar.Z || ytbVar.W.getBottom() > ytbVar.F.getMeasuredHeight() - ytbVar.n());
                                if (z3) {
                                    if (y < ytbVar.o() + ((View) ytbVar.F.getParent()).getTop() && (ytbVar.Z || ytbVar.W.getTop() < ytbVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!ytbVar.N) {
                                                ytbVar.N = true;
                                                pl.e3(jtbVar);
                                            }
                                            ytbVar.O = z4;
                                            if (z4) {
                                                f = -ytbVar.W.getTop();
                                                f2 = ytbVar.g;
                                            } else {
                                                f = ytbVar.F.getMeasuredHeight() - ytbVar.W.getTop();
                                                f2 = ytbVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (ytbVar.N) {
                                            ytbVar.N = false;
                                            pl.r(jtbVar);
                                        }
                                        j = ytbVar.j(i5, i4, ytbVar.a, ytbVar.b, ytbVar.W, false);
                                        if (j >= 0) {
                                            if (ytbVar.R) {
                                                if (!O) {
                                                    if (j < ytbVar.u) {
                                                        ytbVar.R = false;
                                                        ytbVar.j = true;
                                                        ytbVar.t();
                                                    } else if (j > ytbVar.v) {
                                                        ytbVar.R = false;
                                                        ytbVar.j = false;
                                                        ytbVar.t();
                                                    }
                                                }
                                            }
                                            if (ytbVar.j) {
                                                if (ytbVar.u != j && ytbVar.b(j)) {
                                                    CharSequence r = ytbVar.r(ytbVar.W, false);
                                                    ytbVar.h(j, sk2Var, false);
                                                    Layout layout = (Layout) sk2Var.d;
                                                    ytbVar.h(ytbVar.u, sk2Var, false);
                                                    Layout layout2 = (Layout) sk2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !ytb.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(ytbVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(ytbVar.u) && lineForOffset3 == lineForOffset)) {
                                                            ytbVar.z(j, i6, O, ytbVar.a0.b, f5, ttbVar);
                                                            pl.Y3(ytbVar.C);
                                                            ytbVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            ytbVar.u = j;
                                                            int i8 = ytbVar.v;
                                                            if (j > i8) {
                                                                ytbVar.v = j;
                                                                ytbVar.u = i8;
                                                                ytbVar.j = false;
                                                            }
                                                            pl.Y3(ytbVar.C);
                                                            ytbVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !ytb.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (ytbVar.y) {
                                                                ytbVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && ytb.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (ytbVar.u >= r.length()) {
                                                                ytbVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(ytbVar.u);
                                                            }
                                                            int i12 = ytbVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !ytb.x(charAt) || ((ytb.x(charAt2) && !ytbVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!ytbVar.y || j != 1) {
                                                                    if (j >= ytbVar.u || !ytb.x(charAt) || ((ytb.x(charAt2) && !ytbVar.y) || charAt2 == '\n')) {
                                                                        ytbVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        ytbVar.u = i6;
                                                                        ytbVar.y = true;
                                                                    }
                                                                    int i13 = ytbVar.v;
                                                                    if (i6 > i13) {
                                                                        ytbVar.v = i6;
                                                                        ytbVar.u = i13;
                                                                        ytbVar.j = false;
                                                                    }
                                                                    pl.Y3(ytbVar.C);
                                                                    ytbVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                ytbVar.E();
                                            } else {
                                                if (j != ytbVar.v && ytbVar.b(j)) {
                                                    CharSequence r2 = ytbVar.r(ytbVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && ytb.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    ytbVar.h(j, sk2Var, false);
                                                    Layout layout3 = (Layout) sk2Var.d;
                                                    ytbVar.h(ytbVar.v, sk2Var, false);
                                                    Layout layout4 = (Layout) sk2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(ytbVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(ytbVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            ytbVar.z(j, i14, O, ytbVar.a0.b, f5, ttbVar);
                                                            pl.Y3(ytbVar.C);
                                                            ytbVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            ytbVar.v = j;
                                                            int i15 = ytbVar.u;
                                                            if (i15 > j) {
                                                                ytbVar.v = i15;
                                                                ytbVar.u = j;
                                                                ytbVar.j = true;
                                                            }
                                                            pl.Y3(ytbVar.C);
                                                            ytbVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !ytb.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && ytb.x(r2.charAt(i18));
                                                            if (ytbVar.y) {
                                                                ytbVar.y = i <= 0;
                                                            }
                                                            int i19 = ytbVar.v;
                                                            if (i19 > 0 && ytb.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = ytbVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !ytbVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !ytbVar.y)) {
                                                                    ytbVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    ytbVar.v = i14;
                                                                    ytbVar.y = true;
                                                                }
                                                                int i21 = ytbVar.u;
                                                                if (i21 > i14) {
                                                                    ytbVar.v = i21;
                                                                    ytbVar.u = i14;
                                                                    ytbVar.j = true;
                                                                }
                                                                pl.Y3(ytbVar.C);
                                                                ytbVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                ytbVar.E();
                                            }
                                        }
                                        ytbVar.T(ytbVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!ytbVar.N) {
                                }
                                ytbVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = ytbVar.j(i5, i4, ytbVar.a, ytbVar.b, ytbVar.W, false);
                                if (j >= 0) {
                                }
                                ytbVar.T(ytbVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return ytbVar.i;
            }
            ytbVar.u();
            if (ytbVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            ytbVar.i = false;
            ytbVar.R = false;
            ytbVar.k = false;
            if (ytbVar.w()) {
                ytbVar.C.invalidate();
                pl.r(icbVar);
                pl.e3(icbVar);
                ytbVar.S();
            }
            if (ytbVar.N) {
                ytbVar.N = false;
                pl.r(jtbVar);
            }
            return ytbVar.i;
        }
        return false;
    }
}
