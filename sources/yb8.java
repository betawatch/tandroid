// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class yb8 implements zr7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pic b;
    public final /* synthetic */ zr7[] c;

    public yb8(int i, pic picVar, zr7[] zr7VarArr) {
        this.a = i;
        this.b = picVar;
        this.c = zr7VarArr;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                pic picVar = this.b;
                if (picVar != null) {
                    picVar.a(iArr);
                }
                ds7.e().n(this.c[0], i3);
            }
        }
    }
}
