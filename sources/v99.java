// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v99 implements zf4, yfe {
    public final /* synthetic */ vxa a;

    public /* synthetic */ v99(vxa vxaVar) {
        this.a = vxaVar;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        this.a.o();
    }

    @Override // yfe
    public final Object h(Integer num, Object obj) {
        vxa vxaVar = this.a;
        vxaVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        vxaVar.i(new u99(vxaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
