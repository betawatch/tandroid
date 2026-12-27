// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class xhb implements a38 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ d01[] b;

    public xhb(boolean[] zArr, d01[] d01VarArr) {
        this.a = zArr;
        this.b = d01VarArr;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d01 d01Var;
        if (i == e38.G3 && this.a[0] && (d01Var = this.b[0]) != null) {
            d01Var.dismiss();
        }
    }
}
