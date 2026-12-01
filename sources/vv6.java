// default package

import android.net.Uri;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vv6 {
    public static final String b;
    public final Uri a;

    static {
        String str = jhc.a;
        b = "0";
    }

    public vv6(mi4 mi4Var) {
        this.a = (Uri) mi4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof vv6) && this.a.equals(((vv6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
