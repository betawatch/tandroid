// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ybe extends xxe {
    private static final ybe zzg;
    private static volatile m6f zzh;
    private int zzc;
    private bce zzd;
    private dce zze;
    private uze zzf = d7f.d;

    static {
        ybe ybeVar = new ybe();
        zzg = ybeVar;
        xxe.g(ybe.class, ybeVar);
    }

    public static xbe l() {
        return (xbe) ((txe) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m6f] */
    @Override // xxe
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new ybe();
            case 2:
                return new xbe(zzg);
            case 3:
                return new b7f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", rbe.class});
            case 4:
                return zzg;
            case 5:
                m6f m6fVar2 = zzh;
                if (m6fVar2 != null) {
                    return m6fVar2;
                }
                synchronized (ybe.class) {
                    m6f m6fVar3 = zzh;
                    m6fVar = m6fVar3;
                    if (m6fVar3 == null) {
                        ?? sxeVar = new sxe();
                        zzh = sxeVar;
                        m6fVar = sxeVar;
                    }
                }
                return m6fVar;
            case 6:
                return (byte) 1;
            default:
                u5d.b();
            case 7:
                return null;
        }
    }

    public final void j(bce bceVar) {
        this.zzd = bceVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        uze uzeVar = this.zzf;
        if (!uzeVar.zza()) {
            int size = uzeVar.size();
            this.zzf = uzeVar.zza(size == 0 ? 10 : size << 1);
        }
        zne.a(arrayList, this.zzf);
    }
}
