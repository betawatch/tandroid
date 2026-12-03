// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vea {
    public static final vea b = new vea(new HashSet());
    public static final String c;
    public final vs5 a;

    static {
        String str = hic.a;
        c = "0";
    }

    public vea(HashSet hashSet) {
        this.a = vs5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vea) {
            return this.a.equals(((vea) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
