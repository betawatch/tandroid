// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
