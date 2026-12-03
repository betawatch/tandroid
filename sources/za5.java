// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
