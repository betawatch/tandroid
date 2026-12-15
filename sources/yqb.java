// default package

import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yqb implements x86, Serializable {
    public rv4 a;
    public volatile Object b;
    public final Object c;

    public yqb(rv4 rv4Var) {
        rv4Var.getClass();
        this.a = rv4Var;
        this.b = am5.d;
        this.c = this;
    }

    @Override // x86
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        am5 am5Var = am5.d;
        if (obj2 != am5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == am5Var) {
                rv4 rv4Var = this.a;
                rv4Var.getClass();
                obj = rv4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != am5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
