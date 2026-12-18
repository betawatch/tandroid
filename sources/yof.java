// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class yof {
    public static o2d a(View view, q2d q2dVar) {
        o2d o2dVar = q2dVar.b;
        if (o2dVar != null) {
            return o2dVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            nn6.k("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        o2d o2dVar2 = (o2d) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (o2dVar2 == null) {
            dt1 dt1Var = new dt1(viewGroup.getContext());
            o2d o2dVar3 = new o2d(dt1Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, o2dVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(dt1Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(dt1Var, new ViewGroup.LayoutParams(1, 1));
            }
            o2dVar2 = o2dVar3;
        }
        q2dVar.b = o2dVar2;
        return o2dVar2;
    }
}
