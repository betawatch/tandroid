// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ya9 implements hg4, eyc {
    public final /* synthetic */ dza a;

    public /* synthetic */ ya9(dza dzaVar) {
        this.a = dzaVar;
    }

    @Override // eyc
    public final Object i(Integer num, Object obj) {
        dza dzaVar = this.a;
        dzaVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        dzaVar.i(new xa9(dzaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        this.a.o();
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
