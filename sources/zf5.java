// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class zf5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public zf5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(ywc ywcVar) {
        addView(ywcVar);
        this.c.put(ywcVar, new yf5(ywcVar, new ra5(this, (byte) 5)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        rb4 rb4Var;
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
            if (((yf5) it.next()).h) {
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
            yf5 yf5Var = (yf5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = yf5Var.h;
            ywc ywcVar = yf5Var.e;
            rb4 rb4Var2 = yf5Var.b;
            on0 on0Var = yf5Var.c;
            rb4 rb4Var3 = yf5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - ywcVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - ywcVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - bm.M(76.0f);
                }
                if (z2 || !((z || rb4Var3.h) && on0Var.f)) {
                    rb4Var3.c(measuredWidth);
                } else {
                    rb4Var3.a(measuredWidth);
                }
                if (z2 || !((z || rb4Var2.h) && on0Var.f)) {
                    rb4Var2.c(i2);
                } else {
                    rb4Var2.a(i2);
                }
                i4++;
            }
            on0Var.a(yf5Var.h, !z2 && (z || ((rb4Var = on0Var.h) != null && rb4Var.h)));
        }
        invalidate();
    }

    public final void c(ywc ywcVar, boolean z, boolean z2) {
        yf5 yf5Var = (yf5) this.c.get(ywcVar);
        if (yf5Var == null || yf5Var.h == z) {
            return;
        }
        yf5Var.h = z;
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
