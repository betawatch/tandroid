// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class yf6 {
    public final Uri a;
    public final String b;

    public yf6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yf6)) {
            return false;
        }
        yf6 yf6Var = (yf6) obj;
        return Objects.equals(this.a, yf6Var.a) && Objects.equals(this.b, yf6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public yf6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
