// default package

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x01 extends View {
    public float H;
    public float I;
    public long J;
    public boolean K;
    public boolean L;
    public VelocityTracker M;
    public float N;
    public boolean O;
    public float P;
    public Bitmap Q;
    public BitmapShader R;
    public Paint S;
    public Matrix T;
    public final RectF U;
    public final ArrayList V;
    public View W;
    public p01 a;
    public ValueAnimator a0;
    public u01 b;
    public boolean b0;
    public m01 c;
    public float c0;
    public ValueAnimator d;
    public ValueAnimator d0;
    public float e;
    public final int[] e0;
    public final go f;
    public final int[] f0;
    public final RectF g0;
    public final OverScroller h;
    public final RectF h0;
    public final RectF i0;
    private final Path j0;
    public vmd k0;
    public boolean l0;
    public f3a m0;
    public final int n;
    public s63 n0;
    public final int r;
    public int s;
    public final t01 w;
    public w01 x;
    public boolean y;

    public x01(LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = new go(this, 0L, 350L, c93.h);
        this.U = new RectF();
        this.V = new ArrayList();
        this.e0 = new int[2];
        this.f0 = new int[2];
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new Path();
        setWillNotDraw(false);
        this.h = new OverScroller(launchActivity);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(launchActivity);
        this.n = viewConfiguration.getScaledMaximumFlingVelocity();
        this.r = viewConfiguration.getScaledMinimumFlingVelocity();
        t01 t01Var = new t01(this, this);
        this.w = t01Var;
        dme.l(this, t01Var);
        setImportantForAccessibility(2);
        vle.i(this, new tg0(this, (byte) 18));
    }

    public static void g(ViewGroup viewGroup, float f, final x0 x0Var) {
        if (viewGroup.getWidth() <= 0 || viewGroup.getHeight() <= 0) {
            x0Var.a(null);
            return;
        }
        final SurfaceTexture d = zl.d();
        d.setDefaultBufferSize(viewGroup.getWidth(), viewGroup.getHeight());
        final Surface surface = new Surface(d);
        final Bitmap createBitmap = Bitmap.createBitmap(viewGroup.getWidth(), viewGroup.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas lockHardwareCanvas = surface.lockHardwareCanvas();
        lockHardwareCanvas.translate(0.0f, f);
        viewGroup.draw(lockHardwareCanvas);
        surface.unlockCanvasAndPost(lockHardwareCanvas);
        PixelCopy.request(surface, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: s01
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                x0 x0Var2 = x0.this;
                Bitmap bitmap = createBitmap;
                Surface surface2 = surface;
                SurfaceTexture surfaceTexture = d;
                if (i == 0) {
                    x0Var2.a(bitmap);
                } else {
                    bitmap.recycle();
                    x0Var2.a(null);
                }
                surface2.release();
                surfaceTexture.release();
            }
        }, new Handler());
    }

    private float getScrollStep() {
        return an.M(200.0f);
    }

    private void setModalAccessibility(boolean z) {
        setImportantForAccessibility(z ? 1 : 2);
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != this) {
                    childAt.setImportantForAccessibility(z ? 4 : 0);
                }
            }
        }
        t01 t01Var = this.w;
        if (t01Var != null) {
            t01Var.i();
        }
        if (z) {
            sendAccessibilityEvent(32);
        }
    }

    public final void a(boolean z) {
        if (this.b0 == z) {
            return;
        }
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.b0 = z;
        p01 p01Var = this.a;
        if (p01Var != null) {
            p01Var.b = false;
            p01Var.invalidate();
        }
        setModalAccessibility(z);
        invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c0, z ? 1.0f : 0.0f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new q01(this, (byte) 0));
        this.d0.addListener(new k01(this, (byte) 1));
        this.d0.setInterpolator(c93.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    public final void b(u01 u01Var) {
        ValueAnimator valueAnimator;
        if (this.a == null) {
            return;
        }
        if (this.b != null && (valueAnimator = this.d) != null) {
            valueAnimator.end();
            this.d = null;
        }
        this.b = u01Var;
        u01Var.b(false);
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        o01 c = u01Var.c();
        p01 p01Var = this.a;
        ArrayList<o01> tabs = p01Var.getTabs();
        ArrayList<m01> tabDrawables = p01Var.getTabDrawables();
        m01 m01Var = new m01(p01Var, c);
        m01Var.e.f(true, -1.0f);
        m01Var.f.f(true, 0.0f);
        tabDrawables.add(m01Var);
        tabs.add(0, c);
        for (int i = 0; i < tabDrawables.size(); i++) {
            m01 m01Var2 = tabDrawables.get(i);
            int indexOf = tabs.indexOf(m01Var2.a);
            m01Var2.d = indexOf;
            if (indexOf >= 0) {
                m01Var2.c = indexOf;
            }
        }
        p01Var.n();
        p01Var.o(true);
        p01Var.invalidate();
        n01 n01Var = p01Var.e;
        if (n01Var != null) {
            n01Var.i();
        }
        this.c = m01Var;
        post(new lu0(u01Var, (byte) 10));
        invalidate();
        this.e = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new q01(this, (byte) 2));
        this.d.addListener(new k8(this, c, u01Var, (byte) 2));
        an.n(this.d, 220.0d, 30.0d);
        this.d.setDuration((long) (r11.getDuration() * 1.1f));
        this.d.start();
    }

    public final float c(boolean z) {
        return (e(z) - Math.min(3.0f, e(z))) - (Utilities.i(4.0f - e(z), 0.5f, 0.0f) * (Math.min(3.0f, e(z)) / 3.0f));
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.h.computeScrollOffset()) {
            setScrollOffset(r0.getCurrY() / getScrollStep());
            postInvalidateOnAnimation();
        }
    }

    public final float d(boolean z) {
        return Utilities.i(e(z), 1.0f, 0.0f) * ((-getScrollWindow()) / 3.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        ArrayList arrayList;
        float f;
        f3a h0;
        int i;
        float f2;
        int i2;
        int i3;
        ArrayList arrayList2;
        float f3;
        float f4;
        float f5;
        Canvas canvas2 = canvas;
        super.dispatchDraw(canvas);
        u01 u01Var = this.b;
        float f6 = 1.0f;
        float f7 = 0.0f;
        int i4 = 1;
        int[] iArr = this.e0;
        int[] iArr2 = this.f0;
        int i5 = 0;
        RectF rectF2 = this.g0;
        if (u01Var != null) {
            getLocationOnScreen(iArr2);
            this.a.getLocationOnScreen(iArr);
            this.a.d(rectF2, 0.0f);
            rectF2.offset(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
            canvas2.save();
            canvas2.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - this.s);
            v01 d = this.b.d();
            float f8 = this.e;
            RectF rectF3 = this.i0;
            float y = d.y(canvas2, rectF2, f8, rectF3, f8);
            if (this.c != null) {
                this.j0.rewind();
                this.j0.addRoundRect(rectF3, y, y, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.j0);
                float d2 = dd9.d(1.0f, this.e, an.M(50.0f), rectF3.top);
                rectF2.set(rectF3.left, d2, rectF3.right, an.M(50.0f) + d2);
                this.a.setupTab(this.c);
                this.c.a(y, this.e, 1.0f, canvas, rectF2);
                canvas2 = canvas;
                rectF = rectF2;
                canvas2.restore();
            } else {
                canvas2 = canvas2;
                rectF = rectF2;
            }
            canvas2.restore();
        } else {
            rectF = rectF2;
        }
        if (this.c0 <= 0.0f) {
            return;
        }
        canvas2.save();
        View view = this.W;
        RectF rectF4 = this.U;
        if (view != null) {
            view.getLocationOnScreen(iArr);
            getLocationOnScreen(iArr2);
            rectF4.set(iArr[0] - iArr2[0], iArr[1] - iArr2[1], this.W.getWidth() + r2, this.W.getHeight() + (iArr[1] - iArr2[1]));
        } else {
            iArr[1] = 0;
            iArr[0] = 0;
            rectF4.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        canvas2.clipRect(rectF4);
        canvas2.translate(rectF4.left, rectF4.top);
        float width = rectF4.width();
        float height = rectF4.height();
        float f9 = 255.0f;
        if (this.Q != null) {
            this.T.reset();
            float width2 = rectF4.width() / this.Q.getWidth();
            this.T.postScale(width2, width2);
            this.R.setLocalMatrix(this.T);
            this.S.setAlpha((int) (this.c0 * 255.0f));
            canvas2.drawRect(0.0f, 0.0f, width, height, this.S);
        }
        Canvas canvas3 = canvas;
        canvas3.saveLayerAlpha(0.0f, 0.0f, width, height, q28.d4, 31);
        float M = an.M(55.0f) + an.M(40.0f) + an.m;
        float M2 = an.M(68.0f);
        int min = (int) Math.min(an.M(340.0f), 0.95f * width);
        int height2 = (int) (an.S1() ? rectF4.height() * 0.5f : 0.75f * height);
        float f10 = width / 2.0f;
        float f11 = 0.0f;
        int i6 = 0;
        while (true) {
            arrayList = this.V;
            f = f9;
            if (i6 >= arrayList.size()) {
                break;
            }
            f11 += ((w01) arrayList.get(i6)).d.d >= 0 ? 1.0f : 0.0f;
            i6++;
            f9 = f;
        }
        float f12 = this.f.f(false, f11);
        float V1 = an.V1(0.0f, 1.0f - Utilities.i(getScrollWindow() <= 0.0f ? 0.0f : ((getScrollMin() - getScrollOffset()) / (getScrollWindow() * 0.15f)) * 0.2f, 1.0f, 0.0f), this.c0);
        int i7 = 0;
        while (true) {
            int i8 = i5;
            if (i7 >= arrayList.size() + 1) {
                break;
            }
            if (i7 == arrayList.size()) {
                f2 = M2;
                i3 = min;
                f3 = V1;
                i2 = i7;
                arrayList2 = arrayList;
                f5 = f6;
                i = i4;
                f4 = M;
            } else {
                w01 w01Var = (w01) arrayList.get(i7);
                i = i4;
                if (i7 < arrayList.size()) {
                    m01 m01Var = w01Var.d;
                }
                m01 m01Var2 = w01Var.d;
                float f13 = f6;
                float[] fArr = w01Var.h;
                float f14 = f7;
                float[] fArr2 = w01Var.g;
                float f15 = M;
                Matrix matrix = w01Var.f;
                float c = (f12 - f13) - m01Var2.c();
                f2 = M2;
                i2 = i7;
                float max = (c - Math.max(getScrollMin(), getScrollOffset())) / getScrollWindow();
                float min2 = (Math.min(5.0f, c) * an.M(6.0f)) + f15;
                float f16 = height2;
                float f17 = ((((height - f2) - (0.26f * f16)) - min2) * max) + min2;
                float f18 = min / 2.0f;
                i3 = min;
                arrayList2 = arrayList;
                RectF rectF5 = this.h0;
                rectF5.set(f10 - f18, f17, f10 + f18, f17 + f16);
                boolean z = ((rectF5.top > height || rectF5.bottom < f14 || V1 < 0.1f) && c < f12 - 3.0f) ? i : i8;
                this.a.d(rectF, Utilities.i(m01Var2.c(), f13, f14));
                rectF.offset(this.a.getX(), this.a.getY());
                an.e2(V1, rectF, rectF5, rectF5);
                p01 p01Var = this.a;
                if (p01Var != null) {
                    p01Var.setupTab(m01Var2);
                }
                if (rectF5.top > height || rectF5.bottom < 0.0f) {
                    f3 = V1;
                    f4 = f15;
                    f5 = 1.0f;
                } else {
                    canvas3.save();
                    w01Var.a.set(rectF5);
                    matrix.reset();
                    fArr2[i8] = rectF5.left;
                    float f19 = rectF5.top;
                    fArr2[i] = f19;
                    float f20 = rectF5.right;
                    fArr2[2] = f20;
                    fArr2[3] = f19;
                    fArr2[4] = f20;
                    fArr2[5] = (rectF5.height() * 1.0f) + f19;
                    fArr2[6] = rectF5.left;
                    fArr2[7] = (rectF5.height() * 1.0f) + rectF5.top;
                    fArr[i8] = rectF5.left;
                    fArr[i] = rectF5.top - an.M(0.0f);
                    fArr[2] = rectF5.right;
                    fArr[3] = rectF5.top - an.M(0.0f);
                    float f21 = V1 * 1.0f;
                    fArr[4] = (an.V1(1.0f, 0.83f, f21) * (rectF5.width() / 2.0f)) + rectF5.centerX();
                    fArr[5] = (an.V1(1.0f, 0.6f, f21) * ((rectF5.height() * 1.0f) + an.M(0.0f))) + (rectF5.top - an.M(0.0f));
                    fArr[6] = rectF5.centerX() - (an.V1(1.0f, 0.83f, f21) * (rectF5.width() / 2.0f));
                    fArr[7] = (an.V1(1.0f, 0.6f, f21) * ((rectF5.height() * 1.0f) + an.M(0.0f))) + (rectF5.top - an.M(0.0f));
                    matrix.setPolyToPoly(fArr2, 0, fArr, 0, 4);
                    canvas3.concat(matrix);
                    float V12 = an.V1(m01Var2.b(), 1.0f, this.c0);
                    float V13 = an.V1(Utilities.l((c - f12) + 2.0f), 1.0f, Utilities.l((V1 - 0.1f) / 0.8f));
                    f5 = 1.0f;
                    f3 = V1;
                    f4 = f15;
                    Canvas canvas4 = canvas3;
                    w01Var.b(canvas4, rectF5, z, V12, f21, V13);
                    canvas3 = canvas4;
                    canvas3.restore();
                }
            }
            i7 = i2 + 1;
            M = f4;
            V1 = f3;
            i4 = i;
            i5 = i8;
            f6 = f5;
            M2 = f2;
            min = i3;
            arrayList = arrayList2;
            f7 = 0.0f;
        }
        float f22 = M;
        int i9 = i4;
        canvas3.save();
        if (this.n0 == null) {
            this.n0 = new s63((byte) 13);
        }
        RectF rectF6 = an.P;
        rectF6.set(0.0f, 0.0f, width, f22);
        this.n0.l(canvas3, rectF6, i9, this.c0);
        canvas3.restore();
        canvas3.restore();
        if (this.k0 == null) {
            this.k0 = new vmd(oo6.M0(2131753054, null), 14.0f, an.o());
        }
        if (this.m0 == null || this.l0 != fqd.I.o()) {
            boolean o = fqd.I.o();
            this.l0 = o;
            if (o) {
                h0 = fqd.h0(64, 64, 64, 64, 553648127, 872415231, 872415231);
                this.m0 = h0;
            } else {
                h0 = fqd.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688);
                this.m0 = h0;
            }
            h0.setCallback(this);
        }
        float M3 = this.k0.c + an.M(24.0f);
        float f23 = (width - M3) / 2.0f;
        this.m0.setBounds((int) f23, (int) ((f22 - (an.M(95.0f) / 2.0f)) - an.M(14.0f)), (int) ((M3 + width) / 2.0f), (int) ((f22 - (an.M(95.0f) / 2.0f)) + an.M(14.0f)));
        this.m0.setAlpha((int) (this.c0 * f));
        this.m0.draw(canvas3);
        this.k0.c(f23 + an.M(12.0f), f22 - (an.M(95.0f) / 2.0f), this.c0, -1, canvas3);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        t01 t01Var;
        if (this.c0 <= 0.0f || (t01Var = this.w) == null || !t01Var.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0467  */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.VelocityTracker, w01] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        ?? r8;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        boolean z2;
        w01 w01Var;
        final byte b = 0;
        if ((an.S1() && motionEvent.getAction() == 0 && !this.U.contains(motionEvent.getX(), motionEvent.getY())) || this.c0 <= 0.0f) {
            return false;
        }
        VelocityTracker velocityTracker3 = this.M;
        if (velocityTracker3 == null) {
            velocityTracker3 = VelocityTracker.obtain();
            this.M = velocityTracker3;
        }
        velocityTracker3.addMovement(motionEvent);
        int action = motionEvent.getAction();
        OverScroller overScroller = this.h;
        if (action == 0) {
            this.J = System.currentTimeMillis();
            this.I = motionEvent.getX();
            this.H = motionEvent.getY();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.c0 >= 1.0f) {
                ArrayList arrayList = this.V;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    w01Var = (w01) arrayList.get(size);
                    if (Math.abs(w01Var.i) < 0.4f && w01Var.a.contains(x, y)) {
                        break;
                    }
                }
            }
            w01Var = null;
            this.x = w01Var;
            f3a f3aVar = this.m0;
            boolean z3 = f3aVar != null && f3aVar.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY());
            this.O = z3;
            if (z3) {
                this.x = null;
            }
            f3a f3aVar2 = this.m0;
            if (f3aVar2 != null) {
                f3aVar2.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.m0.setState(this.O ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : new int[0]);
            }
            this.K = false;
            this.L = false;
            this.y = false;
            w01 w01Var2 = this.x;
            if (w01Var2 != null) {
                ValueAnimator valueAnimator = w01Var2.j;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                boolean contains = this.x.d.l.getBounds().contains((int) (motionEvent.getX() - this.x.a.left), (int) ((motionEvent.getY() - this.x.a.top) - an.M(24.0f)));
                this.y = contains;
                if (contains) {
                    f3a f3aVar3 = this.x.d.l;
                    float x2 = motionEvent.getX();
                    RectF rectF = this.g0;
                    f3aVar3.setHotspot((int) (x2 - rectF.left), (int) (motionEvent.getY() - rectF.centerY()));
                }
                this.x.k.c(!this.y);
                this.x.d.l.setState(this.y ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : new int[0]);
            }
            this.N = motionEvent.getY();
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
            }
            ValueAnimator valueAnimator2 = this.a0;
            if (valueAnimator2 == null) {
                return true;
            }
            valueAnimator2.cancel();
            this.a0 = null;
            return true;
        }
        if (motionEvent.getAction() == 2) {
            w01 w01Var3 = this.x;
            if (w01Var3 != null) {
                if (w01Var3.k.i) {
                    if (!this.L && !this.K && izg.a(this.I, motionEvent.getY(), motionEvent.getX(), motionEvent.getY()) > an.e) {
                        this.L = true;
                    }
                    if (!this.K && !this.L && izg.a(motionEvent.getX(), this.H, motionEvent.getX(), motionEvent.getY()) > an.e) {
                        if (!overScroller.isFinished()) {
                            overScroller.abortAnimation();
                        }
                        ValueAnimator valueAnimator3 = this.a0;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                            this.a0 = null;
                        }
                        this.K = true;
                    }
                    if (this.a != null && (this.K || this.L)) {
                        this.x.k.c(false);
                        ValueAnimator valueAnimator4 = this.x.j;
                        if (valueAnimator4 != null) {
                            valueAnimator4.cancel();
                        }
                    }
                } else {
                    if (!this.y && !this.L && !this.K && izg.a(this.I, motionEvent.getY(), motionEvent.getX(), motionEvent.getY()) > an.e) {
                        this.L = true;
                    }
                    if (!this.y && !this.K && !this.L && izg.a(motionEvent.getX(), this.H, motionEvent.getX(), motionEvent.getY()) > an.e) {
                        if (!overScroller.isFinished()) {
                            overScroller.abortAnimation();
                        }
                        ValueAnimator valueAnimator5 = this.a0;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                            this.a0 = null;
                        }
                        this.K = true;
                    }
                    if (this.y) {
                        boolean contains2 = this.x.d.l.getBounds().contains((int) (motionEvent.getX() - this.x.a.left), (int) ((motionEvent.getY() - this.x.a.top) - an.M(24.0f)));
                        this.y = contains2;
                        if (!contains2) {
                            this.x.d.l.setState(new int[0]);
                        }
                    }
                }
                w01 w01Var4 = this.x;
                if (!w01Var4.k.i) {
                    if (this.L) {
                        w01Var4.i = (motionEvent.getX() - this.I) / an.M(300.0f);
                    } else if (this.K) {
                        float y2 = motionEvent.getY() - this.N;
                        if (this.P < getScrollMin()) {
                            y2 *= 1.0f - (Utilities.i((getScrollMin() - this.P) / getScrollStep(), 1.0f, 0.0f) * 0.5f);
                        }
                        setScrollOffset(Utilities.i(((getScrollOffset() * getScrollStep()) - y2) / getScrollStep(), getScrollMax(), getScrollMin() - (getScrollStep() * 1.4f)));
                        invalidate();
                    }
                }
                invalidate();
            }
            f3a f3aVar4 = this.m0;
            if (f3aVar4 != null && this.O) {
                boolean z4 = this.x == null && f3aVar4.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY());
                this.O = z4;
                if (!z4) {
                    this.m0.setState(new int[0]);
                }
            }
            this.N = motionEvent.getY();
            return true;
        }
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() != 3) {
                return true;
            }
            w01 w01Var5 = this.x;
            if (w01Var5 != null) {
                w01Var5.a(0.0f);
                this.x.k.c(false);
                this.x.d.l.setState(new int[0]);
            }
            this.x = null;
            this.y = false;
            VelocityTracker velocityTracker4 = this.M;
            if (velocityTracker4 != null) {
                velocityTracker4.recycle();
                this.M = null;
            }
            this.O = false;
            f3a f3aVar5 = this.m0;
            if (f3aVar5 == null) {
                return true;
            }
            f3aVar5.setState(new int[0]);
            return true;
        }
        w01 w01Var6 = this.x;
        if (w01Var6 != null) {
            if (this.a == null || Math.abs(w01Var6.i) <= 0.4f) {
                this.x.a(0.0f);
                if (this.a != null && this.x.k.i) {
                    a(false);
                    w01 w01Var7 = this.x;
                    w01Var7.getClass();
                    this.a.e(w01Var7.c);
                } else if (this.K) {
                    if (this.P < getScrollMin() - (getScrollWindow() * 0.15f)) {
                        a(false);
                    } else if (this.P < getScrollMin()) {
                        h(getScrollMin());
                    } else {
                        this.M.computeCurrentVelocity(1000, this.n);
                        float yVelocity = this.M.getYVelocity();
                        if (Math.abs(yVelocity) > this.r) {
                            velocityTracker = null;
                            z = true;
                            overScroller.fling(0, (int) (getScrollOffset() * getScrollStep()), 0, (int) (-yVelocity), 0, 0, (int) (getScrollMin() * getScrollStep()), (int) (getScrollMax() * getScrollStep()), 0, (int) (getScrollStep() * 0.1f));
                        } else {
                            velocityTracker = null;
                            z = true;
                            overScroller.startScroll(0, (int) (getScrollOffset() * getScrollStep()), 0, 0, 0);
                        }
                        this.M.recycle();
                        this.M = velocityTracker;
                        postInvalidateOnAnimation();
                        velocityTracker2 = velocityTracker;
                        this.x.k.c(false);
                        z2 = this.y;
                        if (z2) {
                            z2 = this.x.d.l.getBounds().contains((int) (motionEvent.getX() - this.x.a.left), (int) ((motionEvent.getY() - this.x.a.top) - an.M(24.0f)));
                            this.y = z2;
                        }
                        if (z2) {
                            final w01 w01Var8 = this.x;
                            p01 p01Var = this.a;
                            o01 o01Var = w01Var8.c;
                            final byte b2 = z ? (byte) 1 : (byte) 0;
                            p01Var.g(o01Var, new ege(this) { // from class: r01
                                public final /* synthetic */ x01 b;

                                {
                                    this.b = this;
                                }

                                @Override // ege
                                public final void a(Object obj) {
                                    byte b3 = b2;
                                    w01 w01Var9 = w01Var8;
                                    x01 x01Var = this.b;
                                    Boolean bool = (Boolean) obj;
                                    switch (b3) {
                                        case 0:
                                            if (!bool.booleanValue()) {
                                                w01Var9.a(0.0f);
                                                break;
                                            } else {
                                                w01Var9.a(w01Var9.i < 0.0f ? -1.0f : 1.0f);
                                                x01Var.h(Utilities.i(x01Var.P, x01Var.c(false), x01Var.d(false)));
                                                if (x01Var.a.getTabs().isEmpty()) {
                                                    x01Var.a(false);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!bool.booleanValue()) {
                                                w01Var9.a(0.0f);
                                                break;
                                            } else {
                                                w01Var9.a(1.0f);
                                                x01Var.h(Utilities.i(x01Var.P, x01Var.c(false), x01Var.d(false)));
                                                if (x01Var.a.getTabs().isEmpty()) {
                                                    x01Var.a(false);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        this.x.d.l.setState(new int[0]);
                        r8 = velocityTracker2;
                    }
                    velocityTracker = null;
                    z = true;
                    this.M.recycle();
                    this.M = velocityTracker;
                    postInvalidateOnAnimation();
                    velocityTracker2 = velocityTracker;
                    this.x.k.c(false);
                    z2 = this.y;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    this.x.d.l.setState(new int[0]);
                    r8 = velocityTracker2;
                }
            } else {
                final w01 w01Var9 = this.x;
                this.a.g(w01Var9.c, new ege(this) { // from class: r01
                    public final /* synthetic */ x01 b;

                    {
                        this.b = this;
                    }

                    @Override // ege
                    public final void a(Object obj) {
                        byte b3 = b;
                        w01 w01Var92 = w01Var9;
                        x01 x01Var = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b3) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    w01Var92.a(0.0f);
                                    break;
                                } else {
                                    w01Var92.a(w01Var92.i < 0.0f ? -1.0f : 1.0f);
                                    x01Var.h(Utilities.i(x01Var.P, x01Var.c(false), x01Var.d(false)));
                                    if (x01Var.a.getTabs().isEmpty()) {
                                        x01Var.a(false);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!bool.booleanValue()) {
                                    w01Var92.a(0.0f);
                                    break;
                                } else {
                                    w01Var92.a(1.0f);
                                    x01Var.h(Utilities.i(x01Var.P, x01Var.c(false), x01Var.d(false)));
                                    if (x01Var.a.getTabs().isEmpty()) {
                                        x01Var.a(false);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
            }
            velocityTracker2 = null;
            z = true;
            this.x.k.c(false);
            z2 = this.y;
            if (z2) {
            }
            if (z2) {
            }
            this.x.d.l.setState(new int[0]);
            r8 = velocityTracker2;
        } else {
            Object obj = null;
            z = true;
            if (this.O) {
                this.a.f();
                a(false);
                r8 = obj;
            } else {
                r8 = obj;
                if (izg.a(this.I, this.H, motionEvent.getX(), motionEvent.getY()) <= an.e) {
                    r8 = obj;
                    if (!this.K) {
                        r8 = obj;
                        if (!this.L) {
                            r8 = obj;
                            if (System.currentTimeMillis() - this.J <= ViewConfiguration.getTapTimeout() * 1.2f) {
                                a(false);
                                r8 = obj;
                            }
                        }
                    }
                }
            }
        }
        this.x = r8;
        this.y = false;
        VelocityTracker velocityTracker5 = this.M;
        if (velocityTracker5 != null) {
            velocityTracker5.recycle();
            this.M = r8;
        }
        this.O = false;
        f3a f3aVar6 = this.m0;
        if (f3aVar6 == null) {
            return z;
        }
        f3aVar6.setState(new int[0]);
        return z;
    }

    public final float e(boolean z) {
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.V;
            if (i >= arrayList.size()) {
                break;
            }
            f += ((w01) arrayList.get(i)).d.d >= 0 ? 1.0f : 0.0f;
            i++;
        }
        return z ? this.f.f(false, f) : f;
    }

    public final void f() {
        m01 m01Var;
        p01 p01Var = this.a;
        if (p01Var == null || !(p01Var.getParent() instanceof View)) {
            return;
        }
        HashSet hashSet = nz0.e1;
        if (!hashSet.isEmpty()) {
            Iterator it = new HashSet(hashSet).iterator();
            while (it.hasNext()) {
                ((nz0) it.next()).m(true);
            }
            an.i3(new lu0(this, (byte) 11), 100L);
            return;
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d = null;
        }
        View view = (View) this.a.getParent();
        this.W = view;
        int[] iArr = this.e0;
        if (view != null) {
            view.getLocationOnScreen(iArr);
        } else {
            iArr[1] = 0;
            iArr[0] = 0;
        }
        int[] iArr2 = this.f0;
        getLocationOnScreen(iArr2);
        this.U.set(iArr[0] - iArr2[0], iArr[1] - iArr2[1], this.W.getWidth() + r5, this.W.getHeight() + (iArr[1] - iArr2[1]));
        View view2 = this.W;
        an.n0 = true;
        this.Q = an.l2(14.0f, 14, view2);
        an.n0 = false;
        Paint paint = new Paint(1);
        this.S = paint;
        Bitmap bitmap = this.Q;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.R = bitmapShader;
        paint.setShader(bitmapShader);
        ColorMatrix colorMatrix = new ColorMatrix();
        an.i(colorMatrix, fqd.I.o() ? 0.08f : 0.25f);
        this.S.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        this.T = new Matrix();
        ArrayList arrayList = this.V;
        arrayList.clear();
        ArrayList<o01> tabs = this.a.getTabs();
        ArrayList<m01> tabDrawables = this.a.getTabDrawables();
        for (int size = tabs.size() - 1; size >= 0; size--) {
            o01 o01Var = tabs.get(size);
            int i = 0;
            while (true) {
                if (i >= tabDrawables.size()) {
                    m01Var = null;
                    break;
                }
                m01Var = tabDrawables.get(i);
                if (m01Var.a == o01Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (m01Var != null) {
                arrayList.add(new w01(this, o01Var, m01Var));
            }
        }
        this.f.f(true, arrayList.size());
        setScrollOffset(getScrollMax());
        a(true);
    }

    public float getScrollMax() {
        return c(true);
    }

    public float getScrollMin() {
        return d(true);
    }

    public float getScrollOffset() {
        return this.P;
    }

    public float getScrollRange() {
        return e(true);
    }

    public float getScrollWindow() {
        return Math.min(3.0f, getScrollRange());
    }

    public final void h(float f) {
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.a0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.P, f);
        this.a0 = ofFloat;
        ofFloat.addUpdateListener(new q01(this, (byte) 1));
        this.a0.setDuration(250L);
        this.a0.setInterpolator(c93.h);
        this.a0.start();
    }

    public void setScrollOffset(float f) {
        this.P = f;
    }

    public void setTabsView(p01 p01Var) {
        this.a = p01Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.m0 || super.verifyDrawable(drawable);
    }

    public void setSlowerDismiss(boolean z) {
    }
}
