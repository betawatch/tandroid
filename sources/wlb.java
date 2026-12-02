// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
