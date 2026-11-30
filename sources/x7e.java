// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class x7e extends WeakReference {
    public final int a;

    public x7e(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == x7e.class) {
            if (this == obj) {
                return true;
            }
            x7e x7eVar = (x7e) obj;
            if (this.a == x7eVar.a && get() == x7eVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
