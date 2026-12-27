// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class vb6 implements u15, Serializable {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public vb6(int i) {
        this.a = i;
    }

    @Override // u15
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        cq9.a.getClass();
        return dq9.a(this);
    }
}
