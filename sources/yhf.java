// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yhf extends ahf {
    @Override // ahf
    public final void a(odf odfVar, odf odfVar2, long j) {
        lff lffVar = (lff) jqf.l(odfVar, j);
        lff lffVar2 = (lff) jqf.l(odfVar2, j);
        int size = lffVar.size();
        int size2 = lffVar2.size();
        if (size > 0 && size2 > 0) {
            if (!lffVar.zza()) {
                lffVar = lffVar.zza(size2 + size);
            }
            lffVar.addAll(lffVar2);
        }
        if (size > 0) {
            lffVar2 = lffVar;
        }
        jqf.d(j, odfVar, lffVar2);
    }

    @Override // ahf
    public final void b(long j, Object obj) {
        ((lff) jqf.l(obj, j)).zzb();
    }
}
