// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wk5 extends pn9 {
    public final LongSparseIntArray i3;
    public final /* synthetic */ nl5 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk5(nl5 nl5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.j3 = nl5Var;
        this.i3 = new LongSparseIntArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    @Override // pn9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        View view;
        wk5 wk5Var = this;
        nl5 nl5Var = wk5Var.j3;
        RectF rectF = nl5Var.o2;
        LongSparseIntArray longSparseIntArray = nl5Var.q4;
        dl5 dl5Var = nl5Var.P1;
        boolean z = dl5Var.K != Float.MAX_VALUE;
        LongSparseIntArray longSparseIntArray2 = wk5Var.i3;
        longSparseIntArray2.clear();
        for (int i3 = 0; i3 < longSparseIntArray.size(); i3++) {
            longSparseIntArray2.put(longSparseIntArray.keyAt(i3), 1);
        }
        longSparseIntArray.clear();
        int childCount = wk5Var.getChildCount();
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < childCount) {
            View childAt = wk5Var.getChildAt(i4);
            qo9 J = wk5Var.J(childAt);
            if (J == null || (i2 = J.f) == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                i = childCount;
            } else {
                if (i2 == 1) {
                    View view2 = J.a;
                    if (view2 instanceof bo5) {
                        bo5 bo5Var = (bo5) view2;
                        view = childAt;
                        i = childCount;
                        longSparseIntArray.append(bo5Var.getPeerId(), 1);
                        if (longSparseIntArray2.get(bo5Var.getPeerId(), 0) == 0) {
                            z2 = true;
                        } else {
                            longSparseIntArray2.delete(bo5Var.getPeerId());
                        }
                        if (z) {
                            f3 = Math.max(f3, view.getY() + view.getMeasuredHeight());
                            f2 = Math.min(f2, Math.max(0.0f, view.getY()));
                        } else if (!dl5Var.I.contains(J)) {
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
            wk5Var = this;
            childCount = i;
        }
        if (longSparseIntArray2.size() > 0) {
            z2 = true;
        }
        if (z2) {
            nl5Var.I1();
        }
        if (z) {
            float f4 = dl5Var.K;
            float f5 = dl5Var.F;
            float f6 = 1.0f - f5;
            f = (f2 * f5) + (f4 * f6);
            f3 = (f3 * f5) + (f6 * dl5Var.J);
        } else {
            f = f2;
        }
        if (f2 != Float.MAX_VALUE) {
            rectF.set((getMeasuredWidth() - (an.S1() ? Math.min(an.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r4, Math.min(getMeasuredHeight() - getTranslationY(), f3));
            canvas.drawRoundRect(rectF, an.M(13.0f), an.M(13.0f), nl5Var.v2);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.j3.L4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        dl5 dl5Var = this.j3.P1;
        HashSet hashSet = dl5Var.I;
        nl5 nl5Var = dl5Var.L;
        HashSet hashSet2 = dl5Var.H;
        if (dl5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(dl5Var.q);
            hashSet.clear();
            hashSet.addAll(dl5Var.p);
            dl5Var.J = 0.0f;
            dl5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            wk5 wk5Var = nl5Var.I1;
            int childCount = wk5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = wk5Var.getChildAt(i6);
                qo9 J = wk5Var.J(childAt);
                if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                    dl5Var.J = Math.max(dl5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    dl5Var.K = Math.min(dl5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            dl5Var.F = 0.0f;
            wk5Var.invalidate();
        }
    }

    @Override // pn9, android.view.View
    public final void setVisibility(int i) {
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof ul5) {
                    this.j3.A0((ul5) childAt, childAt.isAttachedToWindow() && i == 0);
                }
            }
        }
        super.setVisibility(i);
    }
}
