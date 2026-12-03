// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class wg6 extends mh0 {
    public final Context x;
    public final rtb y;

    public wg6(rtb rtbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = rtbVar;
        new kn4(context, null).setIsSingleCell(true);
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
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

    @Override // rc9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // rc9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((yg6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((g95) view).setText(of6.M0(2131748495, null));
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        rtb rtbVar = this.y;
        Context context = this.x;
        return new vb9(i == 0 ? new yg6(context, rtbVar) : new g95(context, rtbVar));
    }
}
