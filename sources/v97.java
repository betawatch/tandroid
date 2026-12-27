// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class v97 extends u97 {
    @Override // u97
    public final fb7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        fb7 fb7Var = new fb7();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            j9f.i("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            no6.j("packageName should be nonempty");
            return null;
        }
        fb7Var.a = new hb7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return fb7Var;
    }

    @Override // u97
    public final void d(fb7 fb7Var) {
    }
}
