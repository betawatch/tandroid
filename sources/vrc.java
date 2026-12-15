// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class vrc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        urc a;
        wrc wrcVar = (wrc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (wrcVar == null || (a = ndf.a(view, wrcVar)) == null) {
            return;
        }
        ArrayList arrayList = wrcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((nh9) a.a.b).add((b45) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        urc urcVar;
        wrc wrcVar = (wrc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (wrcVar == null || (urcVar = wrcVar.b) == null) {
            return;
        }
        ArrayList arrayList = wrcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((nh9) urcVar.a.b).remove((b45) obj);
        }
        wrcVar.b = null;
    }
}
