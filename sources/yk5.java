// default package

import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yk5 implements ej7 {
    public final String a;
    public final String b;
    public final List c;

    public yk5(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = DesugarCollections.unmodifiableList(new ArrayList(list));
    }

    @Override // ej7
    public final kq4 a() {
        return null;
    }

    @Override // ej7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yk5.class == obj.getClass()) {
            yk5 yk5Var = (yk5) obj;
            if (TextUtils.equals(this.a, yk5Var.a) && TextUtils.equals(this.b, yk5Var.b) && this.c.equals(yk5Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return this.c.hashCode() + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.a;
        return "HlsTrackMetadataEntry".concat(str != null ? m00.k(yo8.p(" [", str, ", "), this.b, "]") : "");
    }

    @Override // ej7
    public final void b(pw6 pw6Var) {
    }
}
