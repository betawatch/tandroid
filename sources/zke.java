// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class zke implements jme {
    public final b3e a;
    public final jhd b;

    public zke(jhd jhdVar, b3e b3eVar) {
        snd sndVar = k9e.a;
        this.b = jhdVar;
        this.a = b3eVar;
    }

    @Override // jme
    public final void a(Object obj, byte[] bArr, int i, int i2, op6 op6Var) {
        lde ldeVar = (lde) obj;
        if (ldeVar.zzc == qpe.f) {
            ldeVar.zzc = qpe.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // jme
    public final boolean b(lde ldeVar, lde ldeVar2) {
        return ldeVar.zzc.equals(ldeVar2.zzc);
    }

    @Override // jme
    public final int c(lde ldeVar) {
        return ldeVar.zzc.hashCode();
    }

    @Override // jme
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // jme
    public final int e(lde ldeVar) {
        qpe qpeVar = ldeVar.zzc;
        int i = qpeVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < qpeVar.a; i3++) {
            int i4 = qpeVar.b[i3] >>> 3;
            i6e i6eVar = (i6e) qpeVar.c[i3];
            int b = l7e.b(8) << 1;
            int b2 = l7e.b(i4) + l7e.b(16);
            int b3 = l7e.b(24);
            int j = i6eVar.j();
            i2 += b + b2 + utb.g(j, j, b3);
        }
        qpeVar.d = i2;
        return i2;
    }

    @Override // jme
    public final void f(Object obj, hxd hxdVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // jme
    public final lde zze() {
        b3e b3eVar = this.a;
        if (b3eVar instanceof lde) {
            return (lde) ((lde) b3eVar).d(4);
        }
        nbe nbeVar = (nbe) ((lde) b3eVar).d(5);
        boolean m = nbeVar.b.m();
        lde ldeVar = nbeVar.b;
        if (!m) {
            return ldeVar;
        }
        ldeVar.getClass();
        rle.c.a(ldeVar.getClass()).zzf(ldeVar);
        ldeVar.j();
        return nbeVar.b;
    }

    @Override // jme
    public final void zzf(Object obj) {
        this.b.getClass();
        qpe qpeVar = ((lde) obj).zzc;
        if (qpeVar.e) {
            qpeVar.e = false;
        }
        snd sndVar = k9e.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // jme
    public final void zzg(Object obj, Object obj2) {
        xme.o(obj, obj2);
    }
}
