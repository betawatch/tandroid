// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class zl8 implements ku4 {
    public final /* synthetic */ byte a = 1;

    public /* synthetic */ zl8() {
    }

    @Override // ku4
    public final Object invoke() {
        bea[] beaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (beaVarArr = (bea[]) arrayList.toArray(new bea[0])) == null) ? nnd.a : beaVarArr;
            default:
                xib xibVar = xib.a;
                return new sa6(ot8.a);
        }
    }

    public /* synthetic */ zl8(am8 am8Var) {
    }
}
