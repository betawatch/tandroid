// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ww3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ww3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        xa xaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((yw3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((ww3) obj2).a(i, z);
                }
                break;
            case 1:
                d65 d65Var = (d65) obj;
                d65Var.h++;
                d65Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                wrf wrfVar = (wrf) obj;
                oca ocaVar = wrfVar.w;
                if ((i == 1 || i == 3) && (xaVar = wrfVar.a) != null) {
                    wrfVar.s = z;
                    xaVar.removeCallbacks(ocaVar);
                    ocaVar.run();
                    break;
                }
                break;
        }
    }
}
