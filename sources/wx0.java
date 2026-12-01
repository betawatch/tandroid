// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class wx0 extends FrameLayout implements xsb {
    public float E;
    public boolean F;
    public final Paint G;
    public final /* synthetic */ yx0 H;
    public VelocityTracker a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public AnimatorSet h;
    public final e59 n;
    public final Rect r;
    public final Paint s;
    public boolean w;
    public int x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx0(yx0 yx0Var, Context context) {
        super(context);
        this.H = yx0Var;
        this.a = null;
        this.d = -1;
        this.e = false;
        this.f = false;
        this.h = null;
        this.r = new Rect();
        this.s = new Paint();
        this.y = 0.0f;
        this.E = 0.0f;
        this.G = new Paint(1);
        this.n = new e59((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        this.H.k0();
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        this.H.y(hashSet);
    }

    public final void b(float f, float f2) {
        yx0 yx0Var = this.H;
        byte b = 0;
        if ((yx0Var.b.getTranslationY() >= gl.a1(false, 0.8f) || (f2 >= 3500.0f && Math.abs(f2) >= Math.abs(f))) && (f2 >= 0.0f || Math.abs(f2) < 3500.0f)) {
            yx0Var.dismiss();
            return;
        }
        this.e = false;
        this.h = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ux0(this, (byte) 4));
        this.h.playTogether(ObjectAnimator.ofFloat(yx0Var.b, "translationY", 0.0f), ofFloat);
        this.h.setDuration((int) ((Math.max(0.0f, r1) / gl.a1(false, 0.8f)) * 250.0f));
        this.h.setInterpolator(q53.f);
        this.h.addListener(new vx0(this, b));
        or7.e().k(or7.j1, 512);
        this.h.start();
    }

    public final void c(Canvas canvas, float f) {
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.s;
        yx0 yx0Var = this.H;
        if (i >= 26) {
            int i2 = yx0Var.E0;
            if (i2 >= 0) {
                paint.setColor(etb.v0(i2, yx0Var.H0));
            } else {
                paint.setColor(yx0Var.F0);
            }
        } else {
            paint.setColor(-16777216);
        }
        if (!yx0Var.T0 || yx0Var.b.getVisibility() == 0) {
            boolean z = yx0Var.h;
            float f2 = 0.0f;
            if ((!z || yx0Var.R == 0) && yx0Var.D0 == 0.0f) {
                return;
            }
            int K = z ? yx0Var.K() : 0;
            float max = (yx0Var.s || (i >= 29 && yx0Var.J() > 0)) ? yx0Var.r ? Math.max(0.0f, Math.min(K - yx0Var.D0, yx0Var.b.getTranslationY())) : Math.max(0.0f, yx0Var.K() - (yx0Var.b.getMeasuredHeight() - yx0Var.b.getTranslationY())) : 0.0f;
            int alpha = paint.getAlpha();
            if (yx0Var.T0) {
                f *= yx0Var.b.getAlpha();
            }
            boolean z2 = yx0Var.T0;
            ViewGroup viewGroup = yx0Var.b;
            int x = z2 ? (int) viewGroup.getX() : viewGroup.getLeft();
            if (f < 1.0f) {
                paint.setAlpha((int) (alpha * f));
            }
            canvas.drawRect(yx0Var.s0 + x, ((getMeasuredHeight() - K) + max) - yx0Var.D0, yx0Var.b.getRight() - yx0Var.s0, getMeasuredHeight() + max, paint);
            paint.setAlpha(alpha);
            int i3 = yx0Var.d1;
            if (i3 != 0) {
                paint.setColor(i3);
                int alpha2 = paint.getAlpha();
                float R0 = gl.R0(K);
                if (f < 1.0f) {
                    paint.setAlpha((int) (alpha2 * f * R0));
                } else {
                    f2 = max;
                }
                if (paint.getAlpha() > 0) {
                    canvas.drawRect(x + yx0Var.s0, ((getMeasuredHeight() - K) + f2) - yx0Var.D0, yx0Var.b.getRight() - yx0Var.s0, getMeasuredHeight() + f2, paint);
                }
                paint.setAlpha(alpha2);
            }
        }
    }

    public final boolean d(MotionEvent motionEvent, boolean z) {
        yx0 yx0Var = this.H;
        px0 px0Var = yx0Var.c;
        int i = yx0Var.h0;
        if (!yx0Var.I) {
            byte b = 1;
            if (!yx0Var.Z(motionEvent)) {
                byte b2 = 3;
                byte b3 = 2;
                if (yx0Var.E(motionEvent) || this.F) {
                    if (motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                        this.F = true;
                        this.b = (int) motionEvent.getX();
                        this.c = (int) motionEvent.getY();
                        this.d = motionEvent.getPointerId(0);
                        this.e = true;
                        a();
                    } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                        float x = motionEvent.getX() - this.b;
                        float y = motionEvent.getY() - this.c;
                        VelocityTracker velocityTracker = this.a;
                        if (velocityTracker == null) {
                            velocityTracker = VelocityTracker.obtain();
                            this.a = velocityTracker;
                        }
                        velocityTracker.addMovement(motionEvent);
                        if (!yx0Var.C0 && this.e && !this.f && x > 0.0f && x / 3.0f > Math.abs(y) && Math.abs(x) >= i) {
                            this.b = (int) motionEvent.getX();
                            this.e = false;
                            this.f = true;
                        } else if (this.f) {
                            float f = this.E + x;
                            this.E = f;
                            yx0Var.b.setTranslationX(Math.max(f, 0.0f));
                            this.b = (int) motionEvent.getX();
                            px0Var.invalidate();
                        }
                    } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                        VelocityTracker velocityTracker2 = this.a;
                        if (velocityTracker2 == null) {
                            velocityTracker2 = VelocityTracker.obtain();
                            this.a = velocityTracker2;
                        }
                        float xVelocity = velocityTracker2.getXVelocity();
                        float yVelocity = this.a.getYVelocity();
                        if (this.E >= yx0Var.b.getMeasuredWidth() / 3.0f || (xVelocity >= 3500.0f && xVelocity >= yVelocity)) {
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, getMeasuredWidth());
                            ofFloat.addUpdateListener(new ux0(this, b3));
                            ofFloat.addListener(new vx0(this, b3));
                            q53 q53Var = q53.h;
                            ofFloat.setInterpolator(q53Var);
                            ofFloat.setDuration(320L);
                            ofFloat.start();
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                            ofFloat2.addUpdateListener(new ux0(this, b2));
                            ofFloat2.setInterpolator(q53Var);
                            ofFloat2.setDuration(320L);
                            ofFloat2.start();
                        } else {
                            float max = Math.max(this.E, 0.0f);
                            this.E = max;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(max, 0.0f);
                            ofFloat3.addUpdateListener(new ux0(this, b));
                            ofFloat3.addListener(new vx0(this, b));
                            ofFloat3.setInterpolator(q53.f);
                            ofFloat3.setDuration(220L);
                            ofFloat3.start();
                        }
                        this.e = false;
                        this.f = false;
                        this.d = -1;
                        this.F = false;
                    }
                } else if (yx0Var.C() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                    this.b = (int) motionEvent.getX();
                    int y2 = (int) motionEvent.getY();
                    this.c = y2;
                    if (yx0Var.R(this.b, y2)) {
                        yx0Var.dismiss();
                        return true;
                    }
                    this.d = motionEvent.getPointerId(0);
                    this.e = true;
                    a();
                    VelocityTracker velocityTracker3 = this.a;
                    if (velocityTracker3 != null) {
                        velocityTracker3.clear();
                    }
                } else if (yx0Var.A() && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                    if (this.a == null) {
                        this.a = VelocityTracker.obtain();
                    }
                    float abs = Math.abs((int) (motionEvent.getX() - this.b));
                    float y3 = ((int) motionEvent.getY()) - this.c;
                    this.a.addMovement(motionEvent);
                    if (!yx0Var.C0 && this.e && !this.f && y3 > 0.0f && y3 / 3.0f > Math.abs(abs) && Math.abs(y3) >= i) {
                        this.c = (int) motionEvent.getY();
                        this.e = false;
                        this.f = true;
                        requestDisallowInterceptTouchEvent(true);
                    } else if (this.f) {
                        float f2 = this.y + y3;
                        this.y = f2;
                        float max2 = Math.max(f2, 0.0f);
                        this.y = max2;
                        yx0Var.b.setTranslationY(Math.max(max2, 0.0f));
                        yx0Var.b0();
                        this.c = (int) motionEvent.getY();
                        px0Var.invalidate();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    VelocityTracker velocityTracker4 = this.a;
                    if (velocityTracker4 == null) {
                        velocityTracker4 = VelocityTracker.obtain();
                        this.a = velocityTracker4;
                    }
                    velocityTracker4.computeCurrentVelocity(1000);
                    if (this.f || this.y > 0.0f) {
                        b(this.a.getXVelocity(), this.a.getYVelocity());
                    } else {
                        this.e = false;
                    }
                    this.f = false;
                    VelocityTracker velocityTracker5 = this.a;
                    if (velocityTracker5 != null) {
                        velocityTracker5.recycle();
                        this.a = null;
                    }
                    this.d = -1;
                }
                if ((z || !this.e) && !this.f && (yx0Var.A() || yx0Var.E(motionEvent))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dispatchDraw(Canvas canvas) {
        Paint paint;
        int i;
        Point point;
        int i2;
        yx0 yx0Var = this.H;
        if (yx0Var.b != null && this.x > 0) {
            int i3 = yx0Var.a1;
            Paint paint2 = this.G;
            paint2.setColor(i3);
            canvas.drawRect(0.0f, (yx0Var.b.getTranslationY() + (getMeasuredHeight() - this.x)) - 1.0f, getMeasuredWidth(), yx0Var.b.getTranslationY() + getMeasuredHeight(), paint2);
        }
        int i4 = Build.VERSION.SDK_INT;
        Paint paint3 = this.s;
        if (i4 >= 26) {
            int i5 = yx0Var.E0;
            if (i5 >= 0) {
                paint3.setColor(etb.v0(i5, yx0Var.H0));
            } else {
                paint3.setColor(yx0Var.F0);
            }
        } else {
            paint3.setColor(-16777216);
        }
        if (yx0Var.r) {
            c(canvas, 1.0f);
        }
        if (paint3.getAlpha() >= 255 || !yx0Var.h) {
            super.dispatchDraw(canvas);
        } else {
            float f = 0.0f;
            if (yx0Var.s || (i4 >= 29 && yx0Var.J() > 0)) {
                f = Math.max(0.0f, yx0Var.K() - (yx0Var.b.getMeasuredHeight() - yx0Var.b.getTranslationY()));
            }
            int K = yx0Var.h ? yx0Var.K() : 0;
            canvas.save();
            canvas.clipRect(yx0Var.b.getLeft() + yx0Var.s0, ((getMeasuredHeight() - K) + f) - yx0Var.D0, yx0Var.b.getRight() - yx0Var.s0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            super.dispatchDraw(canvas);
            canvas.restore();
        }
        if (yx0Var.n) {
            if ((getMeasuredHeight() - yx0Var.b.getY()) - yx0Var.b.getMeasuredHeight() > gl.M(48.0f)) {
                int i6 = yx0Var.a0;
                paint3.setColor(i6 >= 0 ? etb.v0(i6, yx0Var.H0) : 0);
                canvas.drawRect(yx0Var.b.getLeft() + yx0Var.s0, yx0Var.b.getY() + yx0Var.b.getMeasuredHeight(), yx0Var.b.getRight() - yx0Var.s0, getMeasuredHeight(), paint3);
                return;
            }
            return;
        }
        c(canvas, yx0Var.r ? yx0Var.B0 * 0.7f : 1.0f);
        if (yx0Var.h && (i2 = yx0Var.T) != 0 && i2 > yx0Var.S && yx0Var.U) {
            Point point2 = gl.q;
            if (point2.x > point2.y) {
                canvas.drawRect(yx0Var.b.getRight() - yx0Var.s0, yx0Var.b.getTranslationY(), yx0Var.b.getRight() + yx0Var.T, getMeasuredHeight(), paint3);
                paint = paint3;
                if (yx0Var.h && (i = yx0Var.S) != 0 && i > yx0Var.T && yx0Var.U) {
                    point = gl.q;
                    if (point.x > point.y) {
                        Paint paint4 = paint;
                        canvas.drawRect(0.0f, yx0Var.b.getTranslationY(), yx0Var.b.getLeft() + yx0Var.s0, getMeasuredHeight(), paint4);
                        paint = paint4;
                    }
                }
                if (yx0Var.b.getY() + yx0Var.b.getMeasuredHeight() >= getMeasuredHeight()) {
                    int i7 = yx0Var.a0;
                    paint.setColor(i7 >= 0 ? etb.v0(i7, yx0Var.H0) : 0);
                    canvas.drawRect(yx0Var.b.getLeft() + yx0Var.s0, yx0Var.b.getY() + yx0Var.b.getMeasuredHeight(), yx0Var.b.getRight() - yx0Var.s0, getMeasuredHeight(), paint);
                    return;
                }
                return;
            }
        }
        paint = paint3;
        if (yx0Var.h) {
            point = gl.q;
            if (point.x > point.y) {
            }
        }
        if (yx0Var.b.getY() + yx0Var.b.getMeasuredHeight() >= getMeasuredHeight()) {
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return view instanceof CameraView ? super.drawChild(canvas, view, j) : super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.n.b();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        Paint paint = this.s;
        int alpha = paint.getAlpha();
        yx0 yx0Var = this.H;
        if (alpha >= 255 || !yx0Var.h) {
            canvas2 = canvas;
            z = false;
        } else {
            float f = 0.0f;
            if (yx0Var.s || (Build.VERSION.SDK_INT >= 29 && yx0Var.J() > 0)) {
                f = Math.max(0.0f, yx0Var.K() - (yx0Var.b.getMeasuredHeight() - yx0Var.b.getTranslationY()));
            }
            int K = yx0Var.h ? yx0Var.K() : 0;
            canvas.save();
            canvas.clipRect(yx0Var.b.getLeft() + yx0Var.s0, ((getMeasuredHeight() - K) + f) - yx0Var.D0, yx0Var.b.getRight() - yx0Var.s0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            canvas2 = canvas;
            z = true;
        }
        super.onDraw(canvas2);
        if (yx0Var.h && yx0Var.f != null && yx0Var.e != 0) {
            int i = yx0Var.a0;
            paint.setColor(i >= 0 ? etb.v0(i, yx0Var.H0) : 0);
            canvas2.drawRect(yx0Var.b.getLeft() + yx0Var.s0, (getMeasuredHeight() - yx0Var.e) - (yx0Var.h ? yx0Var.K() : 0), yx0Var.b.getRight() - yx0Var.s0, getMeasuredHeight() - (yx0Var.h ? yx0Var.K() : 0), paint);
        }
        yx0Var.X();
        if (z) {
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        yx0 yx0Var = this.H;
        return (yx0Var.A() || yx0Var.E(motionEvent)) ? d(motionEvent, true) : super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x00b9, code lost:
    
        if (java.lang.System.currentTimeMillis() < r2.e1) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00cf  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        p1 p1Var;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        ValueAnimator valueAnimator;
        int i13 = i4 - this.x;
        yx0 yx0Var = this.H;
        yx0Var.Y();
        int i14 = 1;
        yx0Var.H--;
        ViewGroup viewGroup = yx0Var.b;
        byte b = 0;
        if (viewGroup != null) {
            int measuredHeight = (i13 - i2) - viewGroup.getMeasuredHeight();
            if (yx0Var.f != null) {
                i5 = yx0Var.M() + i;
                i6 = i3 - (yx0Var.f != null ? (int) (r8.getSystemWindowInsetRight() * 1.0f) : 0);
                if (yx0Var.F) {
                    measuredHeight = 0;
                } else if (!yx0Var.w) {
                    float f = measuredHeight;
                    float systemWindowInsetBottom = yx0Var.f.getSystemWindowInsetBottom();
                    int i15 = yx0.g1;
                    measuredHeight = (int) (f - ((systemWindowInsetBottom * 1.0f) - (yx0Var.h ? 0 : yx0Var.K())));
                    if (Build.VERSION.SDK_INT >= 29) {
                        measuredHeight -= yx0Var.J();
                    }
                }
            } else {
                i5 = i;
                i6 = i3;
            }
            int measuredWidth = ((i6 - i5) - yx0Var.b.getMeasuredWidth()) / 2;
            if (yx0Var.f != null) {
                measuredWidth += yx0Var.M();
            }
            if (yx0Var.O0 && yx0Var.G == null && this.w && !yx0Var.I) {
                boolean z2 = yx0Var.P0;
                ViewGroup viewGroup2 = yx0Var.b;
                if (z2) {
                    yx0Var.b.setTranslationY(!yx0Var.P0 ? r10.getBottom() - (yx0Var.b.getMeasuredHeight() + measuredHeight) : r10.getTop() - measuredHeight);
                    yx0Var.b0();
                    yx0Var.j0(yx0Var.b.getTranslationY());
                    valueAnimator = yx0Var.N0;
                    if (valueAnimator != null) {
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(yx0Var.b.getTranslationY(), 0.0f);
                    yx0Var.N0 = ofFloat;
                    ofFloat.addUpdateListener(new ux0(this, b));
                    yx0Var.N0.addListener(new vx0(this, (byte) 3));
                    yx0Var.N0.setDuration(250L).setInterpolator(gb.w);
                    yx0Var.N0.start();
                    yx0Var.e1 = -1L;
                    ViewGroup viewGroup3 = yx0Var.b;
                    viewGroup3.layout(measuredWidth, measuredHeight, viewGroup3.getMeasuredWidth() + measuredWidth, yx0Var.b.getMeasuredHeight() + measuredHeight);
                } else {
                    yx0Var.b.setTranslationY(!yx0Var.P0 ? r10.getBottom() - (yx0Var.b.getMeasuredHeight() + measuredHeight) : r10.getTop() - measuredHeight);
                    yx0Var.b0();
                    yx0Var.j0(yx0Var.b.getTranslationY());
                    valueAnimator = yx0Var.N0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(yx0Var.b.getTranslationY(), 0.0f);
                    yx0Var.N0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ux0(this, b));
                    yx0Var.N0.addListener(new vx0(this, (byte) 3));
                    yx0Var.N0.setDuration(250L).setInterpolator(gb.w);
                    yx0Var.N0.start();
                    yx0Var.e1 = -1L;
                    ViewGroup viewGroup32 = yx0Var.b;
                    viewGroup32.layout(measuredWidth, measuredHeight, viewGroup32.getMeasuredWidth() + measuredWidth, yx0Var.b.getMeasuredHeight() + measuredHeight);
                }
            }
            if (yx0Var.e1 > 0) {
            }
            ViewGroup viewGroup322 = yx0Var.b;
            viewGroup322.layout(measuredWidth, measuredHeight, viewGroup322.getMeasuredWidth() + measuredWidth, yx0Var.b.getMeasuredHeight() + measuredHeight);
        } else {
            i5 = i;
            i6 = i3;
        }
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8 && childAt != yx0Var.b) {
                if (yx0Var.h) {
                    yx0Var.K();
                }
                if (!yx0Var.d0(childAt)) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    int i17 = layoutParams.gravity;
                    if (i17 == -1) {
                        i17 = 51;
                    }
                    int i18 = i17 & or7.w1;
                    int i19 = i17 & 7;
                    if (i19 == i14) {
                        i7 = (((i6 - i5) - measuredWidth2) / 2) + layoutParams.leftMargin;
                        i8 = layoutParams.rightMargin;
                    } else if (i19 != 5) {
                        i9 = layoutParams.leftMargin;
                        if (i18 != 16) {
                            i10 = (((i13 - i2) - measuredHeight2) / 2) + layoutParams.topMargin;
                            i11 = layoutParams.bottomMargin;
                        } else if (i18 != 80) {
                            i12 = layoutParams.topMargin;
                            if (yx0Var.f != null) {
                                i9 += yx0Var.M();
                            }
                            childAt.layout(i9, i12, measuredWidth2 + i9, measuredHeight2 + i12);
                        } else {
                            i10 = (i13 - i2) - measuredHeight2;
                            i11 = layoutParams.bottomMargin;
                        }
                        i12 = i10 - i11;
                        if (yx0Var.f != null) {
                        }
                        childAt.layout(i9, i12, measuredWidth2 + i9, measuredHeight2 + i12);
                    } else {
                        i7 = i6 - measuredWidth2;
                        i8 = layoutParams.rightMargin;
                    }
                    i9 = i7 - i8;
                    if (i18 != 16) {
                    }
                    i12 = i10 - i11;
                    if (yx0Var.f != null) {
                    }
                    childAt.layout(i9, i12, measuredWidth2 + i9, measuredHeight2 + i12);
                }
            }
            i16++;
            i14 = 1;
        }
        if (yx0Var.H == 0 && (p1Var = yx0Var.G) != null && !yx0Var.y) {
            gl.r(p1Var);
            yx0Var.G.run();
            yx0Var.G = null;
        }
        if (yx0Var.y && yx0Var.d) {
            p1 p1Var2 = yx0Var.G;
            if (p1Var2 != null) {
                gl.r(p1Var2);
                yx0Var.G.run();
            }
            yx0Var.y = false;
        }
        this.w = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ed, code lost:
    
        if (r3 > (gl.M(10.0f) + gl.n)) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010b  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        WindowInsets windowInsets;
        WindowInsets windowInsets2;
        ViewGroup viewGroup;
        int childCount;
        int makeMeasureSpec;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        View rootView = getRootView();
        Rect rect = this.r;
        getWindowVisibleDisplayFrame(rect);
        yx0 yx0Var = this.H;
        int i5 = yx0Var.e;
        if (rect.bottom == 0 || rect.top == 0) {
            yx0Var.e = 0;
            i3 = 0;
        } else {
            float height = rootView.getHeight();
            if (rect.top != 0) {
                float f2 = gl.m;
                int i6 = yx0.g1;
                f = f2 * 1.0f;
            } else {
                f = 0.0f;
            }
            float f3 = height - f;
            float p1 = gl.p1(rootView);
            int i7 = yx0.g1;
            int max = Math.max(0, ((int) (f3 - (p1 * 1.0f))) - (rect.bottom - rect.top));
            yx0Var.e = max;
            if (max < gl.M(20.0f)) {
                yx0Var.e = 0;
                i3 = 0;
            } else {
                i3 = yx0Var.e;
            }
            yx0Var.R -= i3;
        }
        if (i5 != i3) {
            this.w = true;
        }
        yx0Var.d = i3 > gl.M(20.0f);
        WindowInsets windowInsets3 = yx0Var.f;
        if (windowInsets3 != null) {
            yx0Var.R = windowInsets3.getSystemWindowInsetBottom();
            yx0Var.S = yx0Var.f.getSystemWindowInsetLeft();
            yx0Var.T = yx0Var.f.getSystemWindowInsetRight();
            if (Build.VERSION.SDK_INT >= 29) {
                yx0Var.R = yx0Var.J() + yx0Var.R;
            }
            if (yx0Var.d && rect.bottom != 0 && rect.top != 0) {
                yx0Var.R -= yx0Var.e;
            }
            if (!yx0Var.h && !yx0Var.w && !yx0Var.x) {
                i4 = size2 - yx0Var.K();
                this.x = size2 - i4;
                setMeasuredDimension(size, size2);
                windowInsets = yx0Var.f;
                if (windowInsets != null && !yx0Var.w) {
                    float systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
                    int i8 = yx0.g1;
                    int i9 = (int) (systemWindowInsetBottom * 1.0f);
                    if (Build.VERSION.SDK_INT >= 29) {
                        i9 += yx0Var.J();
                    }
                    if (yx0Var.x) {
                    }
                    size2 -= i9;
                }
                int i10 = size2;
                windowInsets2 = yx0Var.f;
                if (windowInsets2 != null) {
                    size -= yx0Var.M() + (windowInsets2 != null ? (int) (windowInsets2.getSystemWindowInsetRight() * 1.0f) : 0);
                }
                int i11 = size;
                yx0Var.I0 = i11 >= i10;
                viewGroup = yx0Var.b;
                if (viewGroup != null) {
                    if (yx0Var.U) {
                        viewGroup.measure(View.MeasureSpec.makeMeasureSpec((yx0Var.s0 << 1) + i11, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                    } else {
                        if (gl.P1()) {
                            float M = gl.M(500.0f);
                            Point point = gl.q;
                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((int) Math.min(M, Math.min(point.x, point.y) * 0.8f)) + (yx0Var.s0 << 1), TLObject.FLAG_30);
                        } else {
                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((yx0Var.I0 ? i11 : (int) Math.max(i11 * 0.8f, Math.min(gl.M(480.0f), i11))) + (yx0Var.s0 << 1), TLObject.FLAG_30);
                        }
                        yx0Var.b.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                    }
                }
                childCount = getChildCount();
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (childAt.getVisibility() != 8 && childAt != yx0Var.b) {
                        if (childAt instanceof dx5) {
                            measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(i11, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30), 0);
                        } else if (!yx0Var.e0(childAt)) {
                            measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(i11, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30), 0);
                        }
                    }
                }
            }
        }
        i4 = size2;
        this.x = size2 - i4;
        setMeasuredDimension(size, size2);
        windowInsets = yx0Var.f;
        if (windowInsets != null) {
            float systemWindowInsetBottom2 = windowInsets.getSystemWindowInsetBottom();
            int i82 = yx0.g1;
            int i92 = (int) (systemWindowInsetBottom2 * 1.0f);
            if (Build.VERSION.SDK_INT >= 29) {
            }
            if (yx0Var.x) {
            }
            size2 -= i92;
        }
        int i102 = size2;
        windowInsets2 = yx0Var.f;
        if (windowInsets2 != null) {
        }
        int i112 = size;
        yx0Var.I0 = i112 >= i102;
        viewGroup = yx0Var.b;
        if (viewGroup != null) {
        }
        childCount = getChildCount();
        while (i12 < childCount) {
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        yx0 yx0Var = this.H;
        if (yx0Var.I || !yx0Var.p0) {
            return;
        }
        a();
        float translationY = yx0Var.b.getTranslationY();
        if (translationY <= 0.0f || i2 <= 0) {
            return;
        }
        float f = translationY - i2;
        iArr[1] = i2;
        yx0Var.b.setTranslationY(f >= 0.0f ? f : 0.0f);
        yx0Var.b0();
        yx0Var.c.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        yx0 yx0Var = this.H;
        if (yx0Var.I || !yx0Var.p0) {
            return;
        }
        a();
        if (i4 != 0) {
            float translationY = yx0Var.b.getTranslationY() - i4;
            if (translationY < 0.0f) {
                translationY = 0.0f;
            }
            yx0Var.b.setTranslationY(translationY);
            yx0Var.b0();
            yx0Var.c.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n.b = i;
        yx0 yx0Var = this.H;
        if (yx0Var.I || !yx0Var.p0) {
            return;
        }
        a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        yx0 yx0Var = this.H;
        return !yx0Var.I && yx0Var.p0 && i == 2 && !yx0Var.A();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.n.b = 0;
        yx0 yx0Var = this.H;
        if (yx0Var.I || !yx0Var.p0) {
            return;
        }
        b(0.0f, 0.0f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return d(motionEvent, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (this.e && !this.f) {
            d(null, false);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // xsb
    public final void updateColors() {
        yx0 yx0Var = this.H;
        try {
            int i = yx0.g1;
            yx0Var.x0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
        yx0Var.l0();
    }
}
