// default package

import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wzb implements jf6, Serializable {
    public y05 a;
    public volatile Object b;
    public final Object c;

    public wzb(y05 y05Var) {
        y05Var.getClass();
        this.a = y05Var;
        this.b = jxe.c;
        this.c = this;
    }

    @Override // jf6
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        jxe jxeVar = jxe.c;
        if (obj2 != jxeVar) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == jxeVar) {
                y05 y05Var = this.a;
                y05Var.getClass();
                obj = y05Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != jxe.c ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
