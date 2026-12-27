// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x3b extends FrameLayout {
    public int H;
    public final Paint I;
    public final Paint J;
    public final Paint K;
    public boolean L;
    public boolean M;
    public boolean N;
    public float O;
    public boolean P;
    public long Q;
    public Runnable R;
    public ege S;
    public boolean T;
    public long U;
    public float V;
    public float W;
    public float a;
    public float a0;
    public dz8 b;
    public float b0;
    public final qr8 c;
    public boolean c0;
    public cf7 d;
    public final pp d0;
    public t7 e;
    public final RectF e0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final RectF f0;
    public final RectF g0;
    public eo0 h;
    public final RectF h0;
    public final RectF i0;
    public final float[] j0;
    private final Path k0;
    private final Path l0;
    public final ArrayList m0;
    public cf7 n;
    public float n0;
    public float o0;
    public float p0;
    public int q0;
    public final WeakHashMap r;
    public int r0;
    public boolean s;
    public final int[] s0;
    public final float[] t0;
    public final RectF u0;
    public boolean w;
    public boolean x;
    public int y;

    public x3b(Context context) {
        super(context);
        this.a = 1.0f;
        this.c = new qr8((Object) this, (byte) 15);
        this.r = new WeakHashMap();
        this.I = new Paint(1);
        this.J = new Paint(1);
        Paint paint = new Paint();
        this.K = paint;
        this.d0 = new pp((int[]) null);
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new float[8];
        this.k0 = new Path();
        this.l0 = new Path();
        this.m0 = new ArrayList();
        this.s0 = new int[2];
        this.t0 = new float[2];
        this.u0 = new RectF();
        setWillNotDraw(false);
        setClipChildren(false);
        setVisibility(8);
        paint.setColor(-16777216);
    }

    private float getAnimatorDurationScale() {
        if (Build.VERSION.SDK_INT >= 33) {
            return ValueAnimator.getDurationScale();
        }
        try {
            return Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
            return 1.0f;
        }
    }

    private int getRawContentBottom() {
        return this.d.getMenuExtraBelow() + ((int) this.e0.bottom) + (this.d.d() ? an.M(6.0f) : 0);
    }

    private int getRawContentTop() {
        int menuShiftY = this.d.getMenuShiftY() + ((int) this.e0.top);
        return Math.max(Math.min(menuShiftY, 0), menuShiftY - this.d.getMenuRise());
    }

    public static void i(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f5 >= 1.0f) {
            canvas.save();
        } else {
            canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
        }
    }

    public static float j(float f, float f2, float f3) {
        float l = Utilities.l((f3 - f) / (f2 - f));
        return uwb.B(l, 2.0f, 3.0f, l * l);
    }

    public static double k(double d, double d2, double d3) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        double d4 = 6.283185307179586d / d3;
        double d5 = 1.0d - (d2 * d2);
        double sqrt = Math.sqrt(d5) * d4;
        double d6 = sqrt * d;
        return 1.0d - (((Math.sin(d6) * (d2 / Math.sqrt(d5))) + Math.cos(d6)) * Math.exp(((-d2) * d4) * d));
    }

    private void setAnimating(boolean z) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        pp ppVar = this.d0;
        if (z) {
            ppVar.d();
        } else {
            ppVar.e();
        }
    }

    public final void a(boolean z) {
        if (this.L) {
            this.L = false;
            if (z && isAttachedToWindow() && isLaidOut()) {
                l();
                return;
            }
        } else if (!this.c0) {
            return;
        }
        e();
    }

    public final void b(View view) {
        RectF rectF = this.u0;
        boolean c = tne.c(view, this, rectF);
        float[] fArr = this.t0;
        if (c) {
            fArr[0] = rectF.left;
            fArr[1] = rectF.top;
        } else {
            fArr[1] = 0.0f;
            fArr[0] = 0.0f;
        }
    }

    public final void c(int i) {
        View rootView = getRootView();
        WeakHashMap weakHashMap = dme.a;
        h8f a = wle.a(this);
        if (rootView == null || a == null) {
            this.q0 = an.M(8.0f);
            this.r0 = (i - an.M(16.0f)) - an.n;
            return;
        }
        e8f e8fVar = a.a;
        int[] iArr = this.s0;
        getLocationInWindow(iArr);
        int i2 = e8fVar.f(1).b;
        int i3 = e8fVar.f(10).d;
        this.q0 = an.M(8.0f) + Math.max(0, i2 - iArr[1]);
        this.r0 = Math.min(i, (rootView.getHeight() - i3) - iArr[1]) - an.M(16.0f);
    }

    public final void d() {
        cf7 cf7Var = this.d;
        if (cf7Var == null) {
            return;
        }
        t7 t7Var = this.e;
        RectF rectF = this.e0;
        boolean c = cf7Var.c(t7Var, rectF);
        this.M = c;
        this.N = c && this.d.l(this.e);
        b(this.d.getMenuHostView());
        float[] fArr = this.t0;
        rectF.offset(fArr[0], fArr[1]);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0742 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x05d5  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float[] fArr;
        RectF rectF;
        float f4;
        float f5;
        float f6;
        float f7;
        RectF rectF2;
        float[] fArr2;
        float f8;
        RectF rectF3;
        boolean z;
        float f9;
        float f10;
        float l;
        View menuView;
        boolean z2;
        float j;
        float f11;
        float f12;
        float f13;
        cf7 cf7Var;
        float f14;
        eo0 eo0Var;
        if (this.d == null || this.f == null) {
            return;
        }
        if (this.c0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            if (this.U == 0) {
                this.U = currentAnimationTimeMillis;
            }
            float animatorDurationScale = getAnimatorDurationScale();
            float f15 = animatorDurationScale <= 0.0f ? 10.0f : ((currentAnimationTimeMillis - this.U) / 1000.0f) / animatorDurationScale;
            float f16 = this.V;
            if (this.L) {
                this.b0 = 0.0f;
                this.W = f15 > 0.7f ? 1.0f : ((1.0f - f16) * ((float) k(f15, 0.78d, 0.3d))) + f16;
                this.a0 = f15 > 0.7f ? 1.0f : ((1.0f - f16) * ((float) k(f15 - 0.02d, 0.8d, 0.34d))) + f16;
                if (f15 > 0.7f) {
                    setAnimating(false);
                }
                f = 2.0f;
            } else {
                float l2 = Utilities.l(f15 / 0.2f);
                float l3 = Utilities.l(f15 / 0.17f);
                this.W = (1.0f - ((3.0f - (l3 * 2.0f)) * (l3 * l3))) * f16;
                this.a0 = (1.0f - ((3.0f - (l2 * 2.0f)) * (l2 * l2))) * f16;
                float f17 = f15 - 0.2f;
                if (f17 <= 0.0f || !this.N) {
                    f = 2.0f;
                    f2 = 0.0f;
                } else {
                    f = 2.0f;
                    f2 = f16 * 0.07f * ((float) Math.exp((-f17) / 0.11f)) * ((float) Math.sin((f17 * 6.283185307179586d) / 0.17000000178813934d));
                }
                this.b0 = f2;
                if (!this.N ? f17 >= 0.0f : f17 > 0.45f) {
                    this.b0 = 0.0f;
                    post(new sz0(this, (byte) 3));
                }
            }
            float f18 = this.p0;
            float f19 = f18 == 0.0f ? 0.0f : f15 - f18;
            if (f19 > 0.001f) {
                this.o0 = (this.a0 - this.n0) / f19;
            } else if (f18 == 0.0f) {
                this.o0 = 0.0f;
            }
            this.n0 = this.a0;
            this.p0 = Math.max(f15, 1.0E-4f);
        } else {
            f = 2.0f;
        }
        d();
        float backScaleX = this.f.getBackScaleX() * this.f.getMeasuredWidth();
        float backScaleY = this.f.getBackScaleY() * this.f.getMeasuredHeight();
        dz8 swipeBack = this.f.getSwipeBack();
        RectF rectF4 = this.f0;
        if (swipeBack == null || !(swipeBack.U || this.f.c)) {
            rectF4.set(this.f.getLeft(), this.f.getTop(), this.f.getLeft() + backScaleX, this.f.getTop() + backScaleY);
        } else {
            rectF4.set(this.f.getRight() - backScaleX, this.f.getTop(), this.f.getRight(), this.f.getTop() + backScaleY);
        }
        float f20 = this.W;
        float f21 = this.a0;
        float l4 = Utilities.l(Math.max(f20, f21));
        RectF rectF5 = this.e0;
        float V1 = an.V1(rectF5.left, rectF4.left, f20);
        float V12 = an.V1(rectF5.top, rectF4.top, f21);
        float V13 = an.V1(rectF5.right, rectF4.right, f20);
        float V14 = an.V1(rectF5.bottom, rectF4.bottom, f21);
        RectF rectF6 = this.g0;
        rectF6.set(V1, V12, V13, V14);
        if (this.b0 != 0.0f) {
            float centerX = rectF6.centerX();
            float centerY = rectF6.centerY();
            float A = uwb.A(this.b0, 0.5f, 1.0f, rectF6.width() / f);
            float height = (1.0f - this.b0) * (rectF6.height() / f);
            f3 = f;
            rectF6.set(centerX - A, centerY - height, centerX + A, centerY + height);
        } else {
            f3 = f;
        }
        float min = Math.min(Math.min(rectF6.height(), rectF6.width()) / f3, an.V1(rectF5.height() / f3, an.M(22.0f), Utilities.l(f21)));
        float l5 = this.s ? Utilities.l(this.o0 / 9.0f) * an.M(5.0f) * 0.75f : 0.0f;
        float f22 = min + l5;
        float[] fArr3 = this.j0;
        fArr3[3] = f22;
        fArr3[2] = f22;
        fArr3[1] = f22;
        fArr3[0] = f22;
        fArr3[7] = min;
        fArr3[6] = min;
        fArr3[5] = min;
        fArr3[4] = min;
        float f23 = rectF6.left;
        float f24 = rectF6.top - l5;
        float f25 = rectF6.right;
        float f26 = rectF6.bottom;
        RectF rectF7 = this.i0;
        rectF7.set(f23, f24, f25, f26);
        cf7 cf7Var2 = this.d;
        int menuDimAlpha = (cf7Var2 == null || cf7Var2.getMenuDimAlpha() < 0) ? 26 : this.d.getMenuDimAlpha();
        Paint paint = this.K;
        paint.setAlpha((int) (menuDimAlpha * l4));
        View menuLiftedView = this.d.getMenuLiftedView();
        float[] fArr4 = this.t0;
        RectF rectF8 = this.h0;
        if (menuLiftedView == null || !menuLiftedView.isAttachedToWindow() || l4 <= 0.004f) {
            fArr = fArr4;
            rectF = rectF4;
            f4 = f20;
            f5 = f21;
            f6 = l5;
            f7 = l4;
            rectF2 = rectF5;
            fArr2 = fArr3;
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        } else {
            int menuLiftedClipTop = this.d.getMenuLiftedClipTop();
            float j2 = this.d.j(rectF8);
            b(menuLiftedView);
            float f27 = fArr4[0];
            float f28 = fArr4[1];
            rectF8.offset(f27, f28);
            this.k0.rewind();
            Path path = this.k0;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF8, j2, j2, direction);
            float f29 = menuLiftedClipTop;
            if (rectF8.top < f29) {
                this.l0.rewind();
                this.l0.addRect(0.0f, f29, getWidth(), getHeight(), direction);
                this.k0.op(this.l0, Path.Op.INTERSECT);
            }
            canvas.save();
            int i = Build.VERSION.SDK_INT;
            Path path2 = this.k0;
            if (i >= 26) {
                canvas.clipOutPath(path2);
            } else {
                canvas.clipPath(path2, Region.Op.DIFFERENCE);
            }
            rectF = rectF4;
            f4 = f20;
            fArr = fArr4;
            rectF2 = rectF5;
            f5 = f21;
            f6 = l5;
            fArr2 = fArr3;
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            canvas.clipRect(0, menuLiftedClipTop, getWidth(), getHeight());
            float M = an.M(8.0f);
            i(canvas, f27 - M, f28 - M, menuLiftedView.getWidth() + f27 + M, menuLiftedView.getHeight() + f28 + M, l4);
            f7 = l4;
            canvas.translate(f27, f28);
            menuLiftedView.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
        int M2 = an.M(6.0f);
        boolean z3 = this.N && this.d.f() && this.d.n();
        float l6 = (this.N && this.d.f() && !z3) ? 1.0f : Utilities.l(f7 / 0.25f);
        float f30 = this.O;
        boolean z4 = (!z3 || (eo0Var = this.h) == null || eo0Var.e()) ? false : true;
        if (z4) {
            if (l6 > 0.0f) {
                l6 = 0.005882353f;
                f14 = 0.0f;
            } else {
                l6 = 0.0f;
                f14 = 0.0f;
            }
            this.O = f14;
            f8 = 0.0f;
        } else {
            this.O = l6;
            f8 = l6;
        }
        if (f8 != f30) {
            this.d.getMenuHostView().invalidate();
        }
        if (this.h != null) {
            float l7 = this.N ? Utilities.l(f7) : 1.0f;
            this.a = l7;
            this.d.setMenuGlassFrostedProgress(l7);
            this.h.updateColors();
            eo0 eo0Var2 = this.h;
            float m = m(this.d.getButtonsGlassColorProvider(), true);
            qr8 qr8Var = this.c;
            float V15 = an.V1(m, m(qr8Var, true), this.a);
            float V16 = an.V1(m(this.d.getButtonsGlassColorProvider(), false), m(qr8Var, false), this.a);
            do0 do0Var = eo0Var2.V;
            do0Var.i = V15;
            do0Var.j = V16;
            eo0Var2.T = null;
            eo0 eo0Var3 = this.h;
            if (f6 > 0.0f) {
                eo0Var3.u(f22, f22, min, min, false);
            } else {
                eo0Var3.s(min);
            }
            this.h.setBounds(Math.round(rectF7.left) - M2, Math.round(rectF7.top) - M2, Math.round(rectF7.right) + M2, Math.round(rectF7.bottom) + M2);
            rectF8.set(this.f.getLeft(), this.f.getTop(), this.f.getRight(), this.f.getBottom());
            rectF8.union(rectF2);
            float max = (Math.max(rectF8.width(), rectF8.height()) * 0.04f) + an.M(4.0f);
            rectF3 = rectF2;
            z = z4;
            this.h.a.set((int) Math.floor(rectF8.left - max), (int) Math.floor(rectF8.top - max), (int) Math.ceil(rectF8.right + max), (int) Math.ceil(rectF8.bottom + max));
            this.h.setAlpha((int) (255.0f * l6));
            this.h.draw(canvas);
        } else {
            float f31 = l6;
            rectF3 = rectF2;
            z = z4;
            int u0 = fqd.u0(fqd.A8, this.d.getMenuResourcesProvider());
            Paint paint2 = this.I;
            paint2.setColor(u0);
            paint2.setAlpha((int) (paint2.getAlpha() * f31));
            this.k0.rewind();
            this.k0.addRoundRect(rectF7, fArr2, Path.Direction.CW);
            canvas.drawPath(this.k0, paint2);
        }
        int menuAnchorTint = this.M ? this.d.getMenuAnchorTint() : 0;
        if (menuAnchorTint != 0 && f7 < 1.0f) {
            Paint paint3 = this.J;
            paint3.setColor(menuAnchorTint);
            paint3.setAlpha((int) ((1.0f - f7) * Color.alpha(menuAnchorTint)));
            this.k0.rewind();
            this.k0.addRoundRect(rectF7, fArr2, Path.Direction.CW);
            canvas.drawPath(this.k0, paint3);
        }
        canvas.save();
        this.k0.rewind();
        this.k0.addRoundRect(rectF7, fArr2, Path.Direction.CW);
        canvas.clipPath(this.k0);
        if (this.M && (cf7Var = this.d) != null && cf7Var.i()) {
            float abs = Math.abs(rectF.width() - rectF3.width());
            float abs2 = Math.abs(rectF.height() - rectF3.height());
            float f32 = abs + abs2;
            if (f32 >= 1.0f) {
                f9 = Utilities.l(((abs2 * f5) + (abs * f4)) / f32);
                boolean z5 = !this.M && this.d.i();
                f10 = !z5 ? 0.5f : 0.3f;
                l = 1.0f - Utilities.l(f9 / (!this.L ? f10 : z5 ? 0.45f : 0.7f));
                menuView = !this.M ? this.d.getMenuView() : this.e.getIconView();
                if (l > 0.004f && menuView != null) {
                    b(menuView);
                    float f33 = fArr[0];
                    rectF8.set(f33, fArr[1], menuView.getWidth() + f33, fArr[1] + menuView.getHeight());
                    float l8 = 1.0f - (Utilities.l(f9 / f10) * 0.15f);
                    i(canvas, rectF8.left, rectF8.top, rectF8.right, rectF8.bottom, l);
                    float f34 = this.b0;
                    canvas.scale(uwb.A(f34, 0.5f, 1.0f, l8), (1.0f - f34) * l8, rectF8.centerX(), rectF8.centerY());
                    canvas.translate(rectF8.left, rectF8.top);
                    menuView.draw(canvas);
                    canvas.restore();
                }
                z2 = this.s;
                boolean z6 = this.L;
                if (z2) {
                    if (z6) {
                        if (z5) {
                            f11 = 0.4f;
                            f12 = 0.85f;
                        } else {
                            f11 = 0.25f;
                            f12 = 0.75f;
                        }
                        j = j(f11, f12, f9);
                    } else {
                        j = j(0.5f, 0.95f, f9);
                    }
                } else {
                    if (!z6) {
                        f13 = j(0.6f, 1.0f, f7);
                        if (f13 > 0.004f) {
                            if (this.s) {
                                float centerX2 = rectF6.centerX() - rectF.centerX();
                                float f35 = rectF6.top - rectF.top;
                                if (Math.abs(this.o0) < 0.6f) {
                                    centerX2 = Math.round(centerX2);
                                    f35 = Math.round(f35);
                                }
                                i(canvas, rectF7.left, rectF7.top, rectF7.right, rectF7.bottom, f13);
                                canvas.translate(centerX2, f35);
                                super.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                RectF rectF9 = rectF;
                                float max2 = Math.max(0.3f, rectF6.width() / Math.max(1.0f, rectF9.width()));
                                i(canvas, rectF6.left, rectF6.top, rectF6.right, rectF6.bottom, f13);
                                if (this.w) {
                                    canvas.translate(rectF6.centerX() - rectF9.centerX(), rectF6.top - rectF9.top);
                                    canvas.scale(max2, max2, rectF9.centerX(), rectF9.top);
                                } else {
                                    canvas.translate(rectF6.right - rectF9.right, rectF6.top - rectF9.top);
                                    canvas.scale(max2, max2, rectF9.right, rectF9.top);
                                }
                                super.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        }
                        canvas.restore();
                        if (!this.c0 || (z && this.L)) {
                            invalidate();
                        }
                        return;
                    }
                    j = j(0.15f, 0.6f, f7);
                }
                f13 = j;
                if (f13 > 0.004f) {
                }
                canvas.restore();
                if (this.c0) {
                }
                invalidate();
            }
        }
        f9 = f7;
        if (this.M) {
        }
        if (!z5) {
        }
        l = 1.0f - Utilities.l(f9 / (!this.L ? f10 : z5 ? 0.45f : 0.7f));
        menuView = !this.M ? this.d.getMenuView() : this.e.getIconView();
        if (l > 0.004f) {
            b(menuView);
            float f332 = fArr[0];
            rectF8.set(f332, fArr[1], menuView.getWidth() + f332, fArr[1] + menuView.getHeight());
            float l82 = 1.0f - (Utilities.l(f9 / f10) * 0.15f);
            i(canvas, rectF8.left, rectF8.top, rectF8.right, rectF8.bottom, l);
            float f342 = this.b0;
            canvas.scale(uwb.A(f342, 0.5f, 1.0f, l82), (1.0f - f342) * l82, rectF8.centerX(), rectF8.centerY());
            canvas.translate(rectF8.left, rectF8.top);
            menuView.draw(canvas);
            canvas.restore();
        }
        z2 = this.s;
        boolean z62 = this.L;
        if (z2) {
        }
        f13 = j;
        if (f13 > 0.004f) {
        }
        canvas.restore();
        if (this.c0) {
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.L || keyEvent.getAction() != 1 || keyEvent.getRepeatCount() != 0 || (keyEvent.getKeyCode() != 82 && keyEvent.getKeyCode() != 4)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        a(true);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r7.e0.contains(r8.getX(), r8.getY()) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        r7.P = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r1 == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        a(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r7.f0.contains(r8.getX(), r8.getY()) == false) goto L16;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!this.L) {
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (SystemClock.uptimeMillis() - this.Q < 300) {
            }
        }
        if (this.P) {
            return true;
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    public final void e() {
        ArrayList arrayList;
        eo0 eo0Var = this.h;
        if (eo0Var != null) {
            eo0Var.a.setEmpty();
        }
        setAnimating(false);
        this.L = false;
        this.x = false;
        this.b0 = 0.0f;
        this.a0 = 0.0f;
        this.W = 0.0f;
        clearFocus();
        setVisibility(8);
        int i = 0;
        while (true) {
            arrayList = this.m0;
            if (i >= arrayList.size()) {
                break;
            }
            w3b w3bVar = (w3b) arrayList.get(i);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = w3bVar.a;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(w3bVar.b);
            Drawable drawable = w3bVar.c;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundDrawable(drawable);
            if (drawable != null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(w3bVar.d);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(w3bVar.e, w3bVar.f, w3bVar.g, w3bVar.h);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setEdgeRowsInset(0);
            i++;
        }
        arrayList.clear();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null && actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack() != null) {
            this.f.getSwipeBack().setForegroundOnGlass(false);
        }
        t7 t7Var = this.e;
        cf7 cf7Var = this.d;
        this.e = null;
        this.d = null;
        if (cf7Var != null) {
            cf7Var.b(null, null);
        }
        if (t7Var != null) {
            t7Var.getIconView().setAlpha(1.0f);
            q7 q7Var = t7Var.U;
            if (q7Var != null) {
                q7Var.d();
            }
        }
        if (this.T) {
            this.T = false;
            ege egeVar = this.S;
            if (egeVar != null) {
                egeVar.a(Boolean.FALSE);
            }
        }
        Runnable runnable = this.R;
        if (runnable != null) {
            this.R = null;
            runnable.run();
        }
    }

    public final boolean f(t7 t7Var) {
        if (this.e == t7Var) {
            return this.L || this.c0;
        }
        return false;
    }

    public final boolean g(cf7 cf7Var) {
        if (this.d == cf7Var && this.e == null) {
            return this.L || this.c0;
        }
        return false;
    }

    public float getGlassAlpha() {
        if (this.h == null) {
            return 1.0f;
        }
        return this.O;
    }

    public t7 getItem() {
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(cf7 cf7Var, t7 t7Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        ViewParent parent;
        View findFocus;
        if (this.L && this.d == cf7Var && this.e == t7Var) {
            return;
        }
        cf7 cf7Var2 = this.d;
        if (cf7Var2 != null && (cf7Var2 != cf7Var || this.e != t7Var)) {
            e();
        }
        this.d = cf7Var;
        this.e = t7Var;
        this.s = cf7Var.k();
        this.w = cf7Var.a() || cf7Var.g(t7Var);
        this.x = false;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != actionBarPopupWindow$ActionBarPopupWindowLayout) {
            if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
                an.F2(actionBarPopupWindow$ActionBarPopupWindowLayout2);
            }
            this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        }
        n(actionBarPopupWindow$ActionBarPopupWindowLayout, an.M(5.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(0.0f);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(1.0f);
        hrd.c0(actionBarPopupWindow$ActionBarPopupWindowLayout, false);
        w66.X(actionBarPopupWindow$ActionBarPopupWindowLayout, fqd.q1(0.06f, fqd.u0(fqd.y8, this.d.getMenuResourcesProvider())));
        actionBarPopupWindow$ActionBarPopupWindowLayout.f();
        dz8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        if (swipeBack != null) {
            swipeBack.b(false);
            swipeBack.setForegroundOnGlass(true);
            if (this.b != swipeBack) {
                this.b = swipeBack;
                swipeBack.y.add(new uh2(this, (byte) 1));
            }
            for (int i = 1; i < swipeBack.getChildCount(); i++) {
                if (swipeBack.getChildAt(i) instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) swipeBack.getChildAt(i);
                    n(actionBarPopupWindow$ActionBarPopupWindowLayout3, an.M(5.0f));
                    hrd.c0(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
                    w66.X(actionBarPopupWindow$ActionBarPopupWindowLayout3, fqd.q1(0.06f, fqd.u0(fqd.y8, this.d.getMenuResourcesProvider())));
                }
            }
        }
        ScrollView scrollView = actionBarPopupWindow$ActionBarPopupWindowLayout.O;
        if (scrollView != null) {
            scrollView.scrollTo(0, 0);
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() != this) {
            an.F2(actionBarPopupWindow$ActionBarPopupWindowLayout);
            addView(actionBarPopupWindow$ActionBarPopupWindowLayout, new FrameLayout.LayoutParams(-2, -2));
        }
        eo0 eo0Var = this.h;
        if (eo0Var != null) {
            if (this.n != cf7Var) {
                eo0Var.a.setEmpty();
                this.h.setBounds(0, 0, 0, 0);
            }
            parent = getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).bringChildToFront(this);
            }
            setVisibility(0);
            this.L = true;
            this.Q = SystemClock.uptimeMillis();
            if (!this.T) {
                this.T = true;
                ege egeVar = this.S;
                if (egeVar != null) {
                    egeVar.a(Boolean.TRUE);
                }
            }
            l();
            cf7Var.b(this, t7Var);
            d();
            if (!this.M && t7Var != null) {
                t7Var.getIconView().setAlpha(0.0f);
            }
            findFocus = getRootView() == null ? getRootView().findFocus() : null;
            if ((findFocus instanceof EditText) || !findFocus.isShown()) {
                setFocusableInTouchMode(true);
                requestFocus();
            }
            return;
        }
        WeakHashMap weakHashMap = this.r;
        eo0 eo0Var2 = (eo0) weakHashMap.get(cf7Var);
        this.h = eo0Var2;
        if (eo0Var2 == null) {
            eo0 m = cf7Var.m(this);
            this.h = m;
            if (m != null) {
                m.q(this.c);
                weakHashMap.put(cf7Var, this.h);
            }
        }
        this.n = cf7Var;
        parent = getParent();
        if (parent instanceof ViewGroup) {
        }
        setVisibility(0);
        this.L = true;
        this.Q = SystemClock.uptimeMillis();
        if (!this.T) {
        }
        l();
        cf7Var.b(this, t7Var);
        d();
        if (!this.M) {
            t7Var.getIconView().setAlpha(0.0f);
        }
        if (getRootView() == null) {
        }
        if (findFocus instanceof EditText) {
        }
        setFocusableInTouchMode(true);
        requestFocus();
    }

    public final void l() {
        this.V = Math.max(this.W, this.a0);
        this.n0 = this.a0;
        this.p0 = 0.0f;
        this.U = 0L;
        setAnimating(true);
        invalidate();
    }

    public final float m(wn0 wn0Var, boolean z) {
        if (wn0Var == this.c) {
            cf7 cf7Var = this.d;
            wn0Var = cf7Var != null ? cf7Var.getMenuGlassColorProvider() : null;
        }
        if (!(wn0Var instanceof jo0)) {
            return an.O(z ? 1.0f : 0.6666667f);
        }
        jo0 jo0Var = (jo0) wn0Var;
        return z ? jo0Var.f : jo0Var.h;
    }

    public final void n(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.m0;
            if (i2 >= arrayList.size()) {
                arrayList.add(new w3b(actionBarPopupWindow$ActionBarPopupWindowLayout));
                break;
            } else if (((w3b) arrayList.get(i2)).a == actionBarPopupWindow$ActionBarPopupWindowLayout) {
                break;
            } else {
                i2++;
            }
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(null);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundDrawable(null);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(0, 0, 0, 0);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setEdgeRowsInset(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.L || this.c0) {
            e();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        float f;
        float M;
        float f2;
        if (this.d == null || (actionBarPopupWindow$ActionBarPopupWindowLayout = this.f) == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() != this) {
            return;
        }
        d();
        int measuredWidth = this.f.getMeasuredWidth();
        int measuredHeight = this.f.getMeasuredHeight();
        boolean z2 = this.s;
        RectF rectF = this.e0;
        if (z2) {
            if (this.d.d()) {
                if (oo6.a0) {
                    f = rectF.right + an.M(6.0f);
                    M = measuredWidth;
                } else {
                    f = rectF.left;
                    M = an.M(6.0f);
                }
                f2 = f - M;
            } else {
                f2 = rectF.centerX() - (measuredWidth / 2.0f);
            }
            int max = (int) Math.max(an.M(8.0f), Math.min(cz6.z(8.0f, getWidth(), measuredWidth), f2));
            int rawContentBottom = getRawContentBottom();
            if (rawContentBottom - measuredHeight < this.q0) {
                rawContentBottom = Math.min(Math.max(rawContentBottom, this.r0), this.q0 + measuredHeight);
            }
            this.f.layout(max, rawContentBottom - measuredHeight, measuredWidth + max, rawContentBottom);
            return;
        }
        if (!this.w) {
            int menuShiftX = this.d.getMenuShiftX() + ((int) rectF.right);
            int rawContentTop = getRawContentTop();
            if (rawContentTop + measuredHeight > this.r0) {
                rawContentTop = Math.max(Math.min(rawContentTop, this.q0), this.r0 - measuredHeight);
            }
            int max2 = Math.max(an.M(8.0f), menuShiftX - measuredWidth);
            this.f.layout(max2, rawContentTop, measuredWidth + max2, measuredHeight + rawContentTop);
            return;
        }
        if (!this.x) {
            this.x = true;
            int rawContentTop2 = getRawContentTop();
            if (rawContentTop2 + measuredHeight > this.r0) {
                rawContentTop2 = Math.max(Math.min(rawContentTop2, this.q0), this.r0 - measuredHeight);
            }
            this.H = rawContentTop2;
            this.y = (int) Math.max(an.M(8.0f), Math.min(cz6.z(8.0f, getWidth(), measuredWidth), rectF.centerX() - (measuredWidth / 2.0f)));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        int i5 = this.y;
        int i6 = this.H;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.layout(i5, i6, measuredWidth + i5, measuredHeight + i6);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        if (this.d == null || (actionBarPopupWindow$ActionBarPopupWindowLayout = this.f) == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() != this) {
            return;
        }
        d();
        c(size2);
        boolean z = this.s;
        int i3 = this.r0;
        int max = z ? Math.max(i3, getRawContentBottom()) - this.q0 : i3 - Math.min(getRawContentTop(), this.q0);
        int menuMaxHeight = this.d.getMenuMaxHeight();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        int g = g09.g(16.0f, size, TLObject.FLAG_31);
        int M = an.M(48.0f);
        if (menuMaxHeight > 0) {
            max = Math.min(menuMaxHeight, max);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(g, View.MeasureSpec.makeMeasureSpec(Math.max(M, max), TLObject.FLAG_31));
    }

    public void setOnClosed(Runnable runnable) {
        this.R = runnable;
    }

    public void setOnShownChanged(ege egeVar) {
        this.S = egeVar;
    }
}
