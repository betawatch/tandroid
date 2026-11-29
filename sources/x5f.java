// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class x5f {
    public static wkc a(View view, ykc ykcVar) {
        wkc wkcVar = ykcVar.b;
        if (wkcVar != null) {
            return wkcVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            no5.i("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        wkc wkcVar2 = (wkc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (wkcVar2 == null) {
            zc zcVar = new zc(viewGroup.getContext());
            wkc wkcVar3 = new wkc(zcVar);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, wkcVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(zcVar, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(zcVar, new ViewGroup.LayoutParams(1, 1));
            }
            wkcVar2 = wkcVar3;
        }
        ykcVar.b = wkcVar2;
        return wkcVar2;
    }
}
