// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
