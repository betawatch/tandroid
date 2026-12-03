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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zla extends koa {
    public float v3;
    public float w3;
    public final /* synthetic */ wla x3;
    public final /* synthetic */ xla y3;
    public final /* synthetic */ uoa z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zla(uoa uoaVar, Context context, stb stbVar, wla wlaVar, xla xlaVar) {
        super(context, stbVar);
        this.z3 = uoaVar;
        this.x3 = wlaVar;
        this.y3 = xlaVar;
    }

    @Override // koa
    public final void G1(yoa yoaVar) {
        int messageId = yoaVar.getMessageId();
        wla wlaVar = this.x3;
        if (messageId != wlaVar.J || !yoaVar.c.B()) {
            yoaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!wlaVar.K) {
            wlaVar.L = 0.0f;
            wlaVar.K = true;
        }
        float f = wlaVar.L;
        yoaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
    }

    @Override // koa
    public final boolean H1() {
        return this.z3.r1;
    }

    @Override // koa
    public final boolean I1() {
        return uoa.m0(this.z3.s1);
    }

    @Override // koa
    public final boolean J1() {
        return this == this.x3.h;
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
            ve4.g(e, true);
            return null;
        }
    }

    @Override // mc9
    public final Integer a1(int i) {
        sc9 adapter = getAdapter();
        gna gnaVar = this.z3.T;
        if (adapter == gnaVar && gnaVar.e > 0 && i == gnaVar.d.size() - 1) {
            return 0;
        }
        return super.a1(i);
    }

    @Override // koa, mc9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        View childAt2;
        sc9 adapter = getAdapter();
        uoa uoaVar = this.z3;
        e eVar = uoaVar.y1;
        ena enaVar = uoaVar.f0;
        qla qlaVar = uoaVar.h0;
        wla wlaVar = this.x3;
        if ((adapter == qlaVar || getAdapter() == enaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (uoaVar.r1) {
                if (uoaVar.s1 == (getAdapter() == enaVar ? 8 : 9) && wlaVar.n.getChildCount() > 0 && (childAt2 = wlaVar.n.getChildAt(0)) != null) {
                    wlaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = pl.W1(uoaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != enaVar && getMeasuredWidth() > pl.M(60.0f)) {
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(pl.M(14.0f));
                    this.o3.setColor(wtb.v0(wtb.z6, this.o2));
                }
                int measuredWidth = getMeasuredWidth() - pl.M(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.p3 = new StaticLayout(qf6.M0(uoaVar.n0() ? eVar != null && oe2.V(eVar.getMessagesController().M0(Long.valueOf(-uoaVar.m1))) ? 2131746347 : 2131746343 : 2131746342, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i = 0; i < this.p3.getLineCount(); i++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i));
                    }
                }
                canvas.save();
                ep9.m(this.p3.getHeight() + pl.M(64.0f), 2.0f, top, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
                this.p3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (wlaVar.K) {
            float f = wlaVar.L + 0.010666667f;
            wlaVar.L = f;
            if (f >= 1.0f) {
                wlaVar.L = 0.0f;
                wlaVar.K = false;
                wlaVar.J = 0;
            }
            invalidate();
        }
        ihc ihcVar = this.s3;
        if (ihcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            ihc[] ihcVarArr = ihc.f;
            if (ihcVarArr[currentAccount] == null) {
                ihcVarArr[currentAccount] = new ihc(currentAccount);
            }
            ihcVar = ihcVarArr[currentAccount];
            this.s3 = ihcVar;
        }
        ihcVar.a(this);
        if (uoaVar.r1) {
            return;
        }
        uoaVar.s1 = -1;
    }

    @Override // mc9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.z3.y1;
        if (eVar == null || !eVar.isInPreviewMode()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.v3 = motionEvent.getY();
        if (motionEvent.getAction() == 1) {
            eVar.finishPreviewFragment();
            return true;
        }
        if (motionEvent.getAction() == 2) {
            float f = this.w3 - this.v3;
            eVar.movePreviewFragment(f);
            if (f < 0.0f) {
                this.w3 = this.v3;
            }
        }
        return true;
    }

    @Override // koa
    public final int getAnimateToColumnsCount() {
        return this.z3.t1;
    }

    @Override // koa
    public final float getChangeColumnsProgress() {
        return this.z3.q1;
    }

    @Override // koa
    public final int getColumnsCount() {
        uoa uoaVar = this.z3;
        boolean m0 = uoa.m0(uoaVar.s1);
        int[] iArr = uoaVar.p1;
        return m0 ? iArr[1] : iArr[0];
    }

    @Override // koa
    public final SparseArray getMessageAlphaEnter() {
        return this.z3.U1;
    }

    @Override // koa
    public final ub9 getMovingAdapter() {
        uoa uoaVar = this.z3;
        return uoa.m0(uoaVar.s1) ? uoaVar.A1(uoaVar.s1) : uoaVar.K;
    }

    @Override // koa
    public final ub9 getSupportingAdapter() {
        uoa uoaVar = this.z3;
        return uoa.m0(uoaVar.s1) ? uoaVar.B1(uoaVar.s1) : uoaVar.L;
    }

    @Override // koa
    public final ona getSupportingListView() {
        return this.x3.n;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        uoa uoaVar = this.z3;
        if (z && uoaVar.getSelectedTab() == 11 && (eVar = uoaVar.y1) != null) {
            pl.v1(eVar.getParentActivity().getCurrentFocus());
        }
        uoaVar.D();
        sc9 adapter = getAdapter();
        coa coaVar = uoaVar.Q;
        if (adapter == coaVar) {
            ArrayList arrayList = coaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof md2) {
                    arrayList.add(((md2) childAt).getMessageObject());
                }
            }
            ah7.s1(coaVar.d).i(arrayList, coaVar.s.m1);
        }
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        wla wlaVar = this.x3;
        this.z3.A(wlaVar, wlaVar.h, this.y3);
        if (wlaVar.F == 0) {
            PhotoViewer.r0().r();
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
            ve4.g(e, true);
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
