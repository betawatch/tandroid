// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z19 implements fe {
    public final /* synthetic */ i29 a;

    public /* synthetic */ z19(i29 i29Var) {
        this.a = i29Var;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        i29 i29Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            i29Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
