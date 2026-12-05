// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vrd implements Serializable {
    public final Object a;

    public vrd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vrd) {
            return ldf.a(this.a, ((vrd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return wx6.o("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
