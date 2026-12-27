// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vw7 extends w63 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw7(w63 w63Var) {
        super((byte) 0);
        w63Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) w63Var.a);
    }

    @Override // w63
    public final Object b(v63 v63Var) {
        return ((LinkedHashMap) this.a).get(v63Var);
    }

    public vw7() {
        this(u63.b);
    }
}
