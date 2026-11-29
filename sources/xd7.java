// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xd7 implements kp7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ne7 e;
    public final /* synthetic */ ye7 f;

    /* JADX WARN: Multi-variable type inference failed */
    public xd7(ye7 ye7Var, int i, int i2, int i3, long j, ne7 ne7Var) {
        this.f = ye7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = ne7Var;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.H;
        ne7 ne7Var = this.e;
        int i4 = this.a;
        ye7 ye7Var = this.f;
        int i5 = op7.G;
        if (i != i5 || ((Integer) objArr[0]).intValue() != i4) {
            if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
                ye7Var.getNotificationCenter().n(this, i5);
                ye7Var.getNotificationCenter().n(this, i3);
                if (ne7Var != null) {
                    ne7Var.a();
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
            ye7Var.getNotificationCenter().n(this, i5);
            ye7Var.getNotificationCenter().n(this, i3);
            if (ne7Var != null) {
                ne7Var.l(booleanValue);
                return;
            }
            return;
        }
        int i6 = this.c;
        long j = this.d;
        if (i6 != 0) {
            ye7Var.i3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            ye7Var.i3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
    }
}
