// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class zh9 {
    public final /* synthetic */ ni9 a;

    public zh9(ni9 ni9Var) {
        this.a = ni9Var;
    }

    public final void a(em0 em0Var) {
        ni9 ni9Var = this.a;
        ArrayList arrayList = ni9Var.w3;
        int indexOf = arrayList.indexOf(em0Var);
        if (indexOf < 0 || !ni9.C3(em0Var)) {
            return;
        }
        int V3 = ni9Var.V3(indexOf);
        if (V3 >= arrayList.size()) {
            V3 = arrayList.size() - 1;
        }
        gh9 gh9Var = ni9Var.U3;
        if (gh9Var != null) {
            gh9Var.d();
        }
        while (V3 >= indexOf) {
            arrayList.remove(V3);
            V3--;
        }
        em0 em0Var2 = null;
        em0 em0Var3 = indexOf > 0 ? (em0) arrayList.get(indexOf - 1) : null;
        if (em0Var3 != null && !em0Var3.i && !ni9.C3(em0Var3) && !ni9.J3(em0Var3.b)) {
            em0Var2 = em0Var3;
        }
        if (arrayList.isEmpty()) {
            em0Var2 = new em0(new akc(), 0, 0);
            arrayList.add(em0Var2);
        }
        ni9Var.j3.O(false);
        gh9 gh9Var2 = ni9Var.U3;
        if (gh9Var2 != null) {
            gh9Var2.h();
        }
        if (em0Var2 != null) {
            ni9Var.post(new mh9(ni9Var, em0Var2, (byte) 23));
        }
    }
}
