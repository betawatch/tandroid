// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class wl5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public wl5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(i8d i8dVar) {
        addView(i8dVar);
        this.c.put(i8dVar, new vl5(i8dVar, new w85(this, (byte) 13)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        gg4 gg4Var;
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
            if (((vl5) it.next()).h) {
                i3++;
            }
        }
        if (i3 == 0) {
            i3 = 1;
        }
        if (z3) {
            min = Math.min(cn.M(50.0f) + Math.max((int) ((measuredHeight - (cn.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
            i = (measuredHeight - (i3 * min)) / 2;
        } else {
            int min2 = Math.min(cn.M(50.0f) + Math.max((int) ((measuredWidth2 - (cn.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
            min = cn.M(76.0f);
            i = (measuredWidth2 - (i3 * min2)) / 2;
            measuredWidth2 = min2;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            vl5 vl5Var = (vl5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = vl5Var.h;
            i8d i8dVar = vl5Var.e;
            gg4 gg4Var2 = vl5Var.b;
            ep0 ep0Var = vl5Var.c;
            gg4 gg4Var3 = vl5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - i8dVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - i8dVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - cn.M(76.0f);
                }
                if (z2 || !((z || gg4Var3.h) && ep0Var.f)) {
                    gg4Var3.c(measuredWidth);
                } else {
                    gg4Var3.a(measuredWidth);
                }
                if (z2 || !((z || gg4Var2.h) && ep0Var.f)) {
                    gg4Var2.c(i2);
                } else {
                    gg4Var2.a(i2);
                }
                i4++;
            }
            ep0Var.a(vl5Var.h, !z2 && (z || ((gg4Var = ep0Var.h) != null && gg4Var.h)));
        }
        invalidate();
    }

    public final void c(i8d i8dVar, boolean z, boolean z2) {
        vl5 vl5Var = (vl5) this.c.get(i8dVar);
        if (vl5Var == null || vl5Var.h == z) {
            return;
        }
        vl5Var.h = z;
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(76.0f), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cn.M(76.0f), TLObject.FLAG_30);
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
