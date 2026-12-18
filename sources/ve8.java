// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ve8 implements v03 {
    public final /* synthetic */ pp1 a;

    public ve8(pp1 pp1Var) {
        this.a = pp1Var;
    }

    @Override // v03
    public final i13 getContext() {
        return o84.a;
    }

    @Override // v03
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof cu9;
        pp1 pp1Var = this.a;
        if (z) {
            pp1Var.a(null, ((cu9) obj).a);
        } else {
            pp1Var.a(obj, null);
        }
    }
}
