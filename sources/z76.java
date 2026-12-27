// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class z76 extends l86 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z76() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = cz.a;
        long j = l86.a;
        dl2 dl2Var = (dl2) unsafe.getObjectVolatile(this, j);
        el2 el2Var = dl2Var instanceof el2 ? (el2) dl2Var : null;
        if (el2Var != null) {
            l86 j2 = el2Var.j();
            while (!j2.s()) {
                dl2 dl2Var2 = (dl2) cz.a.getObjectVolatile(j2, j);
                el2 el2Var2 = dl2Var2 instanceof el2 ? (el2) dl2Var2 : null;
                if (el2Var2 != null) {
                    j2 = el2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // l86
    public final boolean s() {
        return this.d;
    }

    @Override // l86
    public final boolean t() {
        return true;
    }
}
