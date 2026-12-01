// default package

import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
