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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class z06 extends pg9 implements sg9 {
    public int F;
    public int H;
    public RecyclerView I;
    public VelocityTracker K;
    public ArrayList L;
    public ArrayList M;
    public xl4 O;
    public x06 P;
    public Rect R;
    public long S;
    public float d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public final w06 y;
    public final ArrayList a = new ArrayList();
    public final float[] b = new float[2];
    public fh9 c = null;
    public int x = -1;
    public byte E = 0;
    public final ArrayList G = new ArrayList();
    public final ex3 J = new ex3(this, 19);
    public View N = null;
    public final u06 Q = new u06(this);

    public z06(w06 w06Var) {
        this.y = w06Var;
    }

    public static boolean o(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    @Override // sg9
    public final void b(View view) {
        if (view == this.N) {
            this.N = null;
        }
        fh9 V = this.I.V(view);
        if (V != null) {
            fh9 fh9Var = this.c;
            if (fh9Var != null && V == fh9Var) {
                q(null, 0);
                return;
            }
            l(V, false);
            if (this.a.remove(V.a)) {
                this.y.a(this.I, V);
            }
        }
    }

    @Override // pg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        rect.setEmpty();
    }

    @Override // pg9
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
        fh9 fh9Var = this.c;
        byte b = this.E;
        w06 w06Var = this.y;
        w06Var.getClass();
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            v06 v06Var = (v06) arrayList.get(i);
            fh9 fh9Var2 = v06Var.e;
            float f4 = v06Var.a;
            float f5 = v06Var.c;
            if (f4 == f5) {
                v06Var.r = fh9Var2.a.getTranslationX();
            } else {
                v06Var.r = jo4.z(f5, f4, v06Var.y, f4);
            }
            float f6 = v06Var.b;
            float f7 = v06Var.d;
            if (f6 == f7) {
                v06Var.s = fh9Var2.a.getTranslationY();
            } else {
                v06Var.s = jo4.z(f7, f6, v06Var.y, f6);
            }
            int save = canvas.save();
            fh9 fh9Var3 = v06Var.e;
            float f8 = v06Var.r;
            float f9 = v06Var.s;
            byte b2 = v06Var.f;
            w06 w06Var2 = w06Var;
            w06Var2.n(canvas, recyclerView, fh9Var3, f8, f9, b2, false);
            canvas.restoreToCount(save);
            i++;
            w06Var = w06Var2;
        }
        w06 w06Var3 = w06Var;
        if (fh9Var != null) {
            int save2 = canvas.save();
            w06Var3.n(canvas, recyclerView, fh9Var, f2, f, b, true);
            canvas.restoreToCount(save2);
        }
    }

    @Override // pg9
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        boolean z = false;
        if (this.c != null) {
            float[] fArr = this.b;
            n(fArr);
            float f = fArr[0];
            float f2 = fArr[1];
        }
        fh9 fh9Var = this.c;
        this.y.getClass();
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            v06 v06Var = (v06) arrayList.get(i);
            int save = canvas.save();
            View view = v06Var.e.a;
            canvas.restoreToCount(save);
        }
        if (fh9Var != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i2 = size - 1; i2 >= 0; i2--) {
            v06 v06Var2 = (v06) arrayList.get(i2);
            if (!v06Var2.x) {
                z = true;
            } else if (!v06Var2.n) {
                arrayList.remove(i2);
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }

    public final void h(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.I;
        if (recyclerView2 != recyclerView) {
            u06 u06Var = this.Q;
            if (recyclerView2 != null) {
                recyclerView2.u0(this);
                RecyclerView recyclerView3 = this.I;
                recyclerView3.F.remove(u06Var);
                if (recyclerView3.G == u06Var) {
                    recyclerView3.G = null;
                }
                ArrayList arrayList = this.I.Q;
                if (arrayList != null) {
                    arrayList.remove(this);
                }
                ArrayList arrayList2 = this.G;
                int size = arrayList2.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    this.y.a(this.I, ((v06) arrayList2.get(0)).e);
                }
                arrayList2.clear();
                this.N = null;
                VelocityTracker velocityTracker = this.K;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.K = null;
                }
                x06 x06Var = this.P;
                if (x06Var != null) {
                    x06Var.a = false;
                    this.P = null;
                }
                if (this.O != null) {
                    this.O = null;
                }
            }
            this.I = recyclerView;
            if (recyclerView != null) {
                recyclerView.getResources();
                this.f = bm.M(120.0f);
                this.h = bm.M(800.0f);
                this.H = ViewConfiguration.get(this.I.getContext()).getScaledTouchSlop();
                this.I.i(this);
                this.I.F.add(u06Var);
                this.I.j(this);
                this.P = new x06(this);
                this.O = new xl4(this.I.getContext(), this.P);
            }
        }
    }

    public final int i(fh9 fh9Var, int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.n > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.K;
        w06 w06Var = this.y;
        if (velocityTracker != null && this.x > -1) {
            velocityTracker.computeCurrentVelocity(1000, w06Var.i(this.h));
            float xVelocity = this.K.getXVelocity(this.x);
            float yVelocity = this.K.getYVelocity(this.x);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float abs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && abs >= w06Var.g(this.f) && abs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float h = w06Var.h() * this.I.getWidth();
        if ((i & i2) == 0 || Math.abs(this.n) <= h) {
            return 0;
        }
        return i2;
    }

    public final void j(int i, int i2, MotionEvent motionEvent) {
        View m;
        if (this.c == null && i == 2 && this.E != 2) {
            w06 w06Var = this.y;
            if (!w06Var.k() || this.I.getScrollState() == 1) {
                return;
            }
            qg9 layoutManager = this.I.getLayoutManager();
            int i3 = this.x;
            fh9 fh9Var = null;
            if (i3 != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i3);
                float x = motionEvent.getX(findPointerIndex) - this.d;
                float y = motionEvent.getY(findPointerIndex) - this.e;
                float abs = Math.abs(x);
                float abs2 = Math.abs(y);
                float f = this.H;
                if ((abs >= f || abs2 >= f) && ((abs <= abs2 || !layoutManager.d()) && ((abs2 <= abs || !layoutManager.e()) && (m = m(motionEvent)) != null))) {
                    fh9Var = this.I.V(m);
                }
            }
            if (fh9Var != null) {
                RecyclerView recyclerView = this.I;
                int f2 = w06Var.f(recyclerView, fh9Var);
                WeakHashMap weakHashMap = trc.a;
                int b = (w06Var.b(f2, recyclerView.getLayoutDirection()) & 65280) >> 8;
                if (b != 0) {
                    float x2 = motionEvent.getX(i2);
                    float y2 = motionEvent.getY(i2);
                    float f3 = x2 - this.d;
                    float f4 = y2 - this.e;
                    float abs3 = Math.abs(f3);
                    float abs4 = Math.abs(f4);
                    float f5 = this.H;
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
                        q(fh9Var, 1);
                    }
                }
            }
        }
    }

    public final int k(fh9 fh9Var, int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.r > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.K;
        w06 w06Var = this.y;
        if (velocityTracker != null && this.x > -1) {
            velocityTracker.computeCurrentVelocity(1000, w06Var.i(this.h));
            float xVelocity = this.K.getXVelocity(this.x);
            float yVelocity = this.K.getYVelocity(this.x);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float abs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && abs >= w06Var.g(this.f) && abs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float h = w06Var.h() * this.I.getHeight();
        if ((i & i2) == 0 || Math.abs(this.r) <= h) {
            return 0;
        }
        return i2;
    }

    public final void l(fh9 fh9Var, boolean z) {
        ArrayList arrayList = this.G;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            v06 v06Var = (v06) arrayList.get(size);
            if (v06Var.e == fh9Var) {
                v06Var.w |= z;
                if (!v06Var.x) {
                    v06Var.h.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View m(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        fh9 fh9Var = this.c;
        if (fh9Var != null) {
            View view = fh9Var.a;
            if (o(view, x, y, this.s + this.n, this.w + this.r)) {
                return view;
            }
        }
        ArrayList arrayList = this.G;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            v06 v06Var = (v06) arrayList.get(size);
            View view2 = v06Var.e.a;
            if (o(view2, x, y, v06Var.r, v06Var.s)) {
                return view2;
            }
        }
        return this.I.G(x, y);
    }

    public final void n(float[] fArr) {
        if ((this.F & 12) != 0) {
            fArr[0] = (this.s + this.n) - this.c.a.getLeft();
        } else {
            fArr[0] = this.c.a.getTranslationX();
        }
        if ((this.F & 3) != 0) {
            fArr[1] = (this.w + this.r) - this.c.a.getTop();
        } else {
            fArr[1] = this.c.a.getTranslationY();
        }
    }

    public final void p(fh9 fh9Var) {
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
        if (this.I.isLayoutRequested() || this.E != 2) {
            return;
        }
        w06 w06Var = this.y;
        w06Var.getClass();
        int i3 = (int) (this.s + this.n);
        int i4 = (int) (this.w + this.r);
        View view2 = fh9Var.a;
        if (Math.abs(i4 - view2.getTop()) >= view2.getHeight() * 0.5f || Math.abs(i3 - view2.getLeft()) >= view2.getWidth() * 0.5f) {
            ArrayList arrayList = this.L;
            if (arrayList == null) {
                this.L = new ArrayList();
                this.M = new ArrayList();
            } else {
                arrayList.clear();
                this.M.clear();
            }
            int round = Math.round(this.s + this.n);
            int round2 = Math.round(this.w + this.r);
            int width = view2.getWidth() + round;
            int height = view2.getHeight() + round2;
            int i5 = (round + width) / 2;
            int i6 = (round2 + height) / 2;
            qg9 layoutManager = this.I.getLayoutManager();
            int r = layoutManager.r();
            int i7 = 0;
            while (i7 < r) {
                View q = layoutManager.q(i7);
                int i8 = i7;
                if (q != view2 && q.getBottom() >= round2 && q.getTop() <= height && q.getRight() >= round && q.getLeft() <= width) {
                    fh9 V = this.I.V(q);
                    int abs5 = Math.abs(i5 - ((q.getRight() + q.getLeft()) / 2));
                    int abs6 = Math.abs(i6 - ((q.getBottom() + q.getTop()) / 2));
                    int i9 = (abs6 * abs6) + (abs5 * abs5);
                    view = view2;
                    int size = this.L.size();
                    i = i3;
                    i2 = i4;
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < size) {
                        int i12 = size;
                        if (i9 <= ((Integer) this.M.get(i10)).intValue()) {
                            break;
                        }
                        i11++;
                        i10++;
                        size = i12;
                    }
                    this.L.add(i11, V);
                    this.M.add(i11, Integer.valueOf(i9));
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
            ArrayList arrayList2 = this.L;
            if (arrayList2.size() != 0) {
                int width2 = view3.getWidth() + i13;
                int height2 = view3.getHeight() + i14;
                int left2 = i13 - view3.getLeft();
                int top2 = i14 - view3.getTop();
                int size2 = arrayList2.size();
                fh9 fh9Var2 = null;
                int i15 = -1;
                for (int i16 = 0; i16 < size2; i16++) {
                    fh9 fh9Var3 = (fh9) arrayList2.get(i16);
                    if (left2 > 0 && (right = fh9Var3.a.getRight() - width2) < 0 && fh9Var3.a.getRight() > view3.getRight() && (abs4 = Math.abs(right)) > i15) {
                        fh9Var2 = fh9Var3;
                        i15 = abs4;
                    }
                    if (left2 < 0 && (left = fh9Var3.a.getLeft() - i13) > 0 && fh9Var3.a.getLeft() < view3.getLeft() && (abs3 = Math.abs(left)) > i15) {
                        fh9Var2 = fh9Var3;
                        i15 = abs3;
                    }
                    if (top2 < 0 && (top = fh9Var3.a.getTop() - i14) > 0 && fh9Var3.a.getTop() < view3.getTop() && (abs2 = Math.abs(top)) > i15) {
                        fh9Var2 = fh9Var3;
                        i15 = abs2;
                    }
                    if (top2 > 0 && (bottom = fh9Var3.a.getBottom() - height2) < 0 && fh9Var3.a.getBottom() > view3.getBottom() && (abs = Math.abs(bottom)) > i15) {
                        fh9Var2 = fh9Var3;
                        i15 = abs;
                    }
                }
                if (fh9Var2 == null) {
                    this.L.clear();
                    this.M.clear();
                    return;
                }
                int b = fh9Var2.b();
                fh9Var.b();
                if (w06Var.o(this.I, fh9Var, fh9Var2)) {
                    this.y.p(this.I, fh9Var, fh9Var2, b, i13, i14);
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
    public final void q(fh9 fh9Var, int i) {
        boolean z;
        boolean z2;
        fh9 fh9Var2;
        int i2;
        char c;
        int i3;
        ?? r16;
        float f;
        if (fh9Var == this.c && i == this.E) {
            return;
        }
        this.S = Long.MIN_VALUE;
        byte b = this.E;
        l(fh9Var, true);
        this.E = i;
        if (i == 2) {
            if (fh9Var == null) {
                hi6.j("Must pass a ViewHolder when dragging");
                return;
            }
            this.N = fh9Var.a;
        }
        int i4 = (1 << ((i << 3) + 8)) - 1;
        fh9 fh9Var3 = this.c;
        w06 w06Var = this.y;
        if (fh9Var3 != null) {
            View view = fh9Var3.a;
            if (view.getParent() != null) {
                boolean r = r();
                if (b == 2) {
                    i3 = 0;
                    r16 = 0;
                } else {
                    if (this.E != 2) {
                        int f2 = w06Var.f(this.I, fh9Var3);
                        RecyclerView recyclerView = this.I;
                        WeakHashMap weakHashMap = trc.a;
                        int b2 = (w06Var.b(f2, recyclerView.getLayoutDirection()) & 65280) >> 8;
                        if (b2 != 0) {
                            int i5 = (f2 & 65280) >> 8;
                            c = 0;
                            if (Math.abs(this.n) > Math.abs(this.r)) {
                                i2 = i(fh9Var3, b2);
                                if (i2 <= 0) {
                                    i2 = k(fh9Var3, b2);
                                } else if ((i5 & i2) == 0) {
                                    i2 = w06.c(i2, this.I.getLayoutDirection());
                                }
                                i3 = i2;
                                r16 = c;
                            } else {
                                i2 = k(fh9Var3, b2);
                                if (i2 <= 0) {
                                    i2 = i(fh9Var3, b2);
                                    if (i2 > 0) {
                                        if ((i5 & i2) == 0) {
                                            i2 = w06.c(i2, this.I.getLayoutDirection());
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
                VelocityTracker velocityTracker = this.K;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.K = null;
                }
                float f3 = 0.0f;
                if (!r) {
                    if (i3 == 1 || i3 == 2) {
                        f = Math.signum(this.r) * this.I.getHeight();
                    } else if (i3 == 4 || i3 == 8 || i3 == 16 || i3 == 32) {
                        f3 = Math.signum(this.n) * this.I.getWidth();
                        f = 0.0f;
                    }
                    int i6 = b != 2 ? i3 > 0 ? 2 : 4 : 8;
                    float[] fArr = this.b;
                    n(fArr);
                    float f4 = fArr[r16];
                    float f5 = fArr[1];
                    z = r16;
                    v06 v06Var = new v06(this, fh9Var3, b, f4, f5, f3, f, i3, fh9Var3);
                    long d = w06Var.d(this.I, i6, f3 - f4, f - f5);
                    ValueAnimator valueAnimator = v06Var.h;
                    valueAnimator.setDuration(d);
                    this.G.add(v06Var);
                    fh9Var3.q(z);
                    valueAnimator.start();
                    z2 = true;
                    fh9Var2 = null;
                }
                f = 0.0f;
                if (b != 2) {
                }
                float[] fArr2 = this.b;
                n(fArr2);
                float f42 = fArr2[r16];
                float f52 = fArr2[1];
                z = r16;
                v06 v06Var2 = new v06(this, fh9Var3, b, f42, f52, f3, f, i3, fh9Var3);
                long d2 = w06Var.d(this.I, i6, f3 - f42, f - f52);
                ValueAnimator valueAnimator2 = v06Var2.h;
                valueAnimator2.setDuration(d2);
                this.G.add(v06Var2);
                fh9Var3.q(z);
                valueAnimator2.start();
                z2 = true;
                fh9Var2 = null;
            } else {
                z = false;
                if (view == this.N) {
                    fh9Var2 = null;
                    this.N = null;
                } else {
                    fh9Var2 = null;
                }
                w06Var.a(this.I, fh9Var3);
                z2 = false;
            }
            this.c = fh9Var2;
        } else {
            z = false;
            z2 = false;
        }
        if (fh9Var != null) {
            View view2 = fh9Var.a;
            RecyclerView recyclerView2 = this.I;
            int f6 = w06Var.f(recyclerView2, fh9Var);
            WeakHashMap weakHashMap2 = trc.a;
            this.F = (w06Var.b(f6, recyclerView2.getLayoutDirection()) & i4) >> (this.E << 3);
            this.s = view2.getLeft();
            this.w = view2.getTop();
            this.c = fh9Var;
            if (i == 2) {
                try {
                    view2.performHapticFeedback(z ? 1 : 0, 2);
                } catch (Exception unused) {
                }
            }
        }
        ViewParent parent = this.I.getParent();
        if (parent != null) {
            if (this.c != null) {
                z = true;
            }
            parent.requestDisallowInterceptTouchEvent(z);
        }
        if (!z2) {
            this.I.getLayoutManager().f = true;
        }
        w06Var.q(this.c, this.E);
        this.I.invalidate();
    }

    public boolean r() {
        return false;
    }

    public final void s(fh9 fh9Var) {
        RecyclerView recyclerView = this.I;
        w06 w06Var = this.y;
        int f = w06Var.f(recyclerView, fh9Var);
        WeakHashMap weakHashMap = trc.a;
        if ((w06Var.b(f, recyclerView.getLayoutDirection()) & 16711680) == 0) {
            Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
            return;
        }
        if (fh9Var.a.getParent() != this.I) {
            Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
            return;
        }
        VelocityTracker velocityTracker = this.K;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.K = VelocityTracker.obtain();
        this.r = 0.0f;
        this.n = 0.0f;
        q(fh9Var, 2);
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

    @Override // sg9
    public final void c(View view) {
    }
}
