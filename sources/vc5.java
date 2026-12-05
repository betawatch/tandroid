// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vc5 extends td9 {
    public final LongSparseIntArray f3;
    public final /* synthetic */ nd5 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = nd5Var;
        this.f3 = new LongSparseIntArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    @Override // td9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        View view;
        vc5 vc5Var = this;
        nd5 nd5Var = vc5Var.g3;
        RectF rectF = nd5Var.l2;
        LongSparseIntArray longSparseIntArray = nd5Var.n4;
        dd5 dd5Var = nd5Var.M1;
        boolean z = dd5Var.K != Float.MAX_VALUE;
        LongSparseIntArray longSparseIntArray2 = vc5Var.f3;
        longSparseIntArray2.clear();
        for (int i3 = 0; i3 < longSparseIntArray.size(); i3++) {
            longSparseIntArray2.put(longSparseIntArray.keyAt(i3), 1);
        }
        longSparseIntArray.clear();
        int childCount = vc5Var.getChildCount();
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < childCount) {
            View childAt = vc5Var.getChildAt(i4);
            ue9 H = vc5Var.H(childAt);
            if (H == null || (i2 = H.f) == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                i = childCount;
            } else {
                if (i2 == 1) {
                    View view2 = H.a;
                    if (view2 instanceof cg5) {
                        cg5 cg5Var = (cg5) view2;
                        view = childAt;
                        i = childCount;
                        longSparseIntArray.append(cg5Var.getPeerId(), 1);
                        if (longSparseIntArray2.get(cg5Var.getPeerId(), 0) == 0) {
                            z2 = true;
                        } else {
                            longSparseIntArray2.delete(cg5Var.getPeerId());
                        }
                        if (z) {
                            f3 = Math.max(f3, view.getY() + view.getMeasuredHeight());
                            f2 = Math.min(f2, Math.max(0.0f, view.getY()));
                        } else if (!dd5Var.I.contains(H)) {
                            f2 = Math.min(f2, Math.max(0, view.getTop()));
                            f3 = Math.max(f3, view.getBottom());
                        }
                    }
                }
                i = childCount;
                view = childAt;
                if (z) {
                }
            }
            i4++;
            vc5Var = this;
            childCount = i;
        }
        if (longSparseIntArray2.size() > 0) {
            z2 = true;
        }
        if (z2) {
            nd5Var.H1();
        }
        if (z) {
            float f4 = dd5Var.K;
            float f5 = dd5Var.F;
            float f6 = 1.0f - f5;
            f = (f2 * f5) + (f4 * f6);
            f3 = (f3 * f5) + (f6 * dd5Var.J);
        } else {
            f = f2;
        }
        if (f2 != Float.MAX_VALUE) {
            rectF.set((getMeasuredWidth() - (pl.Q1() ? Math.min(pl.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r4, Math.min(getMeasuredHeight() - getTranslationY(), f3));
            canvas.drawRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), nd5Var.s2);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.g3.I4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        dd5 dd5Var = this.g3.M1;
        HashSet hashSet = dd5Var.I;
        nd5 nd5Var = dd5Var.L;
        HashSet hashSet2 = dd5Var.H;
        if (dd5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(dd5Var.q);
            hashSet.clear();
            hashSet.addAll(dd5Var.p);
            dd5Var.J = 0.0f;
            dd5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            vc5 vc5Var = nd5Var.F1;
            int childCount = vc5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = vc5Var.getChildAt(i6);
                ue9 H = vc5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    dd5Var.J = Math.max(dd5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    dd5Var.K = Math.min(dd5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            dd5Var.F = 0.0f;
            vc5Var.invalidate();
        }
    }

    @Override // td9, android.view.View
    public final void setVisibility(int i) {
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof ud5) {
                    this.g3.z0((ud5) childAt, childAt.isAttachedToWindow() && i == 0);
                }
            }
        }
        super.setVisibility(i);
    }
}
