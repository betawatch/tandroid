// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wo6 {
    public final Uri a;
    public final String b;

    public wo6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wo6)) {
            return false;
        }
        wo6 wo6Var = (wo6) obj;
        return Objects.equals(this.a, wo6Var.a) && Objects.equals(this.b, wo6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public wo6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
