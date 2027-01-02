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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zj3 extends jn0 implements u3b {
    public static final /* synthetic */ int F3 = 0;
    public float A3;
    public boolean B3;
    public hm6 C3;
    public int D3;
    public final /* synthetic */ dk3 E3;
    public boolean n3;
    public boolean o3;
    public boolean p3;
    public final ck3 q3;
    public int r3;
    public float s3;
    public final Paint t3;
    public final RectF u3;
    public yi3 v3;
    public LongSparseArray w3;
    public Paint x3;
    public float y3;
    public float z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj3(dk3 dk3Var, Context context, ck3 ck3Var) {
        super(context, null);
        this.E3 = dk3Var;
        this.o3 = true;
        this.t3 = new Paint();
        this.u3 = new RectF();
        this.z3 = 1.0f;
        this.q3 = ck3Var;
        this.l3 = pm.M(200.0f);
    }

    @Override // a89
    public final boolean E1() {
        return true;
    }

    @Override // jn0
    public final int I1() {
        return pm.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K1(yi3 yi3Var, float f, boolean z) {
        dk3 dk3Var;
        ViewGroup viewGroup = yi3Var == null ? this.v3 : this;
        if (viewGroup == null) {
            this.v3 = yi3Var;
            return;
        }
        boolean z2 = false;
        fg3 fg3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        fg3 fg3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            dk3Var = this.E3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof fg3) {
                fg3 fg3Var3 = (fg3) childAt;
                if (fg3Var3.getDialogId() == dk3Var.K3.getCurrentFragmetDialogId()) {
                    fg3Var = fg3Var3;
                }
                if (childAt.getTop() >= 0 && fg3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = fg3Var3.getTop();
                    fg3Var2 = fg3Var3;
                }
            }
            i++;
        }
        if (fg3Var != null) {
            if (pm.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        fg3Var = fg3Var2;
        this.v3 = yi3Var;
        if (fg3Var != null) {
            if (yi3Var != null) {
                yi3Var.setPadding(getPaddingLeft(), this.j3, getPaddingLeft(), getPaddingBottom());
                int G = ((ok3) yi3Var.getAdapter()).G(fg3Var.getDialogId());
                int top = (int) ((fg3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    ck3 ck3Var = this.q3;
                    if (ck3Var.s == 0 && ck3Var.w == 2 && dk3Var.F3()) {
                        z2 = true;
                    }
                    int M = pm.M(yda.l1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((h66) yi3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((ok3) getAdapter()).G(fg3Var.getDialogId());
            int top2 = fg3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) dk3Var.R;
            }
            if (G2 >= 0) {
                ((h66) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void L1(boolean z, fg3 fg3Var) {
        yda.m1 = !yda.m1;
        SharedPreferences.Editor edit = rd7.g1().edit();
        edit.putBoolean("archiveHidden", yda.m1);
        edit.apply();
        dk3 dk3Var = this.E3;
        UndoView D3 = dk3Var.D3();
        if (!yda.m1) {
            D3.l(0L, 7, null, null);
            M1();
            if (!z || fg3Var == null) {
                return;
            }
            fg3Var.X();
            fg3Var.invalidate();
            return;
        }
        if (fg3Var != null) {
            dk3Var.j2 = true;
            dk3Var.g1 = true;
            int top = (fg3Var.getTop() - getPaddingTop()) + fg3Var.getMeasuredHeight();
            if (dk3Var.O && !dk3Var.I0.g()) {
                dk3Var.V = true;
                top += pm.M(81.0f);
            }
            C0(0, top, q33.g);
            if (z) {
                dk3Var.i1 = true;
            } else {
                M1();
            }
        }
        D3.l(0L, 6, null, null);
    }

    @Override // a89
    public final boolean M0(View view) {
        return !(view instanceof bh5) || view.isClickable();
    }

    public final void M1() {
        byte b = yda.m1 ? (byte) 2 : (byte) 0;
        ck3 ck3Var = this.q3;
        ck3Var.w = b;
        mi3 mi3Var = ck3Var.n;
        if (mi3Var != null) {
            mi3Var.X = b != 0;
        }
    }

    @Override // u3b
    public final void a(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.E3.R);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(dk3.L4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // jn0, a89, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        gy7 gy7Var;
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
        fg3 fg3Var;
        fg3 fg3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        fg3 fg3Var3;
        float f7;
        float f8;
        int U;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.s3;
        ave aveVar = this.r2;
        Paint paint4 = this.t3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, pm.Y1(this.s3, getMeasuredWidth(), pm.M(cm9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(eve.u0(eve.m9, aveVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.s3));
            canvas2.drawRect(0.0f, 0.0f, pm.M(cm9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = eve.h0.getAlpha();
            eve.h0.setAlpha((int) (this.s3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(pm.M(cm9.getRightPaddingSize()), 0.0f, pm.M(cm9.getRightPaddingSize()) - 1, getMeasuredHeight(), eve.h0);
            eve.h0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.v3 != null) {
            if (this.w3 == null) {
                this.w3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.v3.getChildCount(); i8++) {
                View childAt = this.v3.getChildAt(i8);
                if ((childAt instanceof fg3) && childAt.getBottom() > 0) {
                    this.w3.put(((fg3) childAt).getDialogId(), childAt);
                }
            }
        }
        dk3 dk3Var = this.E3;
        float f10 = dk3Var.I ? 0.0f : dk3Var.R;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        fg3 fg3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof fg3) {
                fg3Var = (fg3) childAt2;
                fg3Var.setRightFragmentOpenedProgress(this.s3);
                if (pm.S1()) {
                    fg3Var.setDialogSelected(fg3Var.getDialogId() == dk3Var.u2.a);
                }
                LongSparseArray longSparseArray2 = this.w3;
                if (longSparseArray2 == null || this.v3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(fg3Var.getDialogId());
                    f7 = f12;
                    this.w3.delete(fg3Var.getDialogId());
                    if (view3 != null) {
                        this.v3.getClass();
                        int V = RecyclerView.V(view3);
                        if (V > i9) {
                            i9 = V;
                        }
                        if (V < i10) {
                            i10 = V;
                        }
                        fg3Var.F0 = ((getPaddingTop() + (view3.getTop() - this.v3.getPaddingTop())) - fg3Var.getTop()) * this.s3;
                        f8 = ((float) fg3Var.getTop()) + fg3Var.F0 < f7 ? (fg3Var.getTop() + fg3Var.F0) - f10 : f7;
                        view = childAt2;
                        float Y1 = pm.Y1(this.s3, fg3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + fg3Var.getTop() + fg3Var.F0;
                        if (Y1 > f13) {
                            f13 = Y1 - f10;
                        }
                        if (this.n3 && fg3Var.h0(0, true) && (U = RecyclerView.U(fg3Var)) >= 0) {
                            getAdapter().g(U);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (fg3Var.getDialogId() != dk3Var.K3.getCurrentFragmetDialogId()) {
                            fg3Var2 = fg3Var;
                        } else {
                            fg3Var2 = fg3Var;
                            fg3Var = fg3Var4;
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
                if (fg3Var.getDialogId() != dk3Var.K3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                fg3Var = fg3Var4;
                fg3Var2 = null;
            }
            if (this.v3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (fg3Var2 != null) {
                    fg3Var2.h = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    fg3Var3 = fg3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    fg3Var3 = fg3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.s3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (fg3Var3 != null && fg3Var3 != fg3Var) {
                    fg3Var3.F0 = 0.0f;
                    fg3Var3.h = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            fg3Var4 = fg3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (fg3Var4 != null) {
            ImageReceiver imageReceiver = fg3Var4.c2;
            canvas2.save();
            this.y3 = fg3Var4.getY() + fg3Var4.F0 + imageReceiver.P0;
            fg3Var4.F0 = 0.0f;
            fg3Var4.h = 0.0f;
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
            float interpolation = q33.f.getInterpolation(this.z3);
            if (interpolation != f2) {
                float f16 = this.A3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.y3) < getMeasuredHeight() * 0.4f) {
                        this.y3 = pm.V1(this.A3, this.y3, interpolation);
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
                        float f17 = (-pm.M(5.0f)) * f4;
                        RectF rectF = pm.P;
                        rectF.set((-pm.M(4.0f)) + f17, this.y3 - pm.M(1.0f), pm.M(4.0f) + f17, this.y3 + imageReceiver.R0 + pm.M(1.0f));
                        paint3 = this.x3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.x3 = paint3;
                        }
                        paint3.setColor(eve.u0(eve.xi, aveVar));
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), this.x3);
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
            float f172 = (-pm.M(5.0f)) * f4;
            RectF rectF2 = pm.P;
            rectF2.set((-pm.M(4.0f)) + f172, this.y3 - pm.M(1.0f), pm.M(4.0f) + f172, this.y3 + imageReceiver.R0 + pm.M(1.0f));
            paint3 = this.x3;
            if (paint3 == null) {
            }
            paint3.setColor(eve.u0(eve.xi, aveVar));
            canvas2.drawRoundRect(rectF2, pm.M(4.0f), pm.M(4.0f), this.x3);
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
                if (view5 instanceof fg3) {
                    this.v3.getClass();
                    int V3 = RecyclerView.V(view5);
                    fg3 fg3Var5 = (fg3) view5;
                    fg3Var5.m0 = false;
                    fg3Var5.v();
                    fg3Var5.m0 = true;
                    fg3Var5.setRightFragmentOpenedProgress(this.s3);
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
            paint.setColor(eve.u0(eve.X5, aveVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof fg3) && ((fg3) childAt3).n) || ((childAt3 instanceof nk3) && ((nk3) childAt3).a)) {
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
        fg3 fg3Var6 = dk3Var.b1;
        if (fg3Var6 != null && (gy7Var = dk3Var.a1) != null) {
            gy7Var.a(canvas2, (dk3Var.b1.getMeasuredHeight() / 2) + fg3Var6.getTop());
        }
        hm6 hm6Var = this.C3;
        if (hm6Var == null) {
            i = ((e) dk3Var).currentAccount;
            hm6[] hm6VarArr = hm6.n;
            if (hm6VarArr[i] == null) {
                hm6VarArr[i] = new hm6(i, (byte) 2);
            }
            hm6Var = hm6VarArr[i];
            this.C3 = hm6Var;
        }
        hm6Var.f(this);
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.E3.R) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // jn0, a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof fg3) && ((fg3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return dk3.L4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        ck3 ck3Var = this.q3;
        if (ck3Var.n != null && dk3.L4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            ck3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.Z1) {
            return false;
        }
        dk3 dk3Var = this.E3;
        if (dk3Var.g1 || this.q3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) dk3Var).actionBar;
            dk3Var.h1 = !aVar.D();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.r3 = getPaddingTop();
        this.E3.D3 = 0.0f;
        this.q3.getClass();
    }

    @Override // jn0, a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        ck3[] ck3VarArr;
        AnimatorSet animatorSet;
        ck3 ck3Var = this.q3;
        int K0 = ck3Var.c.K0();
        dk3 dk3Var = this.E3;
        if (K0 != -1 && ck3Var.e.H == 0 && ck3Var.c.y < 0 && ck3Var.a.getScrollState() != 1) {
            z89 N = ck3Var.a.N(K0);
            if (N == null) {
                N = ck3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (ck3Var.s == 0 && dk3Var.F3() && ck3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.p3 = true;
                ck3Var.c.g1(K0, (int) ((top - this.r3) + dk3Var.D3 + 0.0f));
                this.p3 = false;
            }
        } else if (K0 == -1 && this.o3) {
            ck3Var.c.g1((ck3Var.s == 0 && dk3Var.F3()) ? 1 : 0, (int) dk3Var.R);
        }
        this.p3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) dk3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? pm.m : 0);
        if (dk3Var.O && !dk3Var.S) {
            i3 += pm.M(81.0f);
        }
        if (!dk3Var.S) {
            i3 += pm.M(48.0f);
        }
        this.D3 = 0;
        float w3 = dk3Var.w3(false);
        gk3 gk3Var = dk3Var.O1;
        float f = gk3Var != null ? gk3Var.getMetadata().c.a : 0.0f;
        float M = pm.M(50.0f);
        sj3 sj3Var = dk3Var.D0;
        int unreadOnlyBannerHeight = (int) ((M + (sj3Var != null ? sj3Var.getUnreadOnlyBannerHeight() : 0.0f)) * w3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.D3 += unreadOnlyBannerHeight;
        gk3 gk3Var2 = dk3Var.O1;
        if (gk3Var2 != null) {
            int c = (int) gk3Var2.c(pm.V1(pm.M(14.0f), pm.M(7.0f), w3));
            i4 += c;
            this.D3 += c;
        }
        int M2 = i4 - pm.M(Math.max(w3, f) * 5.0f);
        this.D3 -= pm.M(Math.max(w3, f) * 5.0f);
        int M22 = dk3Var.M2();
        if (M2 != this.j3 || M22 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, M22);
            boolean z = dk3Var.O;
            fl4 fl4Var = ck3Var.x;
            if (z) {
                fl4Var.setPaddingTop(M2 - pm.M(81.0f));
            } else {
                fl4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof nk3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.p3 = false;
        if (this.o3 && dk3Var.getMessagesController().W1) {
            if (ck3Var.s == 0 && dk3Var.F3()) {
                this.p3 = true;
                ((h66) getLayoutManager()).g1(1, (int) dk3Var.R);
                this.p3 = false;
            }
            this.o3 = false;
        }
        super.onMeasure(i, i2);
        if (dk3Var.q2 || M2 == 0 || (ck3VarArr = dk3Var.i0) == null || ck3VarArr.length <= 1 || dk3Var.r3 || (animatorSet = dk3Var.l3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        z89 z89Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.Z1) {
            dk3 dk3Var = this.E3;
            if (!dk3Var.g1 && !dk3Var.H) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                ck3 ck3Var = this.q3;
                if (action == 1 || action == 3) {
                    zv5 zv5Var = ck3Var.e;
                    if (zv5Var.H != 0) {
                        bk3 bk3Var = ck3Var.f;
                        if (bk3Var.f) {
                            bk3Var.g = true;
                            if (zv5Var.i(null, 4) != 0 && (z89Var = ck3Var.f.e) != null) {
                                View view = z89Var.a;
                                if (view instanceof fg3) {
                                    fg3 fg3Var = (fg3) view;
                                    long dialogId = fg3Var.getDialogId();
                                    if (pth.C(dialogId)) {
                                        L1(false, fg3Var);
                                    } else {
                                        krb krbVar = (krb) dk3Var.getMessagesController().W.f(dialogId);
                                        if (krbVar != null) {
                                            if (lc2.Y(dk3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                dk3Var.S4(arrayList, jq7.v1, true, false, null);
                                            } else {
                                                i = ((e) dk3Var).currentAccount;
                                                if (yda.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    dk3Var.S2 = (krbVar.unread_count > 0 || krbVar.unread_mark) ? 1 : 0;
                                                    dk3Var.S4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) dk3Var).currentAccount;
                                                    if (yda.m(i2) != 3) {
                                                        i3 = ((e) dk3Var).currentAccount;
                                                        if (yda.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            dk3Var.T2 = !dk3Var.P3(krbVar) ? 1 : 0;
                                                            dk3Var.S4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) dk3Var).currentAccount;
                                                            if (yda.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                dk3Var.S4(arrayList4, jq7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (dk3Var.getMessagesController().t2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) dk3Var).currentAccount;
                                                        dk3Var.U2 = !rd7.w1(i5).t2(dialogId, 0L, null) ? 1 : 0;
                                                        dk3Var.V2 = dk3Var.U2 > 0 ? 0 : 1;
                                                        dk3Var.S4(arrayList5, jq7.o1, true, false, null);
                                                    } else {
                                                        is7.o(yhf.w0).Y(dialogId, 3, 0L);
                                                        if (d41.a(dk3Var)) {
                                                            d41.z(dk3Var, 3, 0, null).j();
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
                if (ck3Var.s == 0 && ((action == 1 || action == 3) && ck3Var.w == 2 && dk3Var.F3() && ((h66) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    fg3 u3 = dk3.u3(ck3Var);
                    if (u3 != null) {
                        int M = (int) (pm.M(yda.l1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = u3.getMeasuredHeight() + (u3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - dk3Var.i3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            dk3Var.j2 = true;
                            C0(0, measuredHeight, q33.h);
                            i6 = 2;
                            ck3Var.w = (byte) 2;
                        } else {
                            if (ck3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    dk3Var.j2 = true;
                                    C0(0, u3.getTop() - paddingTop, q33.h);
                                }
                                if (!dk3Var.k3) {
                                    dk3Var.k3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    mi3 mi3Var = ck3Var.n;
                                    if (mi3Var != null) {
                                        mi3Var.a(true);
                                    }
                                }
                                u3.g0();
                                ck3Var.w = (byte) 1;
                                if (pm.E1()) {
                                    pm.k2(md6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new ds1(this, (byte) 21));
                            ofFloat.setDuration(Math.max(100L, (long) dja.w(getViewOffset(), pm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(q33.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new ve2((Object) this, (byte) 14));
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

    @Override // jn0, a89, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.p3) {
            return;
        }
        super.requestLayout();
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(d89 d89Var) {
        super.setAdapter(d89Var);
        this.o3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.s3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        dk3.L4 = f;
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
