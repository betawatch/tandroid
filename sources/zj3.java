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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zj3 extends sl0 implements y8b {
    public static final /* synthetic */ int C3 = 0;
    public int A3;
    public final /* synthetic */ dk3 B3;
    public boolean k3;
    public boolean l3;
    public boolean m3;
    public final ck3 n3;
    public int o3;
    public float p3;
    public final Paint q3;
    public final RectF r3;
    public si3 s3;
    public LongSparseArray t3;
    public Paint u3;
    public float v3;
    public float w3;
    public float x3;
    public boolean y3;
    public zdc z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj3(dk3 dk3Var, Context context, ck3 ck3Var) {
        super(context, null);
        this.B3 = dk3Var;
        this.l3 = true;
        this.q3 = new Paint();
        this.r3 = new RectF();
        this.w3 = 1.0f;
        this.n3 = ck3Var;
        this.i3 = gl.M(200.0f);
    }

    @Override // sl0
    public final int C1() {
        return gl.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E1(si3 si3Var, float f, boolean z) {
        dk3 dk3Var;
        ViewGroup viewGroup = si3Var == null ? this.s3 : this;
        if (viewGroup == null) {
            this.s3 = si3Var;
            return;
        }
        boolean z2 = false;
        xf3 xf3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        xf3 xf3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            dk3Var = this.B3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof xf3) {
                xf3 xf3Var3 = (xf3) childAt;
                if (xf3Var3.getDialogId() == dk3Var.H3.getCurrentFragmetDialogId()) {
                    xf3Var = xf3Var3;
                }
                if (childAt.getTop() >= 0 && xf3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = xf3Var3.getTop();
                    xf3Var2 = xf3Var3;
                }
            }
            i++;
        }
        if (xf3Var != null) {
            if (gl.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        xf3Var = xf3Var2;
        this.s3 = si3Var;
        if (xf3Var != null) {
            if (si3Var != null) {
                si3Var.setPadding(getPaddingLeft(), this.g3, getPaddingLeft(), getPaddingBottom());
                int G = ((pk3) si3Var.getAdapter()).G(xf3Var.getDialogId());
                int top = (int) ((xf3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    ck3 ck3Var = this.n3;
                    if (ck3Var.s == 0 && ck3Var.w == 2 && dk3Var.x3()) {
                        z2 = true;
                    }
                    int M = gl.M(kha.l1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((a66) si3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((pk3) getAdapter()).G(xf3Var.getDialogId());
            int top2 = xf3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) dk3Var.O;
            }
            if (G2 >= 0) {
                ((a66) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void F1(boolean z, xf3 xf3Var) {
        kha.m1 = !kha.m1;
        SharedPreferences.Editor edit = ce7.e1().edit();
        edit.putBoolean("archiveHidden", kha.m1);
        edit.apply();
        dk3 dk3Var = this.B3;
        UndoView v3 = dk3Var.v3();
        if (!kha.m1) {
            v3.l(0L, 7, null, null);
            G1();
            if (!z || xf3Var == null) {
                return;
            }
            xf3Var.c0();
            xf3Var.invalidate();
            return;
        }
        if (xf3Var != null) {
            dk3Var.g2 = true;
            dk3Var.d1 = true;
            int top = (xf3Var.getTop() - getPaddingTop()) + xf3Var.getMeasuredHeight();
            if (dk3Var.L && !dk3Var.F0.g()) {
                dk3Var.S = true;
                top += gl.M(81.0f);
            }
            z0(0, top, t43.g);
            if (z) {
                dk3Var.f1 = true;
            } else {
                G1();
            }
        }
        v3.l(0L, 6, null, null);
    }

    public final void G1() {
        byte b = kha.m1 ? (byte) 2 : (byte) 0;
        ck3 ck3Var = this.n3;
        ck3Var.w = b;
        gi3 gi3Var = ck3Var.n;
        if (gi3Var != null) {
            gi3Var.X = b != 0;
        }
    }

    @Override // l99
    public final boolean I0(View view) {
        return !(view instanceof kg5) || view.isClickable();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(dk3.H4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // y8b
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.B3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // sl0, l99, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        ow7 ow7Var;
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
        xf3 xf3Var;
        xf3 xf3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        xf3 xf3Var3;
        float f7;
        float f8;
        int S;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.p3;
        kqb kqbVar = this.o2;
        Paint paint4 = this.q3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, gl.V1(this.p3, getMeasuredWidth(), gl.M(zo9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(pqb.v0(pqb.s9, kqbVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.p3));
            canvas2.drawRect(0.0f, 0.0f, gl.M(zo9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = pqb.j0.getAlpha();
            pqb.j0.setAlpha((int) (this.p3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(gl.M(zo9.getRightPaddingSize()), 0.0f, gl.M(zo9.getRightPaddingSize()) - 1, getMeasuredHeight(), pqb.j0);
            pqb.j0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.s3 != null) {
            if (this.t3 == null) {
                this.t3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.s3.getChildCount(); i8++) {
                View childAt = this.s3.getChildAt(i8);
                if ((childAt instanceof xf3) && childAt.getBottom() > 0) {
                    this.t3.put(((xf3) childAt).getDialogId(), childAt);
                }
            }
        }
        dk3 dk3Var = this.B3;
        float f10 = dk3Var.F ? 0.0f : dk3Var.O;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        xf3 xf3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof xf3) {
                xf3Var = (xf3) childAt2;
                xf3Var.setRightFragmentOpenedProgress(this.p3);
                if (gl.P1()) {
                    xf3Var.setDialogSelected(xf3Var.getDialogId() == dk3Var.r2.a);
                }
                LongSparseArray longSparseArray2 = this.t3;
                if (longSparseArray2 == null || this.s3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(xf3Var.getDialogId());
                    f7 = f12;
                    this.t3.delete(xf3Var.getDialogId());
                    if (view3 != null) {
                        this.s3.getClass();
                        int T = RecyclerView.T(view3);
                        if (T > i9) {
                            i9 = T;
                        }
                        if (T < i10) {
                            i10 = T;
                        }
                        xf3Var.D0 = ((getPaddingTop() + (view3.getTop() - this.s3.getPaddingTop())) - xf3Var.getTop()) * this.p3;
                        f8 = ((float) xf3Var.getTop()) + xf3Var.D0 < f7 ? (xf3Var.getTop() + xf3Var.D0) - f10 : f7;
                        view = childAt2;
                        float V1 = gl.V1(this.p3, xf3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + xf3Var.getTop() + xf3Var.D0;
                        if (V1 > f13) {
                            f13 = V1 - f10;
                        }
                        if (this.k3 && xf3Var.j0(0, true) && (S = RecyclerView.S(xf3Var)) >= 0) {
                            getAdapter().g(S);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (xf3Var.getDialogId() != dk3Var.H3.getCurrentFragmetDialogId()) {
                            xf3Var2 = xf3Var;
                        } else {
                            xf3Var2 = xf3Var;
                            xf3Var = xf3Var4;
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
                if (xf3Var.getDialogId() != dk3Var.H3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                xf3Var = xf3Var4;
                xf3Var2 = null;
            }
            if (this.s3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (xf3Var2 != null) {
                    xf3Var2.n = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    xf3Var3 = xf3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    xf3Var3 = xf3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.p3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (xf3Var3 != null && xf3Var3 != xf3Var) {
                    xf3Var3.D0 = 0.0f;
                    xf3Var3.n = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            xf3Var4 = xf3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (xf3Var4 != null) {
            ImageReceiver imageReceiver = xf3Var4.Z1;
            canvas2.save();
            this.v3 = xf3Var4.getY() + xf3Var4.D0 + imageReceiver.M0;
            xf3Var4.D0 = 0.0f;
            xf3Var4.n = 0.0f;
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
            float interpolation = t43.f.getInterpolation(this.w3);
            if (interpolation != f2) {
                float f16 = this.x3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.v3) < getMeasuredHeight() * 0.4f) {
                        this.v3 = gl.S1(this.x3, this.v3, interpolation);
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
                        float f17 = (-gl.M(5.0f)) * f4;
                        RectF rectF = gl.P;
                        rectF.set((-gl.M(4.0f)) + f17, this.v3 - gl.M(1.0f), gl.M(4.0f) + f17, this.v3 + imageReceiver.O0 + gl.M(1.0f));
                        paint3 = this.u3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.u3 = paint3;
                        }
                        paint3.setColor(pqb.v0(pqb.Fi, kqbVar));
                        canvas2.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), this.u3);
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
            float f172 = (-gl.M(5.0f)) * f4;
            RectF rectF2 = gl.P;
            rectF2.set((-gl.M(4.0f)) + f172, this.v3 - gl.M(1.0f), gl.M(4.0f) + f172, this.v3 + imageReceiver.O0 + gl.M(1.0f));
            paint3 = this.u3;
            if (paint3 == null) {
            }
            paint3.setColor(pqb.v0(pqb.Fi, kqbVar));
            canvas2.drawRoundRect(rectF2, gl.M(4.0f), gl.M(4.0f), this.u3);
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
                if (view5 instanceof xf3) {
                    this.s3.getClass();
                    int T3 = RecyclerView.T(view5);
                    xf3 xf3Var5 = (xf3) view5;
                    xf3Var5.k0 = false;
                    xf3Var5.C();
                    xf3Var5.k0 = true;
                    xf3Var5.setRightFragmentOpenedProgress(this.p3);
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
            paint.setColor(pqb.v0(pqb.d6, kqbVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof xf3) && ((xf3) childAt3).r) || ((childAt3 instanceof ok3) && ((ok3) childAt3).a)) {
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
        xf3 xf3Var6 = dk3Var.Y0;
        if (xf3Var6 != null && (ow7Var = dk3Var.X0) != null) {
            ow7Var.a(canvas2, (dk3Var.Y0.getMeasuredHeight() / 2) + xf3Var6.getTop());
        }
        zdc zdcVar = this.z3;
        if (zdcVar == null) {
            i = ((e) dk3Var).currentAccount;
            zdc[] zdcVarArr = zdc.f;
            if (zdcVarArr[i] == null) {
                zdcVarArr[i] = new zdc(i);
            }
            zdcVar = zdcVarArr[i];
            this.z3 = zdcVar;
        }
        zdcVar.a(this);
    }

    @Override // l99, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.B3.O) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // sl0, l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof xf3) && ((xf3) view).r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return dk3.H4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        ck3 ck3Var = this.n3;
        if (ck3Var.n != null && dk3.H4 != 0.0f) {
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

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.W1) {
            return false;
        }
        dk3 dk3Var = this.B3;
        if (dk3Var.d1 || this.n3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) dk3Var).actionBar;
            dk3Var.e1 = !aVar.z();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.o3 = getPaddingTop();
        this.B3.A3 = 0.0f;
        this.n3.getClass();
    }

    @Override // sl0, l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        ck3[] ck3VarArr;
        AnimatorSet animatorSet;
        ck3 ck3Var = this.n3;
        int K0 = ck3Var.c.K0();
        dk3 dk3Var = this.B3;
        if (K0 != -1 && ck3Var.e.E == 0 && ck3Var.c.y < 0 && ck3Var.a.getScrollState() != 1) {
            na9 L = ck3Var.a.L(K0);
            if (L == null) {
                L = ck3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (ck3Var.s == 0 && dk3Var.x3() && ck3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.m3 = true;
                ck3Var.c.g1(K0, (int) ((top - this.o3) + dk3Var.A3 + 0.0f));
                this.m3 = false;
            }
        } else if (K0 == -1 && this.l3) {
            ck3Var.c.g1((ck3Var.s == 0 && dk3Var.x3()) ? 1 : 0, (int) dk3Var.O);
        }
        this.m3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) dk3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? gl.m : 0);
        if (dk3Var.L && !dk3Var.P) {
            i3 += gl.M(81.0f);
        }
        if (!dk3Var.P) {
            i3 += gl.M(48.0f);
        }
        this.A3 = 0;
        float o3 = dk3Var.o3(false);
        gk3 gk3Var = dk3Var.L1;
        float f = gk3Var != null ? gk3Var.getMetadata().c.a : 0.0f;
        float M = gl.M(50.0f);
        rj3 rj3Var = dk3Var.A0;
        int unreadOnlyBannerHeight = (int) ((M + (rj3Var != null ? rj3Var.getUnreadOnlyBannerHeight() : 0.0f)) * o3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.A3 += unreadOnlyBannerHeight;
        gk3 gk3Var2 = dk3Var.L1;
        if (gk3Var2 != null) {
            int c = (int) gk3Var2.c(gl.S1(gl.M(14.0f), gl.M(7.0f), o3));
            i4 += c;
            this.A3 += c;
        }
        int M2 = i4 - gl.M(Math.max(o3, f) * 5.0f);
        this.A3 -= gl.M(Math.max(o3, f) * 5.0f);
        int E2 = dk3Var.E2();
        if (M2 != this.g3 || E2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, E2);
            boolean z = dk3Var.L;
            pl4 pl4Var = ck3Var.x;
            if (z) {
                pl4Var.setPaddingTop(M2 - gl.M(81.0f));
            } else {
                pl4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof ok3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.m3 = false;
        if (this.l3 && dk3Var.getMessagesController().R1) {
            if (ck3Var.s == 0 && dk3Var.x3()) {
                this.m3 = true;
                ((a66) getLayoutManager()).g1(1, (int) dk3Var.O);
                this.m3 = false;
            }
            this.l3 = false;
        }
        super.onMeasure(i, i2);
        if (dk3Var.n2 || M2 == 0 || (ck3VarArr = dk3Var.f0) == null || ck3VarArr.length <= 1 || dk3Var.o3 || (animatorSet = dk3Var.i3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        na9 na9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.W1) {
            dk3 dk3Var = this.B3;
            if (!dk3Var.d1 && !dk3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                ck3 ck3Var = this.n3;
                if (action == 1 || action == 3) {
                    mv5 mv5Var = ck3Var.e;
                    if (mv5Var.E != 0) {
                        bk3 bk3Var = ck3Var.f;
                        if (bk3Var.f) {
                            bk3Var.g = true;
                            if (mv5Var.i(null, 4) != 0 && (na9Var = ck3Var.f.e) != null) {
                                View view = na9Var.a;
                                if (view instanceof xf3) {
                                    xf3 xf3Var = (xf3) view;
                                    long dialogId = xf3Var.getDialogId();
                                    if (fg3.C(dialogId)) {
                                        F1(false, xf3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) dk3Var.getMessagesController().R.f(dialogId);
                                        if (dialog != null) {
                                            if (fd2.Y(dk3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                dk3Var.J4(arrayList, ep7.v1, true, false, null);
                                            } else {
                                                i = ((e) dk3Var).currentAccount;
                                                if (kha.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    dk3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                                                    dk3Var.J4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) dk3Var).currentAccount;
                                                    if (kha.m(i2) != 3) {
                                                        i3 = ((e) dk3Var).currentAccount;
                                                        if (kha.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            dk3Var.Q2 = !dk3Var.G3(dialog) ? 1 : 0;
                                                            dk3Var.J4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) dk3Var).currentAccount;
                                                            if (kha.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                dk3Var.J4(arrayList4, ep7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (dk3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) dk3Var).currentAccount;
                                                        dk3Var.R2 = !ce7.s1(i5).p2(dialogId, 0L, null) ? 1 : 0;
                                                        dk3Var.S2 = dk3Var.R2 > 0 ? 0 : 1;
                                                        dk3Var.J4(arrayList5, ep7.o1, true, false, null);
                                                    } else {
                                                        dr7.n(pdc.t0).T(dialogId, 3, 0L);
                                                        if (e31.a(dk3Var)) {
                                                            e31.z(dk3Var, 3, 0, null).j();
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
                if (ck3Var.s == 0 && ((action == 1 || action == 3) && ck3Var.w == 2 && dk3Var.x3() && ((a66) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    xf3 m3 = dk3.m3(ck3Var);
                    if (m3 != null) {
                        int M = (int) (gl.M(kha.l1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = m3.getMeasuredHeight() + (m3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - dk3Var.f3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            dk3Var.g2 = true;
                            z0(0, measuredHeight, t43.h);
                            i6 = 2;
                            ck3Var.w = (byte) 2;
                        } else {
                            if (ck3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    dk3Var.g2 = true;
                                    z0(0, m3.getTop() - paddingTop, t43.h);
                                }
                                if (!dk3Var.h3) {
                                    dk3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    gi3 gi3Var = ck3Var.n;
                                    if (gi3Var != null) {
                                        gi3Var.a(true);
                                    }
                                }
                                m3.i0();
                                ck3Var.w = (byte) 1;
                                if (gl.B1()) {
                                    gl.h2(sc6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new dz1(this, (byte) 17));
                            ofFloat.setDuration(Math.max(100L, (long) ck9.x(getViewOffset(), gl.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(t43.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new ln2(this, (byte) 10));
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

    @Override // sl0, l99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m3) {
            return;
        }
        super.requestLayout();
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(r99 r99Var) {
        super.setAdapter(r99Var);
        this.l3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.p3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        dk3.H4 = f;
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

    @Override // l99
    public final boolean z1() {
        return true;
    }
}
