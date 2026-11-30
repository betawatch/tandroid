// default package

import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vu9 extends wu9 implements Iterator {
    public uu9 a;
    public boolean b = true;
    public final /* synthetic */ xu9 c;

    public vu9(xu9 xu9Var) {
        this.c = xu9Var;
    }

    @Override // wu9
    public final void a(uu9 uu9Var) {
        uu9 uu9Var2 = this.a;
        if (uu9Var == uu9Var2) {
            uu9 uu9Var3 = uu9Var2.d;
            this.a = uu9Var3;
            this.b = uu9Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        uu9 uu9Var = this.a;
        return (uu9Var == null || uu9Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            uu9 uu9Var = this.c.a;
            this.a = uu9Var;
            return uu9Var;
        }
        uu9 uu9Var2 = this.a;
        uu9 uu9Var3 = uu9Var2 != null ? uu9Var2.c : null;
        this.a = uu9Var3;
        return uu9Var3;
    }
}
