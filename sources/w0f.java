// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w0f implements g2f {
    public final zie a;
    public final i6d b;

    public w0f(i6d i6dVar, zie zieVar) {
        uud uudVar = ipe.a;
        this.b = i6dVar;
        this.a = zieVar;
    }

    @Override // g2f
    public final void a(Object obj, mkd mkdVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // g2f
    public final void b(Object obj, byte[] bArr, int i, int i2, az6 az6Var) {
        jte jteVar = (jte) obj;
        if (jteVar.zzc == n5f.f) {
            jteVar.zzc = n5f.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // g2f
    public final boolean c(jte jteVar, jte jteVar2) {
        return jteVar.zzc.equals(jteVar2.zzc);
    }

    @Override // g2f
    public final int d(jte jteVar) {
        return jteVar.zzc.hashCode();
    }

    @Override // g2f
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // g2f
    public final int f(jte jteVar) {
        n5f n5fVar = jteVar.zzc;
        int i = n5fVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < n5fVar.a; i3++) {
            int i4 = n5fVar.b[i3] >>> 3;
            gme gmeVar = (gme) n5fVar.c[i3];
            int b = jne.b(8) << 1;
            int b2 = jne.b(i4) + jne.b(16);
            int b3 = jne.b(24);
            int h = gmeVar.h();
            i2 += b + b2 + u9e.d(h, h, b3);
        }
        n5fVar.d = i2;
        return i2;
    }

    @Override // g2f
    public final jte zze() {
        zie zieVar = this.a;
        if (zieVar instanceof jte) {
            return (jte) ((jte) zieVar).d(4);
        }
        lre lreVar = (lre) ((jte) zieVar).d(5);
        boolean m = lreVar.b.m();
        jte jteVar = lreVar.b;
        if (!m) {
            return jteVar;
        }
        jteVar.getClass();
        o1f.c.a(jteVar.getClass()).zzf(jteVar);
        jteVar.j();
        return lreVar.b;
    }

    @Override // g2f
    public final void zzf(Object obj) {
        this.b.getClass();
        n5f n5fVar = ((jte) obj).zzc;
        if (n5fVar.e) {
            n5fVar.e = false;
        }
        uud uudVar = ipe.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // g2f
    public final void zzg(Object obj, Object obj2) {
        u2f.o(obj, obj2);
    }
}
