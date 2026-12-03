// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zf7 implements as7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ pg7 e;
    public final /* synthetic */ ah7 f;

    /* JADX WARN: Multi-variable type inference failed */
    public zf7(ah7 ah7Var, int i, int i2, int i3, long j, pg7 pg7Var) {
        this.f = ah7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = pg7Var;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.H;
        pg7 pg7Var = this.e;
        int i4 = this.a;
        ah7 ah7Var = this.f;
        int i5 = es7.G;
        if (i != i5 || ((Integer) objArr[0]).intValue() != i4) {
            if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
                ah7Var.getNotificationCenter().n(this, i5);
                ah7Var.getNotificationCenter().n(this, i3);
                if (pg7Var != null) {
                    pg7Var.a();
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
            ah7Var.getNotificationCenter().n(this, i5);
            ah7Var.getNotificationCenter().n(this, i3);
            if (pg7Var != null) {
                pg7Var.m(booleanValue);
                return;
            }
            return;
        }
        int i6 = this.c;
        long j = this.d;
        if (i6 != 0) {
            ah7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            ah7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
    }
}
