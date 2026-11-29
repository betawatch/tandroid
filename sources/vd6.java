// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vd6 {
    public final Uri a;
    public final String b;

    public vd6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vd6)) {
            return false;
        }
        vd6 vd6Var = (vd6) obj;
        return Objects.equals(this.a, vd6Var.a) && Objects.equals(this.b, vd6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public vd6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
