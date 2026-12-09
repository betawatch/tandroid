// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class ze5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public ze5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(bvc bvcVar) {
        addView(bvcVar);
        this.c.put(bvcVar, new ye5(bvcVar, new k75(this, (byte) 6)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        bb4 bb4Var;
        int measuredWidth;
        int i2;
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        boolean z3 = measuredWidth2 <= measuredHeight;
        if (measuredWidth2 <= 0 || measuredHeight <= 0) {
            return;
        }
        LinkedHashMap linkedHashMap = this.c;
        Iterator it = linkedHashMap.values().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (((ye5) it.next()).h) {
                i3++;
            }
        }
        if (i3 == 0) {
            i3 = 1;
        }
        if (z3) {
            min = Math.min(bm.M(50.0f) + Math.max((int) ((measuredHeight - (bm.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
            i = (measuredHeight - (i3 * min)) / 2;
        } else {
            int min2 = Math.min(bm.M(50.0f) + Math.max((int) ((measuredWidth2 - (bm.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
            min = bm.M(76.0f);
            i = (measuredWidth2 - (i3 * min2)) / 2;
            measuredWidth2 = min2;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            ye5 ye5Var = (ye5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = ye5Var.h;
            bvc bvcVar = ye5Var.e;
            bb4 bb4Var2 = ye5Var.b;
            nn0 nn0Var = ye5Var.c;
            bb4 bb4Var3 = ye5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - bvcVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - bvcVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - bm.M(76.0f);
                }
                if (z2 || !((z || bb4Var3.h) && nn0Var.f)) {
                    bb4Var3.c(measuredWidth);
                } else {
                    bb4Var3.a(measuredWidth);
                }
                if (z2 || !((z || bb4Var2.h) && nn0Var.f)) {
                    bb4Var2.c(i2);
                } else {
                    bb4Var2.a(i2);
                }
                i4++;
            }
            nn0Var.a(ye5Var.h, !z2 && (z || ((bb4Var = nn0Var.h) != null && bb4Var.h)));
        }
        invalidate();
    }

    public final void c(bvc bvcVar, boolean z, boolean z2) {
        ye5 ye5Var = (ye5) this.c.get(bvcVar);
        if (ye5Var == null || ye5Var.h == z) {
            return;
        }
        ye5Var.h = z;
        b(z2, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(76.0f), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(bm.M(76.0f), TLObject.FLAG_30);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).measure(makeMeasureSpec, makeMeasureSpec2);
        }
        if (this.a == size && this.b == size2) {
            b(true, false);
            return;
        }
        b(false, true);
        this.a = size;
        this.b = size2;
    }
}
