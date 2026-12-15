// default package

import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wb4 extends m1a {
    public final HashMap e = new HashMap();

    @Override // m1a
    public final j1a h(Object obj) {
        return (j1a) this.e.get(obj);
    }

    @Override // m1a
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
