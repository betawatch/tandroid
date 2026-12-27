// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class zp6 extends hj0 {
    public final Context x;
    public final krd y;

    public zp6(krd krdVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = krdVar;
        new it4(context, null).setIsSingleCell(true);
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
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

    @Override // to9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // to9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((bq6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((mh5) view).setText(qo6.M0(2131748391, null));
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        krd krdVar = this.y;
        Context context = this.x;
        return new yn9(i == 0 ? new bq6(context, krdVar) : new mh5(context, krdVar));
    }
}
