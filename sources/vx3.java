// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vx3 extends vvh {
    public final /* synthetic */ bl a;

    public vx3(bl blVar) {
        this.a = blVar;
    }

    @Override // vvh
    public final void a(Throwable th) {
        ((zx3) this.a.b).d(th);
    }

    @Override // vvh
    public final void b(m7g m7gVar) {
        bl blVar = this.a;
        blVar.c = m7gVar;
        blVar.a = new nf3((m7g) blVar.c, new fh5((byte) 20), ((zx3) blVar.b).h);
        zx3 zx3Var = (zx3) blVar.b;
        ArrayList arrayList = new ArrayList();
        zx3Var.a.writeLock().lock();
        try {
            zx3Var.c = (byte) 1;
            arrayList.addAll(zx3Var.b);
            zx3Var.b.clear();
            zx3Var.a.writeLock().unlock();
            zx3Var.d.post(new xx3(arrayList, zx3Var.c, null));
        } catch (Throwable th) {
            zx3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
