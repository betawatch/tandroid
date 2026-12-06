// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ypa extends sh3 {
    public final /* synthetic */ zpa a5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ypa(zpa zpaVar, Context context, int i, nvb nvbVar) {
        super(null, context, true, i, nvbVar);
        this.a5 = zpaVar;
    }

    @Override // sh3
    public final boolean Y() {
        return false;
    }

    @Override // sh3
    public final boolean getIsPinned() {
        zpa zpaVar = this.a5;
        ArrayList arrayList = zpaVar.f;
        tna tnaVar = zpaVar.s;
        if (tnaVar == null || tnaVar.getAdapter() != zpaVar) {
            return false;
        }
        zpaVar.s.getClass();
        int S = RecyclerView.S(this);
        if (S < 0 || S >= arrayList.size()) {
            return false;
        }
        return ((o0a) arrayList.get(S)).b;
    }
}
