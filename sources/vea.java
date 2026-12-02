// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
