// default package

/* loaded from: classes.dex */
public final class xwd implements pyd {
    public pyd[] a;

    @Override // pyd
    public final boolean zza(Class cls) {
        for (pyd pydVar : this.a) {
            if (pydVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // pyd
    public final f2e zzb(Class cls) {
        for (pyd pydVar : this.a) {
            if (pydVar.zza(cls)) {
                return pydVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
