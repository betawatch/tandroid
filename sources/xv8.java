// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xv8 implements v94, lfc {
    public final /* synthetic */ xia a;

    public /* synthetic */ xv8(xia xiaVar) {
        this.a = xiaVar;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        this.a.l();
    }

    @Override // lfc
    public final Object i(Integer num, Object obj) {
        xia xiaVar = this.a;
        xiaVar.i();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        xiaVar.h(new yv8(xiaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
