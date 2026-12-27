// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zjb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ elb b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ zjb(elb elbVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = elbVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        elb elbVar = this.b;
        switch (b) {
            case 0:
                fpb fpbVar = elbVar.G0;
                fpbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!fpbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!fpbVar.q(0, arrayList, z)) {
                    elbVar.u0();
                    elbVar.z0();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = elbVar.z0;
                ArrayList arrayList3 = elbVar.y0;
                elbVar.D0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        vh7 vh7Var = (vh7) arrayList.get(i3);
                        int i4 = elbVar.w0.get(vh7Var.i1(), -1);
                        if (i4 >= 0 && ((clb) arrayList3.get(i4)).b() == vh7Var.i1()) {
                            ((clb) arrayList3.get(i4)).b = vh7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            clb clbVar = (clb) arrayList3.get(i);
                            if (clbVar.b == null) {
                                elbVar.v0 = clbVar.b();
                            } else {
                                arrayList2.add(clbVar);
                                i++;
                            }
                        }
                    }
                    elbVar.z0();
                    elbVar.W.setItemAnimator(null);
                    elbVar.F0.e();
                    break;
                }
                break;
        }
    }
}
