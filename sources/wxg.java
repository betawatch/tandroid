// default package

/* loaded from: classes.dex */
public final class wxg implements t0h {
    public final vog a;
    public final h4h b;
    public final jlg c;

    public wxg(h4h h4hVar, jlg jlgVar, vog vogVar) {
        this.b = h4hVar;
        jlgVar.getClass();
        this.c = jlgVar;
        this.a = vogVar;
    }

    @Override // t0h
    public final Object a() {
        return ((tog) this.a.a(5)).c();
    }

    @Override // t0h
    public final void b(Object obj) {
        this.b.getClass();
        ((vog) obj).zzjp.d = false;
        this.c.getClass();
        eu2.u(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // t0h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, vgg vggVar) {
        vog vogVar = (vog) obj;
        b4h b4hVar = vogVar.zzjp;
        if (b4hVar == b4h.e) {
            b4hVar = b4h.b();
            vogVar.zzjp = b4hVar;
        }
        b4h b4hVar2 = b4hVar;
        while (i < i2) {
            int d = j7i.d(bArr, i, vggVar);
            int i3 = vggVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                vgg vggVar2 = vggVar;
                i = (i3 & 7) == 2 ? j7i.b(i3, bArr2, d, i4, b4hVar2, vggVar2) : j7i.a(i3, bArr2, d, i4, vggVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                vgg vggVar3 = vggVar;
                int i6 = 0;
                cjg cjgVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = j7i.d(bArr3, d, vggVar3);
                    int i7 = vggVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = j7i.i(bArr3, i, vggVar3);
                            cjgVar = (cjg) vggVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = j7i.a(i7, bArr3, i, i5, vggVar3);
                        }
                    } else if (i9 == 0) {
                        d = j7i.d(bArr3, i, vggVar3);
                        i6 = vggVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (cjgVar != null) {
                    b4hVar2.a((i6 << 3) | 2, cjgVar);
                }
                bArr = bArr3;
                i2 = i5;
                vggVar = vggVar3;
            }
        }
        if (i != i2) {
            throw vqg.b();
        }
    }

    @Override // t0h
    public final void d(vog vogVar, vog vogVar2) {
        e1h.a(this.b, vogVar, vogVar2);
    }

    @Override // t0h
    public final int e(vog vogVar) {
        this.b.getClass();
        return vogVar.zzjp.hashCode();
    }

    @Override // t0h
    public final boolean f(vog vogVar, vog vogVar2) {
        this.b.getClass();
        return vogVar.zzjp.equals(vogVar2.zzjp);
    }

    @Override // t0h
    public final boolean g(Object obj) {
        this.c.getClass();
        eu2.u(obj);
        throw null;
    }
}
