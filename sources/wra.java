// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wra {
    public static final wra b = new wra(new HashSet());
    public static final String c;
    public final f16 a;

    static {
        String str = ghe.a;
        c = "0";
    }

    public wra(HashSet hashSet) {
        this.a = f16.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wra) {
            return this.a.equals(((wra) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
