// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xp7 extends x43 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp7(x43 x43Var) {
        super((byte) 0);
        x43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) x43Var.a);
    }

    @Override // x43
    public final Object b(w43 w43Var) {
        return ((LinkedHashMap) this.a).get(w43Var);
    }

    public xp7() {
        this(v43.b);
    }
}
