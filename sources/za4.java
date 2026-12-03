// default package

import java.util.HashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class za4 extends yx9 {
    public final HashMap e = new HashMap();

    @Override // yx9
    public final vx9 h(Object obj) {
        return (vx9) this.e.get(obj);
    }

    @Override // yx9
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
