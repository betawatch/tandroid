// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x88 implements ap7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gfc b;
    public final /* synthetic */ ap7[] c;

    public x88(int i, gfc gfcVar, ap7[] ap7VarArr) {
        this.a = i;
        this.b = gfcVar;
        this.c = ap7VarArr;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                gfc gfcVar = this.b;
                if (gfcVar != null) {
                    gfcVar.a(iArr);
                }
                ep7.e().n(this.c[0], i3);
            }
        }
    }
}
