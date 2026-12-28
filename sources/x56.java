// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class x56 implements ux4, Serializable {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public x56(int i) {
        this.a = i;
    }

    @Override // ux4
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        xg9.a.getClass();
        return yg9.a(this);
    }
}
