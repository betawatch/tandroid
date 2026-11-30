// default package

import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y69 extends LinearLayout {
    public boolean a;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        u69 u69Var = null;
        if (this.a) {
            i3 = 0;
        } else {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof c79) {
                    u69Var = ((c79) getChildAt(i4)).e;
                    if (u69Var.getAdapter().b() == u69Var.getChildCount()) {
                        int childCount = u69Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            u69Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), 0), i2);
                            if (u69Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = u69Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += hl.M(16.0f);
                    }
                }
            }
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < hl.M(240.0f)) {
            size = hl.M(240.0f);
        }
        if (size > hl.M(280.0f)) {
            size = hl.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (u69Var != null) {
            for (int i6 = 0; i6 < u69Var.getChildCount(); i6++) {
                u69Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
    }
}
