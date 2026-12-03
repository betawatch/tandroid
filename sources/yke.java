// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yke implements ime {
    public final a3e a;
    public final ihd b;

    public yke(ihd ihdVar, a3e a3eVar) {
        rnd rndVar = j9e.a;
        this.b = ihdVar;
        this.a = a3eVar;
    }

    @Override // ime
    public final void a(Object obj, byte[] bArr, int i, int i2, np6 np6Var) {
        kde kdeVar = (kde) obj;
        if (kdeVar.zzc == ppe.f) {
            kdeVar.zzc = ppe.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // ime
    public final boolean b(kde kdeVar, kde kdeVar2) {
        return kdeVar.zzc.equals(kdeVar2.zzc);
    }

    @Override // ime
    public final int c(kde kdeVar) {
        return kdeVar.zzc.hashCode();
    }

    @Override // ime
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // ime
    public final int e(kde kdeVar) {
        ppe ppeVar = kdeVar.zzc;
        int i = ppeVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < ppeVar.a; i3++) {
            int i4 = ppeVar.b[i3] >>> 3;
            h6e h6eVar = (h6e) ppeVar.c[i3];
            int b = k7e.b(8) << 1;
            int b2 = k7e.b(i4) + k7e.b(16);
            int b3 = k7e.b(24);
            int j = h6eVar.j();
            i2 += b + b2 + ttb.g(j, j, b3);
        }
        ppeVar.d = i2;
        return i2;
    }

    @Override // ime
    public final void f(Object obj, gxd gxdVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // ime
    public final kde zze() {
        a3e a3eVar = this.a;
        if (a3eVar instanceof kde) {
            return (kde) ((kde) a3eVar).d(4);
        }
        mbe mbeVar = (mbe) ((kde) a3eVar).d(5);
        boolean m = mbeVar.b.m();
        kde kdeVar = mbeVar.b;
        if (!m) {
            return kdeVar;
        }
        kdeVar.getClass();
        qle.c.a(kdeVar.getClass()).zzf(kdeVar);
        kdeVar.j();
        return mbeVar.b;
    }

    @Override // ime
    public final void zzf(Object obj) {
        this.b.getClass();
        ppe ppeVar = ((kde) obj).zzc;
        if (ppeVar.e) {
            ppeVar.e = false;
        }
        rnd rndVar = j9e.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // ime
    public final void zzg(Object obj, Object obj2) {
        wme.o(obj, obj2);
    }
}
