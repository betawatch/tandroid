// default package

/* loaded from: classes.dex */
public final class yhe implements wke {
    public final x8e a;
    public final koe b;
    public final l5e c;

    public yhe(koe koeVar, l5e l5eVar, x8e x8eVar) {
        this.b = koeVar;
        l5eVar.getClass();
        this.c = l5eVar;
        this.a = x8eVar;
    }

    @Override // wke
    public final Object a() {
        return ((v8e) this.a.a(5)).c();
    }

    @Override // wke
    public final void b(Object obj) {
        this.b.getClass();
        ((x8e) obj).zzjp.d = false;
        this.c.getClass();
        xv2.u(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // wke
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, y0e y0eVar) {
        x8e x8eVar = (x8e) obj;
        eoe eoeVar = x8eVar.zzjp;
        if (eoeVar == eoe.e) {
            eoeVar = eoe.b();
            x8eVar.zzjp = eoeVar;
        }
        eoe eoeVar2 = eoeVar;
        while (i < i2) {
            int d = yqf.d(bArr, i, y0eVar);
            int i3 = y0eVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                y0e y0eVar2 = y0eVar;
                i = (i3 & 7) == 2 ? yqf.b(i3, bArr2, d, i4, eoeVar2, y0eVar2) : yqf.a(i3, bArr2, d, i4, y0eVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                y0e y0eVar3 = y0eVar;
                int i6 = 0;
                g3e g3eVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = yqf.d(bArr3, d, y0eVar3);
                    int i7 = y0eVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = yqf.i(bArr3, i, y0eVar3);
                            g3eVar = (g3e) y0eVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = yqf.a(i7, bArr3, i, i5, y0eVar3);
                        }
                    } else if (i9 == 0) {
                        d = yqf.d(bArr3, i, y0eVar3);
                        i6 = y0eVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (g3eVar != null) {
                    eoeVar2.a((i6 << 3) | 2, g3eVar);
                }
                bArr = bArr3;
                i2 = i5;
                y0eVar = y0eVar3;
            }
        }
        if (i != i2) {
            throw xae.b();
        }
    }

    @Override // wke
    public final void d(x8e x8eVar, x8e x8eVar2) {
        hle.a(this.b, x8eVar, x8eVar2);
    }

    @Override // wke
    public final int e(x8e x8eVar) {
        this.b.getClass();
        return x8eVar.zzjp.hashCode();
    }

    @Override // wke
    public final boolean f(x8e x8eVar, x8e x8eVar2) {
        this.b.getClass();
        return x8eVar.zzjp.equals(x8eVar2.zzjp);
    }

    @Override // wke
    public final boolean g(Object obj) {
        this.c.getClass();
        xv2.u(obj);
        throw null;
    }
}
