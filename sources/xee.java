// default package

/* loaded from: classes.dex */
public final class xee implements pge {
    public pge[] a;

    @Override // pge
    public final boolean zza(Class cls) {
        for (pge pgeVar : this.a) {
            if (pgeVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // pge
    public final fke zzb(Class cls) {
        for (pge pgeVar : this.a) {
            if (pgeVar.zza(cls)) {
                return pgeVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
