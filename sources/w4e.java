// default package

/* loaded from: classes.dex */
public final class w4e implements t7e {
    public final uvd a;
    public final hbe b;
    public final jsd c;

    public w4e(hbe hbeVar, jsd jsdVar, uvd uvdVar) {
        this.b = hbeVar;
        jsdVar.getClass();
        this.c = jsdVar;
        this.a = uvdVar;
    }

    @Override // t7e
    public final Object a() {
        return ((svd) this.a.a(5)).c();
    }

    @Override // t7e
    public final void b(Object obj) {
        this.b.getClass();
        ((uvd) obj).zzjp.d = false;
        this.c.getClass();
        zt2.t(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // t7e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, tnd tndVar) {
        uvd uvdVar = (uvd) obj;
        bbe bbeVar = uvdVar.zzjp;
        if (bbeVar == bbe.e) {
            bbeVar = bbe.b();
            uvdVar.zzjp = bbeVar;
        }
        bbe bbeVar2 = bbeVar;
        while (i < i2) {
            int d = fdf.d(bArr, i, tndVar);
            int i3 = tndVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                tnd tndVar2 = tndVar;
                i = (i3 & 7) == 2 ? fdf.b(i3, bArr2, d, i4, bbeVar2, tndVar2) : fdf.a(i3, bArr2, d, i4, tndVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                tnd tndVar3 = tndVar;
                int i6 = 0;
                eqd eqdVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = fdf.d(bArr3, d, tndVar3);
                    int i7 = tndVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = fdf.i(bArr3, i, tndVar3);
                            eqdVar = (eqd) tndVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = fdf.a(i7, bArr3, i, i5, tndVar3);
                        }
                    } else if (i9 == 0) {
                        d = fdf.d(bArr3, i, tndVar3);
                        i6 = tndVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (eqdVar != null) {
                    bbeVar2.a((i6 << 3) | 2, eqdVar);
                }
                bArr = bArr3;
                i2 = i5;
                tndVar = tndVar3;
            }
        }
        if (i != i2) {
            throw uxd.b();
        }
    }

    @Override // t7e
    public final void d(uvd uvdVar, uvd uvdVar2) {
        e8e.a(this.b, uvdVar, uvdVar2);
    }

    @Override // t7e
    public final int e(uvd uvdVar) {
        this.b.getClass();
        return uvdVar.zzjp.hashCode();
    }

    @Override // t7e
    public final boolean f(uvd uvdVar, uvd uvdVar2) {
        this.b.getClass();
        return uvdVar.zzjp.equals(uvdVar2.zzjp);
    }

    @Override // t7e
    public final boolean g(Object obj) {
        this.c.getClass();
        zt2.t(obj);
        throw null;
    }
}
