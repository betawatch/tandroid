// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class z4d implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        y4d a;
        a5d a5dVar = (a5d) view.getTag(R.id.tag_view_on_post_draw_state);
        if (a5dVar == null || (a = lrf.a(view, a5dVar)) == null) {
            return;
        }
        ArrayList arrayList = a5dVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hq9) a.a.c).add((ca5) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        y4d y4dVar;
        a5d a5dVar = (a5d) view.getTag(R.id.tag_view_on_post_draw_state);
        if (a5dVar == null || (y4dVar = a5dVar.b) == null) {
            return;
        }
        ArrayList arrayList = a5dVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hq9) y4dVar.a.c).remove((ca5) obj);
        }
        a5dVar.b = null;
    }
}
