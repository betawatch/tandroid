// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class y04 extends xih {
    public final /* synthetic */ zk a;

    public y04(zk zkVar) {
        this.a = zkVar;
    }

    @Override // xih
    public final void a(Throwable th) {
        ((c14) this.a.b).d(th);
    }

    @Override // xih
    public final void b(fha fhaVar) {
        zk zkVar = this.a;
        zkVar.c = fhaVar;
        zkVar.a = new dy3((fha) zkVar.c, new dm5((byte) 20), ((c14) zkVar.b).h);
        c14 c14Var = (c14) zkVar.b;
        ArrayList arrayList = new ArrayList();
        c14Var.a.writeLock().lock();
        try {
            c14Var.c = (byte) 1;
            arrayList.addAll(c14Var.b);
            c14Var.b.clear();
            c14Var.a.writeLock().unlock();
            c14Var.d.post(new a14(arrayList, c14Var.c, null));
        } catch (Throwable th) {
            c14Var.a.writeLock().unlock();
            throw th;
        }
    }
}
