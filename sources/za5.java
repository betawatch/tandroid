// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class za5 extends zc9 {
    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        RecyclerView.S(view);
        if (fd5.q5) {
            rect.set(0, pl.M(4.0f), 0, pl.M(4.0f));
        } else {
            rect.set(pl.M(4.0f), 0, pl.M(4.0f), 0);
        }
    }
}
