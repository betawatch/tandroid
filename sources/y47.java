// default package

import java.util.ArrayList;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y47 implements Comparator {
    public final /* synthetic */ bm6 a;
    public final /* synthetic */ ArrayList b;

    public y47(bm6 bm6Var, ArrayList arrayList) {
        this.a = bm6Var;
        this.b = arrayList;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        TLObject tLObject = (TLObject) obj;
        TLObject tLObject2 = (TLObject) obj2;
        long j = tLObject instanceof s8d ? ((s8d) tLObject).id : -((iqb) tLObject).id;
        long j2 = tLObject2 instanceof s8d ? ((s8d) tLObject2).id : -((iqb) tLObject2).id;
        bm6 bm6Var = this.a;
        if (bm6Var.h(j) >= 0 && bm6Var.h(j2) >= 0) {
            return 0;
        }
        if (bm6Var.h(j) < 0) {
            if (bm6Var.h(j2) >= 0) {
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
