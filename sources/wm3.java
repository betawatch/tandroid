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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wm3 extends sn0 implements dgb {
    public static final /* synthetic */ int F3 = 0;
    public float A3;
    public boolean B3;
    public fs6 C3;
    public int D3;
    public final /* synthetic */ an3 E3;
    public boolean n3;
    public boolean o3;
    public boolean p3;
    public final zm3 q3;
    public int r3;
    public float s3;
    public final Paint t3;
    public final RectF u3;
    public sl3 v3;
    public LongSparseArray w3;
    public Paint x3;
    public float y3;
    public float z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm3(an3 an3Var, Context context, zm3 zm3Var) {
        super(context, null);
        this.E3 = an3Var;
        this.o3 = true;
        this.t3 = new Paint();
        this.u3 = new RectF();
        this.z3 = 1.0f;
        this.q3 = zm3Var;
        this.l3 = nm.M(200.0f);
    }

    @Override // ch9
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
    public final void K1(sl3 sl3Var, float f, boolean z) {
        an3 an3Var;
        ViewGroup viewGroup = sl3Var == null ? this.v3 : this;
        if (viewGroup == null) {
            this.v3 = sl3Var;
            return;
        }
        boolean z2 = false;
        yi3 yi3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        yi3 yi3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            an3Var = this.E3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof yi3) {
                yi3 yi3Var3 = (yi3) childAt;
                if (yi3Var3.getDialogId() == an3Var.K3.getCurrentFragmetDialogId()) {
                    yi3Var = yi3Var3;
                }
                if (childAt.getTop() >= 0 && yi3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = yi3Var3.getTop();
                    yi3Var2 = yi3Var3;
                }
            }
            i++;
        }
        if (yi3Var != null) {
            if (nm.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        yi3Var = yi3Var2;
        this.v3 = sl3Var;
        if (yi3Var != null) {
            if (sl3Var != null) {
                sl3Var.setPadding(getPaddingLeft(), this.j3, getPaddingLeft(), getPaddingBottom());
                int G = ((ln3) sl3Var.getAdapter()).G(yi3Var.getDialogId());
                int top = (int) ((yi3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    zm3 zm3Var = this.q3;
                    if (zm3Var.s == 0 && zm3Var.w == 2 && an3Var.F3()) {
                        z2 = true;
                    }
                    int M = nm.M(apa.l1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((xb6) sl3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((ln3) getAdapter()).G(yi3Var.getDialogId());
            int top2 = yi3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) an3Var.R;
            }
            if (G2 >= 0) {
                ((xb6) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void L1(boolean z, yi3 yi3Var) {
        apa.m1 = !apa.m1;
        SharedPreferences.Editor edit = mk7.g1().edit();
        edit.putBoolean("archiveHidden", apa.m1);
        edit.apply();
        an3 an3Var = this.E3;
        UndoView D3 = an3Var.D3();
        if (!apa.m1) {
            D3.l(0L, 7, null, null);
            M1();
            if (!z || yi3Var == null) {
                return;
            }
            yi3Var.b0();
            yi3Var.invalidate();
            return;
        }
        if (yi3Var != null) {
            an3Var.j2 = true;
            an3Var.g1 = true;
            int top = (yi3Var.getTop() - getPaddingTop()) + yi3Var.getMeasuredHeight();
            if (an3Var.O && !an3Var.I0.g()) {
                an3Var.V = true;
                top += nm.M(81.0f);
            }
            C0(0, top, i63.g);
            if (z) {
                an3Var.i1 = true;
            } else {
                M1();
            }
        }
        D3.l(0L, 6, null, null);
    }

    @Override // ch9
    public final boolean M0(View view) {
        return !(view instanceof bm5) || view.isClickable();
    }

    public final void M1() {
        byte b = apa.m1 ? (byte) 2 : (byte) 0;
        zm3 zm3Var = this.q3;
        zm3Var.w = b;
        gl3 gl3Var = zm3Var.n;
        if (gl3Var != null) {
            gl3Var.X = b != 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(an3.L4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // dgb
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.E3.R);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // sn0, ch9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        g58 g58Var;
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
        yi3 yi3Var;
        yi3 yi3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        yi3 yi3Var3;
        float f7;
        float f8;
        int U;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.s3;
        ule uleVar = this.r2;
        Paint paint4 = this.t3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, nm.Y1(this.s3, getMeasuredWidth(), nm.M(iw9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(yle.u0(yle.m9, uleVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.s3));
            canvas2.drawRect(0.0f, 0.0f, nm.M(iw9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = yle.h0.getAlpha();
            yle.h0.setAlpha((int) (this.s3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(nm.M(iw9.getRightPaddingSize()), 0.0f, nm.M(iw9.getRightPaddingSize()) - 1, getMeasuredHeight(), yle.h0);
            yle.h0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.v3 != null) {
            if (this.w3 == null) {
                this.w3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.v3.getChildCount(); i8++) {
                View childAt = this.v3.getChildAt(i8);
                if ((childAt instanceof yi3) && childAt.getBottom() > 0) {
                    this.w3.put(((yi3) childAt).getDialogId(), childAt);
                }
            }
        }
        an3 an3Var = this.E3;
        float f10 = an3Var.I ? 0.0f : an3Var.R;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        yi3 yi3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof yi3) {
                yi3Var = (yi3) childAt2;
                yi3Var.setRightFragmentOpenedProgress(this.s3);
                if (nm.S1()) {
                    yi3Var.setDialogSelected(yi3Var.getDialogId() == an3Var.u2.a);
                }
                LongSparseArray longSparseArray2 = this.w3;
                if (longSparseArray2 == null || this.v3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(yi3Var.getDialogId());
                    f7 = f12;
                    this.w3.delete(yi3Var.getDialogId());
                    if (view3 != null) {
                        this.v3.getClass();
                        int V = RecyclerView.V(view3);
                        if (V > i9) {
                            i9 = V;
                        }
                        if (V < i10) {
                            i10 = V;
                        }
                        yi3Var.F0 = ((getPaddingTop() + (view3.getTop() - this.v3.getPaddingTop())) - yi3Var.getTop()) * this.s3;
                        f8 = ((float) yi3Var.getTop()) + yi3Var.F0 < f7 ? (yi3Var.getTop() + yi3Var.F0) - f10 : f7;
                        view = childAt2;
                        float Y1 = nm.Y1(this.s3, yi3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + yi3Var.getTop() + yi3Var.F0;
                        if (Y1 > f13) {
                            f13 = Y1 - f10;
                        }
                        if (this.n3 && yi3Var.j0(0, true) && (U = RecyclerView.U(yi3Var)) >= 0) {
                            getAdapter().g(U);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (yi3Var.getDialogId() != an3Var.K3.getCurrentFragmetDialogId()) {
                            yi3Var2 = yi3Var;
                        } else {
                            yi3Var2 = yi3Var;
                            yi3Var = yi3Var4;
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
                if (yi3Var.getDialogId() != an3Var.K3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                yi3Var = yi3Var4;
                yi3Var2 = null;
            }
            if (this.v3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (yi3Var2 != null) {
                    yi3Var2.h = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    yi3Var3 = yi3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    yi3Var3 = yi3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.s3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (yi3Var3 != null && yi3Var3 != yi3Var) {
                    yi3Var3.F0 = 0.0f;
                    yi3Var3.h = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            yi3Var4 = yi3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (yi3Var4 != null) {
            ImageReceiver imageReceiver = yi3Var4.c2;
            canvas2.save();
            this.y3 = yi3Var4.getY() + yi3Var4.F0 + imageReceiver.P0;
            yi3Var4.F0 = 0.0f;
            yi3Var4.h = 0.0f;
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
            float interpolation = i63.f.getInterpolation(this.z3);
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
                        paint3.setColor(yle.u0(yle.xi, uleVar));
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
            paint3.setColor(yle.u0(yle.xi, uleVar));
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
                if (view5 instanceof yi3) {
                    this.v3.getClass();
                    int V3 = RecyclerView.V(view5);
                    yi3 yi3Var5 = (yi3) view5;
                    yi3Var5.m0 = false;
                    yi3Var5.w();
                    yi3Var5.m0 = true;
                    yi3Var5.setRightFragmentOpenedProgress(this.s3);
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
            paint.setColor(yle.u0(yle.X5, uleVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof yi3) && ((yi3) childAt3).n) || ((childAt3 instanceof kn3) && ((kn3) childAt3).a)) {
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
        yi3 yi3Var6 = an3Var.b1;
        if (yi3Var6 != null && (g58Var = an3Var.a1) != null) {
            g58Var.a(canvas2, (an3Var.b1.getMeasuredHeight() / 2) + yi3Var6.getTop());
        }
        fs6 fs6Var = this.C3;
        if (fs6Var == null) {
            i = ((e) an3Var).currentAccount;
            fs6[] fs6VarArr = fs6.n;
            if (fs6VarArr[i] == null) {
                fs6VarArr[i] = new fs6(i, (byte) 2);
            }
            fs6Var = fs6VarArr[i];
            this.C3 = fs6Var;
        }
        fs6Var.d(this);
    }

    @Override // ch9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.E3.R) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // sn0, ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof yi3) && ((yi3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return an3.L4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        zm3 zm3Var = this.q3;
        if (zm3Var.n != null && an3.L4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            zm3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.Z1) {
            return false;
        }
        an3 an3Var = this.E3;
        if (an3Var.g1 || this.q3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) an3Var).actionBar;
            an3Var.h1 = !aVar.D();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.r3 = getPaddingTop();
        this.E3.D3 = 0.0f;
        this.q3.getClass();
    }

    @Override // sn0, ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        zm3[] zm3VarArr;
        AnimatorSet animatorSet;
        zm3 zm3Var = this.q3;
        int K0 = zm3Var.c.K0();
        an3 an3Var = this.E3;
        if (K0 != -1 && zm3Var.e.H == 0 && zm3Var.c.y < 0 && zm3Var.a.getScrollState() != 1) {
            ci9 N = zm3Var.a.N(K0);
            if (N == null) {
                N = zm3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (zm3Var.s == 0 && an3Var.F3() && zm3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.p3 = true;
                zm3Var.c.g1(K0, (int) ((top - this.r3) + an3Var.D3 + 0.0f));
                this.p3 = false;
            }
        } else if (K0 == -1 && this.o3) {
            zm3Var.c.g1((zm3Var.s == 0 && an3Var.F3()) ? 1 : 0, (int) an3Var.R);
        }
        this.p3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) an3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? nm.m : 0);
        if (an3Var.O && !an3Var.S) {
            i3 += nm.M(81.0f);
        }
        if (!an3Var.S) {
            i3 += nm.M(48.0f);
        }
        this.D3 = 0;
        float w3 = an3Var.w3(false);
        dn3 dn3Var = an3Var.O1;
        float f = dn3Var != null ? dn3Var.getMetadata().c.a : 0.0f;
        float M = nm.M(50.0f);
        om3 om3Var = an3Var.D0;
        int unreadOnlyBannerHeight = (int) ((M + (om3Var != null ? om3Var.getUnreadOnlyBannerHeight() : 0.0f)) * w3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.D3 += unreadOnlyBannerHeight;
        dn3 dn3Var2 = an3Var.O1;
        if (dn3Var2 != null) {
            int c = (int) dn3Var2.c(nm.V1(nm.M(14.0f), nm.M(7.0f), w3));
            i4 += c;
            this.D3 += c;
        }
        int M2 = i4 - nm.M(Math.max(w3, f) * 5.0f);
        this.D3 -= nm.M(Math.max(w3, f) * 5.0f);
        int M22 = an3Var.M2();
        if (M2 != this.j3 || M22 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, M22);
            boolean z = an3Var.O;
            lp4 lp4Var = zm3Var.x;
            if (z) {
                lp4Var.setPaddingTop(M2 - nm.M(81.0f));
            } else {
                lp4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof kn3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.p3 = false;
        if (this.o3 && an3Var.getMessagesController().W1) {
            if (zm3Var.s == 0 && an3Var.F3()) {
                this.p3 = true;
                ((xb6) getLayoutManager()).g1(1, (int) an3Var.R);
                this.p3 = false;
            }
            this.o3 = false;
        }
        super.onMeasure(i, i2);
        if (an3Var.q2 || M2 == 0 || (zm3VarArr = an3Var.i0) == null || zm3VarArr.length <= 1 || an3Var.r3 || (animatorSet = an3Var.l3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ci9 ci9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.Z1) {
            an3 an3Var = this.E3;
            if (!an3Var.g1 && !an3Var.H) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                zm3 zm3Var = this.q3;
                if (action == 1 || action == 3) {
                    n16 n16Var = zm3Var.e;
                    if (n16Var.H != 0) {
                        ym3 ym3Var = zm3Var.f;
                        if (ym3Var.f) {
                            ym3Var.g = true;
                            if (n16Var.i(null, 4) != 0 && (ci9Var = zm3Var.f.e) != null) {
                                View view = ci9Var.a;
                                if (view instanceof yi3) {
                                    yi3 yi3Var = (yi3) view;
                                    long dialogId = yi3Var.getDialogId();
                                    if (gj3.C(dialogId)) {
                                        L1(false, yi3Var);
                                    } else {
                                        g0c g0cVar = (g0c) an3Var.getMessagesController().W.f(dialogId);
                                        if (g0cVar != null) {
                                            if (qe2.Y(an3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                an3Var.S4(arrayList, ex7.v1, true, false, null);
                                            } else {
                                                i = ((e) an3Var).currentAccount;
                                                if (apa.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    an3Var.S2 = (g0cVar.unread_count > 0 || g0cVar.unread_mark) ? 1 : 0;
                                                    an3Var.S4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) an3Var).currentAccount;
                                                    if (apa.m(i2) != 3) {
                                                        i3 = ((e) an3Var).currentAccount;
                                                        if (apa.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            an3Var.T2 = !an3Var.P3(g0cVar) ? 1 : 0;
                                                            an3Var.S4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) an3Var).currentAccount;
                                                            if (apa.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                an3Var.S4(arrayList4, ex7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (an3Var.getMessagesController().t2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) an3Var).currentAccount;
                                                        an3Var.U2 = !mk7.w1(i5).t2(dialogId, 0L, null) ? 1 : 0;
                                                        an3Var.V2 = an3Var.U2 > 0 ? 0 : 1;
                                                        an3Var.S4(arrayList5, ex7.o1, true, false, null);
                                                    } else {
                                                        dz7.n(t9f.w0).T(dialogId, 3, 0L);
                                                        if (v41.a(an3Var)) {
                                                            v41.z(an3Var, 3, 0, null).j();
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
                if (zm3Var.s == 0 && ((action == 1 || action == 3) && zm3Var.w == 2 && an3Var.F3() && ((xb6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    yi3 u3 = an3.u3(zm3Var);
                    if (u3 != null) {
                        int M = (int) (nm.M(apa.l1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = u3.getMeasuredHeight() + (u3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - an3Var.i3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            an3Var.j2 = true;
                            C0(0, measuredHeight, i63.h);
                            i6 = 2;
                            zm3Var.w = (byte) 2;
                        } else {
                            if (zm3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    an3Var.j2 = true;
                                    C0(0, u3.getTop() - paddingTop, i63.h);
                                }
                                if (!an3Var.k3) {
                                    an3Var.k3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    gl3 gl3Var = zm3Var.n;
                                    if (gl3Var != null) {
                                        gl3Var.a(true);
                                    }
                                }
                                u3.i0();
                                zm3Var.w = (byte) 1;
                                if (nm.E1()) {
                                    nm.k2(fj6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new jt1(this, (byte) 21));
                            ofFloat.setDuration(Math.max(100L, (long) mob.x(getViewOffset(), nm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(i63.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new dh2((Object) this, (byte) 14));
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

    @Override // sn0, ch9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.p3) {
            return;
        }
        super.requestLayout();
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(gh9 gh9Var) {
        super.setAdapter(gh9Var);
        this.o3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.s3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        an3.L4 = f;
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
