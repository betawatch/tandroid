// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xa5 extends yc9 {
    @Override // yc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        RecyclerView.S(view);
        if (dd5.q5) {
            rect.set(0, ol.M(4.0f), 0, ol.M(4.0f));
        } else {
            rect.set(ol.M(4.0f), 0, ol.M(4.0f), 0);
        }
    }
}
