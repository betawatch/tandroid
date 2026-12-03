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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xla extends joa {
    public float v3;
    public float w3;
    public final /* synthetic */ ula x3;
    public final /* synthetic */ vla y3;
    public final /* synthetic */ toa z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xla(toa toaVar, Context context, rtb rtbVar, ula ulaVar, vla vlaVar) {
        super(context, rtbVar);
        this.z3 = toaVar;
        this.x3 = ulaVar;
        this.y3 = vlaVar;
    }

    @Override // joa
    public final void G1(xoa xoaVar) {
        int messageId = xoaVar.getMessageId();
        ula ulaVar = this.x3;
        if (messageId != ulaVar.J || !xoaVar.c.B()) {
            xoaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!ulaVar.K) {
            ulaVar.L = 0.0f;
            ulaVar.K = true;
        }
        float f = ulaVar.L;
        xoaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
    }

    @Override // joa
    public final boolean H1() {
        return this.z3.r1;
    }

    @Override // joa
    public final boolean I1() {
        return toa.j0(this.z3.s1);
    }

    @Override // joa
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
            ue4.g(e, true);
            return null;
        }
    }

    @Override // lc9
    public final Integer a1(int i) {
        rc9 adapter = getAdapter();
        ena enaVar = this.z3.T;
        if (adapter == enaVar && enaVar.e > 0 && i == enaVar.d.size() - 1) {
            return 0;
        }
        return super.a1(i);
    }

    @Override // joa, lc9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        View childAt2;
        rc9 adapter = getAdapter();
        toa toaVar = this.z3;
        e eVar = toaVar.y1;
        cna cnaVar = toaVar.f0;
        ola olaVar = toaVar.h0;
        ula ulaVar = this.x3;
        if ((adapter == olaVar || getAdapter() == cnaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (toaVar.r1) {
                if (toaVar.s1 == (getAdapter() == cnaVar ? 8 : 9) && ulaVar.n.getChildCount() > 0 && (childAt2 = ulaVar.n.getChildAt(0)) != null) {
                    ulaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = ol.V1(toaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != cnaVar && getMeasuredWidth() > ol.M(60.0f)) {
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(ol.M(14.0f));
                    this.o3.setColor(wtb.v0(wtb.z6, this.o2));
                }
                int measuredWidth = getMeasuredWidth() - ol.M(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.p3 = new StaticLayout(of6.M0(toaVar.k0() ? eVar != null && ne2.V(eVar.getMessagesController().M0(Long.valueOf(-toaVar.m1))) ? 2131746347 : 2131746343 : 2131746342, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i = 0; i < this.p3.getLineCount(); i++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i));
                    }
                }
                canvas.save();
                cn9.n(this.p3.getHeight() + ol.M(64.0f), 2.0f, top, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
                this.p3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (ulaVar.K) {
            float f = ulaVar.L + 0.010666667f;
            ulaVar.L = f;
            if (f >= 1.0f) {
                ulaVar.L = 0.0f;
                ulaVar.K = false;
                ulaVar.J = 0;
            }
            invalidate();
        }
        hhc hhcVar = this.s3;
        if (hhcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            hhc[] hhcVarArr = hhc.f;
            if (hhcVarArr[currentAccount] == null) {
                hhcVarArr[currentAccount] = new hhc(currentAccount);
            }
            hhcVar = hhcVarArr[currentAccount];
            this.s3 = hhcVar;
        }
        hhcVar.a(this);
        if (toaVar.r1) {
            return;
        }
        toaVar.s1 = -1;
    }

    @Override // lc9, android.view.ViewGroup, android.view.View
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

    @Override // joa
    public final int getAnimateToColumnsCount() {
        return this.z3.t1;
    }

    @Override // joa
    public final float getChangeColumnsProgress() {
        return this.z3.q1;
    }

    @Override // joa
    public final int getColumnsCount() {
        toa toaVar = this.z3;
        boolean j0 = toa.j0(toaVar.s1);
        int[] iArr = toaVar.p1;
        return j0 ? iArr[1] : iArr[0];
    }

    @Override // joa
    public final SparseArray getMessageAlphaEnter() {
        return this.z3.S1;
    }

    @Override // joa
    public final tb9 getMovingAdapter() {
        toa toaVar = this.z3;
        return toa.j0(toaVar.s1) ? toaVar.v1(toaVar.s1) : toaVar.K;
    }

    @Override // joa
    public final tb9 getSupportingAdapter() {
        toa toaVar = this.z3;
        return toa.j0(toaVar.s1) ? toaVar.w1(toaVar.s1) : toaVar.L;
    }

    @Override // joa
    public final mna getSupportingListView() {
        return this.x3.n;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        toa toaVar = this.z3;
        if (z && toaVar.getSelectedTab() == 11 && (eVar = toaVar.y1) != null) {
            ol.u1(eVar.getParentActivity().getCurrentFocus());
        }
        toaVar.C();
        rc9 adapter = getAdapter();
        boa boaVar = toaVar.Q;
        if (adapter == boaVar) {
            ArrayList arrayList = boaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof ld2) {
                    arrayList.add(((ld2) childAt).getMessageObject());
                }
            }
            yg7.s1(boaVar.d).i(arrayList, boaVar.s.m1);
        }
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ula ulaVar = this.x3;
        this.z3.z(ulaVar, ulaVar.h, this.y3);
        if (ulaVar.F == 0) {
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
            ue4.g(e, true);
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
