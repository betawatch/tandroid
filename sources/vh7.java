// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vh7 implements zu7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ mi7 e;
    public final /* synthetic */ xi7 f;

    /* JADX WARN: Multi-variable type inference failed */
    public vh7(xi7 xi7Var, int i, int i2, int i3, long j, mi7 mi7Var) {
        this.f = xi7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = mi7Var;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.H;
        mi7 mi7Var = this.e;
        int i4 = this.a;
        xi7 xi7Var = this.f;
        int i5 = dv7.G;
        if (i != i5 || ((Integer) objArr[0]).intValue() != i4) {
            if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
                xi7Var.getNotificationCenter().n(this, i5);
                xi7Var.getNotificationCenter().n(this, i3);
                if (mi7Var != null) {
                    mi7Var.a();
                    return;
                }
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[1]).intValue();
        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
        boolean booleanValue2 = ((Boolean) objArr[3]).booleanValue();
        int intValue2 = ((Integer) objArr[4]).intValue();
        byte b = this.b;
        if (intValue >= b / 2 || booleanValue2 || !booleanValue) {
            xi7Var.getNotificationCenter().n(this, i5);
            xi7Var.getNotificationCenter().n(this, i3);
            if (mi7Var != null) {
                mi7Var.m(booleanValue);
                return;
            }
            return;
        }
        int i6 = this.c;
        long j = this.d;
        if (i6 != 0) {
            xi7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            xi7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
    }
}
