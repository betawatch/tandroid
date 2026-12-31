// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class w07 extends s07 {
    @Override // s07
    public final i27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        i27 i27Var = new i27();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            scg.i("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            qf6.j("packageName should be nonempty");
            return null;
        }
        i27Var.a = new l27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return i27Var;
    }

    @Override // s07
    public final void e(i27 i27Var) {
    }
}
