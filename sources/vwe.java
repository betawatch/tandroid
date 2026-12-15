// default package

import java.io.IOException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vwe extends the {
    private static final vwe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private vye zzh;
    private int zzi;

    static {
        vwe vweVar = new vwe();
        zzb = vweVar;
        the.k(vwe.class, vweVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [rqe] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, the] */
    public static vwe n(byte[] bArr, ede edeVar) {
        vwe vweVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (the) vweVar.d(4);
            try {
                ?? a = zpe.c.a(r2.getClass());
                hs6 hs6Var = new hs6();
                edeVar.getClass();
                a.a(r2, bArr, 0, length, hs6Var);
                a.zzf(r2);
                vweVar = r2;
            } catch (kje e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof kje) {
                    throw ((kje) e2.getCause());
                }
                throw new kje(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                xad.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (lte e3) {
                xad.i(e3.getMessage());
                return null;
            }
        }
        if (vweVar == null || the.c(vweVar, true)) {
            return vweVar;
        }
        xad.i(new lte().getMessage());
        return null;
    }

    public static void p(vwe vweVar, tze tzeVar) {
        vweVar.zzi = tzeVar.a;
        vweVar.zzd |= 4;
    }

    public static /* synthetic */ void q(vwe vweVar, vye vyeVar) {
        vweVar.zzh = vyeVar;
        vweVar.zzd |= 2;
    }

    public static /* synthetic */ void r(vwe vweVar, v3f v3fVar) {
        vweVar.zzf = v3fVar;
        vweVar.zze = 7;
    }

    public static /* synthetic */ void s(vwe vweVar, t6f t6fVar) {
        vweVar.zzf = t6fVar;
        vweVar.zze = 6;
    }

    public static /* synthetic */ void t(vwe vweVar, int i) {
        vweVar.zzg = i - 1;
        vweVar.zzd |= 1;
    }

    public static jwe u() {
        return (jwe) zzb.f();
    }

    @Override // the
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lqe(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", p6e.c, "zzh", b2f.class, "zzi", p6e.e, t6f.class, v3f.class});
        }
        if (i2 == 3) {
            return new vwe();
        }
        if (i2 == 4) {
            return new jwe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final v3f o() {
        return this.zze == 7 ? (v3f) this.zzf : v3f.o();
    }
}
