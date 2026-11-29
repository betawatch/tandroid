// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class xkc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        wkc a;
        ykc ykcVar = (ykc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (ykcVar == null || (a = x5f.a(view, ykcVar)) == null) {
            return;
        }
        ArrayList arrayList = ykcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jb9) a.a.b).add((f05) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        wkc wkcVar;
        ykc ykcVar = (ykc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (ykcVar == null || (wkcVar = ykcVar.b) == null) {
            return;
        }
        ArrayList arrayList = ykcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jb9) wkcVar.a.b).remove((f05) obj);
        }
        ykcVar.b = null;
    }
}
