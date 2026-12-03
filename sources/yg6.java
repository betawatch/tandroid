// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class yg6 extends nh0 {
    public final Context x;
    public final stb y;

    public yg6(stb stbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = stbVar;
        new mn4(context, null).setIsSingleCell(true);
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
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

    @Override // sc9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // sc9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((ah6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((i95) view).setText(qf6.M0(2131748495, null));
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        stb stbVar = this.y;
        Context context = this.x;
        return new wb9(i == 0 ? new ah6(context, stbVar) : new i95(context, stbVar));
    }
}
