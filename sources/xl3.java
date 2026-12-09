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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xl3 extends an0 implements xeb {
    public static final /* synthetic */ int D3 = 0;
    public yjc A3;
    public int B3;
    public final /* synthetic */ bm3 C3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public final am3 o3;
    public int p3;
    public float q3;
    public final Paint r3;
    public final RectF s3;
    public rk3 t3;
    public LongSparseArray u3;
    public Paint v3;
    public float w3;
    public float x3;
    public float y3;
    public boolean z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xl3(bm3 bm3Var, Context context, am3 am3Var) {
        super(context, null);
        this.C3 = bm3Var;
        this.m3 = true;
        this.r3 = new Paint();
        this.s3 = new RectF();
        this.x3 = 1.0f;
        this.o3 = am3Var;
        this.j3 = bm.M(200.0f);
    }

    @Override // hf9
    public final boolean D1() {
        return true;
    }

    @Override // an0
    public final int G1() {
        return bm.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I1(rk3 rk3Var, float f, boolean z) {
        bm3 bm3Var;
        ViewGroup viewGroup = rk3Var == null ? this.t3 : this;
        if (viewGroup == null) {
            this.t3 = rk3Var;
            return;
        }
        boolean z2 = false;
        yh3 yh3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        yh3 yh3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            bm3Var = this.C3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof yh3) {
                yh3 yh3Var3 = (yh3) childAt;
                if (yh3Var3.getDialogId() == bm3Var.H3.getCurrentFragmetDialogId()) {
                    yh3Var = yh3Var3;
                }
                if (childAt.getTop() >= 0 && yh3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = yh3Var3.getTop();
                    yh3Var2 = yh3Var3;
                }
            }
            i++;
        }
        if (yh3Var != null) {
            if (bm.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        yh3Var = yh3Var2;
        this.t3 = rk3Var;
        if (yh3Var != null) {
            if (rk3Var != null) {
                rk3Var.setPadding(getPaddingLeft(), this.h3, getPaddingLeft(), getPaddingBottom());
                int G = ((mm3) rk3Var.getAdapter()).G(yh3Var.getDialogId());
                int top = (int) ((yh3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    am3 am3Var = this.o3;
                    if (am3Var.s == 0 && am3Var.w == 2 && bm3Var.x3()) {
                        z2 = true;
                    }
                    int M = bm.M(bna.k1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((ra6) rk3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((mm3) getAdapter()).G(yh3Var.getDialogId());
            int top2 = yh3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) bm3Var.O;
            }
            if (G2 >= 0) {
                ((ra6) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void J1(boolean z, yh3 yh3Var) {
        bna.l1 = !bna.l1;
        SharedPreferences.Editor edit = xi7.e1().edit();
        edit.putBoolean("archiveHidden", bna.l1);
        edit.apply();
        bm3 bm3Var = this.C3;
        UndoView v3 = bm3Var.v3();
        if (!bna.l1) {
            v3.l(0L, 7, null, null);
            K1();
            if (!z || yh3Var == null) {
                return;
            }
            yh3Var.b0();
            yh3Var.invalidate();
            return;
        }
        if (yh3Var != null) {
            bm3Var.g2 = true;
            bm3Var.d1 = true;
            int top = (yh3Var.getTop() - getPaddingTop()) + yh3Var.getMeasuredHeight();
            if (bm3Var.L && !bm3Var.F0.g()) {
                bm3Var.S = true;
                top += bm.M(81.0f);
            }
            A0(0, top, t63.g);
            if (z) {
                bm3Var.f1 = true;
            } else {
                K1();
            }
        }
        v3.l(0L, 6, null, null);
    }

    @Override // hf9
    public final boolean K0(View view) {
        return !(view instanceof zk5) || view.isClickable();
    }

    public final void K1() {
        byte b = bna.l1 ? (byte) 2 : (byte) 0;
        am3 am3Var = this.o3;
        am3Var.w = b;
        fk3 fk3Var = am3Var.n;
        if (fk3Var != null) {
            fk3Var.X = b != 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(bm3.I4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // xeb
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.C3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // an0, hf9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        j28 j28Var;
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
        yh3 yh3Var;
        yh3 yh3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        yh3 yh3Var3;
        float f7;
        float f8;
        int S;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.q3;
        iwb iwbVar = this.o2;
        Paint paint4 = this.r3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, bm.X1(this.q3, getMeasuredWidth(), bm.M(nu9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(nwb.w0(nwb.s9, iwbVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.q3));
            canvas2.drawRect(0.0f, 0.0f, bm.M(nu9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = nwb.j0.getAlpha();
            nwb.j0.setAlpha((int) (this.q3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(bm.M(nu9.getRightPaddingSize()), 0.0f, bm.M(nu9.getRightPaddingSize()) - 1, getMeasuredHeight(), nwb.j0);
            nwb.j0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.t3 != null) {
            if (this.u3 == null) {
                this.u3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.t3.getChildCount(); i8++) {
                View childAt = this.t3.getChildAt(i8);
                if ((childAt instanceof yh3) && childAt.getBottom() > 0) {
                    this.u3.put(((yh3) childAt).getDialogId(), childAt);
                }
            }
        }
        bm3 bm3Var = this.C3;
        float f10 = bm3Var.F ? 0.0f : bm3Var.O;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        yh3 yh3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof yh3) {
                yh3Var = (yh3) childAt2;
                yh3Var.setRightFragmentOpenedProgress(this.q3);
                if (bm.R1()) {
                    yh3Var.setDialogSelected(yh3Var.getDialogId() == bm3Var.r2.a);
                }
                LongSparseArray longSparseArray2 = this.u3;
                if (longSparseArray2 == null || this.t3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(yh3Var.getDialogId());
                    f7 = f12;
                    this.u3.delete(yh3Var.getDialogId());
                    if (view3 != null) {
                        this.t3.getClass();
                        int T = RecyclerView.T(view3);
                        if (T > i9) {
                            i9 = T;
                        }
                        if (T < i10) {
                            i10 = T;
                        }
                        yh3Var.C0 = ((getPaddingTop() + (view3.getTop() - this.t3.getPaddingTop())) - yh3Var.getTop()) * this.q3;
                        f8 = ((float) yh3Var.getTop()) + yh3Var.C0 < f7 ? (yh3Var.getTop() + yh3Var.C0) - f10 : f7;
                        view = childAt2;
                        float X1 = bm.X1(this.q3, yh3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + yh3Var.getTop() + yh3Var.C0;
                        if (X1 > f13) {
                            f13 = X1 - f10;
                        }
                        if (this.l3 && yh3Var.i0(0, true) && (S = RecyclerView.S(yh3Var)) >= 0) {
                            getAdapter().g(S);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (yh3Var.getDialogId() != bm3Var.H3.getCurrentFragmetDialogId()) {
                            yh3Var2 = yh3Var;
                        } else {
                            yh3Var2 = yh3Var;
                            yh3Var = yh3Var4;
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
                if (yh3Var.getDialogId() != bm3Var.H3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                yh3Var = yh3Var4;
                yh3Var2 = null;
            }
            if (this.t3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (yh3Var2 != null) {
                    yh3Var2.h = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    yh3Var3 = yh3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    yh3Var3 = yh3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.q3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (yh3Var3 != null && yh3Var3 != yh3Var) {
                    yh3Var3.C0 = 0.0f;
                    yh3Var3.h = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            yh3Var4 = yh3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (yh3Var4 != null) {
            ImageReceiver imageReceiver = yh3Var4.Y1;
            canvas2.save();
            this.w3 = yh3Var4.getY() + yh3Var4.C0 + imageReceiver.M0;
            yh3Var4.C0 = 0.0f;
            yh3Var4.h = 0.0f;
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
            float interpolation = t63.f.getInterpolation(this.x3);
            if (interpolation != f2) {
                float f16 = this.y3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.w3) < getMeasuredHeight() * 0.4f) {
                        this.w3 = bm.U1(this.y3, this.w3, interpolation);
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
                        float f17 = (-bm.M(5.0f)) * f4;
                        RectF rectF = bm.P;
                        rectF.set((-bm.M(4.0f)) + f17, this.w3 - bm.M(1.0f), bm.M(4.0f) + f17, this.w3 + imageReceiver.O0 + bm.M(1.0f));
                        paint3 = this.v3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.v3 = paint3;
                        }
                        paint3.setColor(nwb.w0(nwb.Di, iwbVar));
                        canvas2.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), this.v3);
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
            float f172 = (-bm.M(5.0f)) * f4;
            RectF rectF2 = bm.P;
            rectF2.set((-bm.M(4.0f)) + f172, this.w3 - bm.M(1.0f), bm.M(4.0f) + f172, this.w3 + imageReceiver.O0 + bm.M(1.0f));
            paint3 = this.v3;
            if (paint3 == null) {
            }
            paint3.setColor(nwb.w0(nwb.Di, iwbVar));
            canvas2.drawRoundRect(rectF2, bm.M(4.0f), bm.M(4.0f), this.v3);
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
                if (view5 instanceof yh3) {
                    this.t3.getClass();
                    int T3 = RecyclerView.T(view5);
                    yh3 yh3Var5 = (yh3) view5;
                    yh3Var5.j0 = false;
                    yh3Var5.x();
                    yh3Var5.j0 = true;
                    yh3Var5.setRightFragmentOpenedProgress(this.q3);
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
            paint.setColor(nwb.w0(nwb.d6, iwbVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof yh3) && ((yh3) childAt3).n) || ((childAt3 instanceof lm3) && ((lm3) childAt3).a)) {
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
        yh3 yh3Var6 = bm3Var.Y0;
        if (yh3Var6 != null && (j28Var = bm3Var.X0) != null) {
            j28Var.a(canvas2, (bm3Var.Y0.getMeasuredHeight() / 2) + yh3Var6.getTop());
        }
        yjc yjcVar = this.A3;
        if (yjcVar == null) {
            i = ((e) bm3Var).currentAccount;
            yjc[] yjcVarArr = yjc.f;
            if (yjcVarArr[i] == null) {
                yjcVarArr[i] = new yjc(i);
            }
            yjcVar = yjcVarArr[i];
            this.A3 = yjcVar;
        }
        yjcVar.a(this);
    }

    @Override // hf9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.C3.O) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // an0, hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof yh3) && ((yh3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return bm3.I4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        am3 am3Var = this.o3;
        if (am3Var.n != null && bm3.I4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            am3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.W1) {
            return false;
        }
        bm3 bm3Var = this.C3;
        if (bm3Var.d1 || this.o3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) bm3Var).actionBar;
            bm3Var.e1 = !aVar.C();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.p3 = getPaddingTop();
        this.C3.A3 = 0.0f;
        this.o3.getClass();
    }

    @Override // an0, hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        am3[] am3VarArr;
        AnimatorSet animatorSet;
        am3 am3Var = this.o3;
        int K0 = am3Var.c.K0();
        bm3 bm3Var = this.C3;
        if (K0 != -1 && am3Var.e.E == 0 && am3Var.c.y < 0 && am3Var.a.getScrollState() != 1) {
            ig9 L = am3Var.a.L(K0);
            if (L == null) {
                L = am3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (am3Var.s == 0 && bm3Var.x3() && am3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.n3 = true;
                am3Var.c.g1(K0, (int) ((top - this.p3) + bm3Var.A3 + 0.0f));
                this.n3 = false;
            }
        } else if (K0 == -1 && this.m3) {
            am3Var.c.g1((am3Var.s == 0 && bm3Var.x3()) ? 1 : 0, (int) bm3Var.O);
        }
        this.n3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) bm3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? bm.m : 0);
        if (bm3Var.L && !bm3Var.P) {
            i3 += bm.M(81.0f);
        }
        if (!bm3Var.P) {
            i3 += bm.M(48.0f);
        }
        this.B3 = 0;
        float o3 = bm3Var.o3(false);
        em3 em3Var = bm3Var.L1;
        float f = em3Var != null ? em3Var.getMetadata().c.a : 0.0f;
        float M = bm.M(50.0f);
        pl3 pl3Var = bm3Var.A0;
        int unreadOnlyBannerHeight = (int) ((M + (pl3Var != null ? pl3Var.getUnreadOnlyBannerHeight() : 0.0f)) * o3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.B3 += unreadOnlyBannerHeight;
        em3 em3Var2 = bm3Var.L1;
        if (em3Var2 != null) {
            int c = (int) em3Var2.c(bm.U1(bm.M(14.0f), bm.M(7.0f), o3));
            i4 += c;
            this.B3 += c;
        }
        int M2 = i4 - bm.M(Math.max(o3, f) * 5.0f);
        this.B3 -= bm.M(Math.max(o3, f) * 5.0f);
        int E2 = bm3Var.E2();
        if (M2 != this.h3 || E2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, E2);
            boolean z = bm3Var.L;
            bo4 bo4Var = am3Var.x;
            if (z) {
                bo4Var.setPaddingTop(M2 - bm.M(81.0f));
            } else {
                bo4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof lm3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.n3 = false;
        if (this.m3 && bm3Var.getMessagesController().T1) {
            if (am3Var.s == 0 && bm3Var.x3()) {
                this.n3 = true;
                ((ra6) getLayoutManager()).g1(1, (int) bm3Var.O);
                this.n3 = false;
            }
            this.m3 = false;
        }
        super.onMeasure(i, i2);
        if (bm3Var.n2 || M2 == 0 || (am3VarArr = bm3Var.f0) == null || am3VarArr.length <= 1 || bm3Var.o3 || (animatorSet = bm3Var.i3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ig9 ig9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.W1) {
            bm3 bm3Var = this.C3;
            if (!bm3Var.d1 && !bm3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                am3 am3Var = this.o3;
                if (action == 1 || action == 3) {
                    c06 c06Var = am3Var.e;
                    if (c06Var.E != 0) {
                        zl3 zl3Var = am3Var.f;
                        if (zl3Var.f) {
                            zl3Var.g = true;
                            if (c06Var.i(null, 4) != 0 && (ig9Var = am3Var.f.e) != null) {
                                View view = ig9Var.a;
                                if (view instanceof yh3) {
                                    yh3 yh3Var = (yh3) view;
                                    long dialogId = yh3Var.getDialogId();
                                    if (gi3.C(dialogId)) {
                                        J1(false, yh3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) bm3Var.getMessagesController().T.f(dialogId);
                                        if (dialog != null) {
                                            if (we2.Y(bm3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                bm3Var.K4(arrayList, dv7.v1, true, false, null);
                                            } else {
                                                i = ((e) bm3Var).currentAccount;
                                                if (bna.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    bm3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                                                    bm3Var.K4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) bm3Var).currentAccount;
                                                    if (bna.m(i2) != 3) {
                                                        i3 = ((e) bm3Var).currentAccount;
                                                        if (bna.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            bm3Var.Q2 = !bm3Var.H3(dialog) ? 1 : 0;
                                                            bm3Var.K4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) bm3Var).currentAccount;
                                                            if (bna.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                bm3Var.K4(arrayList4, dv7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (bm3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) bm3Var).currentAccount;
                                                        bm3Var.R2 = !xi7.s1(i5).p2(dialogId, 0L, null) ? 1 : 0;
                                                        bm3Var.S2 = bm3Var.R2 > 0 ? 0 : 1;
                                                        bm3Var.K4(arrayList5, dv7.o1, true, false, null);
                                                    } else {
                                                        cx7.n(njc.t0).T(dialogId, 3, 0L);
                                                        if (m41.a(bm3Var)) {
                                                            m41.z(bm3Var, 3, 0, null).j();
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
                if (am3Var.s == 0 && ((action == 1 || action == 3) && am3Var.w == 2 && bm3Var.x3() && ((ra6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    yh3 m3 = bm3.m3(am3Var);
                    if (m3 != null) {
                        int M = (int) (bm.M(bna.k1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = m3.getMeasuredHeight() + (m3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - bm3Var.f3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            bm3Var.g2 = true;
                            A0(0, measuredHeight, t63.h);
                            i6 = 2;
                            am3Var.w = (byte) 2;
                        } else {
                            if (am3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    bm3Var.g2 = true;
                                    A0(0, m3.getTop() - paddingTop, t63.h);
                                }
                                if (!bm3Var.h3) {
                                    bm3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    fk3 fk3Var = am3Var.n;
                                    if (fk3Var != null) {
                                        fk3Var.a(true);
                                    }
                                }
                                m3.h0();
                                am3Var.w = (byte) 1;
                                if (bm.D1()) {
                                    bm.j2(kh6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new eq1(this, (byte) 21));
                            ofFloat.setDuration(Math.max(100L, (long) op9.x(getViewOffset(), bm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(t63.h);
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

    @Override // an0, hf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.n3) {
            return;
        }
        super.requestLayout();
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(mf9 mf9Var) {
        super.setAdapter(mf9Var);
        this.m3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.q3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        bm3.I4 = f;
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
