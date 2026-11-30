// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vze extends jbe {
    private static final vze zzb;
    private int zzd;
    private int zze;

    static {
        vze vzeVar = new vze();
        zzb = vzeVar;
        jbe.k(vze.class, vzeVar);
    }

    public static vze n() {
        return zzb;
    }

    @Override // jbe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bke(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", e0e.i});
        }
        if (i2 == 3) {
            return new vze();
        }
        if (i2 == 4) {
            return new kyd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
