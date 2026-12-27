// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class xah {
    public static rah a;

    public static eoe a(View view, goe goeVar) {
        eoe eoeVar = goeVar.b;
        if (eoeVar != null) {
            return eoeVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            po6.j("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        eoe eoeVar2 = (eoe) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (eoeVar2 == null) {
            dd ddVar = new dd(viewGroup.getContext());
            eoe eoeVar3 = new eoe(ddVar);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, eoeVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(ddVar, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(ddVar, new ViewGroup.LayoutParams(1, 1));
            }
            eoeVar2 = eoeVar3;
        }
        goeVar.b = eoeVar2;
        return eoeVar2;
    }

    public static synchronized m9h b(b8h b8hVar) {
        m9h m9hVar;
        synchronized (xah.class) {
            rah rahVar = a;
            if (rahVar == null) {
                rahVar = new rah((byte) 0);
                a = rahVar;
            }
            m9hVar = (m9h) rahVar.c(b8hVar);
        }
        return m9hVar;
    }
}
