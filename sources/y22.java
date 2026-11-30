// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y22 implements e32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tv2 b;

    public /* synthetic */ y22(tv2 tv2Var, byte b) {
        this.a = b;
        this.b = tv2Var;
    }

    @Override // e32
    public final String run() {
        byte b = this.a;
        tv2 tv2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = tv2Var.e;
                return !arrayList.isEmpty() ? ka8.f().e((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = tv2Var.e;
                return !arrayList2.isEmpty() ? ka8.f().e((String) arrayList2.get(0)) : "";
        }
    }
}
