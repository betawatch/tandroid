// default package

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xjd extends d6 {
    public final /* synthetic */ WallpapersListActivity a;

    public xjd(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // d6
    public final void b(int i) {
        v4b v4bVar;
        v4b v4bVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        if (i == -1) {
            v4bVar = ((e) wallpapersListActivity).simpleActionBar;
            if (!v4bVar.M()) {
                wallpapersListActivity.finishFragment();
                return;
            }
            longSparseArray.clear();
            v4bVar2 = ((e) wallpapersListActivity).simpleActionBar;
            v4bVar2.L();
            wallpapersListActivity.Q0();
            return;
        }
        if (i != 4) {
            if (i == 3) {
                gq3 gq3Var = new gq3(rl4.k(3, "onlySelect", "dialogsType", true));
                gq3Var.H2 = new wjd(this);
                wallpapersListActivity.presentFragment(gq3Var);
                return;
            }
            return;
        }
        if (wallpapersListActivity.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
            String G = xo6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
            ef efVar = alertDialog$Builder.a;
            efVar.V = G;
            efVar.X = xo6.a0("DeleteChatBackgroundsAlert", null, 2131751477, new Object[0]);
            alertDialog$Builder.j(xo6.M0(2131751521, null), new wjd(this));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            wallpapersListActivity.showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                n9c.X(textView, l8c.k7, null);
            }
        }
    }
}
