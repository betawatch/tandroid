// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yo6 {
    public final Uri a;
    public final String b;

    public yo6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yo6)) {
            return false;
        }
        yo6 yo6Var = (yo6) obj;
        return Objects.equals(this.a, yo6Var.a) && Objects.equals(this.b, yo6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public yo6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
