// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yk7 extends n23 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk7(n23 n23Var) {
        super((byte) 0);
        n23Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) n23Var.a);
    }

    @Override // n23
    public final Object b(m23 m23Var) {
        return ((LinkedHashMap) this.a).get(m23Var);
    }

    public yk7() {
        this(l23.b);
    }
}
