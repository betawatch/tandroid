// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vua extends zp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ tva d;

    public /* synthetic */ vua(tva tvaVar, byte b) {
        this.c = b;
        this.d = tvaVar;
    }

    @Override // zp
    public final int i(int i) {
        byte b = this.c;
        tva tvaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return tvaVar.B1.J;
                }
                return 1;
            case 1:
                qva qvaVar = tvaVar.G1;
                return (i == qvaVar.x || i == qvaVar.y || i == qvaVar.H || i == qvaVar.J || qvaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return tvaVar.C1.J;
                }
                return 1;
        }
    }
}
