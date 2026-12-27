// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ege b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ zf(byte b, ege egeVar, boolean[] zArr) {
        this.a = b;
        this.b = egeVar;
        this.c = zArr;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ege egeVar = this.b;
        switch (b) {
            case 0:
                egeVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                egeVar.a(Boolean.TRUE);
                zArr[0] = true;
                dfVar.dismiss();
                break;
        }
    }
}
