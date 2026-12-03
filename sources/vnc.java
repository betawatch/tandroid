// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class vnc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        unc a;
        wnc wncVar = (wnc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (wncVar == null || (a = j9f.a(view, wncVar)) == null) {
            return;
        }
        ArrayList arrayList = wncVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ae9) a.a.b).add((u15) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        unc uncVar;
        wnc wncVar = (wnc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (wncVar == null || (uncVar = wncVar.b) == null) {
            return;
        }
        ArrayList arrayList = wncVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ae9) uncVar.a.b).remove((u15) obj);
        }
        wncVar.b = null;
    }
}
