// default package

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class x6d extends d6 {
    public final /* synthetic */ WallpapersListActivity a;

    public x6d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // d6
    public final void b(int i) {
        bva bvaVar;
        bva bvaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            bvaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (!bvaVar.M()) {
                wallpapersListActivity.finishFragment();
                return;
            }
            longSparseArray.clear();
            bvaVar2 = ((e) wallpapersListActivity).simpleActionBar;
            bvaVar2.L();
            wallpapersListActivity.J0();
            return;
        }
        if (i != 4) {
            if (i == 3) {
                om3 om3Var = new om3(io4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new w6d(this);
                wallpapersListActivity.presentFragment(om3Var);
                return;
            }
            return;
        }
        if (wallpapersListActivity.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
            String G = hi6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
            de deVar = alertDialog$Builder.a;
            deVar.S = G;
            deVar.U = hi6.a0("DeleteChatBackgroundsAlert", null, 2131751513, new Object[0]);
            alertDialog$Builder.j(hi6.M0(2131751557, null), new w6d(this));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            wallpapersListActivity.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                ezb.X(textView, cyb.k7, null);
            }
        }
    }
}
