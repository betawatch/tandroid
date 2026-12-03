// default package

import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
