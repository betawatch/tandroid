// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y6c extends j7c {
    public final /* synthetic */ l7c q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6c(l7c l7cVar, Context context) {
        super(l7cVar, context);
        this.q3 = l7cVar;
    }

    @Override // ce9
    public final boolean X0() {
        ArrayList arrayList = this.q3.b;
        return (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((e7c) arrayList.get(0)).c == null || ((e7c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.q3.z0();
    }
}
