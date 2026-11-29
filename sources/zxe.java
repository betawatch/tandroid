// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zxe extends dae {
    private static final zxe zzb;
    private int zzd;
    private fre zze;
    private long zzf;

    static {
        zxe zxeVar = new zxe();
        zzb = zxeVar;
        dae.k(zxe.class, zxeVar);
    }

    public static /* synthetic */ void n(zxe zxeVar, fre freVar) {
        zxeVar.zze = freVar;
        zxeVar.zzd |= 1;
    }

    public static /* synthetic */ void o(zxe zxeVar, long j) {
        zxeVar.zzd |= 2;
        zxeVar.zzf = j;
    }

    public static oxe p() {
        return (oxe) zzb.f();
    }

    @Override // dae
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new vie(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zxe();
        }
        if (i2 == 4) {
            return new oxe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
