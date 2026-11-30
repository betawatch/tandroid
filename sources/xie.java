// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xie implements hke {
    public final y0e a;
    public final gfd b;

    public xie(gfd gfdVar, y0e y0eVar) {
        old oldVar = h7e.a;
        this.b = gfdVar;
        this.a = y0eVar;
    }

    @Override // hke
    public final void a(Object obj, byte[] bArr, int i, int i2, xn6 xn6Var) {
        jbe jbeVar = (jbe) obj;
        if (jbeVar.zzc == one.f) {
            jbeVar.zzc = one.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // hke
    public final boolean b(jbe jbeVar, jbe jbeVar2) {
        return jbeVar.zzc.equals(jbeVar2.zzc);
    }

    @Override // hke
    public final int c(jbe jbeVar) {
        return jbeVar.zzc.hashCode();
    }

    @Override // hke
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // hke
    public final void e(Object obj, eb9 eb9Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // hke
    public final int f(jbe jbeVar) {
        one oneVar = jbeVar.zzc;
        int i = oneVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < oneVar.a; i3++) {
            int i4 = oneVar.b[i3] >>> 3;
            f4e f4eVar = (f4e) oneVar.c[i3];
            int b = i5e.b(8) << 1;
            int b2 = i5e.b(i4) + i5e.b(16);
            int b3 = i5e.b(24);
            int j = f4eVar.j();
            i2 += b + b2 + irb.g(j, j, b3);
        }
        oneVar.d = i2;
        return i2;
    }

    @Override // hke
    public final jbe zze() {
        y0e y0eVar = this.a;
        if (y0eVar instanceof jbe) {
            return (jbe) ((jbe) y0eVar).d(4);
        }
        l9e l9eVar = (l9e) ((jbe) y0eVar).d(5);
        boolean m = l9eVar.b.m();
        jbe jbeVar = l9eVar.b;
        if (!m) {
            return jbeVar;
        }
        jbeVar.getClass();
        pje.c.a(jbeVar.getClass()).zzf(jbeVar);
        jbeVar.j();
        return l9eVar.b;
    }

    @Override // hke
    public final void zzf(Object obj) {
        this.b.getClass();
        one oneVar = ((jbe) obj).zzc;
        if (oneVar.e) {
            oneVar.e = false;
        }
        old oldVar = h7e.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // hke
    public final void zzg(Object obj, Object obj2) {
        vke.o(obj, obj2);
    }
}
