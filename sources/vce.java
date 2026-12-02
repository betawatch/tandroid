// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class vce extends vye {
    private static final vce zzj;
    private static volatile l7f zzk;
    private int zzc;
    private float zzd;
    private float zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    static {
        vce vceVar = new vce();
        zzj = vceVar;
        vye.g(vce.class, vceVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l7f] */
    @Override // vye
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new vce();
            case 2:
                return new ice(zzj);
            case 3:
                return new a8f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                l7f l7fVar2 = zzk;
                if (l7fVar2 != null) {
                    return l7fVar2;
                }
                synchronized (vce.class) {
                    l7f l7fVar3 = zzk;
                    l7fVar = l7fVar3;
                    if (l7fVar3 == null) {
                        ?? qyeVar = new qye();
                        zzk = qyeVar;
                        l7fVar = qyeVar;
                    }
                }
                return l7fVar;
            case 6:
                return (byte) 1;
            default:
                h7d.b();
            case 7:
                return null;
        }
    }
}
