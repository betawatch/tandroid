// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wn9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ zo9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ xn9 d;
    public final /* synthetic */ r97 e;

    public wn9(r97 r97Var, zo9 zo9Var, ArrayList arrayList, boolean z, xn9 xn9Var) {
        this.e = r97Var;
        this.a = zo9Var;
        this.b = arrayList;
        this.c = z;
        this.d = xn9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        r97 r97Var = this.e;
        HashMap hashMap = (HashMap) r97Var.k;
        uo9 uo9Var = (uo9) r97Var.e;
        uo9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        uo9Var.I0();
        int childCount = uo9Var.getChildCount();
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
            View childAt = uo9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof ax5) {
                ((ax5) childAt).b(true, false);
            }
            zo9 zo9Var = this.a;
            if (zo9Var != null && (zo9Var.b || r97Var.c)) {
                uo9Var.getClass();
                long c = zo9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof ax5) {
                        ((ax5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    bmf bmfVar = (bmf) r97Var.i;
                    if (bmfVar != null) {
                        bmfVar.d(view2);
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
                uo9Var.addView(view3);
                ((di6) r97Var.f).L(view3);
            }
            if (view3 instanceof ax5) {
                ((ax5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        bmf bmfVar2 = (bmf) r97Var.i;
        if (bmfVar2 != null) {
            bmfVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = uo9Var.getHeight() - i17;
                height = i12 - uo9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = uo9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) r97Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) r97Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        r97Var.g = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new o32(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) r97Var.g).addListener(new fh8(this, arrayList2, (byte) 8));
        if (!r97Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / uo9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) r97Var.g).setDuration(min);
            ((ValueAnimator) r97Var.g).setInterpolator(m93.h);
        } else if (z) {
            ((ValueAnimator) r97Var.g).setDuration(150L);
            ((ValueAnimator) r97Var.g).setInterpolator(m93.g);
        } else {
            long measuredHeight2 = (long) (((i18 / uo9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) r97Var.g).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) r97Var.g).setInterpolator(m93.h);
        }
        ((ValueAnimator) r97Var.g).start();
    }
}
