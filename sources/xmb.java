// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xmb implements vmb {
    public static final j50 d = new j50(7);
    public final Object a = new Object();
    public volatile vmb b;
    public Object c;

    public xmb(vmb vmbVar) {
        this.b = vmbVar;
    }

    @Override // vmb
    public final Object get() {
        vmb vmbVar = this.b;
        j50 j50Var = d;
        if (vmbVar != j50Var) {
            synchronized (this.a) {
                if (this.b != j50Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = j50Var;
                    return obj;
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object obj = this.b;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == d) {
            obj = "<supplier that returned " + this.c + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
