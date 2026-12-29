// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yra extends yi3 {
    public final /* synthetic */ zra e5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yra(zra zraVar, Context context, int i, ule uleVar) {
        super(null, context, true, i, uleVar);
        this.e5 = zraVar;
    }

    @Override // yi3
    public final boolean X() {
        return false;
    }

    @Override // yi3
    public final boolean getIsPinned() {
        zra zraVar = this.e5;
        ArrayList arrayList = zraVar.f;
        kqa kqaVar = zraVar.s;
        if (kqaVar == null || kqaVar.getAdapter() != zraVar) {
            return false;
        }
        zraVar.s.getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U >= arrayList.size()) {
            return false;
        }
        return ((m3a) arrayList.get(U)).b;
    }
}
