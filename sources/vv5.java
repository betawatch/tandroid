// default package

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vv5 implements pq7 {
    public final mo7 a;
    public final LinkedHashSet b = new LinkedHashSet();

    public vv5(mo7 mo7Var) {
        this.a = mo7Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            mo7 mo7Var = this.a;
            if (!hasNext) {
                mo7Var.close();
                return;
            }
            mo7Var.g((hm7) it.next());
        }
    }

    @Override // pq7
    public final void g(hm7 hm7Var) {
        if (ysh.a(hm7Var)) {
            this.b.add(hm7Var);
        }
    }

    @Override // pq7
    public final void h(int i, ByteBuffer byteBuffer, p21 p21Var) {
        this.a.h(i, byteBuffer, p21Var);
    }

    @Override // pq7
    public final int k(dt4 dt4Var) {
        mo7 mo7Var = this.a;
        int k = mo7Var.k(dt4Var);
        if (sm7.m(dt4Var.t)) {
            mo7Var.g(new no7(dt4Var.G));
        }
        return k;
    }
}
