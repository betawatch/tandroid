// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xbf implements fdf {
    public fdf[] a;

    @Override // fdf
    public final boolean zza(Class cls) {
        for (fdf fdfVar : this.a) {
            if (fdfVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // fdf
    public final uff zzb(Class cls) {
        for (fdf fdfVar : this.a) {
            if (fdfVar.zza(cls)) {
                return fdfVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
