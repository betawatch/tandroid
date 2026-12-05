// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wsf implements zsf {
    public final zsf[] a;

    public wsf(zsf... zsfVarArr) {
        this.a = zsfVarArr;
    }

    @Override // zsf
    public final otf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            zsf zsfVar = this.a[i];
            if (zsfVar.zzc(cls)) {
                return zsfVar.zzb(cls);
            }
        }
        ucc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // zsf
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
