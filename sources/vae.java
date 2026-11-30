// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vae extends uwe {
    private static final vae zzg;
    private static volatile j5f zzh;
    private int zzc;
    private yae zzd;
    private abe zze;
    private rye zzf = a6f.d;

    static {
        vae vaeVar = new vae();
        zzg = vaeVar;
        uwe.g(vae.class, vaeVar);
    }

    public static uae l() {
        return (uae) ((qwe) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [j5f, java.lang.Object] */
    @Override // uwe
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new vae();
            case 2:
                return new uae(zzg);
            case 3:
                return new y5f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", oae.class});
            case 4:
                return zzg;
            case 5:
                j5f j5fVar2 = zzh;
                if (j5fVar2 != null) {
                    return j5fVar2;
                }
                synchronized (vae.class) {
                    j5f j5fVar3 = zzh;
                    j5fVar = j5fVar3;
                    if (j5fVar3 == null) {
                        ?? pweVar = new pwe();
                        zzh = pweVar;
                        j5fVar = pweVar;
                    }
                }
                return j5fVar;
            case 6:
                return (byte) 1;
            default:
                p4d.b();
            case 7:
                return null;
        }
    }

    public final void j(yae yaeVar) {
        this.zzd = yaeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        rye ryeVar = this.zzf;
        if (!ryeVar.zza()) {
            int size = ryeVar.size();
            this.zzf = ryeVar.zza(size == 0 ? 10 : size << 1);
        }
        wme.a(arrayList, this.zzf);
    }
}
