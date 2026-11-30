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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xia extends ila {
    public float v3;
    public float w3;
    public final /* synthetic */ uia x3;
    public final /* synthetic */ via y3;
    public final /* synthetic */ sla z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xia(sla slaVar, Context context, kqb kqbVar, uia uiaVar, via viaVar) {
        super(context, kqbVar);
        this.z3 = slaVar;
        this.x3 = uiaVar;
        this.y3 = viaVar;
    }

    @Override // ila
    public final void C1(vla vlaVar) {
        int messageId = vlaVar.getMessageId();
        uia uiaVar = this.x3;
        if (messageId != uiaVar.J || !vlaVar.c.B()) {
            vlaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!uiaVar.K) {
            uiaVar.L = 0.0f;
            uiaVar.K = true;
        }
        float f = uiaVar.L;
        vlaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
    }

    @Override // ila
    public final boolean D1() {
        return this.z3.r1;
    }

    @Override // ila
    public final boolean E1() {
        return sla.j0(this.z3.s1);
    }

    @Override // ila
    public final boolean F1() {
        return this == this.x3.h;
    }

    public final View G1() {
        try {
            for (Object parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            yc4.g(e, true);
            return null;
        }
    }

    @Override // l99
    public final Integer Z0(int i) {
        r99 adapter = getAdapter();
        eka ekaVar = this.z3.T;
        if (adapter == ekaVar && ekaVar.e > 0 && i == ekaVar.d.size() - 1) {
            return 0;
        }
        return super.Z0(i);
    }

    @Override // ila, l99, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        View childAt2;
        r99 adapter = getAdapter();
        sla slaVar = this.z3;
        e eVar = slaVar.y1;
        cka ckaVar = slaVar.f0;
        nia niaVar = slaVar.h0;
        uia uiaVar = this.x3;
        if ((adapter == niaVar || getAdapter() == ckaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (slaVar.r1) {
                if (slaVar.s1 == (getAdapter() == ckaVar ? 8 : 9) && uiaVar.n.getChildCount() > 0 && (childAt2 = uiaVar.n.getChildAt(0)) != null) {
                    uiaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = gl.V1(slaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != ckaVar && getMeasuredWidth() > gl.M(60.0f)) {
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(gl.M(14.0f));
                    this.o3.setColor(pqb.v0(pqb.z6, this.o2));
                }
                int measuredWidth = getMeasuredWidth() - gl.M(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.p3 = new StaticLayout(sc6.M0(slaVar.k0() ? eVar != null && fd2.V(eVar.getMessagesController().M0(Long.valueOf(-slaVar.m1))) ? 2131746352 : 2131746348 : 2131746347, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i = 0; i < this.p3.getLineCount(); i++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i));
                    }
                }
                canvas.save();
                ck9.n(this.p3.getHeight() + gl.M(64.0f), 2.0f, top, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
                this.p3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (uiaVar.K) {
            float f = uiaVar.L + 0.010666667f;
            uiaVar.L = f;
            if (f >= 1.0f) {
                uiaVar.L = 0.0f;
                uiaVar.K = false;
                uiaVar.J = 0;
            }
            invalidate();
        }
        zdc zdcVar = this.s3;
        if (zdcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            zdc[] zdcVarArr = zdc.f;
            if (zdcVarArr[currentAccount] == null) {
                zdcVarArr[currentAccount] = new zdc(currentAccount);
            }
            zdcVar = zdcVarArr[currentAccount];
            this.s3 = zdcVar;
        }
        zdcVar.a(this);
        if (slaVar.r1) {
            return;
        }
        slaVar.s1 = -1;
    }

    @Override // l99, android.view.ViewGroup, android.view.View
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

    @Override // ila
    public final int getAnimateToColumnsCount() {
        return this.z3.t1;
    }

    @Override // ila
    public final float getChangeColumnsProgress() {
        return this.z3.q1;
    }

    @Override // ila
    public final int getColumnsCount() {
        sla slaVar = this.z3;
        boolean j0 = sla.j0(slaVar.s1);
        int[] iArr = slaVar.p1;
        return j0 ? iArr[1] : iArr[0];
    }

    @Override // ila
    public final SparseArray getMessageAlphaEnter() {
        return this.z3.S1;
    }

    @Override // ila
    public final t89 getMovingAdapter() {
        sla slaVar = this.z3;
        return sla.j0(slaVar.s1) ? slaVar.v1(slaVar.s1) : slaVar.K;
    }

    @Override // ila
    public final t89 getSupportingAdapter() {
        sla slaVar = this.z3;
        return sla.j0(slaVar.s1) ? slaVar.w1(slaVar.s1) : slaVar.L;
    }

    @Override // ila
    public final mka getSupportingListView() {
        return this.x3.n;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        sla slaVar = this.z3;
        if (z && slaVar.getSelectedTab() == 11 && (eVar = slaVar.y1) != null) {
            gl.u1(eVar.getParentActivity().getCurrentFocus());
        }
        slaVar.C();
        r99 adapter = getAdapter();
        bla blaVar = slaVar.Q;
        if (adapter == blaVar) {
            ArrayList arrayList = blaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof ec2) {
                    arrayList.add(((ec2) childAt).getMessageObject());
                }
            }
            ce7.s1(blaVar.d).i(arrayList, blaVar.s.m1);
        }
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        uia uiaVar = this.x3;
        this.z3.z(uiaVar, uiaVar.h, this.y3);
        if (uiaVar.F == 0) {
            PhotoViewer.q0().r();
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
            yc4.g(e, true);
        }
        if (i == 4096) {
            View G1 = G1();
            if (G1 != null && G1.canScrollVertically(1) && G1.performAccessibilityAction(i, bundle)) {
            }
            return super.performAccessibilityAction(i, bundle);
        }
        if (i == 8192) {
            if (!canScrollVertically(-1)) {
                View G12 = G1();
                if (G12 != null) {
                    if (G12.canScrollVertically(-1)) {
                    }
                }
            }
        }
        return super.performAccessibilityAction(i, bundle);
        return true;
    }
}
