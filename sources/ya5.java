// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ya5 extends zc9 {
    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        RecyclerView.S(view);
        if (ed5.q5) {
            rect.set(0, ol.M(4.0f), 0, ol.M(4.0f));
        } else {
            rect.set(ol.M(4.0f), 0, ol.M(4.0f), 0);
        }
    }
}
