// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((xz3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((vz3) obj2).a(i, z);
                }
                break;
            case 1:
                da5 da5Var = (da5) obj;
                da5Var.h++;
                da5Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                bwe bweVar = (bwe) obj;
                e2b e2bVar = bweVar.w;
                if ((i == 1 || i == 3) && (zaVar = bweVar.a) != null) {
                    bweVar.s = z;
                    zaVar.removeCallbacks(e2bVar);
                    e2bVar.run();
                    break;
                }
                break;
        }
    }
}
