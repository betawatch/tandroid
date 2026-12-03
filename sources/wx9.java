// default package

import java.util.Iterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class wx9 extends xx9 implements Iterator {
    public vx9 a;
    public boolean b = true;
    public final /* synthetic */ yx9 c;

    public wx9(yx9 yx9Var) {
        this.c = yx9Var;
    }

    @Override // xx9
    public final void a(vx9 vx9Var) {
        vx9 vx9Var2 = this.a;
        if (vx9Var == vx9Var2) {
            vx9 vx9Var3 = vx9Var2.d;
            this.a = vx9Var3;
            this.b = vx9Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        vx9 vx9Var = this.a;
        return (vx9Var == null || vx9Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            vx9 vx9Var = this.c.a;
            this.a = vx9Var;
            return vx9Var;
        }
        vx9 vx9Var2 = this.a;
        vx9 vx9Var3 = vx9Var2 != null ? vx9Var2.c : null;
        this.a = vx9Var3;
        return vx9Var3;
    }
}
