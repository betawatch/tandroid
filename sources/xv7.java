// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xv7 implements uv7 {
    public final yv7 a;
    public final WeakReference b;
    public final int c;

    public xv7(yv7 yv7Var, uv7 uv7Var) {
        this.a = yv7Var;
        this.b = new WeakReference(uv7Var);
        this.c = System.identityHashCode(uv7Var);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uv7 uv7Var = (uv7) this.b.get();
        if (uv7Var != null) {
            uv7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        uv7 uv7Var;
        if (this != obj) {
            return (obj instanceof xv7) && (uv7Var = (uv7) this.b.get()) != null && uv7Var == ((xv7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
