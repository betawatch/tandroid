// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class v71 extends u71 {
    public final ArrayList f;
    public final /* synthetic */ i81 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v71(i81 i81Var, int i) {
        super(i);
        this.h = i81Var;
        this.f = new ArrayList();
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return !(this instanceof d81);
    }

    @Override // u71
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        p71 p71Var = this.h.h;
        if (p71Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? p71Var.d : b == 2 ? p71Var.e : b == 3 ? p71Var.f : b == 5 ? p71Var.g : b == 4 ? p71Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    o71 o71Var = (o71) arrayList3.get(i);
                    b81 b81Var = new b81(2, true);
                    b81Var.d = o71Var;
                    arrayList2.add(b81Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
