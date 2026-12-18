// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yhc extends jic {
    public final /* synthetic */ lic t3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yhc(lic licVar, Context context) {
        super(licVar, context);
        this.t3 = licVar;
    }

    @Override // bn9
    public final boolean Y0() {
        ArrayList arrayList = this.t3.b;
        return (getAdapter() == null || this.Z1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((eic) arrayList.get(0)).c == null || ((eic) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.t3.H0();
    }
}
