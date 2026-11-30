// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vba {
    public static final vba b = new vba(new HashSet());
    public static final String c;
    public final aq5 a;

    static {
        String str = xec.a;
        c = "0";
    }

    public vba(HashSet hashSet) {
        this.a = aq5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vba) {
            return this.a.equals(((vba) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
