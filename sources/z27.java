// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class z27 extends y27 {
    @Override // y27
    public final j47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        j47 j47Var = new j47();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            c9d.i("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            jh6.j("packageName should be nonempty");
            return null;
        }
        j47Var.a = new l47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return j47Var;
    }

    @Override // y27
    public final void d(j47 j47Var) {
    }
}
