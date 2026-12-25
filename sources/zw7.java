// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zw7 extends d73 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw7(d73 d73Var) {
        super((byte) 0);
        d73Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) d73Var.a);
    }

    @Override // d73
    public final Object b(c73 c73Var) {
        return ((LinkedHashMap) this.a).get(c73Var);
    }

    public zw7() {
        this(b73.b);
    }
}
