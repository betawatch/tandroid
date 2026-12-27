// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x52 implements d62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xz2 b;

    public /* synthetic */ x52(xz2 xz2Var, byte b) {
        this.a = b;
        this.b = xz2Var;
    }

    @Override // d62
    public final String run() {
        byte b = this.a;
        xz2 xz2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = xz2Var.e;
                return !arrayList.isEmpty() ? wm8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = xz2Var.e;
                return !arrayList2.isEmpty() ? wm8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
