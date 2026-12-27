// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((yz3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((wz3) obj2).a(i, z);
                }
                break;
            case 1:
                ea5 ea5Var = (ea5) obj;
                ea5Var.h++;
                ea5Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                pxe pxeVar = (pxe) obj;
                d3b d3bVar = pxeVar.w;
                if ((i == 1 || i == 3) && (zaVar = pxeVar.a) != null) {
                    pxeVar.s = z;
                    zaVar.removeCallbacks(d3bVar);
                    d3bVar.run();
                    break;
                }
                break;
        }
    }
}
