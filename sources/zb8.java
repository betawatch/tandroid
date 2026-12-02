// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class zb8 implements as7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ as7[] c;

    public zb8(int i, qic qicVar, as7[] as7VarArr) {
        this.a = i;
        this.b = qicVar;
        this.c = as7VarArr;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                qic qicVar = this.b;
                if (qicVar != null) {
                    qicVar.a(iArr);
                }
                es7.e().n(this.c[0], i3);
            }
        }
    }
}
