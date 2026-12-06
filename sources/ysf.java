// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ysf extends atf {
    @Override // atf
    public final void a(long j, Object obj) {
        nqf nqfVar = (nqf) ((fsf) iuf.g(obj, j));
        if (nqfVar.a) {
            nqfVar.a = false;
        }
    }

    @Override // atf
    public final void b(long j, Object obj, Object obj2) {
        fsf fsfVar = (fsf) iuf.g(obj, j);
        fsf fsfVar2 = (fsf) iuf.g(obj2, j);
        int size = fsfVar.size();
        int size2 = fsfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((nqf) fsfVar).a) {
                fsfVar = fsfVar.zzg(size2 + size);
            }
            fsfVar.addAll(fsfVar2);
        }
        if (size > 0) {
            fsfVar2 = fsfVar;
        }
        iuf.i(obj, j, fsfVar2);
    }
}
