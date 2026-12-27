// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class xp6 extends hj0 {
    public final Context x;
    public final bqd y;

    public xp6(bqd bqdVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = bqdVar;
        new ht4(context, null).setIsSingleCell(true);
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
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

    @Override // un9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // un9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((zp6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((kh5) view).setText(oo6.M0(2131748391, null));
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        bqd bqdVar = this.y;
        Context context = this.x;
        return new zm9(i == 0 ? new zp6(context, bqdVar) : new kh5(context, bqdVar));
    }
}
