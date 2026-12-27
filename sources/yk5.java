// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yk5 extends oo9 {
    public final LongSparseIntArray i3;
    public final /* synthetic */ pl5 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.j3 = pl5Var;
        this.i3 = new LongSparseIntArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    @Override // oo9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        View view;
        yk5 yk5Var = this;
        pl5 pl5Var = yk5Var.j3;
        RectF rectF = pl5Var.o2;
        LongSparseIntArray longSparseIntArray = pl5Var.q4;
        fl5 fl5Var = pl5Var.P1;
        boolean z = fl5Var.K != Float.MAX_VALUE;
        LongSparseIntArray longSparseIntArray2 = yk5Var.i3;
        longSparseIntArray2.clear();
        for (int i3 = 0; i3 < longSparseIntArray.size(); i3++) {
            longSparseIntArray2.put(longSparseIntArray.keyAt(i3), 1);
        }
        longSparseIntArray.clear();
        int childCount = yk5Var.getChildCount();
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < childCount) {
            View childAt = yk5Var.getChildAt(i4);
            pp9 J = yk5Var.J(childAt);
            if (J == null || (i2 = J.f) == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                i = childCount;
            } else {
                if (i2 == 1) {
                    View view2 = J.a;
                    if (view2 instanceof do5) {
                        do5 do5Var = (do5) view2;
                        view = childAt;
                        i = childCount;
                        longSparseIntArray.append(do5Var.getPeerId(), 1);
                        if (longSparseIntArray2.get(do5Var.getPeerId(), 0) == 0) {
                            z2 = true;
                        } else {
                            longSparseIntArray2.delete(do5Var.getPeerId());
                        }
                        if (z) {
                            f3 = Math.max(f3, view.getY() + view.getMeasuredHeight());
                            f2 = Math.min(f2, Math.max(0.0f, view.getY()));
                        } else if (!fl5Var.I.contains(J)) {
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
            yk5Var = this;
            childCount = i;
        }
        if (longSparseIntArray2.size() > 0) {
            z2 = true;
        }
        if (z2) {
            pl5Var.I1();
        }
        if (z) {
            float f4 = fl5Var.K;
            float f5 = fl5Var.F;
            float f6 = 1.0f - f5;
            f = (f2 * f5) + (f4 * f6);
            f3 = (f3 * f5) + (f6 * fl5Var.J);
        } else {
            f = f2;
        }
        if (f2 != Float.MAX_VALUE) {
            rectF.set((getMeasuredWidth() - (an.S1() ? Math.min(an.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r4, Math.min(getMeasuredHeight() - getTranslationY(), f3));
            canvas.drawRoundRect(rectF, an.M(13.0f), an.M(13.0f), pl5Var.v2);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.j3.L4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        fl5 fl5Var = this.j3.P1;
        HashSet hashSet = fl5Var.I;
        pl5 pl5Var = fl5Var.L;
        HashSet hashSet2 = fl5Var.H;
        if (fl5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(fl5Var.q);
            hashSet.clear();
            hashSet.addAll(fl5Var.p);
            fl5Var.J = 0.0f;
            fl5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            yk5 yk5Var = pl5Var.I1;
            int childCount = yk5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = yk5Var.getChildAt(i6);
                pp9 J = yk5Var.J(childAt);
                if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                    fl5Var.J = Math.max(fl5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    fl5Var.K = Math.min(fl5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            fl5Var.F = 0.0f;
            yk5Var.invalidate();
        }
    }

    @Override // oo9, android.view.View
    public final void setVisibility(int i) {
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof wl5) {
                    this.j3.A0((wl5) childAt, childAt.isAttachedToWindow() && i == 0);
                }
            }
        }
        super.setVisibility(i);
    }
}
