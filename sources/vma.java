// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vma extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ una d;

    public /* synthetic */ vma(una unaVar, byte b) {
        this.c = b;
        this.d = unaVar;
    }

    @Override // yp
    public final int i(int i) {
        byte b = this.c;
        una unaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return unaVar.y1.J;
                }
                return 1;
            case 1:
                rna rnaVar = unaVar.D1;
                return (i == rnaVar.x || i == rnaVar.y || i == rnaVar.E || i == rnaVar.G || rnaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return unaVar.z1.J;
                }
                return 1;
        }
    }
}
