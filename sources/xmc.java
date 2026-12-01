// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class xmc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        wmc a;
        ymc ymcVar = (ymc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (ymcVar == null || (a = j8f.a(view, ymcVar)) == null) {
            return;
        }
        ArrayList arrayList = ymcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((kd9) a.a.b).add((b15) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        wmc wmcVar;
        ymc ymcVar = (ymc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (ymcVar == null || (wmcVar = ymcVar.b) == null) {
            return;
        }
        ArrayList arrayList = ymcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((kd9) wmcVar.a.b).remove((b15) obj);
        }
        ymcVar.b = null;
    }
}
