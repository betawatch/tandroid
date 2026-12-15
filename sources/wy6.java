// default package

import android.net.Uri;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wy6 {
    public static final String b;
    public final Uri a;

    static {
        String str = nmc.a;
        b = "0";
    }

    public wy6(xl4 xl4Var) {
        this.a = (Uri) xl4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof wy6) && this.a.equals(((wy6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
