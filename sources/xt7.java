// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xt7 implements ut7 {
    public final yt7 a;
    public final WeakReference b;
    public final int c;

    public xt7(yt7 yt7Var, ut7 ut7Var) {
        this.a = yt7Var;
        this.b = new WeakReference(ut7Var);
        this.c = System.identityHashCode(ut7Var);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ut7 ut7Var = (ut7) this.b.get();
        if (ut7Var != null) {
            ut7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        ut7 ut7Var;
        if (this != obj) {
            return (obj instanceof xt7) && (ut7Var = (ut7) this.b.get()) != null && ut7Var == ((xt7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
