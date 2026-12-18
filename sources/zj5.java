// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zj5 extends bn9 {
    public final LongSparseIntArray j3;
    public final /* synthetic */ rk5 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj5(rk5 rk5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.k3 = rk5Var;
        this.j3 = new LongSparseIntArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    @Override // bn9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        View view;
        zj5 zj5Var = this;
        rk5 rk5Var = zj5Var.k3;
        RectF rectF = rk5Var.o2;
        LongSparseIntArray longSparseIntArray = rk5Var.q4;
        hk5 hk5Var = rk5Var.P1;
        boolean z = hk5Var.K != Float.MAX_VALUE;
        LongSparseIntArray longSparseIntArray2 = zj5Var.j3;
        longSparseIntArray2.clear();
        for (int i3 = 0; i3 < longSparseIntArray.size(); i3++) {
            longSparseIntArray2.put(longSparseIntArray.keyAt(i3), 1);
        }
        longSparseIntArray.clear();
        int childCount = zj5Var.getChildCount();
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < childCount) {
            View childAt = zj5Var.getChildAt(i4);
            co9 J = zj5Var.J(childAt);
            if (J == null || (i2 = J.f) == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                i = childCount;
            } else {
                if (i2 == 1) {
                    View view2 = J.a;
                    if (view2 instanceof fn5) {
                        fn5 fn5Var = (fn5) view2;
                        view = childAt;
                        i = childCount;
                        longSparseIntArray.append(fn5Var.getPeerId(), 1);
                        if (longSparseIntArray2.get(fn5Var.getPeerId(), 0) == 0) {
                            z2 = true;
                        } else {
                            longSparseIntArray2.delete(fn5Var.getPeerId());
                        }
                        if (z) {
                            f3 = Math.max(f3, view.getY() + view.getMeasuredHeight());
                            f2 = Math.min(f2, Math.max(0.0f, view.getY()));
                        } else if (!hk5Var.I.contains(J)) {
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
            zj5Var = this;
            childCount = i;
        }
        if (longSparseIntArray2.size() > 0) {
            z2 = true;
        }
        if (z2) {
            rk5Var.H1();
        }
        if (z) {
            float f4 = hk5Var.K;
            float f5 = hk5Var.F;
            float f6 = 1.0f - f5;
            f = (f2 * f5) + (f4 * f6);
            f3 = (f3 * f5) + (f6 * hk5Var.J);
        } else {
            f = f2;
        }
        if (f2 != Float.MAX_VALUE) {
            rectF.set((getMeasuredWidth() - (cm.R1() ? Math.min(cm.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r4, Math.min(getMeasuredHeight() - getTranslationY(), f3));
            canvas.drawRoundRect(rectF, cm.M(13.0f), cm.M(13.0f), rk5Var.v2);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.k3.L4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        hk5 hk5Var = this.k3.P1;
        HashSet hashSet = hk5Var.I;
        rk5 rk5Var = hk5Var.L;
        HashSet hashSet2 = hk5Var.H;
        if (hk5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(hk5Var.q);
            hashSet.clear();
            hashSet.addAll(hk5Var.p);
            hk5Var.J = 0.0f;
            hk5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            zj5 zj5Var = rk5Var.I1;
            int childCount = zj5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = zj5Var.getChildAt(i6);
                co9 J = zj5Var.J(childAt);
                if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                    hk5Var.J = Math.max(hk5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    hk5Var.K = Math.min(hk5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            hk5Var.F = 0.0f;
            zj5Var.invalidate();
        }
    }

    @Override // bn9, android.view.View
    public final void setVisibility(int i) {
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof yk5) {
                    this.k3.y0((yk5) childAt, childAt.isAttachedToWindow() && i == 0);
                }
            }
        }
        super.setVisibility(i);
    }
}
