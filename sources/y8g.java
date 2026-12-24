// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class y8g implements f9g {
    public final v5g a;
    public final p9g b;

    public y8g(p9g p9gVar, a7g a7gVar, v5g v5gVar) {
        this.b = p9gVar;
        this.a = v5gVar;
    }

    @Override // f9g
    public final void a(Object obj) {
        this.b.getClass();
        o9g o9gVar = ((h7g) obj).zzc;
        if (o9gVar.d) {
            o9gVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // f9g
    public final boolean b(h7g h7gVar, h7g h7gVar2) {
        this.b.getClass();
        return h7gVar.zzc.equals(h7gVar2.zzc);
    }

    @Override // f9g
    public final void c(Object obj, Object obj2) {
        g9g.o(this.b, obj, obj2);
    }

    @Override // f9g
    public final int d(h7g h7gVar) {
        this.b.getClass();
        o9g o9gVar = h7gVar.zzc;
        int i = o9gVar.c;
        if (i != -1) {
            return i;
        }
        o9gVar.c = 0;
        return 0;
    }

    @Override // f9g
    public final int e(h7g h7gVar) {
        this.b.getClass();
        h7gVar.zzc.getClass();
        return 506991;
    }

    @Override // f9g
    public final boolean f(Object obj) {
        ax2.u(obj);
        throw null;
    }

    @Override // f9g
    public final void g(Object obj, vld vldVar) {
        ax2.u(obj);
        throw null;
    }

    @Override // f9g
    public final h7g zzc() {
        v5g v5gVar = this.a;
        return v5gVar instanceof h7g ? (h7g) ((h7g) v5gVar).h(4, null) : ((g7g) ((h7g) v5gVar).h(5, null)).b();
    }
}
