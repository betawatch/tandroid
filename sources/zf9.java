// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf9 implements ve {
    public final /* synthetic */ ig9 a;

    public /* synthetic */ zf9(ig9 ig9Var) {
        this.a = ig9Var;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ig9 ig9Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            ig9Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
