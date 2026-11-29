// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xze extends zye {
    @Override // zye
    public final void a(nve nveVar, nve nveVar2, long j) {
        kxe kxeVar = (kxe) j8f.l(nveVar, j);
        kxe kxeVar2 = (kxe) j8f.l(nveVar2, j);
        int size = kxeVar.size();
        int size2 = kxeVar2.size();
        if (size > 0 && size2 > 0) {
            if (!kxeVar.zza()) {
                kxeVar = kxeVar.zza(size2 + size);
            }
            kxeVar.addAll(kxeVar2);
        }
        if (size > 0) {
            kxeVar2 = kxeVar;
        }
        j8f.d(j, nveVar, kxeVar2);
    }

    @Override // zye
    public final void b(long j, Object obj) {
        ((kxe) j8f.l(obj, j)).zzb();
    }
}
