// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class wlb implements j56, Serializable {
    public qt4 a;
    public volatile Object b;
    public final Object c;

    public wlb(qt4 qt4Var) {
        qt4Var.getClass();
        this.a = qt4Var;
        this.b = pi5.d;
        this.c = this;
    }

    @Override // j56
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        pi5 pi5Var = pi5.d;
        if (obj2 != pi5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == pi5Var) {
                qt4 qt4Var = this.a;
                qt4Var.getClass();
                obj = qt4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != pi5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
