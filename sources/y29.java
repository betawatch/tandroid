// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y29 implements fd {
    public final /* synthetic */ h39 a;

    public /* synthetic */ y29(h39 h39Var) {
        this.a = h39Var;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        h39 h39Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            h39Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
