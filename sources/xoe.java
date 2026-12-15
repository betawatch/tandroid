// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xoe implements hqe {
    public final z6e a;
    public final ild b;

    public xoe(ild ildVar, z6e z6eVar) {
        qrd qrdVar = ide.a;
        this.b = ildVar;
        this.a = z6eVar;
    }

    @Override // hqe
    public final void a(Object obj, byte[] bArr, int i, int i2, fs6 fs6Var) {
        jhe jheVar = (jhe) obj;
        if (jheVar.zzc == ote.f) {
            jheVar.zzc = ote.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // hqe
    public final boolean b(jhe jheVar, jhe jheVar2) {
        return jheVar.zzc.equals(jheVar2.zzc);
    }

    @Override // hqe
    public final int c(jhe jheVar) {
        return jheVar.zzc.hashCode();
    }

    @Override // hqe
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // hqe
    public final int e(jhe jheVar) {
        ote oteVar = jheVar.zzc;
        int i = oteVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < oteVar.a; i3++) {
            int i4 = oteVar.b[i3] >>> 3;
            gae gaeVar = (gae) oteVar.c[i3];
            int b = jbe.b(8) << 1;
            int b2 = jbe.b(i4) + jbe.b(16);
            int b3 = jbe.b(24);
            int j = gaeVar.j();
            i2 += b + b2 + c4c.g(j, j, b3);
        }
        oteVar.d = i2;
        return i2;
    }

    @Override // hqe
    public final void f(Object obj, o89 o89Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // hqe
    public final jhe zze() {
        z6e z6eVar = this.a;
        if (z6eVar instanceof jhe) {
            return (jhe) ((jhe) z6eVar).d(4);
        }
        lfe lfeVar = (lfe) ((jhe) z6eVar).d(5);
        boolean m = lfeVar.b.m();
        jhe jheVar = lfeVar.b;
        if (!m) {
            return jheVar;
        }
        jheVar.getClass();
        ppe.c.a(jheVar.getClass()).zzf(jheVar);
        jheVar.j();
        return lfeVar.b;
    }

    @Override // hqe
    public final void zzf(Object obj) {
        this.b.getClass();
        ote oteVar = ((jhe) obj).zzc;
        if (oteVar.e) {
            oteVar.e = false;
        }
        qrd qrdVar = ide.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // hqe
    public final void zzg(Object obj, Object obj2) {
        vqe.o(obj, obj2);
    }
}
