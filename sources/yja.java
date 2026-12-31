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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yja extends lla {
    public float u3;
    public float v3;
    public final /* synthetic */ vja w3;
    public final /* synthetic */ wja x3;
    public final /* synthetic */ tla y3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yja(tla tlaVar, Context context, wue wueVar, vja vjaVar, wja wjaVar) {
        super(context, wueVar);
        this.y3 = tlaVar;
        this.w3 = vjaVar;
        this.x3 = wjaVar;
    }

    @Override // lla
    public final void I1(wla wlaVar) {
        int messageId = wlaVar.getMessageId();
        vja vjaVar = this.w3;
        if (messageId != vjaVar.K || !wlaVar.c.A()) {
            wlaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!vjaVar.L) {
            vjaVar.M = 0.0f;
            vjaVar.L = true;
        }
        float f = vjaVar.M;
        wlaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
    }

    public final View L1() {
        try {
            for (Object parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    @Override // rb9
    public final Integer d1(int i) {
        vb9 adapter = getAdapter();
        mka mkaVar = this.y3.J;
        if (adapter == mkaVar && mkaVar.e > 0 && i == mkaVar.d.size() - 1) {
            return 0;
        }
        return super.d1(i);
    }

    @Override // lla, rb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vb9 adapter = getAdapter();
        tla tlaVar = this.y3;
        e eVar = tlaVar.k1;
        lka lkaVar = tlaVar.T;
        vja vjaVar = this.w3;
        if (adapter == lkaVar && getChildCount() > 0) {
            int i = wka.T;
            float d = vjaVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > pm.M(60.0f)) {
                if (this.n3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.n3 = textPaint;
                    textPaint.setTextSize(pm.M(14.0f));
                }
                this.n3.setColor(ave.u0(ave.t6, this.r2));
                int measuredWidth = getMeasuredWidth() - pm.M(60.0f);
                StaticLayout staticLayout = this.o3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.o3 = new StaticLayout(rf6.M0(tlaVar.o0() ? eVar != null && gd2.V(eVar.getMessagesController().O0(Long.valueOf(-tlaVar.c1))) ? 2131746164 : 2131746160 : 2131746159, null), this.n3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.p3 = 0.0f;
                    this.q3 = measuredWidth;
                    for (int i2 = 0; i2 < this.o3.getLineCount(); i2++) {
                        this.p3 = Math.max(this.p3, this.o3.getLineWidth(i2));
                        this.q3 = Math.min(this.q3, this.o3.getLineLeft(i2));
                    }
                }
                canvas.save();
                loa.r(this.o3.getHeight() + pm.M(64.0f), 2.0f, d, ((getWidth() - this.p3) / 2.0f) - this.q3, canvas);
                this.o3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (vjaVar.L) {
            float f = vjaVar.M + 0.010666667f;
            vjaVar.M = f;
            if (f >= 1.0f) {
                vjaVar.M = 0.0f;
                vjaVar.L = false;
                vjaVar.K = 0;
            }
            invalidate();
        }
        mo6 mo6Var = this.r3;
        if (mo6Var == null) {
            int currentAccount = eVar.getCurrentAccount();
            mo6[] mo6VarArr = mo6.n;
            if (mo6VarArr[currentAccount] == null) {
                mo6VarArr[currentAccount] = new mo6(currentAccount, (byte) 2);
            }
            mo6Var = mo6VarArr[currentAccount];
            this.r3 = mo6Var;
        }
        mo6Var.f(this);
    }

    @Override // rb9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.y3.k1;
        if (eVar == null || !eVar.isInPreviewMode()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.u3 = motionEvent.getY();
        if (motionEvent.getAction() == 1) {
            eVar.finishPreviewFragment();
            return true;
        }
        if (motionEvent.getAction() == 2) {
            float f = this.v3 - this.u3;
            eVar.movePreviewFragment(f);
            if (f < 0.0f) {
                this.v3 = this.u3;
            }
        }
        return true;
    }

    @Override // lla
    public final SparseArray getMessageAlphaEnter() {
        return this.y3.F1;
    }

    @Override // lla, rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        vja vjaVar = this.w3;
        this.y3.A(vjaVar, vjaVar.h, this.x3);
        if (vjaVar.y == 0) {
            PhotoViewer.q0().s();
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        bb5 bb5Var;
        int measuredWidth = getMeasuredWidth();
        vja vjaVar = this.w3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (bb5Var = vjaVar.O) != null) {
            bb5Var.c();
        }
        tla.L1(vjaVar, View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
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
            qe4.g(e, true);
        }
        if (i == 4096) {
            View L1 = L1();
            if (L1 != null && L1.canScrollVertically(1) && L1.performAccessibilityAction(i, bundle)) {
            }
            return super.performAccessibilityAction(i, bundle);
        }
        if (i == 8192) {
            if (!canScrollVertically(-1)) {
                View L12 = L1();
                if (L12 != null) {
                    if (L12.canScrollVertically(-1)) {
                    }
                }
            }
        }
        return super.performAccessibilityAction(i, bundle);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        e eVar;
        boolean z = this.M1;
        tla tlaVar = this.y3;
        if (z && tlaVar.getSelectedTab() == 11 && (eVar = tlaVar.k1) != null) {
            pm.x1(eVar.getParentActivity().getCurrentFocus());
        }
        tlaVar.C();
        vb9 adapter = getAdapter();
        ela elaVar = tlaVar.y;
        if (adapter == elaVar) {
            ArrayList arrayList = elaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof hc2) {
                    arrayList.add(((hc2) childAt).getMessageObject());
                }
            }
            gg7.w1(elaVar.d).i(arrayList, elaVar.s.c1);
        }
    }
}
