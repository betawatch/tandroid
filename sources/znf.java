// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class znf implements cof {
    public final cof[] a;

    public znf(cof... cofVarArr) {
        this.a = cofVarArr;
    }

    @Override // cof
    public final rof zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            cof cofVar = this.a[i];
            if (cofVar.zzc(cls)) {
                return cofVar.zzb(cls);
            }
        }
        xjc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // cof
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
