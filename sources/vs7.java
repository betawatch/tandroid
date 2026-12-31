// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vs7 implements ss7 {
    public final ws7 a;
    public final WeakReference b;
    public final int c;

    public vs7(ws7 ws7Var, ss7 ss7Var) {
        this.a = ws7Var;
        this.b = new WeakReference(ss7Var);
        this.c = System.identityHashCode(ss7Var);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ss7 ss7Var = (ss7) this.b.get();
        if (ss7Var != null) {
            ss7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        ss7 ss7Var;
        if (this != obj) {
            return (obj instanceof vs7) && (ss7Var = (ss7) this.b.get()) != null && ss7Var == ((vs7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
