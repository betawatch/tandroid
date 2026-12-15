// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class yqe extends pyd {
    private static volatile t8e zzbg;
    private static final yqe zzbir;
    private g0e zzbiq = s9e.c;

    static {
        yqe yqeVar = new yqe();
        zzbir = yqeVar;
        pyd.c(yqe.class, yqeVar);
    }

    public static yqe f() {
        return zzbir;
    }

    public static yqe g(byte[] bArr) {
        pyd pydVar = (pyd) zzbir.a(4);
        try {
            m9e m9eVar = m9e.c;
            m9eVar.getClass();
            m9eVar.a(pydVar.getClass()).c(pydVar, bArr, 0, bArr.length, new oqd());
            m9eVar.a(pydVar.getClass()).b(pydVar);
            if (pydVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) pydVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = m9eVar.a(pydVar.getClass()).g(pydVar);
                    pydVar.a(2);
                }
            }
            if (z) {
                return (yqe) pydVar;
            }
            throw new p0e(new ks2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof p0e) {
                throw ((p0e) e.getCause());
            }
            throw new p0e(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw p0e.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, t8e] */
    @Override // pyd
    public final Object a(int i) {
        t8e t8eVar;
        switch (ire.a[i - 1]) {
            case 1:
                return new yqe();
            case 2:
                return new vqe(zzbir);
            case 3:
                return new y9e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", xqe.class});
            case 4:
                return zzbir;
            case 5:
                t8e t8eVar2 = zzbg;
                if (t8eVar2 != null) {
                    return t8eVar2;
                }
                synchronized (yqe.class) {
                    t8e t8eVar3 = zzbg;
                    t8eVar = t8eVar3;
                    if (t8eVar3 == null) {
                        ?? oydVar = new oyd();
                        zzbg = oydVar;
                        t8eVar = oydVar;
                    }
                }
                return t8eVar;
            case 6:
                return (byte) 1;
            default:
                zad.b();
            case 7:
                return null;
        }
    }

    public final g0e e() {
        return this.zzbiq;
    }
}
