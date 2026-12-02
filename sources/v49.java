// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v49 implements md {
    public final /* synthetic */ c59 a;

    public /* synthetic */ v49(c59 c59Var) {
        this.a = c59Var;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        c59 c59Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            c59Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
