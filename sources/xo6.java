// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class xo6 extends ki0 {
    public final Context x;
    public final f6c y;

    public xo6(f6c f6cVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = f6cVar;
        new js4(context, null).setIsSingleCell(true);
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    public final TLRPC.TL_messageMediaVenue H(int i) {
        int i2;
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty() || i - 1 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return (TLRPC.TL_messageMediaVenue) arrayList.get(i2);
    }

    @Override // gn9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // gn9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((zo6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((og5) view).setText(on6.M0(2131748434, null));
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        f6c f6cVar = this.y;
        Context context = this.x;
        return new lm9(i == 0 ? new zo6(context, f6cVar) : new og5(context, f6cVar));
    }
}
