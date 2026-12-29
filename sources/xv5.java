// default package

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xv5 implements ur7 {
    public final rp7 a;
    public final LinkedHashSet b = new LinkedHashSet();

    public xv5(rp7 rp7Var) {
        this.a = rp7Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            rp7 rp7Var = this.a;
            if (!hasNext) {
                rp7Var.close();
                return;
            }
            rp7Var.g((mn7) it.next());
        }
    }

    @Override // ur7
    public final void g(mn7 mn7Var) {
        if (rwh.a(mn7Var)) {
            this.b.add(mn7Var);
        }
    }

    @Override // ur7
    public final void h(int i, ByteBuffer byteBuffer, q21 q21Var) {
        this.a.h(i, byteBuffer, q21Var);
    }

    @Override // ur7
    public final int k(et4 et4Var) {
        rp7 rp7Var = this.a;
        int k = rp7Var.k(et4Var);
        if (xn7.m(et4Var.t)) {
            rp7Var.g(new sp7(et4Var.G));
        }
        return k;
    }
}
