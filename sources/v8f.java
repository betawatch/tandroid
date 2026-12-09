// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class v8f implements taf {
    public final lre a;
    public final idf b;
    public final sye c;

    public v8f(idf idfVar, sye syeVar, lre lreVar) {
        this.b = idfVar;
        syeVar.getClass();
        this.c = syeVar;
        this.a = lreVar;
    }

    @Override // taf
    public final boolean a(Object obj) {
        this.c.getClass();
        lu2.t(obj);
        throw null;
    }

    @Override // taf
    public final void b(Object obj) {
        this.b.getClass();
        ((j1f) obj).zzb.e = false;
        this.c.getClass();
        lu2.t(obj);
        throw null;
    }

    @Override // taf
    public final void c(Object obj, zxe zxeVar) {
        this.c.getClass();
        lu2.t(obj);
        throw null;
    }

    @Override // taf
    public final void d(Object obj, byte[] bArr, int i, int i2, rod rodVar) {
        j1f j1fVar = (j1f) obj;
        if (j1fVar.zzb == mdf.f) {
            j1fVar.zzb = mdf.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // taf
    public final void e(j1f j1fVar, j1f j1fVar2) {
        bbf.h(this.b, j1fVar, j1fVar2);
    }

    @Override // taf
    public final boolean f(j1f j1fVar, j1f j1fVar2) {
        this.b.getClass();
        return j1fVar.zzb.equals(j1fVar2.zzb);
    }

    @Override // taf
    public final int g(j1f j1fVar) {
        this.b.getClass();
        return j1fVar.zzb.hashCode();
    }

    @Override // taf
    public final Object zza() {
        return ((f1f) ((j1f) this.a).d(5)).e();
    }

    @Override // taf
    public final int zzb(Object obj) {
        this.b.getClass();
        mdf mdfVar = ((j1f) obj).zzb;
        int i = mdfVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < mdfVar.a; i3++) {
            int i4 = mdfVar.b[i3] >>> 3;
            i2 += gxe.i(3, (nwe) mdfVar.c[i3]) + gxe.s(2, i4) + (gxe.t(8) << 1);
        }
        mdfVar.d = i2;
        return i2;
    }
}
