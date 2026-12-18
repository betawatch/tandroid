// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zkf implements xmf {
    public final r3f a;
    public final mpf b;
    public final xaf c;

    public zkf(mpf mpfVar, xaf xafVar, r3f r3fVar) {
        this.b = mpfVar;
        xafVar.getClass();
        this.c = xafVar;
        this.a = r3fVar;
    }

    @Override // xmf
    public final boolean a(Object obj) {
        this.c.getClass();
        xv2.u(obj);
        throw null;
    }

    @Override // xmf
    public final void b(Object obj) {
        this.b.getClass();
        ((odf) obj).zzb.e = false;
        this.c.getClass();
        xv2.u(obj);
        throw null;
    }

    @Override // xmf
    public final void c(Object obj, l2f l2fVar) {
        this.c.getClass();
        xv2.u(obj);
        throw null;
    }

    @Override // xmf
    public final void d(Object obj, byte[] bArr, int i, int i2, y0e y0eVar) {
        odf odfVar = (odf) obj;
        if (odfVar.zzb == qpf.f) {
            odfVar.zzb = qpf.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // xmf
    public final void e(odf odfVar, odf odfVar2) {
        fnf.h(this.b, odfVar, odfVar2);
    }

    @Override // xmf
    public final boolean f(odf odfVar, odf odfVar2) {
        this.b.getClass();
        return odfVar.zzb.equals(odfVar2.zzb);
    }

    @Override // xmf
    public final int g(odf odfVar) {
        this.b.getClass();
        return odfVar.zzb.hashCode();
    }

    @Override // xmf
    public final Object zza() {
        return ((kdf) ((odf) this.a).d(5)).e();
    }

    @Override // xmf
    public final int zzb(Object obj) {
        this.b.getClass();
        qpf qpfVar = ((odf) obj).zzb;
        int i = qpfVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < qpfVar.a; i3++) {
            int i4 = qpfVar.b[i3] >>> 3;
            i2 += m9f.i(3, (t8f) qpfVar.c[i3]) + m9f.s(2, i4) + (m9f.t(8) << 1);
        }
        qpfVar.d = i2;
        return i2;
    }
}
