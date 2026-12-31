// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class x22 implements d32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rv2 b;

    public /* synthetic */ x22(rv2 rv2Var, byte b) {
        this.a = b;
        this.b = rv2Var;
    }

    @Override // d32
    public final String run() {
        byte b = this.a;
        rv2 rv2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = rv2Var.e;
                return !arrayList.isEmpty() ? oc8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = rv2Var.e;
                return !arrayList2.isEmpty() ? oc8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
