// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ glc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ye(byte b, glc glcVar, boolean[] zArr) {
        this.a = b;
        this.b = glcVar;
        this.c = zArr;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                glcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                glcVar.a(Boolean.TRUE);
                zArr[0] = true;
                deVar.dismiss();
                break;
        }
    }
}
