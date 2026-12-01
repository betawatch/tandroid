// default package

import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wn6 implements du4 {
    public final /* synthetic */ yn6 a;

    public wn6(yn6 yn6Var) {
        this.a = yn6Var;
    }

    @Override // du4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        yn6 yn6Var = this.a;
        yn6Var.getClass();
        entry.getClass();
        return new vn6(entry, yn6Var);
    }
}
