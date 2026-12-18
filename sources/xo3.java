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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xo3 extends sn0 implements bob {
    public static final /* synthetic */ int G3 = 0;
    public float A3;
    public float B3;
    public boolean C3;
    public juc D3;
    public int E3;
    public final /* synthetic */ bp3 F3;
    public boolean o3;
    public boolean p3;
    public boolean q3;
    public final ap3 r3;
    public int s3;
    public float t3;
    public final Paint u3;
    public final RectF v3;
    public rn3 w3;
    public LongSparseArray x3;
    public Paint y3;
    public float z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo3(bp3 bp3Var, Context context, ap3 ap3Var) {
        super(context, null);
        this.F3 = bp3Var;
        this.p3 = true;
        this.u3 = new Paint();
        this.v3 = new RectF();
        this.A3 = 1.0f;
        this.r3 = ap3Var;
        this.m3 = cm.M(200.0f);
    }

    @Override // bn9
    public final boolean D1() {
        return true;
    }

    @Override // sn0
    public final int G1() {
        return cm.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I1(rn3 rn3Var, float f, boolean z) {
        bp3 bp3Var;
        ViewGroup viewGroup = rn3Var == null ? this.w3 : this;
        if (viewGroup == null) {
            this.w3 = rn3Var;
            return;
        }
        boolean z2 = false;
        yk3 yk3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        yk3 yk3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            bp3Var = this.F3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof yk3) {
                yk3 yk3Var3 = (yk3) childAt;
                if (yk3Var3.getDialogId() == bp3Var.K3.getCurrentFragmetDialogId()) {
                    yk3Var = yk3Var3;
                }
                if (childAt.getTop() >= 0 && yk3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = yk3Var3.getTop();
                    yk3Var2 = yk3Var3;
                }
            }
            i++;
        }
        if (yk3Var != null) {
            if (cm.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        yk3Var = yk3Var2;
        this.w3 = rn3Var;
        if (yk3Var != null) {
            if (rn3Var != null) {
                rn3Var.setPadding(getPaddingLeft(), this.k3, getPaddingLeft(), getPaddingBottom());
                int G = ((mp3) rn3Var.getAdapter()).G(yk3Var.getDialogId());
                int top = (int) ((yk3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    ap3 ap3Var = this.r3;
                    if (ap3Var.s == 0 && ap3Var.w == 2 && bp3Var.F3()) {
                        z2 = true;
                    }
                    int M = cm.M(hwa.l1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((ug6) rn3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((mp3) getAdapter()).G(yk3Var.getDialogId());
            int top2 = yk3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) bp3Var.R;
            }
            if (G2 >= 0) {
                ((ug6) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void J1(boolean z, yk3 yk3Var) {
        hwa.m1 = !hwa.m1;
        SharedPreferences.Editor edit = ep7.e1().edit();
        edit.putBoolean("archiveHidden", hwa.m1);
        edit.apply();
        bp3 bp3Var = this.F3;
        UndoView D3 = bp3Var.D3();
        if (!hwa.m1) {
            D3.l(0L, 7, null, null);
            K1();
            if (!z || yk3Var == null) {
                return;
            }
            yk3Var.a0();
            yk3Var.invalidate();
            return;
        }
        if (yk3Var != null) {
            bp3Var.j2 = true;
            bp3Var.g1 = true;
            int top = (yk3Var.getTop() - getPaddingTop()) + yk3Var.getMeasuredHeight();
            if (bp3Var.O && !bp3Var.I0.g()) {
                bp3Var.V = true;
                top += cm.M(81.0f);
            }
            C0(0, top, i83.g);
            if (z) {
                bp3Var.i1 = true;
            } else {
                K1();
            }
        }
        D3.l(0L, 6, null, null);
    }

    public final void K1() {
        byte b = hwa.m1 ? (byte) 2 : (byte) 0;
        ap3 ap3Var = this.r3;
        ap3Var.w = b;
        fn3 fn3Var = ap3Var.n;
        if (fn3Var != null) {
            fn3Var.X = b != 0;
        }
    }

    @Override // bn9
    public final boolean L0(View view) {
        return !(view instanceof qq5) || view.isClickable();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(bp3.L4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // bob
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.F3.R);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // sn0, bn9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        v98 v98Var;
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
        yk3 yk3Var;
        yk3 yk3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        yk3 yk3Var3;
        float f7;
        float f8;
        int U;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.t3;
        f6c f6cVar = this.r2;
        Paint paint4 = this.u3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, cm.X1(this.t3, getMeasuredWidth(), cm.M(n2a.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(j6c.u0(j6c.m9, f6cVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.t3));
            canvas2.drawRect(0.0f, 0.0f, cm.M(n2a.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = j6c.h0.getAlpha();
            j6c.h0.setAlpha((int) (this.t3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(cm.M(n2a.getRightPaddingSize()), 0.0f, cm.M(n2a.getRightPaddingSize()) - 1, getMeasuredHeight(), j6c.h0);
            j6c.h0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.w3 != null) {
            if (this.x3 == null) {
                this.x3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.w3.getChildCount(); i8++) {
                View childAt = this.w3.getChildAt(i8);
                if ((childAt instanceof yk3) && childAt.getBottom() > 0) {
                    this.x3.put(((yk3) childAt).getDialogId(), childAt);
                }
            }
        }
        bp3 bp3Var = this.F3;
        float f10 = bp3Var.I ? 0.0f : bp3Var.R;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        yk3 yk3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof yk3) {
                yk3Var = (yk3) childAt2;
                yk3Var.setRightFragmentOpenedProgress(this.t3);
                if (cm.R1()) {
                    yk3Var.setDialogSelected(yk3Var.getDialogId() == bp3Var.u2.a);
                }
                LongSparseArray longSparseArray2 = this.x3;
                if (longSparseArray2 == null || this.w3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(yk3Var.getDialogId());
                    f7 = f12;
                    this.x3.delete(yk3Var.getDialogId());
                    if (view3 != null) {
                        this.w3.getClass();
                        int V = RecyclerView.V(view3);
                        if (V > i9) {
                            i9 = V;
                        }
                        if (V < i10) {
                            i10 = V;
                        }
                        yk3Var.F0 = ((getPaddingTop() + (view3.getTop() - this.w3.getPaddingTop())) - yk3Var.getTop()) * this.t3;
                        f8 = ((float) yk3Var.getTop()) + yk3Var.F0 < f7 ? (yk3Var.getTop() + yk3Var.F0) - f10 : f7;
                        view = childAt2;
                        float X1 = cm.X1(this.t3, yk3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + yk3Var.getTop() + yk3Var.F0;
                        if (X1 > f13) {
                            f13 = X1 - f10;
                        }
                        if (this.o3 && yk3Var.h0(0, true) && (U = RecyclerView.U(yk3Var)) >= 0) {
                            getAdapter().g(U);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (yk3Var.getDialogId() != bp3Var.K3.getCurrentFragmetDialogId()) {
                            yk3Var2 = yk3Var;
                        } else {
                            yk3Var2 = yk3Var;
                            yk3Var = yk3Var4;
                        }
                    } else {
                        view = childAt2;
                    }
                }
                f8 = f7;
                if (this.o3) {
                    getAdapter().g(U);
                }
                i2 = i9;
                i3 = i10;
                f5 = f8;
                if (yk3Var.getDialogId() != bp3Var.K3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                yk3Var = yk3Var4;
                yk3Var2 = null;
            }
            if (this.w3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (yk3Var2 != null) {
                    yk3Var2.h = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    yk3Var3 = yk3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    yk3Var3 = yk3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.t3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (yk3Var3 != null && yk3Var3 != yk3Var) {
                    yk3Var3.F0 = 0.0f;
                    yk3Var3.h = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            yk3Var4 = yk3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (yk3Var4 != null) {
            ImageReceiver imageReceiver = yk3Var4.b2;
            canvas2.save();
            this.z3 = yk3Var4.getY() + yk3Var4.F0 + imageReceiver.P0;
            yk3Var4.F0 = 0.0f;
            yk3Var4.h = 0.0f;
            float f14 = this.A3;
            if (f14 != 1.0f) {
                float f15 = f14 + 0.08f;
                this.A3 = f15;
                f2 = 1.0f;
                this.A3 = Utilities.i(f15, 1.0f, 0.0f);
                invalidate();
            } else {
                f2 = 1.0f;
            }
            float interpolation = i83.f.getInterpolation(this.A3);
            if (interpolation != f2) {
                float f16 = this.B3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.z3) < getMeasuredHeight() * 0.4f) {
                        this.z3 = cm.U1(this.B3, this.z3, interpolation);
                    } else {
                        z = true;
                        if (this.C3 || !(z || this.B3 == -2.1474836E9f)) {
                            f3 = 1.0f;
                            interpolation = this.t3;
                        } else {
                            f3 = 1.0f;
                        }
                        f4 = f3 - interpolation;
                        if (f4 == f3) {
                            this.z3 = -2.1474836E9f;
                        }
                        float f17 = (-cm.M(5.0f)) * f4;
                        RectF rectF = cm.P;
                        rectF.set((-cm.M(4.0f)) + f17, this.z3 - cm.M(1.0f), cm.M(4.0f) + f17, this.z3 + imageReceiver.R0 + cm.M(1.0f));
                        paint3 = this.y3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.y3 = paint3;
                        }
                        paint3.setColor(j6c.u0(j6c.xi, f6cVar));
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), this.y3);
                        canvas2.restore();
                        f = -2.1474836E9f;
                    }
                }
            }
            z = false;
            if (this.C3) {
            }
            f3 = 1.0f;
            interpolation = this.t3;
            f4 = f3 - interpolation;
            if (f4 == f3) {
            }
            float f172 = (-cm.M(5.0f)) * f4;
            RectF rectF2 = cm.P;
            rectF2.set((-cm.M(4.0f)) + f172, this.z3 - cm.M(1.0f), cm.M(4.0f) + f172, this.z3 + imageReceiver.R0 + cm.M(1.0f));
            paint3 = this.y3;
            if (paint3 == null) {
            }
            paint3.setColor(j6c.u0(j6c.xi, f6cVar));
            canvas2.drawRoundRect(rectF2, cm.M(4.0f), cm.M(4.0f), this.y3);
            canvas2.restore();
            f = -2.1474836E9f;
        } else {
            f = -2.1474836E9f;
            this.z3 = -2.1474836E9f;
        }
        if (this.x3 != null) {
            float f18 = f;
            for (int i12 = 0; i12 < this.x3.size(); i12++) {
                View view4 = (View) this.x3.valueAt(i12);
                this.w3.getClass();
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
                int size = this.x3.size();
                longSparseArray = this.x3;
                if (i13 >= size) {
                    break;
                }
                View view5 = (View) longSparseArray.valueAt(i13);
                if (view5 instanceof yk3) {
                    this.w3.getClass();
                    int V3 = RecyclerView.V(view5);
                    yk3 yk3Var5 = (yk3) view5;
                    yk3Var5.m0 = false;
                    yk3Var5.x();
                    yk3Var5.m0 = true;
                    yk3Var5.setRightFragmentOpenedProgress(this.t3);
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
        this.o3 = false;
        if (this.w3 != null) {
            invalidate();
        }
        if (this.w3 == null) {
            super.dispatchDraw(canvas);
        }
        if (getItemAnimator() != null && getItemAnimator().k()) {
            paint.setColor(j6c.u0(j6c.X5, f6cVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof yk3) && ((yk3) childAt3).n) || ((childAt3 instanceof lp3) && ((lp3) childAt3).a)) {
                    if (childAt3.getAlpha() != 1.0f) {
                        float x = childAt3.getX();
                        float y = childAt3.getY();
                        float x2 = childAt3.getX() + childAt3.getMeasuredWidth();
                        float y2 = childAt3.getY() + childAt3.getMeasuredHeight();
                        RectF rectF3 = this.v3;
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
        yk3 yk3Var6 = bp3Var.b1;
        if (yk3Var6 != null && (v98Var = bp3Var.a1) != null) {
            v98Var.a(canvas2, (bp3Var.b1.getMeasuredHeight() / 2) + yk3Var6.getTop());
        }
        juc jucVar = this.D3;
        if (jucVar == null) {
            i = ((e) bp3Var).currentAccount;
            juc[] jucVarArr = juc.f;
            if (jucVarArr[i] == null) {
                jucVarArr[i] = new juc(i);
            }
            jucVar = jucVarArr[i];
            this.D3 = jucVar;
        }
        jucVar.a(this);
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.F3.R) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // sn0, bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof yk3) && ((yk3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return bp3.L4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        ap3 ap3Var = this.r3;
        if (ap3Var.n != null && bp3.L4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            ap3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.Z1) {
            return false;
        }
        bp3 bp3Var = this.F3;
        if (bp3Var.g1 || this.r3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) bp3Var).actionBar;
            bp3Var.h1 = !aVar.B();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.s3 = getPaddingTop();
        this.F3.D3 = 0.0f;
        this.r3.getClass();
    }

    @Override // sn0, bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        ap3[] ap3VarArr;
        AnimatorSet animatorSet;
        ap3 ap3Var = this.r3;
        int K0 = ap3Var.c.K0();
        bp3 bp3Var = this.F3;
        if (K0 != -1 && ap3Var.e.H == 0 && ap3Var.c.y < 0 && ap3Var.a.getScrollState() != 1) {
            co9 N = ap3Var.a.N(K0);
            if (N == null) {
                N = ap3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (ap3Var.s == 0 && bp3Var.F3() && ap3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.q3 = true;
                ap3Var.c.g1(K0, (int) ((top - this.s3) + bp3Var.D3 + 0.0f));
                this.q3 = false;
            }
        } else if (K0 == -1 && this.p3) {
            ap3Var.c.g1((ap3Var.s == 0 && bp3Var.F3()) ? 1 : 0, (int) bp3Var.R);
        }
        this.q3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) bp3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? cm.m : 0);
        if (bp3Var.O && !bp3Var.S) {
            i3 += cm.M(81.0f);
        }
        if (!bp3Var.S) {
            i3 += cm.M(48.0f);
        }
        this.E3 = 0;
        float w3 = bp3Var.w3(false);
        ep3 ep3Var = bp3Var.O1;
        float f = ep3Var != null ? ep3Var.getMetadata().c.a : 0.0f;
        float M = cm.M(50.0f);
        po3 po3Var = bp3Var.D0;
        int unreadOnlyBannerHeight = (int) ((M + (po3Var != null ? po3Var.getUnreadOnlyBannerHeight() : 0.0f)) * w3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.E3 += unreadOnlyBannerHeight;
        ep3 ep3Var2 = bp3Var.O1;
        if (ep3Var2 != null) {
            int c = (int) ep3Var2.c(cm.U1(cm.M(14.0f), cm.M(7.0f), w3));
            i4 += c;
            this.E3 += c;
        }
        int M2 = i4 - cm.M(Math.max(w3, f) * 5.0f);
        this.E3 -= cm.M(Math.max(w3, f) * 5.0f);
        int M22 = bp3Var.M2();
        if (M2 != this.k3 || M22 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, M22);
            boolean z = bp3Var.O;
            js4 js4Var = ap3Var.x;
            if (z) {
                js4Var.setPaddingTop(M2 - cm.M(81.0f));
            } else {
                js4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof lp3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.q3 = false;
        if (this.p3 && bp3Var.getMessagesController().W1) {
            if (ap3Var.s == 0 && bp3Var.F3()) {
                this.q3 = true;
                ((ug6) getLayoutManager()).g1(1, (int) bp3Var.R);
                this.q3 = false;
            }
            this.p3 = false;
        }
        super.onMeasure(i, i2);
        if (bp3Var.q2 || M2 == 0 || (ap3VarArr = bp3Var.i0) == null || ap3VarArr.length <= 1 || bp3Var.r3 || (animatorSet = bp3Var.l3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        co9 co9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.Z1) {
            bp3 bp3Var = this.F3;
            if (!bp3Var.g1 && !bp3Var.H) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                ap3 ap3Var = this.r3;
                if (action == 1 || action == 3) {
                    e66 e66Var = ap3Var.e;
                    if (e66Var.H != 0) {
                        zo3 zo3Var = ap3Var.f;
                        if (zo3Var.f) {
                            zo3Var.g = true;
                            if (e66Var.i(null, 4) != 0 && (co9Var = ap3Var.f.e) != null) {
                                View view = co9Var.a;
                                if (view instanceof yk3) {
                                    yk3 yk3Var = (yk3) view;
                                    long dialogId = yk3Var.getDialogId();
                                    if (gl3.C(dialogId)) {
                                        J1(false, yk3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) bp3Var.getMessagesController().W.f(dialogId);
                                        if (dialog != null) {
                                            if (dg2.Y(bp3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                bp3Var.S4(arrayList, v18.v1, true, false, null);
                                            } else {
                                                i = ((e) bp3Var).currentAccount;
                                                if (hwa.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    bp3Var.S2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                                                    bp3Var.S4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) bp3Var).currentAccount;
                                                    if (hwa.m(i2) != 3) {
                                                        i3 = ((e) bp3Var).currentAccount;
                                                        if (hwa.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            bp3Var.T2 = !bp3Var.P3(dialog) ? 1 : 0;
                                                            bp3Var.S4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) bp3Var).currentAccount;
                                                            if (hwa.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                bp3Var.S4(arrayList4, v18.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (bp3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) bp3Var).currentAccount;
                                                        bp3Var.U2 = !ep7.s1(i5).p2(dialogId, 0L, null) ? 1 : 0;
                                                        bp3Var.V2 = bp3Var.U2 > 0 ? 0 : 1;
                                                        bp3Var.S4(arrayList5, v18.o1, true, false, null);
                                                    } else {
                                                        t38.n(ztc.w0).T(dialogId, 3, 0L);
                                                        if (d51.a(bp3Var)) {
                                                            d51.z(bp3Var, 3, 0, null).j();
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
                if (ap3Var.s == 0 && ((action == 1 || action == 3) && ap3Var.w == 2 && bp3Var.F3() && ((ug6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    yk3 u3 = bp3.u3(ap3Var);
                    if (u3 != null) {
                        int M = (int) (cm.M(hwa.l1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = u3.getMeasuredHeight() + (u3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - bp3Var.i3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            bp3Var.j2 = true;
                            C0(0, measuredHeight, i83.h);
                            i6 = 2;
                            ap3Var.w = (byte) 2;
                        } else {
                            if (ap3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    bp3Var.j2 = true;
                                    C0(0, u3.getTop() - paddingTop, i83.h);
                                }
                                if (!bp3Var.k3) {
                                    bp3Var.k3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    fn3 fn3Var = ap3Var.n;
                                    if (fn3Var != null) {
                                        fn3Var.a(true);
                                    }
                                }
                                u3.g0();
                                ap3Var.w = (byte) 1;
                                if (cm.D1()) {
                                    cm.j2(on6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new h12(this, (byte) 20));
                            ofFloat.setDuration(Math.max(100L, (long) cyb.x(getViewOffset(), cm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(i83.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new bk2(this, (byte) 13));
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

    @Override // sn0, bn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.q3) {
            return;
        }
        super.requestLayout();
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(gn9 gn9Var) {
        super.setAdapter(gn9Var);
        this.p3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.t3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        bp3.L4 = f;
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
