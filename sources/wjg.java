// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wjg implements glg {
    public final z1g a;
    public final kpe b;

    public wjg(kpe kpeVar, z1g z1gVar) {
        udf udfVar = j8g.a;
        this.b = kpeVar;
        this.a = z1gVar;
    }

    @Override // glg
    public final void a(Object obj, byte[] bArr, int i, int i2, ty6 ty6Var) {
        jcg jcgVar = (jcg) obj;
        if (jcgVar.zzc == nog.f) {
            jcgVar.zzc = nog.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // glg
    public final void b(Object obj, h8a h8aVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // glg
    public final boolean c(jcg jcgVar, jcg jcgVar2) {
        return jcgVar.zzc.equals(jcgVar2.zzc);
    }

    @Override // glg
    public final int d(jcg jcgVar) {
        return jcgVar.zzc.hashCode();
    }

    @Override // glg
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // glg
    public final int f(jcg jcgVar) {
        nog nogVar = jcgVar.zzc;
        int i = nogVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < nogVar.a; i3++) {
            int i4 = nogVar.b[i3] >>> 3;
            h5g h5gVar = (h5g) nogVar.c[i3];
            int b = k6g.b(8) << 1;
            int b2 = k6g.b(i4) + k6g.b(16);
            int b3 = k6g.b(24);
            int h = h5gVar.h();
            i2 += b + b2 + vsf.d(h, h, b3);
        }
        nogVar.d = i2;
        return i2;
    }

    @Override // glg
    public final jcg zze() {
        z1g z1gVar = this.a;
        if (z1gVar instanceof jcg) {
            return (jcg) ((jcg) z1gVar).d(4);
        }
        lag lagVar = (lag) ((jcg) z1gVar).d(5);
        boolean m = lagVar.b.m();
        jcg jcgVar = lagVar.b;
        if (!m) {
            return jcgVar;
        }
        jcgVar.getClass();
        okg.c.a(jcgVar.getClass()).zzf(jcgVar);
        jcgVar.j();
        return lagVar.b;
    }

    @Override // glg
    public final void zzf(Object obj) {
        this.b.getClass();
        nog nogVar = ((jcg) obj).zzc;
        if (nogVar.e) {
            nogVar.e = false;
        }
        udf udfVar = j8g.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // glg
    public final void zzg(Object obj, Object obj2) {
        ulg.o(obj, obj2);
    }
}
