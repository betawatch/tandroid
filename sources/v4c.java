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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v4c extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ w4c r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4c(w4c w4cVar, Context context) {
        super(context);
        this.r = w4cVar;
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
        w4c w4cVar = this.r;
        if (w4cVar.w() && !w4cVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && cff.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < w4cVar.m) {
                w4cVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                w4cVar.t();
                w4cVar.e(false);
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
        w4c w4cVar = this.r;
        if (!w4cVar.i0 || (viewGroup = w4cVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, v4c] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        stb stbVar;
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
        w4c w4cVar = this.r;
        stb stbVar2 = w4cVar.m0;
        OvershootInterpolator overshootInterpolator = w4cVar.c0;
        RectF rectF = w4cVar.S;
        RectF rectF2 = w4cVar.T;
        qm2 qm2Var = w4cVar.a0;
        if (w4cVar.w()) {
            int M = cm.M(22.0f);
            int i3 = w4cVar.x;
            w4cVar.M();
            r4c r4cVar = w4cVar.W;
            Paint paint = this.a;
            if (r4cVar != null) {
                canvas.save();
                int[] k = w4cVar.k();
                f = 2.0f;
                float f3 = k[1] + w4cVar.b;
                c = 1;
                float f4 = k[0] + w4cVar.a;
                canvas.translate(f4, f3);
                r4c r4cVar2 = w4cVar.W;
                f2 = 8.0f;
                ug7 messageObject = r4cVar2 instanceof bf2 ? ((bf2) r4cVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.T3()) {
                    paint.setColor(w4cVar.s(j6c.gg));
                } else {
                    paint.setColor(w4cVar.s(j6c.Hc));
                }
                int length = w4cVar.r(w4cVar.W, false).length();
                int i4 = w4cVar.v;
                if (i4 >= 0 && i4 <= length) {
                    w4cVar.h(i4, qm2Var, false);
                    Layout layout = (Layout) qm2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = w4cVar.v - qm2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        stbVar = stbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + qm2Var.b);
                        float f5 = primaryHorizontal + qm2Var.c;
                        Rect rect = (Rect) qm2Var.e;
                        if (rect != null) {
                            f5 = rect.right - w4cVar.a;
                            lineBottom = rect.bottom - w4cVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(w4cVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= w4cVar.d0 + i3 || f7 >= w4cVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(w4cVar.V);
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
                            rectF2.inset(-cm.M(8.0f), -cm.M(8.0f));
                            z = z3;
                        } else {
                            canvas.save();
                            canvas.translate(f5, f6);
                            float interpolation2 = overshootInterpolator.getInterpolation(w4cVar.V);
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
                            rectF2.inset(-cm.M(8.0f), -cm.M(8.0f));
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
                stbVar = stbVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                stbVar = stbVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            w4cVar.N();
            if (w4cVar.W != null) {
                canvas.save();
                int[] k2 = w4cVar.k();
                float f14 = k2[c] + w4cVar.b;
                float f15 = k2[r19] + w4cVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = w4cVar.r(w4cVar.W, z4).length();
                int i6 = w4cVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    w4cVar.h(i6, qm2Var, z4);
                    Layout layout2 = (Layout) qm2Var.d;
                    if (layout2 != null) {
                        int i7 = w4cVar.u - qm2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + qm2Var.b);
                        float f16 = primaryHorizontal2 + qm2Var.c;
                        Rect rect2 = (Rect) qm2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - w4cVar.a;
                            lineBottom2 = rect2.bottom - w4cVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(w4cVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + w4cVar.d0 || f18 >= w4cVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - w4cVar.l() < w4cVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(w4cVar.V);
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
                            rectF.inset(-cm.M(f2), -cm.M(f2));
                        } else {
                            canvas.save();
                            float f22 = M;
                            canvas.translate(f16 - f22, f17);
                            float interpolation4 = overshootInterpolator.getInterpolation(w4cVar.V);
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
                            rectF.inset(-cm.M(f2), -cm.M(f2));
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
            if (i2 != 0 && w4cVar.i) {
                if (!w4cVar.j) {
                    w4cVar.M();
                }
                w4cVar.T(w4cVar.b0);
                if (w4cVar.I != w4cVar.H || w4cVar.L != w4cVar.K) {
                    invalidate();
                }
            }
            if (!w4cVar.Q) {
                cm.r(stbVar);
                cm.f3(stbVar);
            }
            ss4 ss4Var = w4cVar.Y;
            if (ss4Var != null) {
                ss4Var.invalidateContentRect();
                ss4 ss4Var2 = w4cVar.Y;
                if (ss4Var2 != null) {
                    ss4Var2.c();
                }
            }
            if (w4cVar.k) {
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
        w4c w4cVar = this.r;
        stb stbVar = w4cVar.m0;
        h4c h4cVar = w4cVar.e0;
        qm2 qm2Var = w4cVar.a0;
        boolean z2 = false;
        if (w4cVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return w4cVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = w4cVar.b0 - x;
            w4cVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!w4cVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (w4cVar.S.contains(f3, f4)) {
                        w4cVar.N();
                        if (w4cVar.W != null) {
                            w4cVar.i = true;
                            w4cVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = w4cVar.A(w4cVar.u);
                            float l = w4cVar.l() / 2;
                            int[] k = w4cVar.k();
                            if (w4cVar.h0) {
                                w4cVar.f = ((A[0] + w4cVar.a) + k[0]) - x;
                            } else {
                                w4cVar.f = 0.0f;
                            }
                            w4cVar.g = (((A[1] + w4cVar.b) + k[1]) - y) - l;
                            w4cVar.t();
                            w4cVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!w4cVar.T.contains(f3, f4)) {
                            w4cVar.i = false;
                            w4cVar.e = true;
                            return w4cVar.i;
                        }
                        w4cVar.M();
                        if (w4cVar.W != null) {
                            w4cVar.i = true;
                            w4cVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = w4cVar.A(w4cVar.v);
                            float l2 = w4cVar.l() / 2;
                            int[] k2 = w4cVar.k();
                            w4cVar.f = ((A2[0] + w4cVar.a) + k2[0]) - x;
                            w4cVar.g = (((A2[1] + w4cVar.b) + k2[1]) - y) - l2;
                            w4cVar.T(w4cVar.b0);
                            w4cVar.t();
                            w4cVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (w4cVar.i) {
                        if (w4cVar.j) {
                            w4cVar.N();
                        } else {
                            w4cVar.M();
                        }
                        if (w4cVar.W == null) {
                            return w4cVar.i;
                        }
                        int i2 = (int) (x + w4cVar.f);
                        int i3 = (int) (y + w4cVar.g);
                        boolean O = w4cVar.O(i2, i3);
                        if (w4cVar.W != null) {
                            if (w4cVar.j) {
                                w4cVar.h(w4cVar.u, qm2Var, false);
                            } else {
                                w4cVar.h(w4cVar.v, qm2Var, false);
                            }
                            if (((Layout) qm2Var.d) != null) {
                                float f5 = qm2Var.b;
                                r4c r4cVar = w4cVar.W;
                                int[] k3 = w4cVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = w4cVar.E != null;
                                boolean z4 = z3 && y - w4cVar.m > w4cVar.F.getMeasuredHeight() - w4cVar.n() && (w4cVar.j0 || w4cVar.Z || w4cVar.W.getBottom() > w4cVar.F.getMeasuredHeight() - w4cVar.n());
                                if (z3) {
                                    if (y < w4cVar.o() + ((View) w4cVar.F.getParent()).getTop() && (w4cVar.Z || w4cVar.W.getTop() < w4cVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!w4cVar.N) {
                                                w4cVar.N = true;
                                                cm.f3(h4cVar);
                                            }
                                            w4cVar.O = z4;
                                            if (z4) {
                                                f = -w4cVar.W.getTop();
                                                f2 = w4cVar.g;
                                            } else {
                                                f = w4cVar.F.getMeasuredHeight() - w4cVar.W.getTop();
                                                f2 = w4cVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (w4cVar.N) {
                                            w4cVar.N = false;
                                            cm.r(h4cVar);
                                        }
                                        j = w4cVar.j(i5, i4, w4cVar.a, w4cVar.b, w4cVar.W, false);
                                        if (j >= 0) {
                                            if (w4cVar.R) {
                                                if (!O) {
                                                    if (j < w4cVar.u) {
                                                        w4cVar.R = false;
                                                        w4cVar.j = true;
                                                        w4cVar.t();
                                                    } else if (j > w4cVar.v) {
                                                        w4cVar.R = false;
                                                        w4cVar.j = false;
                                                        w4cVar.t();
                                                    }
                                                }
                                            }
                                            if (w4cVar.j) {
                                                if (w4cVar.u != j && w4cVar.b(j)) {
                                                    CharSequence r = w4cVar.r(w4cVar.W, false);
                                                    w4cVar.h(j, qm2Var, false);
                                                    Layout layout = (Layout) qm2Var.d;
                                                    w4cVar.h(w4cVar.u, qm2Var, false);
                                                    Layout layout2 = (Layout) qm2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !w4c.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(w4cVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(w4cVar.u) && lineForOffset3 == lineForOffset)) {
                                                            w4cVar.z(j, i6, O, w4cVar.a0.b, f5, r4cVar);
                                                            cm.Z3(w4cVar.C);
                                                            w4cVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            w4cVar.u = j;
                                                            int i8 = w4cVar.v;
                                                            if (j > i8) {
                                                                w4cVar.v = j;
                                                                w4cVar.u = i8;
                                                                w4cVar.j = false;
                                                            }
                                                            cm.Z3(w4cVar.C);
                                                            w4cVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !w4c.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (w4cVar.y) {
                                                                w4cVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && w4c.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (w4cVar.u >= r.length()) {
                                                                w4cVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(w4cVar.u);
                                                            }
                                                            int i12 = w4cVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !w4c.x(charAt) || ((w4c.x(charAt2) && !w4cVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!w4cVar.y || j != 1) {
                                                                    if (j >= w4cVar.u || !w4c.x(charAt) || ((w4c.x(charAt2) && !w4cVar.y) || charAt2 == '\n')) {
                                                                        w4cVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        w4cVar.u = i6;
                                                                        w4cVar.y = true;
                                                                    }
                                                                    int i13 = w4cVar.v;
                                                                    if (i6 > i13) {
                                                                        w4cVar.v = i6;
                                                                        w4cVar.u = i13;
                                                                        w4cVar.j = false;
                                                                    }
                                                                    cm.Z3(w4cVar.C);
                                                                    w4cVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                w4cVar.E();
                                            } else {
                                                if (j != w4cVar.v && w4cVar.b(j)) {
                                                    CharSequence r2 = w4cVar.r(w4cVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && w4c.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    w4cVar.h(j, qm2Var, false);
                                                    Layout layout3 = (Layout) qm2Var.d;
                                                    w4cVar.h(w4cVar.v, qm2Var, false);
                                                    Layout layout4 = (Layout) qm2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(w4cVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(w4cVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            w4cVar.z(j, i14, O, w4cVar.a0.b, f5, r4cVar);
                                                            cm.Z3(w4cVar.C);
                                                            w4cVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            w4cVar.v = j;
                                                            int i15 = w4cVar.u;
                                                            if (i15 > j) {
                                                                w4cVar.v = i15;
                                                                w4cVar.u = j;
                                                                w4cVar.j = true;
                                                            }
                                                            cm.Z3(w4cVar.C);
                                                            w4cVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !w4c.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && w4c.x(r2.charAt(i18));
                                                            if (w4cVar.y) {
                                                                w4cVar.y = i <= 0;
                                                            }
                                                            int i19 = w4cVar.v;
                                                            if (i19 > 0 && w4c.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = w4cVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !w4cVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !w4cVar.y)) {
                                                                    w4cVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    w4cVar.v = i14;
                                                                    w4cVar.y = true;
                                                                }
                                                                int i21 = w4cVar.u;
                                                                if (i21 > i14) {
                                                                    w4cVar.v = i21;
                                                                    w4cVar.u = i14;
                                                                    w4cVar.j = true;
                                                                }
                                                                cm.Z3(w4cVar.C);
                                                                w4cVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                w4cVar.E();
                                            }
                                        }
                                        w4cVar.T(w4cVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!w4cVar.N) {
                                }
                                w4cVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = w4cVar.j(i5, i4, w4cVar.a, w4cVar.b, w4cVar.W, false);
                                if (j >= 0) {
                                }
                                w4cVar.T(w4cVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return w4cVar.i;
            }
            w4cVar.u();
            if (w4cVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            w4cVar.i = false;
            w4cVar.R = false;
            w4cVar.k = false;
            if (w4cVar.w()) {
                w4cVar.C.invalidate();
                cm.r(stbVar);
                cm.f3(stbVar);
                w4cVar.S();
            }
            if (w4cVar.N) {
                w4cVar.N = false;
                cm.r(h4cVar);
            }
            return w4cVar.i;
        }
        return false;
    }
}
