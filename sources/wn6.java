// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wn6 {
    public final Uri a;
    public final String b;

    public wn6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wn6)) {
            return false;
        }
        wn6 wn6Var = (wn6) obj;
        return Objects.equals(this.a, wn6Var.a) && Objects.equals(this.b, wn6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public wn6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
