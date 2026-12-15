// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class v81 extends u81 {
    public final ArrayList f;
    public final /* synthetic */ j91 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v81(j91 j91Var, int i) {
        super(i);
        this.h = j91Var;
        this.f = new ArrayList();
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return !(this instanceof e91);
    }

    @Override // u81
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        p81 p81Var = this.h.h;
        if (p81Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? p81Var.d : b == 2 ? p81Var.e : b == 3 ? p81Var.f : b == 5 ? p81Var.g : b == 4 ? p81Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    o81 o81Var = (o81) arrayList3.get(i);
                    c91 c91Var = new c91(2, true);
                    c91Var.d = o81Var;
                    arrayList2.add(c91Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
