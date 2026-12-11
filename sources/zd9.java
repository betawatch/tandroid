// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zd9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ df9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ae9 d;
    public final /* synthetic */ n17 e;

    public zd9(n17 n17Var, df9 df9Var, ArrayList arrayList, boolean z, ae9 ae9Var) {
        this.e = n17Var;
        this.a = df9Var;
        this.b = arrayList;
        this.c = z;
        this.d = ae9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        n17 n17Var = this.e;
        HashMap hashMap = (HashMap) n17Var.k;
        ye9 ye9Var = (ye9) n17Var.e;
        ye9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        ye9Var.G0();
        int childCount = ye9Var.getChildCount();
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
            View childAt = ye9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof bq5) {
                ((bq5) childAt).b(true, false);
            }
            df9 df9Var = this.a;
            if (df9Var != null && (df9Var.b || n17Var.c)) {
                ye9Var.getClass();
                long c = df9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof bq5) {
                        ((bq5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    k6f k6fVar = (k6f) n17Var.i;
                    if (k6fVar != null) {
                        k6fVar.d(view2);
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
                ye9Var.addView(view3);
                ((pa6) n17Var.f).L(view3);
            }
            if (view3 instanceof bq5) {
                ((bq5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        k6f k6fVar2 = (k6f) n17Var.i;
        if (k6fVar2 != null) {
            k6fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = ye9Var.getHeight() - i17;
                height = i12 - ye9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = ye9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) n17Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) n17Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        n17Var.g = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new p12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) n17Var.g).addListener(new hj8(this, arrayList2, (byte) 7));
        if (!n17Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / ye9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) n17Var.g).setDuration(min);
            ((ValueAnimator) n17Var.g).setInterpolator(r63.h);
        } else if (z) {
            ((ValueAnimator) n17Var.g).setDuration(150L);
            ((ValueAnimator) n17Var.g).setInterpolator(r63.g);
        } else {
            long measuredHeight2 = (long) (((i18 / ye9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) n17Var.g).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) n17Var.g).setInterpolator(r63.h);
        }
        ((ValueAnimator) n17Var.g).start();
    }
}
