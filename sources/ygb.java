// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ygb implements m28 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ d01[] b;

    public ygb(boolean[] zArr, d01[] d01VarArr) {
        this.a = zArr;
        this.b = d01VarArr;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d01 d01Var;
        if (i == q28.G3 && this.a[0] && (d01Var = this.b[0]) != null) {
            d01Var.dismiss();
        }
    }
}
