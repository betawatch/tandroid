// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y22 implements e32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rv2 b;

    public /* synthetic */ y22(rv2 rv2Var, byte b) {
        this.a = b;
        this.b = rv2Var;
    }

    @Override // e32
    public final String run() {
        byte b = this.a;
        rv2 rv2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = rv2Var.e;
                return !arrayList.isEmpty() ? d98.f().e((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = rv2Var.e;
                return !arrayList2.isEmpty() ? d98.f().e((String) arrayList2.get(0)) : "";
        }
    }
}
