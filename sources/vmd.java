// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vmd implements Serializable {
    public final Object a;

    public vmd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vmd) {
            return i8f.a(this.a, ((vmd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return te4.y("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
