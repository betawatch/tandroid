// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class vd5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public vd5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(juc jucVar) {
        addView(jucVar);
        this.c.put(jucVar, new ud5(jucVar, new dd5(this, (byte) 2)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        xa4 xa4Var;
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
            if (((ud5) it.next()).h) {
                i3++;
            }
        }
        if (i3 == 0) {
            i3 = 1;
        }
        if (z3) {
            min = Math.min(ul.M(50.0f) + Math.max((int) ((measuredHeight - (ul.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
            i = (measuredHeight - (i3 * min)) / 2;
        } else {
            int min2 = Math.min(ul.M(50.0f) + Math.max((int) ((measuredWidth2 - (ul.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
            min = ul.M(76.0f);
            i = (measuredWidth2 - (i3 * min2)) / 2;
            measuredWidth2 = min2;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            ud5 ud5Var = (ud5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = ud5Var.h;
            juc jucVar = ud5Var.e;
            xa4 xa4Var2 = ud5Var.b;
            in0 in0Var = ud5Var.c;
            xa4 xa4Var3 = ud5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - jucVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - jucVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - ul.M(76.0f);
                }
                if (z2 || !((z || xa4Var3.h) && in0Var.f)) {
                    xa4Var3.c(measuredWidth);
                } else {
                    xa4Var3.a(measuredWidth);
                }
                if (z2 || !((z || xa4Var2.h) && in0Var.f)) {
                    xa4Var2.c(i2);
                } else {
                    xa4Var2.a(i2);
                }
                i4++;
            }
            in0Var.a(ud5Var.h, !z2 && (z || ((xa4Var = in0Var.h) != null && xa4Var.h)));
        }
        invalidate();
    }

    public final void c(juc jucVar, boolean z, boolean z2) {
        ud5 ud5Var = (ud5) this.c.get(jucVar);
        if (ud5Var == null || ud5Var.h == z) {
            return;
        }
        ud5Var.h = z;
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ul.M(76.0f), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ul.M(76.0f), TLObject.FLAG_30);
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
