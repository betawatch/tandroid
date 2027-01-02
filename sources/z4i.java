// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z4i extends b4i {
    @Override // b4i
    public final void a(p0i p0iVar, p0i p0iVar2, long j) {
        n2i n2iVar = (n2i) ldi.l(p0iVar, j);
        n2i n2iVar2 = (n2i) ldi.l(p0iVar2, j);
        int size = n2iVar.size();
        int size2 = n2iVar2.size();
        if (size > 0 && size2 > 0) {
            if (!n2iVar.zza()) {
                n2iVar = n2iVar.zza(size2 + size);
            }
            n2iVar.addAll(n2iVar2);
        }
        if (size > 0) {
            n2iVar2 = n2iVar;
        }
        ldi.d(j, p0iVar, n2iVar2);
    }

    @Override // b4i
    public final void b(long j, Object obj) {
        ((n2i) ldi.l(obj, j)).zzb();
    }
}
