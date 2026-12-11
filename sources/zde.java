// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zde extends WeakReference {
    public final int a;

    public zde(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == zde.class) {
            if (this == obj) {
                return true;
            }
            zde zdeVar = (zde) obj;
            if (this.a == zdeVar.a && get() == zdeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
