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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x6c extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ y6c r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6c(y6c y6cVar, Context context) {
        super(context);
        this.r = y6cVar;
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
        y6c y6cVar = this.r;
        if (y6cVar.w() && !y6cVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && phf.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < y6cVar.m) {
                y6cVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                y6cVar.t();
                y6cVar.e(false);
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
        y6c y6cVar = this.r;
        if (!y6cVar.i0 || (viewGroup = y6cVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, x6c] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        vub vubVar;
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
        y6c y6cVar = this.r;
        vub vubVar2 = y6cVar.m0;
        OvershootInterpolator overshootInterpolator = y6cVar.c0;
        RectF rectF = y6cVar.S;
        RectF rectF2 = y6cVar.T;
        tn2 tn2Var = y6cVar.a0;
        if (y6cVar.w()) {
            int M = cn.M(22.0f);
            int i3 = y6cVar.x;
            y6cVar.M();
            t6c t6cVar = y6cVar.W;
            Paint paint = this.a;
            if (t6cVar != null) {
                canvas.save();
                int[] k = y6cVar.k();
                f = 2.0f;
                float f3 = k[1] + y6cVar.b;
                c = 1;
                float f4 = k[0] + y6cVar.a;
                canvas.translate(f4, f3);
                t6c t6cVar2 = y6cVar.W;
                f2 = 8.0f;
                fi7 messageObject = t6cVar2 instanceof eg2 ? ((eg2) t6cVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.a4()) {
                    paint.setColor(y6cVar.s(l8c.gg));
                } else {
                    paint.setColor(y6cVar.s(l8c.Hc));
                }
                int length = y6cVar.r(y6cVar.W, false).length();
                int i4 = y6cVar.v;
                if (i4 >= 0 && i4 <= length) {
                    y6cVar.h(i4, tn2Var, false);
                    Layout layout = (Layout) tn2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = y6cVar.v - tn2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        vubVar = vubVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + tn2Var.b);
                        float f5 = primaryHorizontal + tn2Var.c;
                        Rect rect = (Rect) tn2Var.e;
                        if (rect != null) {
                            f5 = rect.right - y6cVar.a;
                            lineBottom = rect.bottom - y6cVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(y6cVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= y6cVar.d0 + i3 || f7 >= y6cVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(y6cVar.V);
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
                            rectF2.inset(-cn.M(8.0f), -cn.M(8.0f));
                            z = z3;
                        } else {
                            canvas.save();
                            canvas.translate(f5, f6);
                            float interpolation2 = overshootInterpolator.getInterpolation(y6cVar.V);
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
                            rectF2.inset(-cn.M(8.0f), -cn.M(8.0f));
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
                vubVar = vubVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                vubVar = vubVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            y6cVar.N();
            if (y6cVar.W != null) {
                canvas.save();
                int[] k2 = y6cVar.k();
                float f14 = k2[c] + y6cVar.b;
                float f15 = k2[r19] + y6cVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = y6cVar.r(y6cVar.W, z4).length();
                int i6 = y6cVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    y6cVar.h(i6, tn2Var, z4);
                    Layout layout2 = (Layout) tn2Var.d;
                    if (layout2 != null) {
                        int i7 = y6cVar.u - tn2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + tn2Var.b);
                        float f16 = primaryHorizontal2 + tn2Var.c;
                        Rect rect2 = (Rect) tn2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - y6cVar.a;
                            lineBottom2 = rect2.bottom - y6cVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(y6cVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + y6cVar.d0 || f18 >= y6cVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - y6cVar.l() < y6cVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(y6cVar.V);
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
                            rectF.inset(-cn.M(f2), -cn.M(f2));
                        } else {
                            canvas.save();
                            float f22 = M;
                            canvas.translate(f16 - f22, f17);
                            float interpolation4 = overshootInterpolator.getInterpolation(y6cVar.V);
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
                            rectF.inset(-cn.M(f2), -cn.M(f2));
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
            if (i2 != 0 && y6cVar.i) {
                if (!y6cVar.j) {
                    y6cVar.M();
                }
                y6cVar.T(y6cVar.b0);
                if (y6cVar.I != y6cVar.H || y6cVar.L != y6cVar.K) {
                    invalidate();
                }
            }
            if (!y6cVar.Q) {
                cn.r(vubVar);
                cn.g3(vubVar);
            }
            yt4 yt4Var = y6cVar.Y;
            if (yt4Var != null) {
                yt4Var.invalidateContentRect();
                yt4 yt4Var2 = y6cVar.Y;
                if (yt4Var2 != null) {
                    yt4Var2.c();
                }
            }
            if (y6cVar.k) {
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
        y6c y6cVar = this.r;
        vub vubVar = y6cVar.m0;
        j6c j6cVar = y6cVar.e0;
        tn2 tn2Var = y6cVar.a0;
        boolean z2 = false;
        if (y6cVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return y6cVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = y6cVar.b0 - x;
            y6cVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!y6cVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (y6cVar.S.contains(f3, f4)) {
                        y6cVar.N();
                        if (y6cVar.W != null) {
                            y6cVar.i = true;
                            y6cVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = y6cVar.A(y6cVar.u);
                            float l = y6cVar.l() / 2;
                            int[] k = y6cVar.k();
                            if (y6cVar.h0) {
                                y6cVar.f = ((A[0] + y6cVar.a) + k[0]) - x;
                            } else {
                                y6cVar.f = 0.0f;
                            }
                            y6cVar.g = (((A[1] + y6cVar.b) + k[1]) - y) - l;
                            y6cVar.t();
                            y6cVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!y6cVar.T.contains(f3, f4)) {
                            y6cVar.i = false;
                            y6cVar.e = true;
                            return y6cVar.i;
                        }
                        y6cVar.M();
                        if (y6cVar.W != null) {
                            y6cVar.i = true;
                            y6cVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = y6cVar.A(y6cVar.v);
                            float l2 = y6cVar.l() / 2;
                            int[] k2 = y6cVar.k();
                            y6cVar.f = ((A2[0] + y6cVar.a) + k2[0]) - x;
                            y6cVar.g = (((A2[1] + y6cVar.b) + k2[1]) - y) - l2;
                            y6cVar.T(y6cVar.b0);
                            y6cVar.t();
                            y6cVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (y6cVar.i) {
                        if (y6cVar.j) {
                            y6cVar.N();
                        } else {
                            y6cVar.M();
                        }
                        if (y6cVar.W == null) {
                            return y6cVar.i;
                        }
                        int i2 = (int) (x + y6cVar.f);
                        int i3 = (int) (y + y6cVar.g);
                        boolean O = y6cVar.O(i2, i3);
                        if (y6cVar.W != null) {
                            if (y6cVar.j) {
                                y6cVar.h(y6cVar.u, tn2Var, false);
                            } else {
                                y6cVar.h(y6cVar.v, tn2Var, false);
                            }
                            if (((Layout) tn2Var.d) != null) {
                                float f5 = tn2Var.b;
                                t6c t6cVar = y6cVar.W;
                                int[] k3 = y6cVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = y6cVar.E != null;
                                boolean z4 = z3 && y - y6cVar.m > y6cVar.F.getMeasuredHeight() - y6cVar.n() && (y6cVar.j0 || y6cVar.Z || y6cVar.W.getBottom() > y6cVar.F.getMeasuredHeight() - y6cVar.n());
                                if (z3) {
                                    if (y < y6cVar.o() + ((View) y6cVar.F.getParent()).getTop() && (y6cVar.Z || y6cVar.W.getTop() < y6cVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!y6cVar.N) {
                                                y6cVar.N = true;
                                                cn.g3(j6cVar);
                                            }
                                            y6cVar.O = z4;
                                            if (z4) {
                                                f = -y6cVar.W.getTop();
                                                f2 = y6cVar.g;
                                            } else {
                                                f = y6cVar.F.getMeasuredHeight() - y6cVar.W.getTop();
                                                f2 = y6cVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (y6cVar.N) {
                                            y6cVar.N = false;
                                            cn.r(j6cVar);
                                        }
                                        j = y6cVar.j(i5, i4, y6cVar.a, y6cVar.b, y6cVar.W, false);
                                        if (j >= 0) {
                                            if (y6cVar.R) {
                                                if (!O) {
                                                    if (j < y6cVar.u) {
                                                        y6cVar.R = false;
                                                        y6cVar.j = true;
                                                        y6cVar.t();
                                                    } else if (j > y6cVar.v) {
                                                        y6cVar.R = false;
                                                        y6cVar.j = false;
                                                        y6cVar.t();
                                                    }
                                                }
                                            }
                                            if (y6cVar.j) {
                                                if (y6cVar.u != j && y6cVar.b(j)) {
                                                    CharSequence r = y6cVar.r(y6cVar.W, false);
                                                    y6cVar.h(j, tn2Var, false);
                                                    Layout layout = (Layout) tn2Var.d;
                                                    y6cVar.h(y6cVar.u, tn2Var, false);
                                                    Layout layout2 = (Layout) tn2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !y6c.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(y6cVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(y6cVar.u) && lineForOffset3 == lineForOffset)) {
                                                            y6cVar.z(j, i6, O, y6cVar.a0.b, f5, t6cVar);
                                                            cn.b4(y6cVar.C);
                                                            y6cVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            y6cVar.u = j;
                                                            int i8 = y6cVar.v;
                                                            if (j > i8) {
                                                                y6cVar.v = j;
                                                                y6cVar.u = i8;
                                                                y6cVar.j = false;
                                                            }
                                                            cn.b4(y6cVar.C);
                                                            y6cVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !y6c.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (y6cVar.y) {
                                                                y6cVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && y6c.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (y6cVar.u >= r.length()) {
                                                                y6cVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(y6cVar.u);
                                                            }
                                                            int i12 = y6cVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !y6c.x(charAt) || ((y6c.x(charAt2) && !y6cVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!y6cVar.y || j != 1) {
                                                                    if (j >= y6cVar.u || !y6c.x(charAt) || ((y6c.x(charAt2) && !y6cVar.y) || charAt2 == '\n')) {
                                                                        y6cVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        y6cVar.u = i6;
                                                                        y6cVar.y = true;
                                                                    }
                                                                    int i13 = y6cVar.v;
                                                                    if (i6 > i13) {
                                                                        y6cVar.v = i6;
                                                                        y6cVar.u = i13;
                                                                        y6cVar.j = false;
                                                                    }
                                                                    cn.b4(y6cVar.C);
                                                                    y6cVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                y6cVar.E();
                                            } else {
                                                if (j != y6cVar.v && y6cVar.b(j)) {
                                                    CharSequence r2 = y6cVar.r(y6cVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && y6c.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    y6cVar.h(j, tn2Var, false);
                                                    Layout layout3 = (Layout) tn2Var.d;
                                                    y6cVar.h(y6cVar.v, tn2Var, false);
                                                    Layout layout4 = (Layout) tn2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(y6cVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(y6cVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            y6cVar.z(j, i14, O, y6cVar.a0.b, f5, t6cVar);
                                                            cn.b4(y6cVar.C);
                                                            y6cVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            y6cVar.v = j;
                                                            int i15 = y6cVar.u;
                                                            if (i15 > j) {
                                                                y6cVar.v = i15;
                                                                y6cVar.u = j;
                                                                y6cVar.j = true;
                                                            }
                                                            cn.b4(y6cVar.C);
                                                            y6cVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !y6c.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && y6c.x(r2.charAt(i18));
                                                            if (y6cVar.y) {
                                                                y6cVar.y = i <= 0;
                                                            }
                                                            int i19 = y6cVar.v;
                                                            if (i19 > 0 && y6c.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = y6cVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !y6cVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !y6cVar.y)) {
                                                                    y6cVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    y6cVar.v = i14;
                                                                    y6cVar.y = true;
                                                                }
                                                                int i21 = y6cVar.u;
                                                                if (i21 > i14) {
                                                                    y6cVar.v = i21;
                                                                    y6cVar.u = i14;
                                                                    y6cVar.j = true;
                                                                }
                                                                cn.b4(y6cVar.C);
                                                                y6cVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                y6cVar.E();
                                            }
                                        }
                                        y6cVar.T(y6cVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!y6cVar.N) {
                                }
                                y6cVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = y6cVar.j(i5, i4, y6cVar.a, y6cVar.b, y6cVar.W, false);
                                if (j >= 0) {
                                }
                                y6cVar.T(y6cVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return y6cVar.i;
            }
            y6cVar.u();
            if (y6cVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            y6cVar.i = false;
            y6cVar.R = false;
            y6cVar.k = false;
            if (y6cVar.w()) {
                y6cVar.C.invalidate();
                cn.r(vubVar);
                cn.g3(vubVar);
                y6cVar.S();
            }
            if (y6cVar.N) {
                y6cVar.N = false;
                cn.r(j6cVar);
            }
            return y6cVar.i;
        }
        return false;
    }
}
