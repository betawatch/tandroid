// default package

import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ya4 extends xx9 {
    public final HashMap e = new HashMap();

    @Override // xx9
    public final ux9 h(Object obj) {
        return (ux9) this.e.get(obj);
    }

    @Override // xx9
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
