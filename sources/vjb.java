// default package

import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vjb implements v56, Serializable {
    public fu4 a;
    public volatile Object b;
    public final Object c;

    public vjb(fu4 fu4Var) {
        fu4Var.getClass();
        this.a = fu4Var;
        this.b = ojh.d;
        this.c = this;
    }

    @Override // v56
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        ojh ojhVar = ojh.d;
        if (obj2 != ojhVar) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == ojhVar) {
                fu4 fu4Var = this.a;
                fu4Var.getClass();
                obj = fu4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != ojh.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
