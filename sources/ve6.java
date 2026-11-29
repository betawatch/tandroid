// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class ve6 extends ph0 {
    public final Context x;
    public final wqb y;

    public ve6(wqb wqbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = wqbVar;
        new xl4(context, null).setIsSingleCell(true);
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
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

    @Override // aa9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // aa9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((xe6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((h75) view).setText(nd6.M0(2131748474, null));
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        wqb wqbVar = this.y;
        Context context = this.x;
        return new e99(i == 0 ? new xe6(context, wqbVar) : new h75(context, wqbVar));
    }
}
