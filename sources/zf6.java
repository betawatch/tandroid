// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zf6 {
    public final Uri a;
    public final String b;

    public zf6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zf6)) {
            return false;
        }
        zf6 zf6Var = (zf6) obj;
        return Objects.equals(this.a, zf6Var.a) && Objects.equals(this.b, zf6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public zf6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
