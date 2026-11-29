// default package

/* loaded from: classes.dex */
public final class xzd implements v2e {
    public final vqd a;
    public final j6e b;
    public final jnd c;

    public xzd(j6e j6eVar, jnd jndVar, vqd vqdVar) {
        this.b = j6eVar;
        jndVar.getClass();
        this.c = jndVar;
        this.a = vqdVar;
    }

    @Override // v2e
    public final Object a() {
        return ((tqd) this.a.a(5)).c();
    }

    @Override // v2e
    public final void b(Object obj) {
        this.b.getClass();
        ((vqd) obj).zzjp.d = false;
        this.c.getClass();
        ht2.u(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // v2e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, uid uidVar) {
        vqd vqdVar = (vqd) obj;
        d6e d6eVar = vqdVar.zzjp;
        if (d6eVar == d6e.e) {
            d6eVar = d6e.b();
            vqdVar.zzjp = d6eVar;
        }
        d6e d6eVar2 = d6eVar;
        while (i < i2) {
            int d = s7f.d(bArr, i, uidVar);
            int i3 = uidVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                uid uidVar2 = uidVar;
                i = (i3 & 7) == 2 ? s7f.b(i3, bArr2, d, i4, d6eVar2, uidVar2) : s7f.a(i3, bArr2, d, i4, uidVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                uid uidVar3 = uidVar;
                int i6 = 0;
                eld eldVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = s7f.d(bArr3, d, uidVar3);
                    int i7 = uidVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = s7f.i(bArr3, i, uidVar3);
                            eldVar = (eld) uidVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = s7f.a(i7, bArr3, i, i5, uidVar3);
                        }
                    } else if (i9 == 0) {
                        d = s7f.d(bArr3, i, uidVar3);
                        i6 = uidVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (eldVar != null) {
                    d6eVar2.a((i6 << 3) | 2, eldVar);
                }
                bArr = bArr3;
                i2 = i5;
                uidVar = uidVar3;
            }
        }
        if (i != i2) {
            throw vsd.b();
        }
    }

    @Override // v2e
    public final void d(vqd vqdVar, vqd vqdVar2) {
        g3e.a(this.b, vqdVar, vqdVar2);
    }

    @Override // v2e
    public final int e(vqd vqdVar) {
        this.b.getClass();
        return vqdVar.zzjp.hashCode();
    }

    @Override // v2e
    public final boolean f(vqd vqdVar, vqd vqdVar2) {
        this.b.getClass();
        return vqdVar.zzjp.equals(vqdVar2.zzjp);
    }

    @Override // v2e
    public final boolean g(Object obj) {
        this.c.getClass();
        ht2.u(obj);
        throw null;
    }
}
