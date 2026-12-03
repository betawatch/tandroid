// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vea {
    public static final vea b = new vea(new HashSet());
    public static final String c;
    public final ws5 a;

    static {
        String str = hic.a;
        c = "0";
    }

    public vea(HashSet hashSet) {
        this.a = ws5.q(hashSet);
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
