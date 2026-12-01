// default package

import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vlb implements k56, Serializable {
    public rt4 a;
    public volatile Object b;
    public final Object c;

    public vlb(rt4 rt4Var) {
        rt4Var.getClass();
        this.a = rt4Var;
        this.b = qi5.d;
        this.c = this;
    }

    @Override // k56
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        qi5 qi5Var = qi5.d;
        if (obj2 != qi5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == qi5Var) {
                rt4 rt4Var = this.a;
                rt4Var.getClass();
                obj = rt4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != qi5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
