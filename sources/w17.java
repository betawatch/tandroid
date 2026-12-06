// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class w17 extends s17 {
    @Override // s17
    public final g37 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        g37 g37Var = new g37();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            i8d.i("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            eg6.i("packageName should be nonempty");
            return null;
        }
        g37Var.a = new j37(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return g37Var;
    }

    @Override // s17
    public final void e(g37 g37Var) {
    }
}
