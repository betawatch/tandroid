// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class znf implements gof {
    public final wkf a;
    public final qof b;

    public znf(qof qofVar, bmf bmfVar, wkf wkfVar) {
        this.b = qofVar;
        this.a = wkfVar;
    }

    @Override // gof
    public final void a(Object obj) {
        this.b.getClass();
        pof pofVar = ((imf) obj).zzc;
        if (pofVar.d) {
            pofVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // gof
    public final boolean b(imf imfVar, imf imfVar2) {
        this.b.getClass();
        return imfVar.zzc.equals(imfVar2.zzc);
    }

    @Override // gof
    public final void c(Object obj, Object obj2) {
        hof.o(this.b, obj, obj2);
    }

    @Override // gof
    public final int d(imf imfVar) {
        this.b.getClass();
        pof pofVar = imfVar.zzc;
        int i = pofVar.c;
        if (i != -1) {
            return i;
        }
        pofVar.c = 0;
        return 0;
    }

    @Override // gof
    public final int e(imf imfVar) {
        this.b.getClass();
        imfVar.zzc.getClass();
        return 506991;
    }

    @Override // gof
    public final boolean f(Object obj) {
        ks2.u(obj);
        throw null;
    }

    @Override // gof
    public final void g(Object obj, ltd ltdVar) {
        ks2.u(obj);
        throw null;
    }

    @Override // gof
    public final imf zzc() {
        wkf wkfVar = this.a;
        return wkfVar instanceof imf ? (imf) ((imf) wkfVar).h(4, null) : ((hmf) ((imf) wkfVar).h(5, null)).b();
    }
}
