// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xra extends ji3 {
    public final /* synthetic */ yra a5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xra(yra yraVar, Context context, int i, rxb rxbVar) {
        super(null, context, true, i, rxbVar);
        this.a5 = yraVar;
    }

    @Override // ji3
    public final boolean X() {
        return false;
    }

    @Override // ji3
    public final boolean getIsPinned() {
        yra yraVar = this.a5;
        ArrayList arrayList = yraVar.f;
        qpa qpaVar = yraVar.s;
        if (qpaVar == null || qpaVar.getAdapter() != yraVar) {
            return false;
        }
        yraVar.s.getClass();
        int T = RecyclerView.T(this);
        if (T < 0 || T >= arrayList.size()) {
            return false;
        }
        return ((g2a) arrayList.get(T)).b;
    }
}
