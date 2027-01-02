// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class zv5 extends j89 implements m89 {
    public int I;
    public int K;
    public RecyclerView L;
    public VelocityTracker N;
    public ArrayList O;
    public ArrayList P;
    public ya3 R;
    public yv5 S;
    public Rect U;
    public long V;
    public float d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public final xv5 y;
    public final ArrayList a = new ArrayList();
    public final float[] b = new float[2];
    public z89 c = null;
    public int x = -1;
    public byte H = 0;
    public final ArrayList J = new ArrayList();
    public final zq3 M = new zq3(this, 24);
    public View Q = null;
    public final vv5 T = new vv5(this);

    public zv5(xv5 xv5Var) {
        this.y = xv5Var;
    }

    public static boolean o(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    @Override // m89
    public final void a(View view) {
        if (view == this.Q) {
            this.Q = null;
        }
        z89 W = this.L.W(view);
        if (W != null) {
            z89 z89Var = this.c;
            if (z89Var != null && W == z89Var) {
                q(null, 0);
                return;
            }
            l(W, false);
            if (this.a.remove(W.a)) {
                this.y.a(this.L, W);
            }
        }
    }

    @Override // j89
    public final void d(Rect rect, View view, RecyclerView recyclerView, w89 w89Var) {
        rect.setEmpty();
    }

    @Override // j89
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        float f2;
        if (this.c != null) {
            float[] fArr = this.b;
            n(fArr);
            float f3 = fArr[0];
            f = fArr[1];
            f2 = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        z89 z89Var = this.c;
        byte b = this.H;
        xv5 xv5Var = this.y;
        xv5Var.getClass();
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            wv5 wv5Var = (wv5) arrayList.get(i);
            z89 z89Var2 = wv5Var.e;
            float f4 = wv5Var.a;
            float f5 = wv5Var.c;
            if (f4 == f5) {
                wv5Var.r = z89Var2.a.getTranslationX();
            } else {
                wv5Var.r = vd4.A(f5, f4, wv5Var.y, f4);
            }
            float f6 = wv5Var.b;
            float f7 = wv5Var.d;
            if (f6 == f7) {
                wv5Var.s = z89Var2.a.getTranslationY();
            } else {
                wv5Var.s = vd4.A(f7, f6, wv5Var.y, f6);
            }
            int save = canvas.save();
            z89 z89Var3 = wv5Var.e;
            float f8 = wv5Var.r;
            float f9 = wv5Var.s;
            byte b2 = wv5Var.f;
            xv5 xv5Var2 = xv5Var;
            xv5Var2.n(canvas, recyclerView, z89Var3, f8, f9, b2, false);
            canvas.restoreToCount(save);
            i++;
            xv5Var = xv5Var2;
        }
        xv5 xv5Var3 = xv5Var;
        if (z89Var != null) {
            int save2 = canvas.save();
            xv5Var3.n(canvas, recyclerView, z89Var, f2, f, b, true);
            canvas.restoreToCount(save2);
        }
    }

    @Override // j89
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        boolean z = false;
        if (this.c != null) {
            float[] fArr = this.b;
            n(fArr);
            float f = fArr[0];
            float f2 = fArr[1];
        }
        z89 z89Var = this.c;
        this.y.getClass();
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            wv5 wv5Var = (wv5) arrayList.get(i);
            int save = canvas.save();
            View view = wv5Var.e.a;
            canvas.restoreToCount(save);
        }
        if (z89Var != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i2 = size - 1; i2 >= 0; i2--) {
            wv5 wv5Var2 = (wv5) arrayList.get(i2);
            if (!wv5Var2.x) {
                z = true;
            } else if (!wv5Var2.n) {
                arrayList.remove(i2);
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }

    public final void h(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.L;
        if (recyclerView2 != recyclerView) {
            vv5 vv5Var = this.T;
            if (recyclerView2 != null) {
                recyclerView2.v0(this);
                RecyclerView recyclerView3 = this.L;
                recyclerView3.I.remove(vv5Var);
                if (recyclerView3.J == vv5Var) {
                    recyclerView3.J = null;
                }
                ArrayList arrayList = this.L.T;
                if (arrayList != null) {
                    arrayList.remove(this);
                }
                ArrayList arrayList2 = this.J;
                int size = arrayList2.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    this.y.a(this.L, ((wv5) arrayList2.get(0)).e);
                }
                arrayList2.clear();
                this.Q = null;
                VelocityTracker velocityTracker = this.N;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.N = null;
                }
                yv5 yv5Var = this.S;
                if (yv5Var != null) {
                    yv5Var.a = false;
                    this.S = null;
                }
                if (this.R != null) {
                    this.R = null;
                }
            }
            this.L = recyclerView;
            if (recyclerView != null) {
                recyclerView.getResources();
                this.f = pm.M(120.0f);
                this.h = pm.M(800.0f);
                this.K = ViewConfiguration.get(this.L.getContext()).getScaledTouchSlop();
                this.L.i(this);
                this.L.k(vv5Var);
                this.L.j(this);
                this.S = new yv5(this);
                this.R = new ya3(this.L.getContext(), this.S);
            }
        }
    }

    public final int i(z89 z89Var, int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.n > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.N;
        xv5 xv5Var = this.y;
        if (velocityTracker != null && this.x > -1) {
            velocityTracker.computeCurrentVelocity(1000, xv5Var.i(this.h));
            float xVelocity = this.N.getXVelocity(this.x);
            float yVelocity = this.N.getYVelocity(this.x);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float abs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && abs >= xv5Var.g(this.f) && abs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float h = xv5Var.h() * this.L.getWidth();
        if ((i & i2) == 0 || Math.abs(this.n) <= h) {
            return 0;
        }
        return i2;
    }

    public final void j(int i, int i2, MotionEvent motionEvent) {
        View m;
        if (this.c == null && i == 2 && this.H != 2) {
            xv5 xv5Var = this.y;
            if (!xv5Var.k() || this.L.getScrollState() == 1) {
                return;
            }
            k89 layoutManager = this.L.getLayoutManager();
            int i3 = this.x;
            z89 z89Var = null;
            if (i3 != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i3);
                float x = motionEvent.getX(findPointerIndex) - this.d;
                float y = motionEvent.getY(findPointerIndex) - this.e;
                float abs = Math.abs(x);
                float abs2 = Math.abs(y);
                float f = this.K;
                if ((abs >= f || abs2 >= f) && ((abs <= abs2 || !layoutManager.d()) && ((abs2 <= abs || !layoutManager.e()) && (m = m(motionEvent)) != null))) {
                    z89Var = this.L.W(m);
                }
            }
            if (z89Var != null) {
                RecyclerView recyclerView = this.L;
                int f2 = xv5Var.f(recyclerView, z89Var);
                WeakHashMap weakHashMap = eqf.a;
                int b = (xv5Var.b(f2, recyclerView.getLayoutDirection()) & 65280) >> 8;
                if (b != 0) {
                    float x2 = motionEvent.getX(i2);
                    float y2 = motionEvent.getY(i2);
                    float f3 = x2 - this.d;
                    float f4 = y2 - this.e;
                    float abs3 = Math.abs(f3);
                    float abs4 = Math.abs(f4);
                    float f5 = this.K;
                    if (abs3 >= f5 || abs4 >= f5) {
                        if (abs3 > abs4) {
                            if (f3 < 0.0f && (b & 4) == 0) {
                                return;
                            }
                            if (f3 > 0.0f && (b & 8) == 0) {
                                return;
                            }
                        } else {
                            if (f4 < 0.0f && (b & 1) == 0) {
                                return;
                            }
                            if (f4 > 0.0f && (b & 2) == 0) {
                                return;
                            }
                        }
                        this.r = 0.0f;
                        this.n = 0.0f;
                        this.x = motionEvent.getPointerId(0);
                        q(z89Var, 1);
                    }
                }
            }
        }
    }

    public final int k(z89 z89Var, int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.r > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.N;
        xv5 xv5Var = this.y;
        if (velocityTracker != null && this.x > -1) {
            velocityTracker.computeCurrentVelocity(1000, xv5Var.i(this.h));
            float xVelocity = this.N.getXVelocity(this.x);
            float yVelocity = this.N.getYVelocity(this.x);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float abs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && abs >= xv5Var.g(this.f) && abs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float h = xv5Var.h() * this.L.getHeight();
        if ((i & i2) == 0 || Math.abs(this.r) <= h) {
            return 0;
        }
        return i2;
    }

    public final void l(z89 z89Var, boolean z) {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            wv5 wv5Var = (wv5) arrayList.get(size);
            if (wv5Var.e == z89Var) {
                wv5Var.w |= z;
                if (!wv5Var.x) {
                    wv5Var.h.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View m(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        z89 z89Var = this.c;
        if (z89Var != null) {
            View view = z89Var.a;
            if (o(view, x, y, this.s + this.n, this.w + this.r)) {
                return view;
            }
        }
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            wv5 wv5Var = (wv5) arrayList.get(size);
            View view2 = wv5Var.e.a;
            if (o(view2, x, y, wv5Var.r, wv5Var.s)) {
                return view2;
            }
        }
        return this.L.H(x, y);
    }

    public final void n(float[] fArr) {
        if ((this.I & 12) != 0) {
            fArr[0] = (this.s + this.n) - this.c.a.getLeft();
        } else {
            fArr[0] = this.c.a.getTranslationX();
        }
        if ((this.I & 3) != 0) {
            fArr[1] = (this.w + this.r) - this.c.a.getTop();
        } else {
            fArr[1] = this.c.a.getTranslationY();
        }
    }

    public final void p(z89 z89Var) {
        int bottom;
        int abs;
        int top;
        int abs2;
        int left;
        int abs3;
        int right;
        int abs4;
        View view;
        int i;
        int i2;
        if (this.L.isLayoutRequested() || this.H != 2) {
            return;
        }
        xv5 xv5Var = this.y;
        xv5Var.getClass();
        int i3 = (int) (this.s + this.n);
        int i4 = (int) (this.w + this.r);
        View view2 = z89Var.a;
        if (Math.abs(i4 - view2.getTop()) >= view2.getHeight() * 0.5f || Math.abs(i3 - view2.getLeft()) >= view2.getWidth() * 0.5f) {
            ArrayList arrayList = this.O;
            if (arrayList == null) {
                this.O = new ArrayList();
                this.P = new ArrayList();
            } else {
                arrayList.clear();
                this.P.clear();
            }
            int round = Math.round(this.s + this.n);
            int round2 = Math.round(this.w + this.r);
            int width = view2.getWidth() + round;
            int height = view2.getHeight() + round2;
            int i5 = (round + width) / 2;
            int i6 = (round2 + height) / 2;
            k89 layoutManager = this.L.getLayoutManager();
            int r = layoutManager.r();
            int i7 = 0;
            while (i7 < r) {
                View q = layoutManager.q(i7);
                int i8 = i7;
                if (q != view2 && q.getBottom() >= round2 && q.getTop() <= height && q.getRight() >= round && q.getLeft() <= width) {
                    z89 W = this.L.W(q);
                    int abs5 = Math.abs(i5 - ((q.getRight() + q.getLeft()) / 2));
                    int abs6 = Math.abs(i6 - ((q.getBottom() + q.getTop()) / 2));
                    int i9 = (abs6 * abs6) + (abs5 * abs5);
                    view = view2;
                    int size = this.O.size();
                    i = i3;
                    i2 = i4;
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < size) {
                        int i12 = size;
                        if (i9 <= ((Integer) this.P.get(i10)).intValue()) {
                            break;
                        }
                        i11++;
                        i10++;
                        size = i12;
                    }
                    this.O.add(i11, W);
                    this.P.add(i11, Integer.valueOf(i9));
                } else {
                    view = view2;
                    i = i3;
                    i2 = i4;
                }
                i7 = i8 + 1;
                view2 = view;
                i3 = i;
                i4 = i2;
            }
            View view3 = view2;
            int i13 = i3;
            int i14 = i4;
            ArrayList arrayList2 = this.O;
            if (arrayList2.size() != 0) {
                int width2 = view3.getWidth() + i13;
                int height2 = view3.getHeight() + i14;
                int left2 = i13 - view3.getLeft();
                int top2 = i14 - view3.getTop();
                int size2 = arrayList2.size();
                z89 z89Var2 = null;
                int i15 = -1;
                for (int i16 = 0; i16 < size2; i16++) {
                    z89 z89Var3 = (z89) arrayList2.get(i16);
                    if (left2 > 0 && (right = z89Var3.a.getRight() - width2) < 0 && z89Var3.a.getRight() > view3.getRight() && (abs4 = Math.abs(right)) > i15) {
                        z89Var2 = z89Var3;
                        i15 = abs4;
                    }
                    if (left2 < 0 && (left = z89Var3.a.getLeft() - i13) > 0 && z89Var3.a.getLeft() < view3.getLeft() && (abs3 = Math.abs(left)) > i15) {
                        z89Var2 = z89Var3;
                        i15 = abs3;
                    }
                    if (top2 < 0 && (top = z89Var3.a.getTop() - i14) > 0 && z89Var3.a.getTop() < view3.getTop() && (abs2 = Math.abs(top)) > i15) {
                        z89Var2 = z89Var3;
                        i15 = abs2;
                    }
                    if (top2 > 0 && (bottom = z89Var3.a.getBottom() - height2) < 0 && z89Var3.a.getBottom() > view3.getBottom() && (abs = Math.abs(bottom)) > i15) {
                        z89Var2 = z89Var3;
                        i15 = abs;
                    }
                }
                if (z89Var2 == null) {
                    this.O.clear();
                    this.P.clear();
                    return;
                }
                int b = z89Var2.b();
                z89Var.b();
                if (xv5Var.o(this.L, z89Var, z89Var2)) {
                    this.y.p(this.L, z89Var, z89Var2, b, i13, i14);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x009b, code lost:
    
        if (r4 > 0) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r22v0, types: [byte, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(z89 z89Var, int i) {
        boolean z;
        boolean z2;
        z89 z89Var2;
        int i2;
        char c;
        int i3;
        ?? r16;
        float f;
        if (z89Var == this.c && i == this.H) {
            return;
        }
        this.V = Long.MIN_VALUE;
        byte b = this.H;
        l(z89Var, true);
        this.H = i;
        if (i == 2) {
            if (z89Var == null) {
                ld6.l("Must pass a ViewHolder when dragging");
                return;
            }
            this.Q = z89Var.a;
        }
        int i4 = (1 << ((i << 3) + 8)) - 1;
        z89 z89Var3 = this.c;
        xv5 xv5Var = this.y;
        if (z89Var3 != null) {
            View view = z89Var3.a;
            if (view.getParent() != null) {
                boolean r = r();
                if (b == 2) {
                    i3 = 0;
                    r16 = 0;
                } else {
                    if (this.H != 2) {
                        int f2 = xv5Var.f(this.L, z89Var3);
                        RecyclerView recyclerView = this.L;
                        WeakHashMap weakHashMap = eqf.a;
                        int b2 = (xv5Var.b(f2, recyclerView.getLayoutDirection()) & 65280) >> 8;
                        if (b2 != 0) {
                            int i5 = (f2 & 65280) >> 8;
                            c = 0;
                            if (Math.abs(this.n) > Math.abs(this.r)) {
                                i2 = i(z89Var3, b2);
                                if (i2 <= 0) {
                                    i2 = k(z89Var3, b2);
                                } else if ((i5 & i2) == 0) {
                                    i2 = xv5.c(i2, this.L.getLayoutDirection());
                                }
                                i3 = i2;
                                r16 = c;
                            } else {
                                i2 = k(z89Var3, b2);
                                if (i2 <= 0) {
                                    i2 = i(z89Var3, b2);
                                    if (i2 > 0) {
                                        if ((i5 & i2) == 0) {
                                            i2 = xv5.c(i2, this.L.getLayoutDirection());
                                        }
                                    }
                                    i2 = 0;
                                }
                                i3 = i2;
                                r16 = c;
                            }
                        }
                    }
                    i2 = 0;
                    c = 0;
                    i3 = i2;
                    r16 = c;
                }
                VelocityTracker velocityTracker = this.N;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.N = null;
                }
                float f3 = 0.0f;
                if (!r) {
                    if (i3 == 1 || i3 == 2) {
                        f = Math.signum(this.r) * this.L.getHeight();
                    } else if (i3 == 4 || i3 == 8 || i3 == 16 || i3 == 32) {
                        f3 = Math.signum(this.n) * this.L.getWidth();
                        f = 0.0f;
                    }
                    int i6 = b != 2 ? i3 > 0 ? 2 : 4 : 8;
                    float[] fArr = this.b;
                    n(fArr);
                    float f4 = fArr[r16];
                    float f5 = fArr[1];
                    z = r16;
                    wv5 wv5Var = new wv5(this, z89Var3, b, f4, f5, f3, f, i3, z89Var3);
                    long d = xv5Var.d(this.L, i6, f3 - f4, f - f5);
                    ValueAnimator valueAnimator = wv5Var.h;
                    valueAnimator.setDuration(d);
                    this.J.add(wv5Var);
                    z89Var3.q(z);
                    valueAnimator.start();
                    z2 = true;
                    z89Var2 = null;
                }
                f = 0.0f;
                if (b != 2) {
                }
                float[] fArr2 = this.b;
                n(fArr2);
                float f42 = fArr2[r16];
                float f52 = fArr2[1];
                z = r16;
                wv5 wv5Var2 = new wv5(this, z89Var3, b, f42, f52, f3, f, i3, z89Var3);
                long d2 = xv5Var.d(this.L, i6, f3 - f42, f - f52);
                ValueAnimator valueAnimator2 = wv5Var2.h;
                valueAnimator2.setDuration(d2);
                this.J.add(wv5Var2);
                z89Var3.q(z);
                valueAnimator2.start();
                z2 = true;
                z89Var2 = null;
            } else {
                z = false;
                if (view == this.Q) {
                    z89Var2 = null;
                    this.Q = null;
                } else {
                    z89Var2 = null;
                }
                xv5Var.a(this.L, z89Var3);
                z2 = false;
            }
            this.c = z89Var2;
        } else {
            z = false;
            z2 = false;
        }
        if (z89Var != null) {
            View view2 = z89Var.a;
            RecyclerView recyclerView2 = this.L;
            int f6 = xv5Var.f(recyclerView2, z89Var);
            WeakHashMap weakHashMap2 = eqf.a;
            this.I = (xv5Var.b(f6, recyclerView2.getLayoutDirection()) & i4) >> (this.H << 3);
            this.s = view2.getLeft();
            this.w = view2.getTop();
            this.c = z89Var;
            if (i == 2) {
                try {
                    view2.performHapticFeedback(z ? 1 : 0, 2);
                } catch (Exception unused) {
                }
            }
        }
        ViewParent parent = this.L.getParent();
        if (parent != null) {
            if (this.c != null) {
                z = true;
            }
            parent.requestDisallowInterceptTouchEvent(z);
        }
        if (!z2) {
            this.L.getLayoutManager().f = true;
        }
        xv5Var.q(this.c, this.H);
        this.L.invalidate();
    }

    public boolean r() {
        return false;
    }

    public final void s(z89 z89Var) {
        RecyclerView recyclerView = this.L;
        xv5 xv5Var = this.y;
        int f = xv5Var.f(recyclerView, z89Var);
        WeakHashMap weakHashMap = eqf.a;
        if ((xv5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) == 0) {
            Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
            return;
        }
        if (z89Var.a.getParent() != this.L) {
            Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
            return;
        }
        VelocityTracker velocityTracker = this.N;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.N = VelocityTracker.obtain();
        this.r = 0.0f;
        this.n = 0.0f;
        q(z89Var, 2);
    }

    public final void t(int i, int i2, MotionEvent motionEvent) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.d;
        this.n = f;
        this.r = y - this.e;
        if ((i & 4) == 0) {
            f = Math.max(0.0f, f);
            this.n = f;
        }
        if ((i & 8) == 0) {
            this.n = Math.min(0.0f, f);
        }
        if ((i & 1) == 0) {
            this.r = Math.max(0.0f, this.r);
        }
        if ((i & 2) == 0) {
            this.r = Math.min(0.0f, this.r);
        }
    }

    @Override // m89
    public final void c(View view) {
    }
}
