// default package

import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vb4 extends l1a {
    public final HashMap e = new HashMap();

    @Override // l1a
    public final i1a h(Object obj) {
        return (i1a) this.e.get(obj);
    }

    @Override // l1a
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
