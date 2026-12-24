// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class yyf extends azf {
    @Override // azf
    public final void a(long j, Object obj) {
        nwf nwfVar = (nwf) ((fyf) i0g.g(obj, j));
        if (nwfVar.a) {
            nwfVar.a = false;
        }
    }

    @Override // azf
    public final void b(long j, Object obj, Object obj2) {
        fyf fyfVar = (fyf) i0g.g(obj, j);
        fyf fyfVar2 = (fyf) i0g.g(obj2, j);
        int size = fyfVar.size();
        int size2 = fyfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((nwf) fyfVar).a) {
                fyfVar = fyfVar.zzg(size2 + size);
            }
            fyfVar.addAll(fyfVar2);
        }
        if (size > 0) {
            fyfVar2 = fyfVar;
        }
        i0g.i(obj, j, fyfVar2);
    }
}
