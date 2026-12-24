// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wuc extends zq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ yuc d;
    public final /* synthetic */ df4 e;

    public /* synthetic */ wuc(yuc yucVar, df4 df4Var, byte b) {
        this.c = b;
        this.d = yucVar;
        this.e = df4Var;
    }

    @Override // zq
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        yuc yucVar = this.d;
        df4 df4Var = this.e;
        switch (b) {
            case 0:
                vuc vucVar = (vuc) df4Var;
                suc sucVar = yucVar.j3;
                if (sucVar == null) {
                    return vucVar.J;
                }
                htc G = sucVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? vucVar.J : i2;
            default:
                vuc vucVar2 = (vuc) df4Var;
                suc sucVar2 = yucVar.j3;
                if (sucVar2 == null) {
                    return vucVar2.J;
                }
                htc G2 = sucVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? vucVar2.J : i3;
        }
    }
}
