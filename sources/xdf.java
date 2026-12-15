// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public abstract class xdf {
    public static csc a(View view, esc escVar) {
        csc cscVar = escVar.b;
        if (cscVar != null) {
            return cscVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            gi6.j("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        csc cscVar2 = (csc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (cscVar2 == null) {
            ls1 ls1Var = new ls1(viewGroup.getContext());
            csc cscVar3 = new csc(ls1Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, cscVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(ls1Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(ls1Var, new ViewGroup.LayoutParams(1, 1));
            }
            cscVar2 = cscVar3;
        }
        escVar.b = cscVar2;
        return cscVar2;
    }
}
