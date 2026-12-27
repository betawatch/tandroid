// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class w0c implements ef6, Serializable {
    public u05 a;
    public volatile Object b;
    public final Object c;

    public w0c(u05 u05Var) {
        u05Var.getClass();
        this.a = u05Var;
        this.b = yhg.c;
        this.c = this;
    }

    @Override // ef6
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        yhg yhgVar = yhg.c;
        if (obj2 != yhgVar) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == yhgVar) {
                u05 u05Var = this.a;
                u05Var.getClass();
                obj = u05Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != yhg.c ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
