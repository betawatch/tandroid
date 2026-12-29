// default package

/* loaded from: classes.dex */
public final class vug implements nwg {
    public nwg[] a;

    @Override // nwg
    public final boolean zza(Class cls) {
        for (nwg nwgVar : this.a) {
            if (nwgVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // nwg
    public final d0h zzb(Class cls) {
        for (nwg nwgVar : this.a) {
            if (nwgVar.zza(cls)) {
                return nwgVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
