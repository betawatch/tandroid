// default package

import java.io.IOException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zwe extends xhe {
    private static final zwe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private zye zzh;
    private int zzi;

    static {
        zwe zweVar = new zwe();
        zzb = zweVar;
        xhe.k(zwe.class, zweVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [vqe] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, xhe] */
    public static zwe n(byte[] bArr, ide ideVar) {
        zwe zweVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (xhe) zweVar.d(4);
            try {
                ?? a = dqe.c.a(r2.getClass());
                ks6 ks6Var = new ks6();
                ideVar.getClass();
                a.a(r2, bArr, 0, length, ks6Var);
                a.zzf(r2);
                zweVar = r2;
            } catch (oje e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof oje) {
                    throw ((oje) e2.getCause());
                }
                throw new oje(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                bbd.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (pte e3) {
                bbd.i(e3.getMessage());
                return null;
            }
        }
        if (zweVar == null || xhe.c(zweVar, true)) {
            return zweVar;
        }
        bbd.i(new pte().getMessage());
        return null;
    }

    public static void p(zwe zweVar, xze xzeVar) {
        zweVar.zzi = xzeVar.a;
        zweVar.zzd |= 4;
    }

    public static /* synthetic */ void q(zwe zweVar, zye zyeVar) {
        zweVar.zzh = zyeVar;
        zweVar.zzd |= 2;
    }

    public static /* synthetic */ void r(zwe zweVar, z3f z3fVar) {
        zweVar.zzf = z3fVar;
        zweVar.zze = 7;
    }

    public static /* synthetic */ void s(zwe zweVar, x6f x6fVar) {
        zweVar.zzf = x6fVar;
        zweVar.zze = 6;
    }

    public static /* synthetic */ void t(zwe zweVar, int i) {
        zweVar.zzg = i - 1;
        zweVar.zzd |= 1;
    }

    public static nwe u() {
        return (nwe) zzb.f();
    }

    @Override // xhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pqe(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", t6e.c, "zzh", f2f.class, "zzi", t6e.e, x6f.class, z3f.class});
        }
        if (i2 == 3) {
            return new zwe();
        }
        if (i2 == 4) {
            return new nwe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final z3f o() {
        return this.zze == 7 ? (z3f) this.zzf : z3f.o();
    }
}
