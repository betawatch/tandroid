// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vc9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ yd9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ wc9 d;
    public final /* synthetic */ p07 e;

    public vc9(p07 p07Var, yd9 yd9Var, ArrayList arrayList, boolean z, wc9 wc9Var) {
        this.e = p07Var;
        this.a = yd9Var;
        this.b = arrayList;
        this.c = z;
        this.d = wc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        p07 p07Var = this.e;
        HashMap hashMap = (HashMap) p07Var.w;
        td9 td9Var = (td9) p07Var.e;
        td9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        td9Var.G0();
        int childCount = td9Var.getChildCount();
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
            View childAt = td9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof so5) {
                ((so5) childAt).b(true, false);
            }
            yd9 yd9Var = this.a;
            if (yd9Var != null && (yd9Var.b || p07Var.c)) {
                td9Var.getClass();
                long c = yd9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof so5) {
                        ((so5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    u5f u5fVar = (u5f) p07Var.r;
                    if (u5fVar != null) {
                        u5fVar.d(view2);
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
                td9Var.addView(view3);
                ((g96) p07Var.f).L(view3);
            }
            if (view3 instanceof so5) {
                ((so5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        u5f u5fVar2 = (u5f) p07Var.r;
        if (u5fVar2 != null) {
            u5fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = td9Var.getHeight() - i17;
                height = i12 - td9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = td9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) p07Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) p07Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        p07Var.h = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new k12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) p07Var.h).addListener(new ik8(this, arrayList2, (byte) 6));
        if (!p07Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / td9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) p07Var.h).setDuration(min);
            ((ValueAnimator) p07Var.h).setInterpolator(j63.h);
        } else if (z) {
            ((ValueAnimator) p07Var.h).setDuration(150L);
            ((ValueAnimator) p07Var.h).setInterpolator(j63.g);
        } else {
            long measuredHeight2 = (long) (((i18 / td9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) p07Var.h).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) p07Var.h).setInterpolator(j63.h);
        }
        ((ValueAnimator) p07Var.h).start();
    }
}
