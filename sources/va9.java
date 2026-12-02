// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class va9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ cc9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ wa9 d;
    public final /* synthetic */ kz6 e;

    public va9(kz6 kz6Var, cc9 cc9Var, ArrayList arrayList, boolean z, wa9 wa9Var) {
        this.e = kz6Var;
        this.a = cc9Var;
        this.b = arrayList;
        this.c = z;
        this.d = wa9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        kz6 kz6Var = this.e;
        HashMap hashMap = (HashMap) kz6Var.w;
        ub9 ub9Var = (ub9) kz6Var.e;
        ub9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        ub9Var.G0();
        int childCount = ub9Var.getChildCount();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        boolean z = false;
        while (true) {
            arrayList = this.b;
            if (i10 >= childCount) {
                break;
            }
            View childAt = ub9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof pn5) {
                ((pn5) childAt).b(true, false);
            }
            cc9 cc9Var = this.a;
            if (cc9Var != null && (cc9Var.b || kz6Var.c)) {
                ub9Var.getClass();
                long c = cc9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof pn5) {
                        ((pn5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    a3f a3fVar = (a3f) kz6Var.r;
                    if (a3fVar != null) {
                        a3fVar.d(view2);
                    }
                    int top = childAt.getTop() - view2.getTop();
                    if (top != 0) {
                        i13 = top;
                    }
                    z = true;
                }
            }
            i10++;
        }
        hashMap.clear();
        int size = arrayList.size();
        int i14 = 0;
        int i15 = 0;
        int i16 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        while (i15 < size) {
            Object obj = arrayList.get(i15);
            i15++;
            View view3 = (View) obj;
            int bottom = view3.getBottom();
            int top2 = view3.getTop();
            if (bottom > i14) {
                i14 = bottom;
            }
            if (top2 < i16) {
                i16 = top2;
            }
            if (view3.getParent() == null) {
                ub9Var.addView(view3);
                ((a86) kz6Var.f).L(view3);
            }
            if (view3 instanceof pn5) {
                ((pn5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        a3f a3fVar2 = (a3f) kz6Var.r;
        if (a3fVar2 != null) {
            a3fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = ub9Var.getHeight() - i17;
                height = i12 - ub9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = ub9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) kz6Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) kz6Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        kz6Var.h = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new x02(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) kz6Var.h).addListener(new ki8(this, arrayList2, (byte) 6));
        if (!kz6Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / ub9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) kz6Var.h).setDuration(min);
            ((ValueAnimator) kz6Var.h).setInterpolator(q53.h);
        } else if (z) {
            ((ValueAnimator) kz6Var.h).setDuration(150L);
            ((ValueAnimator) kz6Var.h).setInterpolator(q53.g);
        } else {
            long measuredHeight2 = (long) (((i18 / ub9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) kz6Var.h).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) kz6Var.h).setInterpolator(q53.h);
        }
        ((ValueAnimator) kz6Var.h).start();
    }
}
