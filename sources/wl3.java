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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wl3 extends bn0 implements seb {
    public static final /* synthetic */ int D3 = 0;
    public ojc A3;
    public int B3;
    public final /* synthetic */ am3 C3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public final zl3 o3;
    public int p3;
    public float q3;
    public final Paint r3;
    public final RectF s3;
    public qk3 t3;
    public LongSparseArray u3;
    public Paint v3;
    public float w3;
    public float x3;
    public float y3;
    public boolean z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl3(am3 am3Var, Context context, zl3 zl3Var) {
        super(context, null);
        this.C3 = am3Var;
        this.m3 = true;
        this.r3 = new Paint();
        this.s3 = new RectF();
        this.x3 = 1.0f;
        this.o3 = zl3Var;
        this.j3 = am.M(200.0f);
    }

    @Override // ye9
    public final boolean D1() {
        return true;
    }

    @Override // bn0
    public final int G1() {
        return am.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I1(qk3 qk3Var, float f, boolean z) {
        am3 am3Var;
        ViewGroup viewGroup = qk3Var == null ? this.t3 : this;
        if (viewGroup == null) {
            this.t3 = qk3Var;
            return;
        }
        boolean z2 = false;
        xh3 xh3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        xh3 xh3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            am3Var = this.C3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof xh3) {
                xh3 xh3Var3 = (xh3) childAt;
                if (xh3Var3.getDialogId() == am3Var.H3.getCurrentFragmetDialogId()) {
                    xh3Var = xh3Var3;
                }
                if (childAt.getTop() >= 0 && xh3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = xh3Var3.getTop();
                    xh3Var2 = xh3Var3;
                }
            }
            i++;
        }
        if (xh3Var != null) {
            if (am.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        xh3Var = xh3Var2;
        this.t3 = qk3Var;
        if (xh3Var != null) {
            if (qk3Var != null) {
                qk3Var.setPadding(getPaddingLeft(), this.h3, getPaddingLeft(), getPaddingBottom());
                int G = ((lm3) qk3Var.getAdapter()).G(xh3Var.getDialogId());
                int top = (int) ((xh3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    zl3 zl3Var = this.o3;
                    if (zl3Var.s == 0 && zl3Var.w == 2 && am3Var.y3()) {
                        z2 = true;
                    }
                    int M = am.M(uma.k1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((pa6) qk3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((lm3) getAdapter()).G(xh3Var.getDialogId());
            int top2 = xh3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) am3Var.O;
            }
            if (G2 >= 0) {
                ((pa6) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void J1(boolean z, xh3 xh3Var) {
        uma.l1 = !uma.l1;
        SharedPreferences.Editor edit = li7.e1().edit();
        edit.putBoolean("archiveHidden", uma.l1);
        edit.apply();
        am3 am3Var = this.C3;
        UndoView w3 = am3Var.w3();
        if (!uma.l1) {
            w3.l(0L, 7, null, null);
            K1();
            if (!z || xh3Var == null) {
                return;
            }
            xh3Var.b0();
            xh3Var.invalidate();
            return;
        }
        if (xh3Var != null) {
            am3Var.g2 = true;
            am3Var.d1 = true;
            int top = (xh3Var.getTop() - getPaddingTop()) + xh3Var.getMeasuredHeight();
            if (am3Var.L && !am3Var.F0.g()) {
                am3Var.S = true;
                top += am.M(81.0f);
            }
            A0(0, top, r63.g);
            if (z) {
                am3Var.f1 = true;
            } else {
                K1();
            }
        }
        w3.l(0L, 6, null, null);
    }

    @Override // ye9
    public final boolean K0(View view) {
        return !(view instanceof yk5) || view.isClickable();
    }

    public final void K1() {
        byte b = uma.l1 ? (byte) 2 : (byte) 0;
        zl3 zl3Var = this.o3;
        zl3Var.w = b;
        ek3 ek3Var = zl3Var.n;
        if (ek3Var != null) {
            ek3Var.X = b != 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(am3.I4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // seb
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.C3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // bn0, ye9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        y18 y18Var;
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
        xh3 xh3Var;
        xh3 xh3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        xh3 xh3Var3;
        float f7;
        float f8;
        int S;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.q3;
        ewb ewbVar = this.o2;
        Paint paint4 = this.r3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, am.X1(this.q3, getMeasuredWidth(), am.M(eu9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(jwb.w0(jwb.s9, ewbVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.q3));
            canvas2.drawRect(0.0f, 0.0f, am.M(eu9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = jwb.j0.getAlpha();
            jwb.j0.setAlpha((int) (this.q3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(am.M(eu9.getRightPaddingSize()), 0.0f, am.M(eu9.getRightPaddingSize()) - 1, getMeasuredHeight(), jwb.j0);
            jwb.j0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.t3 != null) {
            if (this.u3 == null) {
                this.u3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.t3.getChildCount(); i8++) {
                View childAt = this.t3.getChildAt(i8);
                if ((childAt instanceof xh3) && childAt.getBottom() > 0) {
                    this.u3.put(((xh3) childAt).getDialogId(), childAt);
                }
            }
        }
        am3 am3Var = this.C3;
        float f10 = am3Var.F ? 0.0f : am3Var.O;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        xh3 xh3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof xh3) {
                xh3Var = (xh3) childAt2;
                xh3Var.setRightFragmentOpenedProgress(this.q3);
                if (am.R1()) {
                    xh3Var.setDialogSelected(xh3Var.getDialogId() == am3Var.r2.a);
                }
                LongSparseArray longSparseArray2 = this.u3;
                if (longSparseArray2 == null || this.t3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(xh3Var.getDialogId());
                    f7 = f12;
                    this.u3.delete(xh3Var.getDialogId());
                    if (view3 != null) {
                        this.t3.getClass();
                        int T = RecyclerView.T(view3);
                        if (T > i9) {
                            i9 = T;
                        }
                        if (T < i10) {
                            i10 = T;
                        }
                        xh3Var.C0 = ((getPaddingTop() + (view3.getTop() - this.t3.getPaddingTop())) - xh3Var.getTop()) * this.q3;
                        f8 = ((float) xh3Var.getTop()) + xh3Var.C0 < f7 ? (xh3Var.getTop() + xh3Var.C0) - f10 : f7;
                        view = childAt2;
                        float X1 = am.X1(this.q3, xh3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + xh3Var.getTop() + xh3Var.C0;
                        if (X1 > f13) {
                            f13 = X1 - f10;
                        }
                        if (this.l3 && xh3Var.i0(0, true) && (S = RecyclerView.S(xh3Var)) >= 0) {
                            getAdapter().g(S);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (xh3Var.getDialogId() != am3Var.H3.getCurrentFragmetDialogId()) {
                            xh3Var2 = xh3Var;
                        } else {
                            xh3Var2 = xh3Var;
                            xh3Var = xh3Var4;
                        }
                    } else {
                        view = childAt2;
                    }
                }
                f8 = f7;
                if (this.l3) {
                    getAdapter().g(S);
                }
                i2 = i9;
                i3 = i10;
                f5 = f8;
                if (xh3Var.getDialogId() != am3Var.H3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                xh3Var = xh3Var4;
                xh3Var2 = null;
            }
            if (this.t3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (xh3Var2 != null) {
                    xh3Var2.h = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    xh3Var3 = xh3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    xh3Var3 = xh3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.q3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (xh3Var3 != null && xh3Var3 != xh3Var) {
                    xh3Var3.C0 = 0.0f;
                    xh3Var3.h = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            xh3Var4 = xh3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (xh3Var4 != null) {
            ImageReceiver imageReceiver = xh3Var4.Y1;
            canvas2.save();
            this.w3 = xh3Var4.getY() + xh3Var4.C0 + imageReceiver.M0;
            xh3Var4.C0 = 0.0f;
            xh3Var4.h = 0.0f;
            float f14 = this.x3;
            if (f14 != 1.0f) {
                float f15 = f14 + 0.08f;
                this.x3 = f15;
                f2 = 1.0f;
                this.x3 = Utilities.i(f15, 1.0f, 0.0f);
                invalidate();
            } else {
                f2 = 1.0f;
            }
            float interpolation = r63.f.getInterpolation(this.x3);
            if (interpolation != f2) {
                float f16 = this.y3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.w3) < getMeasuredHeight() * 0.4f) {
                        this.w3 = am.U1(this.y3, this.w3, interpolation);
                    } else {
                        z = true;
                        if (this.z3 || !(z || this.y3 == -2.1474836E9f)) {
                            f3 = 1.0f;
                            interpolation = this.q3;
                        } else {
                            f3 = 1.0f;
                        }
                        f4 = f3 - interpolation;
                        if (f4 == f3) {
                            this.w3 = -2.1474836E9f;
                        }
                        float f17 = (-am.M(5.0f)) * f4;
                        RectF rectF = am.P;
                        rectF.set((-am.M(4.0f)) + f17, this.w3 - am.M(1.0f), am.M(4.0f) + f17, this.w3 + imageReceiver.O0 + am.M(1.0f));
                        paint3 = this.v3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.v3 = paint3;
                        }
                        paint3.setColor(jwb.w0(jwb.Di, ewbVar));
                        canvas2.drawRoundRect(rectF, am.M(4.0f), am.M(4.0f), this.v3);
                        canvas2.restore();
                        f = -2.1474836E9f;
                    }
                }
            }
            z = false;
            if (this.z3) {
            }
            f3 = 1.0f;
            interpolation = this.q3;
            f4 = f3 - interpolation;
            if (f4 == f3) {
            }
            float f172 = (-am.M(5.0f)) * f4;
            RectF rectF2 = am.P;
            rectF2.set((-am.M(4.0f)) + f172, this.w3 - am.M(1.0f), am.M(4.0f) + f172, this.w3 + imageReceiver.O0 + am.M(1.0f));
            paint3 = this.v3;
            if (paint3 == null) {
            }
            paint3.setColor(jwb.w0(jwb.Di, ewbVar));
            canvas2.drawRoundRect(rectF2, am.M(4.0f), am.M(4.0f), this.v3);
            canvas2.restore();
            f = -2.1474836E9f;
        } else {
            f = -2.1474836E9f;
            this.w3 = -2.1474836E9f;
        }
        if (this.u3 != null) {
            float f18 = f;
            for (int i12 = 0; i12 < this.u3.size(); i12++) {
                View view4 = (View) this.u3.valueAt(i12);
                this.t3.getClass();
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
                int size = this.u3.size();
                longSparseArray = this.u3;
                if (i13 >= size) {
                    break;
                }
                View view5 = (View) longSparseArray.valueAt(i13);
                if (view5 instanceof xh3) {
                    this.t3.getClass();
                    int T3 = RecyclerView.T(view5);
                    xh3 xh3Var5 = (xh3) view5;
                    xh3Var5.j0 = false;
                    xh3Var5.x();
                    xh3Var5.j0 = true;
                    xh3Var5.setRightFragmentOpenedProgress(this.q3);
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
        this.l3 = false;
        if (this.t3 != null) {
            invalidate();
        }
        if (this.t3 == null) {
            super.dispatchDraw(canvas);
        }
        if (getItemAnimator() != null && getItemAnimator().k()) {
            paint.setColor(jwb.w0(jwb.d6, ewbVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof xh3) && ((xh3) childAt3).n) || ((childAt3 instanceof km3) && ((km3) childAt3).a)) {
                    if (childAt3.getAlpha() != 1.0f) {
                        float x = childAt3.getX();
                        float y = childAt3.getY();
                        float x2 = childAt3.getX() + childAt3.getMeasuredWidth();
                        float y2 = childAt3.getY() + childAt3.getMeasuredHeight();
                        RectF rectF3 = this.s3;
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
        xh3 xh3Var6 = am3Var.Y0;
        if (xh3Var6 != null && (y18Var = am3Var.X0) != null) {
            y18Var.a(canvas2, (am3Var.Y0.getMeasuredHeight() / 2) + xh3Var6.getTop());
        }
        ojc ojcVar = this.A3;
        if (ojcVar == null) {
            i = ((e) am3Var).currentAccount;
            ojc[] ojcVarArr = ojc.f;
            if (ojcVarArr[i] == null) {
                ojcVarArr[i] = new ojc(i);
            }
            ojcVar = ojcVarArr[i];
            this.A3 = ojcVar;
        }
        ojcVar.a(this);
    }

    @Override // ye9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.C3.O) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // bn0, ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof xh3) && ((xh3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return am3.I4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        zl3 zl3Var = this.o3;
        if (zl3Var.n != null && am3.I4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            zl3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.W1) {
            return false;
        }
        am3 am3Var = this.C3;
        if (am3Var.d1 || this.o3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) am3Var).actionBar;
            am3Var.e1 = !aVar.C();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.p3 = getPaddingTop();
        this.C3.A3 = 0.0f;
        this.o3.getClass();
    }

    @Override // bn0, ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        zl3[] zl3VarArr;
        AnimatorSet animatorSet;
        zl3 zl3Var = this.o3;
        int K0 = zl3Var.c.K0();
        am3 am3Var = this.C3;
        if (K0 != -1 && zl3Var.e.E == 0 && zl3Var.c.y < 0 && zl3Var.a.getScrollState() != 1) {
            zf9 L = zl3Var.a.L(K0);
            if (L == null) {
                L = zl3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (zl3Var.s == 0 && am3Var.y3() && zl3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.n3 = true;
                zl3Var.c.g1(K0, (int) ((top - this.p3) + am3Var.A3 + 0.0f));
                this.n3 = false;
            }
        } else if (K0 == -1 && this.m3) {
            zl3Var.c.g1((zl3Var.s == 0 && am3Var.y3()) ? 1 : 0, (int) am3Var.O);
        }
        this.n3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) am3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? am.m : 0);
        if (am3Var.L && !am3Var.P) {
            i3 += am.M(81.0f);
        }
        if (!am3Var.P) {
            i3 += am.M(48.0f);
        }
        this.B3 = 0;
        float p3 = am3Var.p3(false);
        dm3 dm3Var = am3Var.L1;
        float f = dm3Var != null ? dm3Var.getMetadata().c.a : 0.0f;
        float M = am.M(50.0f);
        ol3 ol3Var = am3Var.A0;
        int unreadOnlyBannerHeight = (int) ((M + (ol3Var != null ? ol3Var.getUnreadOnlyBannerHeight() : 0.0f)) * p3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.B3 += unreadOnlyBannerHeight;
        dm3 dm3Var2 = am3Var.L1;
        if (dm3Var2 != null) {
            int c = (int) dm3Var2.c(am.U1(am.M(14.0f), am.M(7.0f), p3));
            i4 += c;
            this.B3 += c;
        }
        int M2 = i4 - am.M(Math.max(p3, f) * 5.0f);
        this.B3 -= am.M(Math.max(p3, f) * 5.0f);
        int F2 = am3Var.F2();
        if (M2 != this.h3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, F2);
            boolean z = am3Var.L;
            ao4 ao4Var = zl3Var.x;
            if (z) {
                ao4Var.setPaddingTop(M2 - am.M(81.0f));
            } else {
                ao4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof km3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.n3 = false;
        if (this.m3 && am3Var.getMessagesController().T1) {
            if (zl3Var.s == 0 && am3Var.y3()) {
                this.n3 = true;
                ((pa6) getLayoutManager()).g1(1, (int) am3Var.O);
                this.n3 = false;
            }
            this.m3 = false;
        }
        super.onMeasure(i, i2);
        if (am3Var.n2 || M2 == 0 || (zl3VarArr = am3Var.f0) == null || zl3VarArr.length <= 1 || am3Var.o3 || (animatorSet = am3Var.i3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zf9 zf9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.W1) {
            am3 am3Var = this.C3;
            if (!am3Var.d1 && !am3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                zl3 zl3Var = this.o3;
                if (action == 1 || action == 3) {
                    a06 a06Var = zl3Var.e;
                    if (a06Var.E != 0) {
                        yl3 yl3Var = zl3Var.f;
                        if (yl3Var.f) {
                            yl3Var.g = true;
                            if (a06Var.i(null, 4) != 0 && (zf9Var = zl3Var.f.e) != null) {
                                View view = zf9Var.a;
                                if (view instanceof xh3) {
                                    xh3 xh3Var = (xh3) view;
                                    long dialogId = xh3Var.getDialogId();
                                    if (fi3.C(dialogId)) {
                                        J1(false, xh3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) am3Var.getMessagesController().T.f(dialogId);
                                        if (dialog != null) {
                                            if (ve2.Y(am3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                am3Var.L4(arrayList, ru7.v1, true, false, null);
                                            } else {
                                                i = ((e) am3Var).currentAccount;
                                                if (uma.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    am3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                                                    am3Var.L4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) am3Var).currentAccount;
                                                    if (uma.m(i2) != 3) {
                                                        i3 = ((e) am3Var).currentAccount;
                                                        if (uma.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            am3Var.Q2 = !am3Var.I3(dialog) ? 1 : 0;
                                                            am3Var.L4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) am3Var).currentAccount;
                                                            if (uma.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                am3Var.L4(arrayList4, ru7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (am3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) am3Var).currentAccount;
                                                        am3Var.R2 = !li7.s1(i5).p2(dialogId, 0L, null) ? 1 : 0;
                                                        am3Var.S2 = am3Var.R2 > 0 ? 0 : 1;
                                                        am3Var.L4(arrayList5, ru7.o1, true, false, null);
                                                    } else {
                                                        pw7.n(djc.t0).T(dialogId, 3, 0L);
                                                        if (m41.a(am3Var)) {
                                                            m41.z(am3Var, 3, 0, null).j();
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
                if (zl3Var.s == 0 && ((action == 1 || action == 3) && zl3Var.w == 2 && am3Var.y3() && ((pa6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    xh3 n3 = am3.n3(zl3Var);
                    if (n3 != null) {
                        int M = (int) (am.M(uma.k1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = n3.getMeasuredHeight() + (n3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - am3Var.f3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            am3Var.g2 = true;
                            A0(0, measuredHeight, r63.h);
                            i6 = 2;
                            zl3Var.w = (byte) 2;
                        } else {
                            if (zl3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    am3Var.g2 = true;
                                    A0(0, n3.getTop() - paddingTop, r63.h);
                                }
                                if (!am3Var.h3) {
                                    am3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    ek3 ek3Var = zl3Var.n;
                                    if (ek3Var != null) {
                                        ek3Var.a(true);
                                    }
                                }
                                n3.h0();
                                zl3Var.w = (byte) 1;
                                if (am.D1()) {
                                    am.j2(jh6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new h02(this, (byte) 19));
                            ofFloat.setDuration(Math.max(100L, (long) gp9.x(getViewOffset(), am.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(r63.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new ni2(this, (byte) 12));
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

    @Override // bn0, ye9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.n3) {
            return;
        }
        super.requestLayout();
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(df9 df9Var) {
        super.setAdapter(df9Var);
        this.m3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.q3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        am3.I4 = f;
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
}
