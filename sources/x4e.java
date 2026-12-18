// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x4e implements Serializable {
    public final Object a;

    public x4e(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x4e) {
            return frf.a(this.a, ((x4e) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return ny6.m("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
