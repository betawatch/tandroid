// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wuh implements fwh {
    public fwh[] a;

    @Override // fwh
    public final boolean zza(Class cls) {
        for (fwh fwhVar : this.a) {
            if (fwhVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // fwh
    public final tyh zzb(Class cls) {
        for (fwh fwhVar : this.a) {
            if (fwhVar.zza(cls)) {
                return fwhVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
