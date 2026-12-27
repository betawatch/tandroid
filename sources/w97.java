// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class w97 extends s97 {
    @Override // s97
    public final gb7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        gb7 gb7Var = new gb7();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            j9f.i("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            no6.j("packageName should be nonempty");
            return null;
        }
        gb7Var.a = new jb7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return gb7Var;
    }

    @Override // s97
    public final void e(gb7 gb7Var) {
    }
}
