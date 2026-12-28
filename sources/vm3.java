// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vm3 extends sn0 implements jeb {
    public static final /* synthetic */ int F3 = 0;
    public float A3;
    public boolean B3;
    public gxe C3;
    public int D3;
    public final /* synthetic */ zm3 E3;
    public boolean n3;
    public boolean o3;
    public boolean p3;
    public final ym3 q3;
    public int r3;
    public float s3;
    public final Paint t3;
    public final RectF u3;
    public rl3 v3;
    public LongSparseArray w3;
    public Paint x3;
    public float y3;
    public float z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm3(zm3 zm3Var, Context context, ym3 ym3Var) {
        super(context, null);
        this.E3 = zm3Var;
        this.o3 = true;
        this.t3 = new Paint();
        this.u3 = new RectF();
        this.z3 = 1.0f;
        this.q3 = ym3Var;
        this.l3 = nm.M(200.0f);
    }

    @Override // kf9
    public final boolean E1() {
        return true;
    }

    @Override // sn0
    public final int I1() {
        return nm.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K1(rl3 rl3Var, float f, boolean z) {
        zm3 zm3Var;
        ViewGroup viewGroup = rl3Var == null ? this.v3 : this;
        if (viewGroup == null) {
            this.v3 = rl3Var;
            return;
        }
        boolean z2 = false;
        xi3 xi3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        xi3 xi3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            zm3Var = this.E3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof xi3) {
                xi3 xi3Var3 = (xi3) childAt;
                if (xi3Var3.getDialogId() == zm3Var.K3.getCurrentFragmetDialogId()) {
                    xi3Var = xi3Var3;
                }
                if (childAt.getTop() >= 0 && xi3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = xi3Var3.getTop();
                    xi3Var2 = xi3Var3;
                }
            }
            i++;
        }
        if (xi3Var != null) {
            if (nm.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        xi3Var = xi3Var2;
        this.v3 = rl3Var;
        if (xi3Var != null) {
            if (rl3Var != null) {
                rl3Var.setPadding(getPaddingLeft(), this.j3, getPaddingLeft(), getPaddingBottom());
                int G = ((kn3) rl3Var.getAdapter()).G(xi3Var.getDialogId());
                int top = (int) ((xi3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    ym3 ym3Var = this.q3;
                    if (ym3Var.s == 0 && ym3Var.w == 2 && zm3Var.F3()) {
                        z2 = true;
                    }
                    int M = nm.M(fna.l1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((tb6) rl3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((kn3) getAdapter()).G(xi3Var.getDialogId());
            int top2 = xi3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) zm3Var.R;
            }
            if (G2 >= 0) {
                ((tb6) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void L1(boolean z, xi3 xi3Var) {
        fna.m1 = !fna.m1;
        SharedPreferences.Editor edit = gj7.g1().edit();
        edit.putBoolean("archiveHidden", fna.m1);
        edit.apply();
        zm3 zm3Var = this.E3;
        UndoView D3 = zm3Var.D3();
        if (!fna.m1) {
            D3.l(0L, 7, null, null);
            M1();
            if (!z || xi3Var == null) {
                return;
            }
            xi3Var.b0();
            xi3Var.invalidate();
            return;
        }
        if (xi3Var != null) {
            zm3Var.j2 = true;
            zm3Var.g1 = true;
            int top = (xi3Var.getTop() - getPaddingTop()) + xi3Var.getMeasuredHeight();
            if (zm3Var.O && !zm3Var.I0.g()) {
                zm3Var.V = true;
                top += nm.M(81.0f);
            }
            C0(0, top, h63.g);
            if (z) {
                zm3Var.i1 = true;
            } else {
                M1();
            }
        }
        D3.l(0L, 6, null, null);
    }

    @Override // kf9
    public final boolean M0(View view) {
        return !(view instanceof zl5) || view.isClickable();
    }

    public final void M1() {
        byte b = fna.m1 ? (byte) 2 : (byte) 0;
        ym3 ym3Var = this.q3;
        ym3Var.w = b;
        fl3 fl3Var = ym3Var.n;
        if (fl3Var != null) {
            fl3Var.X = b != 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(zm3.L4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // jeb
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.E3.R);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // sn0, kf9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        n38 n38Var;
        Paint paint2;
        LongSparseArray longSparseArray;
        float f2;
        boolean z;
        float f3;
        float f4;
        Paint paint3;
        View view;
        float f5;
        int i2;
        int i3;
        xi3 xi3Var;
        xi3 xi3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        xi3 xi3Var3;
        float f7;
        float f8;
        int U;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.s3;
        wie wieVar = this.r2;
        Paint paint4 = this.t3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, nm.Y1(this.s3, getMeasuredWidth(), nm.M(ou9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(aje.u0(aje.m9, wieVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.s3));
            canvas2.drawRect(0.0f, 0.0f, nm.M(ou9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = aje.h0.getAlpha();
            aje.h0.setAlpha((int) (this.s3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(nm.M(ou9.getRightPaddingSize()), 0.0f, nm.M(ou9.getRightPaddingSize()) - 1, getMeasuredHeight(), aje.h0);
            aje.h0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.v3 != null) {
            if (this.w3 == null) {
                this.w3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.v3.getChildCount(); i8++) {
                View childAt = this.v3.getChildAt(i8);
                if ((childAt instanceof xi3) && childAt.getBottom() > 0) {
                    this.w3.put(((xi3) childAt).getDialogId(), childAt);
                }
            }
        }
        zm3 zm3Var = this.E3;
        float f10 = zm3Var.I ? 0.0f : zm3Var.R;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        xi3 xi3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof xi3) {
                xi3Var = (xi3) childAt2;
                xi3Var.setRightFragmentOpenedProgress(this.s3);
                if (nm.S1()) {
                    xi3Var.setDialogSelected(xi3Var.getDialogId() == zm3Var.u2.a);
                }
                LongSparseArray longSparseArray2 = this.w3;
                if (longSparseArray2 == null || this.v3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(xi3Var.getDialogId());
                    f7 = f12;
                    this.w3.delete(xi3Var.getDialogId());
                    if (view3 != null) {
                        this.v3.getClass();
                        int V = RecyclerView.V(view3);
                        if (V > i9) {
                            i9 = V;
                        }
                        if (V < i10) {
                            i10 = V;
                        }
                        xi3Var.F0 = ((getPaddingTop() + (view3.getTop() - this.v3.getPaddingTop())) - xi3Var.getTop()) * this.s3;
                        f8 = ((float) xi3Var.getTop()) + xi3Var.F0 < f7 ? (xi3Var.getTop() + xi3Var.F0) - f10 : f7;
                        view = childAt2;
                        float Y1 = nm.Y1(this.s3, xi3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + xi3Var.getTop() + xi3Var.F0;
                        if (Y1 > f13) {
                            f13 = Y1 - f10;
                        }
                        if (this.n3 && xi3Var.j0(0, true) && (U = RecyclerView.U(xi3Var)) >= 0) {
                            getAdapter().g(U);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (xi3Var.getDialogId() != zm3Var.K3.getCurrentFragmetDialogId()) {
                            xi3Var2 = xi3Var;
                        } else {
                            xi3Var2 = xi3Var;
                            xi3Var = xi3Var4;
                        }
                    } else {
                        view = childAt2;
                    }
                }
                f8 = f7;
                if (this.n3) {
                    getAdapter().g(U);
                }
                i2 = i9;
                i3 = i10;
                f5 = f8;
                if (xi3Var.getDialogId() != zm3Var.K3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                xi3Var = xi3Var4;
                xi3Var2 = null;
            }
            if (this.v3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (xi3Var2 != null) {
                    xi3Var2.h = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    xi3Var3 = xi3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    xi3Var3 = xi3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.s3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (xi3Var3 != null && xi3Var3 != xi3Var) {
                    xi3Var3.F0 = 0.0f;
                    xi3Var3.h = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            xi3Var4 = xi3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (xi3Var4 != null) {
            ImageReceiver imageReceiver = xi3Var4.c2;
            canvas2.save();
            this.y3 = xi3Var4.getY() + xi3Var4.F0 + imageReceiver.P0;
            xi3Var4.F0 = 0.0f;
            xi3Var4.h = 0.0f;
            float f14 = this.z3;
            if (f14 != 1.0f) {
                float f15 = f14 + 0.08f;
                this.z3 = f15;
                f2 = 1.0f;
                this.z3 = Utilities.i(f15, 1.0f, 0.0f);
                invalidate();
            } else {
                f2 = 1.0f;
            }
            float interpolation = h63.f.getInterpolation(this.z3);
            if (interpolation != f2) {
                float f16 = this.A3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.y3) < getMeasuredHeight() * 0.4f) {
                        this.y3 = nm.V1(this.A3, this.y3, interpolation);
                    } else {
                        z = true;
                        if (this.B3 || !(z || this.A3 == -2.1474836E9f)) {
                            f3 = 1.0f;
                            interpolation = this.s3;
                        } else {
                            f3 = 1.0f;
                        }
                        f4 = f3 - interpolation;
                        if (f4 == f3) {
                            this.y3 = -2.1474836E9f;
                        }
                        float f17 = (-nm.M(5.0f)) * f4;
                        RectF rectF = nm.P;
                        rectF.set((-nm.M(4.0f)) + f17, this.y3 - nm.M(1.0f), nm.M(4.0f) + f17, this.y3 + imageReceiver.R0 + nm.M(1.0f));
                        paint3 = this.x3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.x3 = paint3;
                        }
                        paint3.setColor(aje.u0(aje.xi, wieVar));
                        canvas2.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), this.x3);
                        canvas2.restore();
                        f = -2.1474836E9f;
                    }
                }
            }
            z = false;
            if (this.B3) {
            }
            f3 = 1.0f;
            interpolation = this.s3;
            f4 = f3 - interpolation;
            if (f4 == f3) {
            }
            float f172 = (-nm.M(5.0f)) * f4;
            RectF rectF2 = nm.P;
            rectF2.set((-nm.M(4.0f)) + f172, this.y3 - nm.M(1.0f), nm.M(4.0f) + f172, this.y3 + imageReceiver.R0 + nm.M(1.0f));
            paint3 = this.x3;
            if (paint3 == null) {
            }
            paint3.setColor(aje.u0(aje.xi, wieVar));
            canvas2.drawRoundRect(rectF2, nm.M(4.0f), nm.M(4.0f), this.x3);
            canvas2.restore();
            f = -2.1474836E9f;
        } else {
            f = -2.1474836E9f;
            this.y3 = -2.1474836E9f;
        }
        if (this.w3 != null) {
            float f18 = f;
            for (int i12 = 0; i12 < this.w3.size(); i12++) {
                View view4 = (View) this.w3.valueAt(i12);
                this.v3.getClass();
                int V2 = RecyclerView.V(view4);
                if (V2 < i10 && view4.getTop() > f18) {
                    f18 = view4.getTop();
                }
                if (V2 > i9 && view4.getBottom() < f11) {
                    f11 = view4.getBottom();
                }
            }
            int i13 = 0;
            while (true) {
                int size = this.w3.size();
                longSparseArray = this.w3;
                if (i13 >= size) {
                    break;
                }
                View view5 = (View) longSparseArray.valueAt(i13);
                if (view5 instanceof xi3) {
                    this.v3.getClass();
                    int V3 = RecyclerView.V(view5);
                    xi3 xi3Var5 = (xi3) view5;
                    xi3Var5.m0 = false;
                    xi3Var5.w();
                    xi3Var5.m0 = true;
                    xi3Var5.setRightFragmentOpenedProgress(this.s3);
                    int save2 = canvas2.save();
                    if (V3 > i9) {
                        canvas2.translate(view5.getX(), (f13 + view5.getBottom()) - f11);
                    } else {
                        canvas2.translate(view5.getX(), (f13 + view5.getTop()) - f18);
                    }
                    view5.draw(canvas2);
                    canvas2.restoreToCount(save2);
                }
                i13++;
            }
            longSparseArray.clear();
        }
        this.n3 = false;
        if (this.v3 != null) {
            invalidate();
        }
        if (this.v3 == null) {
            super.dispatchDraw(canvas);
        }
        if (getItemAnimator() != null && getItemAnimator().k()) {
            paint.setColor(aje.u0(aje.X5, wieVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof xi3) && ((xi3) childAt3).n) || ((childAt3 instanceof jn3) && ((jn3) childAt3).a)) {
                    if (childAt3.getAlpha() != 1.0f) {
                        float x = childAt3.getX();
                        float y = childAt3.getY();
                        float x2 = childAt3.getX() + childAt3.getMeasuredWidth();
                        float y2 = childAt3.getY() + childAt3.getMeasuredHeight();
                        RectF rectF3 = this.u3;
                        rectF3.set(x, y, x2, y2);
                        canvas2.saveLayerAlpha(rectF3, (int) (childAt3.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    canvas2.translate(childAt3.getX(), childAt3.getY());
                    paint2 = paint;
                    canvas2.drawRect(0.0f, 0.0f, childAt3.getMeasuredWidth(), childAt3.getMeasuredHeight(), paint2);
                    childAt3.draw(canvas2);
                    canvas2.restore();
                } else {
                    paint2 = paint;
                }
                i14++;
                paint = paint2;
            }
            invalidate();
        }
        xi3 xi3Var6 = zm3Var.b1;
        if (xi3Var6 != null && (n38Var = zm3Var.a1) != null) {
            n38Var.a(canvas2, (zm3Var.b1.getMeasuredHeight() / 2) + xi3Var6.getTop());
        }
        gxe gxeVar = this.C3;
        if (gxeVar == null) {
            i = ((e) zm3Var).currentAccount;
            gxe[] gxeVarArr = gxe.h;
            if (gxeVarArr[i] == null) {
                gxeVarArr[i] = new gxe(i, (byte) 1);
            }
            gxeVar = gxeVarArr[i];
            this.C3 = gxeVar;
        }
        gxeVar.d(this);
    }

    @Override // kf9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.E3.R) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // sn0, kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof xi3) && ((xi3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return zm3.L4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        ym3 ym3Var = this.q3;
        if (ym3Var.n != null && zm3.L4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            ym3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.Z1) {
            return false;
        }
        zm3 zm3Var = this.E3;
        if (zm3Var.g1 || this.q3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) zm3Var).actionBar;
            zm3Var.h1 = !aVar.D();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.r3 = getPaddingTop();
        this.E3.D3 = 0.0f;
        this.q3.getClass();
    }

    @Override // sn0, kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        ym3[] ym3VarArr;
        AnimatorSet animatorSet;
        ym3 ym3Var = this.q3;
        int K0 = ym3Var.c.K0();
        zm3 zm3Var = this.E3;
        if (K0 != -1 && ym3Var.e.H == 0 && ym3Var.c.y < 0 && ym3Var.a.getScrollState() != 1) {
            kg9 N = ym3Var.a.N(K0);
            if (N == null) {
                N = ym3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (ym3Var.s == 0 && zm3Var.F3() && ym3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.p3 = true;
                ym3Var.c.g1(K0, (int) ((top - this.r3) + zm3Var.D3 + 0.0f));
                this.p3 = false;
            }
        } else if (K0 == -1 && this.o3) {
            ym3Var.c.g1((ym3Var.s == 0 && zm3Var.F3()) ? 1 : 0, (int) zm3Var.R);
        }
        this.p3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) zm3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? nm.m : 0);
        if (zm3Var.O && !zm3Var.S) {
            i3 += nm.M(81.0f);
        }
        if (!zm3Var.S) {
            i3 += nm.M(48.0f);
        }
        this.D3 = 0;
        float w3 = zm3Var.w3(false);
        cn3 cn3Var = zm3Var.O1;
        float f = cn3Var != null ? cn3Var.getMetadata().c.a : 0.0f;
        float M = nm.M(50.0f);
        nm3 nm3Var = zm3Var.D0;
        int unreadOnlyBannerHeight = (int) ((M + (nm3Var != null ? nm3Var.getUnreadOnlyBannerHeight() : 0.0f)) * w3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.D3 += unreadOnlyBannerHeight;
        cn3 cn3Var2 = zm3Var.O1;
        if (cn3Var2 != null) {
            int c = (int) cn3Var2.c(nm.V1(nm.M(14.0f), nm.M(7.0f), w3));
            i4 += c;
            this.D3 += c;
        }
        int M2 = i4 - nm.M(Math.max(w3, f) * 5.0f);
        this.D3 -= nm.M(Math.max(w3, f) * 5.0f);
        int M22 = zm3Var.M2();
        if (M2 != this.j3 || M22 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, M22);
            boolean z = zm3Var.O;
            kp4 kp4Var = ym3Var.x;
            if (z) {
                kp4Var.setPaddingTop(M2 - nm.M(81.0f));
            } else {
                kp4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof jn3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.p3 = false;
        if (this.o3 && zm3Var.getMessagesController().W1) {
            if (ym3Var.s == 0 && zm3Var.F3()) {
                this.p3 = true;
                ((tb6) getLayoutManager()).g1(1, (int) zm3Var.R);
                this.p3 = false;
            }
            this.o3 = false;
        }
        super.onMeasure(i, i2);
        if (zm3Var.q2 || M2 == 0 || (ym3VarArr = zm3Var.i0) == null || ym3VarArr.length <= 1 || zm3Var.r3 || (animatorSet = zm3Var.l3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kg9 kg9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.Z1) {
            zm3 zm3Var = this.E3;
            if (!zm3Var.g1 && !zm3Var.H) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                ym3 ym3Var = this.q3;
                if (action == 1 || action == 3) {
                    m16 m16Var = ym3Var.e;
                    if (m16Var.H != 0) {
                        xm3 xm3Var = ym3Var.f;
                        if (xm3Var.f) {
                            xm3Var.g = true;
                            if (m16Var.i(null, 4) != 0 && (kg9Var = ym3Var.f.e) != null) {
                                View view = kg9Var.a;
                                if (view instanceof xi3) {
                                    xi3 xi3Var = (xi3) view;
                                    long dialogId = xi3Var.getDialogId();
                                    if (fj3.C(dialogId)) {
                                        L1(false, xi3Var);
                                    } else {
                                        yxb yxbVar = (yxb) zm3Var.getMessagesController().W.f(dialogId);
                                        if (yxbVar != null) {
                                            if (pe2.Y(zm3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                zm3Var.S4(arrayList, yv7.v1, true, false, null);
                                            } else {
                                                i = ((e) zm3Var).currentAccount;
                                                if (fna.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    zm3Var.S2 = (yxbVar.unread_count > 0 || yxbVar.unread_mark) ? 1 : 0;
                                                    zm3Var.S4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) zm3Var).currentAccount;
                                                    if (fna.m(i2) != 3) {
                                                        i3 = ((e) zm3Var).currentAccount;
                                                        if (fna.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            zm3Var.T2 = !zm3Var.P3(yxbVar) ? 1 : 0;
                                                            zm3Var.S4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) zm3Var).currentAccount;
                                                            if (fna.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                zm3Var.S4(arrayList4, yv7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (zm3Var.getMessagesController().t2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) zm3Var).currentAccount;
                                                        zm3Var.U2 = !gj7.w1(i5).t2(dialogId, 0L, null) ? 1 : 0;
                                                        zm3Var.V2 = zm3Var.U2 > 0 ? 0 : 1;
                                                        zm3Var.S4(arrayList5, yv7.o1, true, false, null);
                                                    } else {
                                                        xx7.n(b6f.w0).T(dialogId, 3, 0L);
                                                        if (u41.a(zm3Var)) {
                                                            u41.z(zm3Var, 3, 0, null).j();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (ym3Var.s == 0 && ((action == 1 || action == 3) && ym3Var.w == 2 && zm3Var.F3() && ((tb6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    xi3 u3 = zm3.u3(ym3Var);
                    if (u3 != null) {
                        int M = (int) (nm.M(fna.l1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = u3.getMeasuredHeight() + (u3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - zm3Var.i3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            zm3Var.j2 = true;
                            C0(0, measuredHeight, h63.h);
                            i6 = 2;
                            ym3Var.w = (byte) 2;
                        } else {
                            if (ym3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    zm3Var.j2 = true;
                                    C0(0, u3.getTop() - paddingTop, h63.h);
                                }
                                if (!zm3Var.k3) {
                                    zm3Var.k3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    fl3 fl3Var = ym3Var.n;
                                    if (fl3Var != null) {
                                        fl3Var.a(true);
                                    }
                                }
                                u3.i0();
                                ym3Var.w = (byte) 1;
                                if (nm.E1()) {
                                    nm.k2(ki6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new ht1(this, (byte) 21));
                            ofFloat.setDuration(Math.max(100L, (long) emb.x(getViewOffset(), nm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(h63.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new ch2((Object) this, (byte) 14));
                            ofFloat.start();
                        }
                    }
                }
                return onTouchEvent;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        super.removeView(view);
        view.setTranslationY(0.0f);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // sn0, kf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.p3) {
            return;
        }
        super.requestLayout();
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(of9 of9Var) {
        super.setAdapter(of9Var);
        this.o3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.s3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        zm3.L4 = f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setTranslationY(f);
        }
        if (this.G1 != -1 && (m = getLayoutManager().m(this.G1)) != null) {
            int left = m.getLeft();
            int top = (int) (m.getTop() + f);
            int right = m.getRight();
            int bottom = (int) (m.getBottom() + f);
            Rect rect = this.I1;
            rect.set(left, top, right, bottom);
            this.F1.setBounds(rect);
        }
        invalidate();
    }
}
