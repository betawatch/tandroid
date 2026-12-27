// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xqa {
    public static final xqa b = new xqa(new HashSet());
    public static final String c;
    public final d16 a;

    static {
        String str = ufe.a;
        c = "0";
    }

    public xqa(HashSet hashSet) {
        this.a = d16.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xqa) {
            return this.a.equals(((xqa) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
