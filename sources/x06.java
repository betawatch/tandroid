// default package

import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class x06 implements ut4, Serializable {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public x06(int i) {
        this.a = i;
    }

    @Override // ut4
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        kb9.a.getClass();
        return lb9.a(this);
    }
}
