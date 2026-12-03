// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class xf6 {
    public final Uri a;
    public final String b;

    public xf6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xf6)) {
            return false;
        }
        xf6 xf6Var = (xf6) obj;
        return Objects.equals(this.a, xf6Var.a) && Objects.equals(this.b, xf6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public xf6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
