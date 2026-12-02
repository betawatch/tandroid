// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
