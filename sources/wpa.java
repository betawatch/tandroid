// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wpa extends jsa {
    public final /* synthetic */ tsa A3;
    public float w3;
    public float x3;
    public final /* synthetic */ tpa y3;
    public final /* synthetic */ upa z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wpa(tsa tsaVar, Context context, cyb cybVar, tpa tpaVar, upa upaVar) {
        super(context, cybVar);
        this.A3 = tsaVar;
        this.y3 = tpaVar;
        this.z3 = upaVar;
    }

    @Override // jsa
    public final void G1(wsa wsaVar) {
        int messageId = wsaVar.getMessageId();
        tpa tpaVar = this.y3;
        if (messageId != tpaVar.J || !wsaVar.c.B()) {
            wsaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!tpaVar.K) {
            tpaVar.L = 0.0f;
            tpaVar.K = true;
        }
        float f = tpaVar.L;
        wsaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
    }

    @Override // jsa
    public final boolean H1() {
        return this.A3.r1;
    }

    @Override // jsa
    public final boolean I1() {
        return tsa.m0(this.A3.s1);
    }

    @Override // jsa
    public final boolean J1() {
        return this == this.y3.h;
    }

    public final View K1() {
        try {
            for (Object parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            cg4.g(e, true);
            return null;
        }
    }

    @Override // gg9
    public final Integer c1(int i) {
        lg9 adapter = getAdapter();
        era eraVar = this.A3.T;
        if (adapter == eraVar && eraVar.e > 0 && i == eraVar.d.size() - 1) {
            return 0;
        }
        return super.c1(i);
    }

    @Override // jsa, gg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        View childAt2;
        lg9 adapter = getAdapter();
        tsa tsaVar = this.A3;
        e eVar = tsaVar.y1;
        bra braVar = tsaVar.f0;
        mpa mpaVar = tsaVar.h0;
        tpa tpaVar = this.y3;
        if ((adapter == mpaVar || getAdapter() == braVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.T(childAt) == 0) {
            int top = childAt.getTop();
            if (tsaVar.r1) {
                if (tsaVar.s1 == (getAdapter() == braVar ? 8 : 9) && tpaVar.n.getChildCount() > 0 && (childAt2 = tpaVar.n.getChildAt(0)) != null) {
                    tpaVar.n.getClass();
                    if (RecyclerView.T(childAt2) == 0) {
                        top = bm.X1(tsaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != braVar && getMeasuredWidth() > bm.M(60.0f)) {
                if (this.p3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.p3 = textPaint;
                    textPaint.setTextSize(bm.M(14.0f));
                }
                this.p3.setColor(gyb.u0(gyb.t6, this.o2));
                int measuredWidth = getMeasuredWidth() - bm.M(60.0f);
                StaticLayout staticLayout = this.q3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.q3 = new StaticLayout(ki6.M0(tsaVar.n0() ? eVar != null && bf2.V(eVar.getMessagesController().M0(Long.valueOf(-tsaVar.m1))) ? 2131746275 : 2131746271 : 2131746270, null), this.p3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.r3 = 0.0f;
                    this.s3 = measuredWidth;
                    for (int i = 0; i < this.q3.getLineCount(); i++) {
                        this.r3 = Math.max(this.r3, this.q3.getLineWidth(i));
                        this.s3 = Math.min(this.s3, this.q3.getLineLeft(i));
                    }
                }
                canvas.save();
                ss9.m(this.q3.getHeight() + bm.M(64.0f), 2.0f, top, ((getWidth() - this.r3) / 2.0f) - this.s3, canvas);
                this.q3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (tpaVar.K) {
            float f = tpaVar.L + 0.010666667f;
            tpaVar.L = f;
            if (f >= 1.0f) {
                tpaVar.L = 0.0f;
                tpaVar.K = false;
                tpaVar.J = 0;
            }
            invalidate();
        }
        slc slcVar = this.t3;
        if (slcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            slc[] slcVarArr = slc.f;
            if (slcVarArr[currentAccount] == null) {
                slcVarArr[currentAccount] = new slc(currentAccount);
            }
            slcVar = slcVarArr[currentAccount];
            this.t3 = slcVar;
        }
        slcVar.a(this);
        if (tsaVar.r1) {
            return;
        }
        tsaVar.s1 = -1;
    }

    @Override // gg9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.A3.y1;
        if (eVar == null || !eVar.isInPreviewMode()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.w3 = motionEvent.getY();
        if (motionEvent.getAction() == 1) {
            eVar.finishPreviewFragment();
            return true;
        }
        if (motionEvent.getAction() == 2) {
            float f = this.x3 - this.w3;
            eVar.movePreviewFragment(f);
            if (f < 0.0f) {
                this.x3 = this.w3;
            }
        }
        return true;
    }

    @Override // jsa
    public final int getAnimateToColumnsCount() {
        return this.A3.t1;
    }

    @Override // jsa
    public final float getChangeColumnsProgress() {
        return this.A3.q1;
    }

    @Override // jsa
    public final int getColumnsCount() {
        tsa tsaVar = this.A3;
        boolean m0 = tsa.m0(tsaVar.s1);
        int[] iArr = tsaVar.p1;
        return m0 ? iArr[1] : iArr[0];
    }

    @Override // jsa
    public final SparseArray getMessageAlphaEnter() {
        return this.A3.U1;
    }

    @Override // jsa
    public final of9 getMovingAdapter() {
        tsa tsaVar = this.A3;
        return tsa.m0(tsaVar.s1) ? tsaVar.A1(tsaVar.s1) : tsaVar.K;
    }

    @Override // jsa
    public final of9 getSupportingAdapter() {
        tsa tsaVar = this.A3;
        return tsa.m0(tsaVar.s1) ? tsaVar.B1(tsaVar.s1) : tsaVar.L;
    }

    @Override // jsa
    public final mra getSupportingListView() {
        return this.y3.n;
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        tpa tpaVar = this.y3;
        this.A3.A(tpaVar, tpaVar.h, this.z3);
        if (tpaVar.F == 0) {
            PhotoViewer.r0().r();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        e eVar;
        boolean z = this.J1;
        tsa tsaVar = this.A3;
        if (z && tsaVar.getSelectedTab() == 11 && (eVar = tsaVar.y1) != null) {
            bm.w1(eVar.getParentActivity().getCurrentFocus());
        }
        tsaVar.D();
        lg9 adapter = getAdapter();
        csa csaVar = tsaVar.Q;
        if (adapter == csaVar) {
            ArrayList arrayList = csaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof yd2) {
                    arrayList.add(((yd2) childAt).getMessageObject());
                }
            }
            oj7.s1(csaVar.d).i(arrayList, csaVar.s.m1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0033, code lost:
    
        if (r2.performAccessibilityAction(r4, r5) != false) goto L26;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        try {
        } catch (Exception e) {
            cg4.g(e, true);
        }
        if (i == 4096) {
            View K1 = K1();
            if (K1 != null && K1.canScrollVertically(1) && K1.performAccessibilityAction(i, bundle)) {
            }
            return super.performAccessibilityAction(i, bundle);
        }
        if (i == 8192) {
            if (!canScrollVertically(-1)) {
                View K12 = K1();
                if (K12 != null) {
                    if (K12.canScrollVertically(-1)) {
                    }
                }
            }
        }
        return super.performAccessibilityAction(i, bundle);
        return true;
    }
}
