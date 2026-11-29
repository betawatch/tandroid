// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x85 extends ga9 {
    @Override // ga9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        RecyclerView.S(view);
        if (db5.u5) {
            rect.set(0, hm.L(4.0f), 0, hm.L(4.0f));
        } else {
            rect.set(hm.L(4.0f), 0, hm.L(4.0f), 0);
        }
    }
}
