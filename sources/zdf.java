// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class zdf {
    public static esc a(View view, gsc gscVar) {
        esc escVar = gscVar.b;
        if (escVar != null) {
            return escVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            hi6.j("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        esc escVar2 = (esc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (escVar2 == null) {
            ls1 ls1Var = new ls1(viewGroup.getContext());
            esc escVar3 = new esc(ls1Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, escVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(ls1Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(ls1Var, new ViewGroup.LayoutParams(1, 1));
            }
            escVar2 = escVar3;
        }
        gscVar.b = escVar2;
        return escVar2;
    }
}
