// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y24 extends a6f {
    public final /* synthetic */ ok a;

    public y24(ok okVar) {
        this.a = okVar;
    }

    @Override // a6f
    public final void a(Throwable th) {
        ((c34) this.a.b).d(th);
    }

    @Override // a6f
    public final void b(zpa zpaVar) {
        ok okVar = this.a;
        okVar.c = zpaVar;
        okVar.a = new yk2((zpa) okVar.c, new e4g((byte) 19), ((c34) okVar.b).h);
        c34 c34Var = (c34) okVar.b;
        ArrayList arrayList = new ArrayList();
        c34Var.a.writeLock().lock();
        try {
            c34Var.c = (byte) 1;
            arrayList.addAll(c34Var.b);
            c34Var.b.clear();
            c34Var.a.writeLock().unlock();
            c34Var.d.post(new a34(arrayList, c34Var.c, null));
        } catch (Throwable th) {
            c34Var.a.writeLock().unlock();
            throw th;
        }
    }
}
