// default package

import java.io.IOException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xwe extends vhe {
    private static final xwe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private xye zzh;
    private int zzi;

    static {
        xwe xweVar = new xwe();
        zzb = xweVar;
        vhe.k(xwe.class, xweVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [tqe] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, vhe] */
    public static xwe n(byte[] bArr, gde gdeVar) {
        xwe xweVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (vhe) xweVar.d(4);
            try {
                ?? a = bqe.c.a(r2.getClass());
                is6 is6Var = new is6();
                gdeVar.getClass();
                a.a(r2, bArr, 0, length, is6Var);
                a.zzf(r2);
                xweVar = r2;
            } catch (mje e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof mje) {
                    throw ((mje) e2.getCause());
                }
                throw new mje(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                zad.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (nte e3) {
                zad.i(e3.getMessage());
                return null;
            }
        }
        if (xweVar == null || vhe.c(xweVar, true)) {
            return xweVar;
        }
        zad.i(new nte().getMessage());
        return null;
    }

    public static void p(xwe xweVar, vze vzeVar) {
        xweVar.zzi = vzeVar.a;
        xweVar.zzd |= 4;
    }

    public static /* synthetic */ void q(xwe xweVar, xye xyeVar) {
        xweVar.zzh = xyeVar;
        xweVar.zzd |= 2;
    }

    public static /* synthetic */ void r(xwe xweVar, x3f x3fVar) {
        xweVar.zzf = x3fVar;
        xweVar.zze = 7;
    }

    public static /* synthetic */ void s(xwe xweVar, v6f v6fVar) {
        xweVar.zzf = v6fVar;
        xweVar.zze = 6;
    }

    public static /* synthetic */ void t(xwe xweVar, int i) {
        xweVar.zzg = i - 1;
        xweVar.zzd |= 1;
    }

    public static lwe u() {
        return (lwe) zzb.f();
    }

    @Override // vhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nqe(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", r6e.c, "zzh", d2f.class, "zzi", r6e.e, v6f.class, x3f.class});
        }
        if (i2 == 3) {
            return new xwe();
        }
        if (i2 == 4) {
            return new lwe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final x3f o() {
        return this.zze == 7 ? (x3f) this.zzf : x3f.o();
    }
}
