// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class x5f implements f7f {
    public f7f[] a;

    @Override // f7f
    public final boolean zza(Class cls) {
        for (f7f f7fVar : this.a) {
            if (f7fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // f7f
    public final u9f zzb(Class cls) {
        for (f7f f7fVar : this.a) {
            if (f7fVar.zza(cls)) {
                return f7fVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
