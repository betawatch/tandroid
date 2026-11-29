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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xk3 extends sm0 implements g9b {
    public static final /* synthetic */ int C3 = 0;
    public int A3;
    public final /* synthetic */ bl3 B3;
    public boolean k3;
    public boolean l3;
    public boolean m3;
    public final al3 n3;
    public int o3;
    public float p3;
    public final Paint q3;
    public final RectF r3;
    public qj3 s3;
    public LongSparseArray t3;
    public Paint u3;
    public float v3;
    public float w3;
    public float x3;
    public boolean y3;
    public kec z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk3(bl3 bl3Var, Context context, al3 al3Var) {
        super(context, null);
        this.B3 = bl3Var;
        this.l3 = true;
        this.q3 = new Paint();
        this.r3 = new RectF();
        this.w3 = 1.0f;
        this.n3 = al3Var;
        this.i3 = hm.L(200.0f);
    }

    @Override // sm0
    public final int B1() {
        return hm.L(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D1(qj3 qj3Var, float f, boolean z) {
        bl3 bl3Var;
        ViewGroup viewGroup = qj3Var == null ? this.s3 : this;
        if (viewGroup == null) {
            this.s3 = qj3Var;
            return;
        }
        boolean z2 = false;
        xg3 xg3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        xg3 xg3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            bl3Var = this.B3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof xg3) {
                xg3 xg3Var3 = (xg3) childAt;
                if (xg3Var3.getDialogId() == bl3Var.H3.getCurrentFragmetDialogId()) {
                    xg3Var = xg3Var3;
                }
                if (childAt.getTop() >= 0 && xg3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = xg3Var3.getTop();
                    xg3Var2 = xg3Var3;
                }
            }
            i++;
        }
        if (xg3Var != null) {
            if (hm.L(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        xg3Var = xg3Var2;
        this.s3 = qj3Var;
        if (xg3Var != null) {
            if (qj3Var != null) {
                qj3Var.setPadding(getPaddingLeft(), this.g3, getPaddingLeft(), getPaddingBottom());
                int G = ((ml3) qj3Var.getAdapter()).G(xg3Var.getDialogId());
                int top = (int) ((xg3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    al3 al3Var = this.n3;
                    if (al3Var.s == 0 && al3Var.w == 2 && bl3Var.y3()) {
                        z2 = true;
                    }
                    int L = hm.L(rha.l1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * L)) - G;
                    if (z2) {
                        paddingTop += L;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((v66) qj3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((ml3) getAdapter()).G(xg3Var.getDialogId());
            int top2 = xg3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) bl3Var.O;
            }
            if (G2 >= 0) {
                ((v66) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void E1(boolean z, xg3 xg3Var) {
        rha.m1 = !rha.m1;
        SharedPreferences.Editor edit = ye7.f1().edit();
        edit.putBoolean("archiveHidden", rha.m1);
        edit.apply();
        bl3 bl3Var = this.B3;
        UndoView w3 = bl3Var.w3();
        if (!rha.m1) {
            w3.l(0L, 7, null, null);
            F1();
            if (!z || xg3Var == null) {
                return;
            }
            xg3Var.d0();
            xg3Var.invalidate();
            return;
        }
        if (xg3Var != null) {
            bl3Var.g2 = true;
            bl3Var.d1 = true;
            int top = (xg3Var.getTop() - getPaddingTop()) + xg3Var.getMeasuredHeight();
            if (bl3Var.L && !bl3Var.F0.g()) {
                bl3Var.S = true;
                top += hm.L(81.0f);
            }
            y0(0, top, r53.g);
            if (z) {
                bl3Var.f1 = true;
            } else {
                F1();
            }
        }
        w3.l(0L, 6, null, null);
    }

    public final void F1() {
        byte b = rha.m1 ? (byte) 2 : (byte) 0;
        al3 al3Var = this.n3;
        al3Var.w = b;
        ej3 ej3Var = al3Var.n;
        if (ej3Var != null) {
            ej3Var.X = b != 0;
        }
    }

    @Override // u99
    public final boolean H0(View view) {
        return !(view instanceof fh5) || view.isClickable();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(bl3.H4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // g9b
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.B3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // sm0, u99, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        yw7 yw7Var;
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
        xg3 xg3Var;
        xg3 xg3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        xg3 xg3Var3;
        float f7;
        float f8;
        int S;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.p3;
        wqb wqbVar = this.o2;
        Paint paint4 = this.q3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, hm.U1(this.p3, getMeasuredWidth(), hm.L(jp9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(brb.v0(brb.s9, wqbVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.p3));
            canvas2.drawRect(0.0f, 0.0f, hm.L(jp9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = brb.j0.getAlpha();
            brb.j0.setAlpha((int) (this.p3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(hm.L(jp9.getRightPaddingSize()), 0.0f, hm.L(jp9.getRightPaddingSize()) - 1, getMeasuredHeight(), brb.j0);
            brb.j0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.s3 != null) {
            if (this.t3 == null) {
                this.t3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.s3.getChildCount(); i8++) {
                View childAt = this.s3.getChildAt(i8);
                if ((childAt instanceof xg3) && childAt.getBottom() > 0) {
                    this.t3.put(((xg3) childAt).getDialogId(), childAt);
                }
            }
        }
        bl3 bl3Var = this.B3;
        float f10 = bl3Var.F ? 0.0f : bl3Var.O;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        xg3 xg3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof xg3) {
                xg3Var = (xg3) childAt2;
                xg3Var.setRightFragmentOpenedProgress(this.p3);
                if (hm.O1()) {
                    xg3Var.setDialogSelected(xg3Var.getDialogId() == bl3Var.r2.a);
                }
                LongSparseArray longSparseArray2 = this.t3;
                if (longSparseArray2 == null || this.s3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(xg3Var.getDialogId());
                    f7 = f12;
                    this.t3.delete(xg3Var.getDialogId());
                    if (view3 != null) {
                        this.s3.getClass();
                        int T = RecyclerView.T(view3);
                        if (T > i9) {
                            i9 = T;
                        }
                        if (T < i10) {
                            i10 = T;
                        }
                        xg3Var.D0 = ((getPaddingTop() + (view3.getTop() - this.s3.getPaddingTop())) - xg3Var.getTop()) * this.p3;
                        f8 = ((float) xg3Var.getTop()) + xg3Var.D0 < f7 ? (xg3Var.getTop() + xg3Var.D0) - f10 : f7;
                        view = childAt2;
                        float U1 = hm.U1(this.p3, xg3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + xg3Var.getTop() + xg3Var.D0;
                        if (U1 > f13) {
                            f13 = U1 - f10;
                        }
                        if (this.k3 && xg3Var.k0(0, true) && (S = RecyclerView.S(xg3Var)) >= 0) {
                            getAdapter().g(S);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (xg3Var.getDialogId() != bl3Var.H3.getCurrentFragmetDialogId()) {
                            xg3Var2 = xg3Var;
                        } else {
                            xg3Var2 = xg3Var;
                            xg3Var = xg3Var4;
                        }
                    } else {
                        view = childAt2;
                    }
                }
                f8 = f7;
                if (this.k3) {
                    getAdapter().g(S);
                }
                i2 = i9;
                i3 = i10;
                f5 = f8;
                if (xg3Var.getDialogId() != bl3Var.H3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                xg3Var = xg3Var4;
                xg3Var2 = null;
            }
            if (this.s3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (xg3Var2 != null) {
                    xg3Var2.n = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    xg3Var3 = xg3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    xg3Var3 = xg3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.p3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (xg3Var3 != null && xg3Var3 != xg3Var) {
                    xg3Var3.D0 = 0.0f;
                    xg3Var3.n = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            xg3Var4 = xg3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (xg3Var4 != null) {
            ImageReceiver imageReceiver = xg3Var4.Z1;
            canvas2.save();
            this.v3 = xg3Var4.getY() + xg3Var4.D0 + imageReceiver.M0;
            xg3Var4.D0 = 0.0f;
            xg3Var4.n = 0.0f;
            float f14 = this.w3;
            if (f14 != 1.0f) {
                float f15 = f14 + 0.08f;
                this.w3 = f15;
                f2 = 1.0f;
                this.w3 = Utilities.i(f15, 1.0f, 0.0f);
                invalidate();
            } else {
                f2 = 1.0f;
            }
            float interpolation = r53.f.getInterpolation(this.w3);
            if (interpolation != f2) {
                float f16 = this.x3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.v3) < getMeasuredHeight() * 0.4f) {
                        this.v3 = hm.R1(this.x3, this.v3, interpolation);
                    } else {
                        z = true;
                        if (this.y3 || !(z || this.x3 == -2.1474836E9f)) {
                            f3 = 1.0f;
                            interpolation = this.p3;
                        } else {
                            f3 = 1.0f;
                        }
                        f4 = f3 - interpolation;
                        if (f4 == f3) {
                            this.v3 = -2.1474836E9f;
                        }
                        float f17 = (-hm.L(5.0f)) * f4;
                        RectF rectF = hm.P;
                        rectF.set((-hm.L(4.0f)) + f17, this.v3 - hm.L(1.0f), hm.L(4.0f) + f17, this.v3 + imageReceiver.O0 + hm.L(1.0f));
                        paint3 = this.u3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.u3 = paint3;
                        }
                        paint3.setColor(brb.v0(brb.Fi, wqbVar));
                        canvas2.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), this.u3);
                        canvas2.restore();
                        f = -2.1474836E9f;
                    }
                }
            }
            z = false;
            if (this.y3) {
            }
            f3 = 1.0f;
            interpolation = this.p3;
            f4 = f3 - interpolation;
            if (f4 == f3) {
            }
            float f172 = (-hm.L(5.0f)) * f4;
            RectF rectF2 = hm.P;
            rectF2.set((-hm.L(4.0f)) + f172, this.v3 - hm.L(1.0f), hm.L(4.0f) + f172, this.v3 + imageReceiver.O0 + hm.L(1.0f));
            paint3 = this.u3;
            if (paint3 == null) {
            }
            paint3.setColor(brb.v0(brb.Fi, wqbVar));
            canvas2.drawRoundRect(rectF2, hm.L(4.0f), hm.L(4.0f), this.u3);
            canvas2.restore();
            f = -2.1474836E9f;
        } else {
            f = -2.1474836E9f;
            this.v3 = -2.1474836E9f;
        }
        if (this.t3 != null) {
            float f18 = f;
            for (int i12 = 0; i12 < this.t3.size(); i12++) {
                View view4 = (View) this.t3.valueAt(i12);
                this.s3.getClass();
                int T2 = RecyclerView.T(view4);
                if (T2 < i10 && view4.getTop() > f18) {
                    f18 = view4.getTop();
                }
                if (T2 > i9 && view4.getBottom() < f11) {
                    f11 = view4.getBottom();
                }
            }
            int i13 = 0;
            while (true) {
                int size = this.t3.size();
                longSparseArray = this.t3;
                if (i13 >= size) {
                    break;
                }
                View view5 = (View) longSparseArray.valueAt(i13);
                if (view5 instanceof xg3) {
                    this.s3.getClass();
                    int T3 = RecyclerView.T(view5);
                    xg3 xg3Var5 = (xg3) view5;
                    xg3Var5.k0 = false;
                    xg3Var5.z();
                    xg3Var5.k0 = true;
                    xg3Var5.setRightFragmentOpenedProgress(this.p3);
                    int save2 = canvas2.save();
                    if (T3 > i9) {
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
        this.k3 = false;
        if (this.s3 != null) {
            invalidate();
        }
        if (this.s3 == null) {
            super.dispatchDraw(canvas);
        }
        if (getItemAnimator() != null && getItemAnimator().k()) {
            paint.setColor(brb.v0(brb.d6, wqbVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof xg3) && ((xg3) childAt3).r) || ((childAt3 instanceof ll3) && ((ll3) childAt3).a)) {
                    if (childAt3.getAlpha() != 1.0f) {
                        float x = childAt3.getX();
                        float y = childAt3.getY();
                        float x2 = childAt3.getX() + childAt3.getMeasuredWidth();
                        float y2 = childAt3.getY() + childAt3.getMeasuredHeight();
                        RectF rectF3 = this.r3;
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
        xg3 xg3Var6 = bl3Var.Y0;
        if (xg3Var6 != null && (yw7Var = bl3Var.X0) != null) {
            yw7Var.a(canvas2, (bl3Var.Y0.getMeasuredHeight() / 2) + xg3Var6.getTop());
        }
        kec kecVar = this.z3;
        if (kecVar == null) {
            i = ((e) bl3Var).currentAccount;
            kec[] kecVarArr = kec.f;
            if (kecVarArr[i] == null) {
                kecVarArr[i] = new kec(i);
            }
            kecVar = kecVarArr[i];
            this.z3 = kecVar;
        }
        kecVar.a(this);
    }

    @Override // u99, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.B3.O) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // sm0, u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof xg3) && ((xg3) view).r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return bl3.H4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        al3 al3Var = this.n3;
        if (al3Var.n != null && bl3.H4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            al3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.W1) {
            return false;
        }
        bl3 bl3Var = this.B3;
        if (bl3Var.d1 || this.n3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) bl3Var).actionBar;
            bl3Var.e1 = !aVar.z();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.o3 = getPaddingTop();
        this.B3.A3 = 0.0f;
        this.n3.getClass();
    }

    @Override // sm0, u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        al3[] al3VarArr;
        AnimatorSet animatorSet;
        al3 al3Var = this.n3;
        int K0 = al3Var.c.K0();
        bl3 bl3Var = this.B3;
        if (K0 != -1 && al3Var.e.E == 0 && al3Var.c.y < 0 && al3Var.a.getScrollState() != 1) {
            xa9 L = al3Var.a.L(K0);
            if (L == null) {
                L = al3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (al3Var.s == 0 && bl3Var.y3() && al3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.m3 = true;
                al3Var.c.g1(K0, (int) ((top - this.o3) + bl3Var.A3 + 0.0f));
                this.m3 = false;
            }
        } else if (K0 == -1 && this.l3) {
            al3Var.c.g1((al3Var.s == 0 && bl3Var.y3()) ? 1 : 0, (int) bl3Var.O);
        }
        this.m3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) bl3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? hm.m : 0);
        if (bl3Var.L && !bl3Var.P) {
            i3 += hm.L(81.0f);
        }
        if (!bl3Var.P) {
            i3 += hm.L(48.0f);
        }
        this.A3 = 0;
        float p3 = bl3Var.p3(false);
        el3 el3Var = bl3Var.L1;
        float f = el3Var != null ? el3Var.getMetadata().c.a : 0.0f;
        float L2 = hm.L(50.0f);
        ok3 ok3Var = bl3Var.A0;
        int unreadOnlyBannerHeight = (int) ((L2 + (ok3Var != null ? ok3Var.getUnreadOnlyBannerHeight() : 0.0f)) * p3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.A3 += unreadOnlyBannerHeight;
        el3 el3Var2 = bl3Var.L1;
        if (el3Var2 != null) {
            int c = (int) el3Var2.c(hm.R1(hm.L(14.0f), hm.L(7.0f), p3));
            i4 += c;
            this.A3 += c;
        }
        int L3 = i4 - hm.L(Math.max(p3, f) * 5.0f);
        this.A3 -= hm.L(Math.max(p3, f) * 5.0f);
        int F2 = bl3Var.F2();
        if (L3 != this.g3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(L3);
            setPadding(0, L3, 0, F2);
            boolean z = bl3Var.L;
            xl4 xl4Var = al3Var.x;
            if (z) {
                xl4Var.setPaddingTop(L3 - hm.L(81.0f));
            } else {
                xl4Var.setPaddingTop(L3);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof ll3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.m3 = false;
        if (this.l3 && bl3Var.getMessagesController().R1) {
            if (al3Var.s == 0 && bl3Var.y3()) {
                this.m3 = true;
                ((v66) getLayoutManager()).g1(1, (int) bl3Var.O);
                this.m3 = false;
            }
            this.l3 = false;
        }
        super.onMeasure(i, i2);
        if (bl3Var.n2 || L3 == 0 || (al3VarArr = bl3Var.f0) == null || al3VarArr.length <= 1 || bl3Var.o3 || (animatorSet = bl3Var.i3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xa9 xa9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.W1) {
            bl3 bl3Var = this.B3;
            if (!bl3Var.d1 && !bl3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                al3 al3Var = this.n3;
                if (action == 1 || action == 3) {
                    hw5 hw5Var = al3Var.e;
                    if (hw5Var.E != 0) {
                        zk3 zk3Var = al3Var.f;
                        if (zk3Var.f) {
                            zk3Var.g = true;
                            if (hw5Var.i(null, 4) != 0 && (xa9Var = al3Var.f.e) != null) {
                                View view = xa9Var.a;
                                if (view instanceof xg3) {
                                    xg3 xg3Var = (xg3) view;
                                    long dialogId = xg3Var.getDialogId();
                                    if (fh3.C(dialogId)) {
                                        E1(false, xg3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) bl3Var.getMessagesController().R.f(dialogId);
                                        if (dialog != null) {
                                            if (de2.Y(bl3Var.getMessagesController().N0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                bl3Var.K4(arrayList, op7.v1, true, false, null);
                                            } else {
                                                i = ((e) bl3Var).currentAccount;
                                                if (rha.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    bl3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                                                    bl3Var.K4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) bl3Var).currentAccount;
                                                    if (rha.m(i2) != 3) {
                                                        i3 = ((e) bl3Var).currentAccount;
                                                        if (rha.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            bl3Var.Q2 = !bl3Var.H3(dialog) ? 1 : 0;
                                                            bl3Var.K4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) bl3Var).currentAccount;
                                                            if (rha.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                bl3Var.K4(arrayList4, op7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (bl3Var.getMessagesController().q2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) bl3Var).currentAccount;
                                                        bl3Var.R2 = !ye7.t1(i5).q2(dialogId, 0L, null) ? 1 : 0;
                                                        bl3Var.S2 = bl3Var.R2 > 0 ? 0 : 1;
                                                        bl3Var.K4(arrayList5, op7.o1, true, false, null);
                                                    } else {
                                                        nr7.n(aec.t0).T(dialogId, 3, 0L);
                                                        if (d41.a(bl3Var)) {
                                                            d41.z(bl3Var, 3, 0, null).j();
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
                if (al3Var.s == 0 && ((action == 1 || action == 3) && al3Var.w == 2 && bl3Var.y3() && ((v66) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    xg3 n3 = bl3.n3(al3Var);
                    if (n3 != null) {
                        int L = (int) (hm.L(rha.l1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = n3.getMeasuredHeight() + (n3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - bl3Var.f3;
                        if (measuredHeight < L || currentTimeMillis < 200) {
                            bl3Var.g2 = true;
                            y0(0, measuredHeight, r53.h);
                            i6 = 2;
                            al3Var.w = (byte) 2;
                        } else {
                            if (al3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    bl3Var.g2 = true;
                                    y0(0, n3.getTop() - paddingTop, r53.h);
                                }
                                if (!bl3Var.h3) {
                                    bl3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    ej3 ej3Var = al3Var.n;
                                    if (ej3Var != null) {
                                        ej3Var.a(true);
                                    }
                                }
                                n3.j0();
                                al3Var.w = (byte) 1;
                                if (hm.A1()) {
                                    hm.g2(nd6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new ft1(this, (byte) 18));
                            ofFloat.setDuration(Math.max(100L, (long) mk9.x(getViewOffset(), hm.L(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(r53.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new wh2(this, (byte) 12));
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

    @Override // sm0, u99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m3) {
            return;
        }
        super.requestLayout();
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(aa9 aa9Var) {
        super.setAdapter(aa9Var);
        this.l3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.p3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        bl3.H4 = f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setTranslationY(f);
        }
        if (this.D1 != -1 && (m = getLayoutManager().m(this.D1)) != null) {
            int left = m.getLeft();
            int top = (int) (m.getTop() + f);
            int right = m.getRight();
            int bottom = (int) (m.getBottom() + f);
            Rect rect = this.F1;
            rect.set(left, top, right, bottom);
            this.C1.setBounds(rect);
        }
        invalidate();
    }

    @Override // u99
    public final boolean y1() {
        return true;
    }
}
