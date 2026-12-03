// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class zl8 implements lu4 {
    public final /* synthetic */ byte a = 1;

    public /* synthetic */ zl8() {
    }

    @Override // lu4
    public final Object invoke() {
        bea[] beaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (beaVarArr = (bea[]) arrayList.toArray(new bea[0])) == null) ? mnd.a : beaVarArr;
            default:
                xib xibVar = xib.a;
                return new ta6(ot8.a);
        }
    }

    public /* synthetic */ zl8(am8 am8Var) {
    }
}
