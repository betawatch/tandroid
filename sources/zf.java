// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qhe b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ zf(byte b, qhe qheVar, boolean[] zArr) {
        this.a = b;
        this.b = qheVar;
        this.c = zArr;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                qheVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                qheVar.a(Boolean.TRUE);
                zArr[0] = true;
                dfVar.dismiss();
                break;
        }
    }
}
