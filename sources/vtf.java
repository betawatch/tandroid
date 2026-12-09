// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vtf implements ytf {
    public final ytf[] a;

    public vtf(ytf... ytfVarArr) {
        this.a = ytfVarArr;
    }

    @Override // ytf
    public final nuf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            ytf ytfVar = this.a[i];
            if (ytfVar.zzc(cls)) {
                return ytfVar.zzb(cls);
            }
        }
        ffc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // ytf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
