// default package

import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class vn6 implements cu4 {
    public final /* synthetic */ xn6 a;

    public vn6(xn6 xn6Var) {
        this.a = xn6Var;
    }

    @Override // cu4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        xn6 xn6Var = this.a;
        xn6Var.getClass();
        entry.getClass();
        return new un6(entry, xn6Var);
    }
}
