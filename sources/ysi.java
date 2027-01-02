// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ysi implements bti {
    public final bti[] a;

    public ysi(bti... btiVarArr) {
        this.a = btiVarArr;
    }

    @Override // bti
    public final qti zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            bti btiVar = this.a[i];
            if (btiVar.zzc(cls)) {
                return btiVar.zzb(cls);
            }
        }
        o4g.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // bti
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
