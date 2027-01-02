// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zji extends tri {
    private static final zji zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private wri zzg;
    private wri zzh;
    private bsi zzi;
    private bsi zzj;
    private int zzk;

    static {
        zji zjiVar = new zji();
        zzb = zjiVar;
        tri.e(zji.class, zjiVar);
    }

    public zji() {
        uri uriVar = uri.d;
        this.zzg = uriVar;
        this.zzh = uriVar;
        pti ptiVar = pti.d;
        this.zzi = ptiVar;
        this.zzj = ptiVar;
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzd", "zze", "zzf", cri.s, "zzg", "zzh", "zzi", "zzj", "zzk", qh7.r});
        }
        if (i2 == 3) {
            return new zji();
        }
        if (i2 == 4) {
            return new ylh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
