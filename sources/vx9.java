// default package

import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vx9 extends wx9 implements Iterator {
    public ux9 a;
    public boolean b = true;
    public final /* synthetic */ xx9 c;

    public vx9(xx9 xx9Var) {
        this.c = xx9Var;
    }

    @Override // wx9
    public final void a(ux9 ux9Var) {
        ux9 ux9Var2 = this.a;
        if (ux9Var == ux9Var2) {
            ux9 ux9Var3 = ux9Var2.d;
            this.a = ux9Var3;
            this.b = ux9Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        ux9 ux9Var = this.a;
        return (ux9Var == null || ux9Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            ux9 ux9Var = this.c.a;
            this.a = ux9Var;
            return ux9Var;
        }
        ux9 ux9Var2 = this.a;
        ux9 ux9Var3 = ux9Var2 != null ? ux9Var2.c : null;
        this.a = ux9Var3;
        return ux9Var3;
    }
}
