// default package

import android.net.Uri;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zy6 {
    public static final String b;
    public final Uri a;

    static {
        String str = smc.a;
        b = "0";
    }

    public zy6(yl4 yl4Var) {
        this.a = (Uri) yl4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof zy6) && this.a.equals(((zy6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
