// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vbg extends sxg {
    private static final vbg zzg;
    private static volatile i6h zzh;
    private int zzc;
    private ybg zzd;
    private acg zze;
    private pzg zzf = z6h.d;

    static {
        vbg vbgVar = new vbg();
        zzg = vbgVar;
        sxg.g(vbg.class, vbgVar);
    }

    public static ubg l() {
        return (ubg) ((oxg) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i6h, java.lang.Object] */
    @Override // sxg
    public final Object d(int i) {
        i6h i6hVar;
        switch (scg.a[i - 1]) {
            case 1:
                return new vbg();
            case 2:
                return new ubg(zzg);
            case 3:
                return new x6h(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", obg.class});
            case 4:
                return zzg;
            case 5:
                i6h i6hVar2 = zzh;
                if (i6hVar2 != null) {
                    return i6hVar2;
                }
                synchronized (vbg.class) {
                    i6h i6hVar3 = zzh;
                    i6hVar = i6hVar3;
                    if (i6hVar3 == null) {
                        ?? nxgVar = new nxg();
                        zzh = nxgVar;
                        i6hVar = nxgVar;
                    }
                }
                return i6hVar;
            case 6:
                return (byte) 1;
            default:
                j9f.a();
            case 7:
                return null;
        }
    }

    public final void j(ybg ybgVar) {
        this.zzd = ybgVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        pzg pzgVar = this.zzf;
        if (!pzgVar.zza()) {
            int size = pzgVar.size();
            this.zzf = pzgVar.zza(size == 0 ? 10 : size << 1);
        }
        vng.a(arrayList, this.zzf);
    }
}
