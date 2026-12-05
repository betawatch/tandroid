// default package

import android.net.Uri;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zw6 {
    public static final String b;
    public final Uri a;

    static {
        String str = wjc.a;
        b = "0";
    }

    public zw6(qj4 qj4Var) {
        this.a = (Uri) qj4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof zw6) && this.a.equals(((zw6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
