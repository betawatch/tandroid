// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class z04 extends pmh {
    public final /* synthetic */ zk a;

    public z04(zk zkVar) {
        this.a = zkVar;
    }

    @Override // pmh
    public final void a(Throwable th) {
        ((d14) this.a.b).d(th);
    }

    @Override // pmh
    public final void b(zia ziaVar) {
        zk zkVar = this.a;
        zkVar.c = ziaVar;
        zkVar.a = new ey3((zia) zkVar.c, new fm5((byte) 20), ((d14) zkVar.b).h);
        d14 d14Var = (d14) zkVar.b;
        ArrayList arrayList = new ArrayList();
        d14Var.a.writeLock().lock();
        try {
            d14Var.c = (byte) 1;
            arrayList.addAll(d14Var.b);
            d14Var.b.clear();
            d14Var.a.writeLock().unlock();
            d14Var.d.post(new b14(arrayList, d14Var.c, null));
        } catch (Throwable th) {
            d14Var.a.writeLock().unlock();
            throw th;
        }
    }
}
