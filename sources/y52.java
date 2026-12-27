// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y52 implements e62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz2 b;

    public /* synthetic */ y52(yz2 yz2Var, byte b) {
        this.a = b;
        this.b = yz2Var;
    }

    @Override // e62
    public final String run() {
        byte b = this.a;
        yz2 yz2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = yz2Var.e;
                return !arrayList.isEmpty() ? wn8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = yz2Var.e;
                return !arrayList2.isEmpty() ? wn8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
