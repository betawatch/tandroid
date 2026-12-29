// default package

import java.util.ArrayList;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y87 implements Comparator {
    public final /* synthetic */ sp6 a;
    public final /* synthetic */ ArrayList b;

    public y87(sp6 sp6Var, ArrayList arrayList) {
        this.a = sp6Var;
        this.b = arrayList;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        TLObject tLObject = (TLObject) obj;
        TLObject tLObject2 = (TLObject) obj2;
        long j = tLObject instanceof k2d ? ((k2d) tLObject).id : -((bxb) tLObject).id;
        long j2 = tLObject2 instanceof k2d ? ((k2d) tLObject2).id : -((bxb) tLObject2).id;
        sp6 sp6Var = this.a;
        if (sp6Var.h(j) >= 0 && sp6Var.h(j2) >= 0) {
            return 0;
        }
        if (sp6Var.h(j) < 0) {
            if (sp6Var.h(j2) >= 0) {
                return 1;
            }
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(valueOf);
            int indexOf2 = arrayList.indexOf(Long.valueOf(j2));
            if (indexOf == -1) {
                return indexOf2 != -1 ? 1 : 0;
            }
            if (indexOf2 != -1) {
                if (indexOf >= indexOf2) {
                    return indexOf == indexOf2 ? 0 : 1;
                }
            } else if (indexOf2 != -1) {
                return 0;
            }
        }
        return -1;
    }
}
