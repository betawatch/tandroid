// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class wnc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        vnc a;
        xnc xncVar = (xnc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (xncVar == null || (a = j9f.a(view, xncVar)) == null) {
            return;
        }
        ArrayList arrayList = xncVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((be9) a.a.b).add((w15) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        vnc vncVar;
        xnc xncVar = (xnc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (xncVar == null || (vncVar = xncVar.b) == null) {
            return;
        }
        ArrayList arrayList = xncVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((be9) vncVar.a.b).remove((w15) obj);
        }
        xncVar.b = null;
    }
}
