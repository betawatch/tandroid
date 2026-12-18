// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wza extends yk3 {
    public final /* synthetic */ xza d5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wza(xza xzaVar, Context context, int i, f6c f6cVar) {
        super(null, context, true, i, f6cVar);
        this.d5 = xzaVar;
    }

    @Override // yk3
    public final boolean W() {
        return false;
    }

    @Override // yk3
    public final boolean getIsPinned() {
        xza xzaVar = this.d5;
        ArrayList arrayList = xzaVar.f;
        txa txaVar = xzaVar.s;
        if (txaVar == null || txaVar.getAdapter() != xzaVar) {
            return false;
        }
        xzaVar.s.getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U >= arrayList.size()) {
            return false;
        }
        return ((baa) arrayList.get(U)).b;
    }
}
