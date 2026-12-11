// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ztf implements guf {
    public final wqf a;
    public final quf b;

    public ztf(quf qufVar, bsf bsfVar, wqf wqfVar) {
        this.b = qufVar;
        this.a = wqfVar;
    }

    @Override // guf
    public final void a(Object obj) {
        this.b.getClass();
        puf pufVar = ((isf) obj).zzc;
        if (pufVar.d) {
            pufVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // guf
    public final boolean b(isf isfVar, isf isfVar2) {
        this.b.getClass();
        return isfVar.zzc.equals(isfVar2.zzc);
    }

    @Override // guf
    public final void c(Object obj, Object obj2) {
        huf.o(this.b, obj, obj2);
    }

    @Override // guf
    public final int d(isf isfVar) {
        this.b.getClass();
        puf pufVar = isfVar.zzc;
        int i = pufVar.c;
        if (i != -1) {
            return i;
        }
        pufVar.c = 0;
        return 0;
    }

    @Override // guf
    public final int e(isf isfVar) {
        this.b.getClass();
        isfVar.zzc.getClass();
        return 506991;
    }

    @Override // guf
    public final boolean f(Object obj) {
        ku2.t(obj);
        throw null;
    }

    @Override // guf
    public final void g(Object obj, r6d r6dVar) {
        ku2.t(obj);
        throw null;
    }

    @Override // guf
    public final isf zzc() {
        wqf wqfVar = this.a;
        return wqfVar instanceof isf ? (isf) ((isf) wqfVar).h(4, null) : ((hsf) ((isf) wqfVar).h(5, null)).b();
    }
}
