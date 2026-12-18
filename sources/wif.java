// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wif implements fkf {
    public fkf[] a;

    @Override // fkf
    public final boolean zza(Class cls) {
        for (fkf fkfVar : this.a) {
            if (fkfVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // fkf
    public final smf zzb(Class cls) {
        for (fkf fkfVar : this.a) {
            if (fkfVar.zza(cls)) {
                return fkfVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
