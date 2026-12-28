// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class x47 {
    public b57 a;

    public x47(String str, int i, int i2) {
        if (str == null) {
            i1g.h("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            ji6.l("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new b57(str, i, i2);
            return;
        }
        a57 a57Var = new a57(str, i, i2);
        eb5.b(i, i2, str);
        this.a = a57Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x47) {
            return this.a.equals(((x47) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
