// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x67 extends p87 {
    public final String a;
    public final w67 b;

    public x67(String str, w67 w67Var) {
        this.a = str;
        this.b = w67Var;
    }

    @Override // p87
    public final void f(int i) {
        w67 w67Var;
        String str = this.a;
        if (str == null || (w67Var = this.b) == null) {
            return;
        }
        w67Var.q(i, str);
    }

    @Override // p87
    public final void i(int i) {
        w67 w67Var;
        String str = this.a;
        if (str == null || (w67Var = this.b) == null) {
            return;
        }
        w67Var.r(i, str);
    }
}
