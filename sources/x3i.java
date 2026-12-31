// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x3i extends ofh {
    private static final x3i zzb;
    private int zzd;
    private int zze;

    static {
        x3i x3iVar = new x3i();
        zzb = x3iVar;
        ofh.k(x3i.class, x3iVar);
    }

    public static x3i n() {
        return zzb;
    }

    @Override // ofh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new eoh(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", k4h.i});
        }
        if (i2 == 3) {
            return new x3i();
        }
        if (i2 == 4) {
            return new q2h(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
