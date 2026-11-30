// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class vi8 implements ps4 {
    public final /* synthetic */ byte a = 1;

    public /* synthetic */ vi8() {
    }

    @Override // ps4
    public final Object invoke() {
        bba[] bbaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (bbaVarArr = (bba[]) arrayList.toArray(new bba[0])) == null) ? njd.a : bbaVarArr;
            default:
                rfb rfbVar = rfb.a;
                return new x76(mq8.a);
        }
    }

    public /* synthetic */ vi8(wi8 wi8Var) {
    }
}
