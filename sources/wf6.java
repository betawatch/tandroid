// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wf6 {
    public final Uri a;
    public final String b;

    public wf6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf6)) {
            return false;
        }
        wf6 wf6Var = (wf6) obj;
        return Objects.equals(this.a, wf6Var.a) && Objects.equals(this.b, wf6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public wf6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
