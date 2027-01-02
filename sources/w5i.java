// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w5i implements f7i {
    public f7i[] a;

    @Override // f7i
    public final boolean zza(Class cls) {
        for (f7i f7iVar : this.a) {
            if (f7iVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // f7i
    public final v9i zzb(Class cls) {
        for (f7i f7iVar : this.a) {
            if (f7iVar.zza(cls)) {
                return f7iVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
