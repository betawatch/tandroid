// default package

import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
