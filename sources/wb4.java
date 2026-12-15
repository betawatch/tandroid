// default package

import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wb4 extends o1a {
    public final HashMap e = new HashMap();

    @Override // o1a
    public final l1a h(Object obj) {
        return (l1a) this.e.get(obj);
    }

    @Override // o1a
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
