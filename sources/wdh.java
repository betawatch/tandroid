// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wdh extends WeakReference {
    public final int a;

    public wdh(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == wdh.class) {
            if (this == obj) {
                return true;
            }
            wdh wdhVar = (wdh) obj;
            if (this.a == wdhVar.a && get() == wdhVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
