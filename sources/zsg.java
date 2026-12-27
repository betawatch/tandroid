// default package

import java.io.IOException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zsg extends ydg {
    private static final zsg zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private zug zzh;
    private int zzi;

    static {
        zsg zsgVar = new zsg();
        zzb = zsgVar;
        ydg.k(zsg.class, zsgVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [vmg] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, ydg] */
    public static zsg n(byte[] bArr, j9g j9gVar) {
        zsg zsgVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (ydg) zsgVar.d(4);
            try {
                ?? a = dmg.c.a(r2.getClass());
                hz6 hz6Var = new hz6();
                j9gVar.getClass();
                a.a(r2, bArr, 0, length, hz6Var);
                a.zzf(r2);
                zsgVar = r2;
            } catch (pfg e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof pfg) {
                    throw ((pfg) e2.getCause());
                }
                throw new pfg(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                yaf.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (ppg e3) {
                yaf.m(e3.getMessage());
                return null;
            }
        }
        if (zsgVar == null || ydg.c(zsgVar, true)) {
            return zsgVar;
        }
        yaf.m(new ppg().getMessage());
        return null;
    }

    public static void p(zsg zsgVar, xvg xvgVar) {
        zsgVar.zzi = xvgVar.a;
        zsgVar.zzd |= 4;
    }

    public static /* synthetic */ void q(zsg zsgVar, zug zugVar) {
        zsgVar.zzh = zugVar;
        zsgVar.zzd |= 2;
    }

    public static /* synthetic */ void r(zsg zsgVar, zzg zzgVar) {
        zsgVar.zzf = zzgVar;
        zsgVar.zze = 7;
    }

    public static /* synthetic */ void s(zsg zsgVar, x2h x2hVar) {
        zsgVar.zzf = x2hVar;
        zsgVar.zze = 6;
    }

    public static /* synthetic */ void t(zsg zsgVar, int i) {
        zsgVar.zzg = i - 1;
        zsgVar.zzd |= 1;
    }

    public static nsg u() {
        return (nsg) zzb.f();
    }

    @Override // ydg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pmg(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", u2g.c, "zzh", fyg.class, "zzi", u2g.e, x2h.class, zzg.class});
        }
        if (i2 == 3) {
            return new zsg();
        }
        if (i2 == 4) {
            return new nsg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final zzg o() {
        return this.zze == 7 ? (zzg) this.zzf : zzg.o();
    }
}
