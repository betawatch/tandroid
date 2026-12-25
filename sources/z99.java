// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class z99 implements fg4, wwc {
    public final /* synthetic */ dya a;

    public /* synthetic */ z99(dya dyaVar) {
        this.a = dyaVar;
    }

    @Override // wwc
    public final Object i(Integer num, Object obj) {
        dya dyaVar = this.a;
        dyaVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        dyaVar.i(new y99(dyaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        this.a.o();
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
