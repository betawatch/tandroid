// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ybf implements gdf {
    public gdf[] a;

    @Override // gdf
    public final boolean zza(Class cls) {
        for (gdf gdfVar : this.a) {
            if (gdfVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // gdf
    public final vff zzb(Class cls) {
        for (gdf gdfVar : this.a) {
            if (gdfVar.zza(cls)) {
                return gdfVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
