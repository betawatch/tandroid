// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class x52 implements kn9, c62 {
    public final /* synthetic */ l62 a;

    public /* synthetic */ x52(l62 l62Var) {
        this.a = l62Var;
    }

    @Override // c62
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        l62 l62Var = this.a;
        l62Var.d.V(true);
        l62Var.b0.b(tL_userContact_old2, z, i, j);
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        Object O;
        l62 l62Var = this.a;
        zn9 adapter = l62Var.O.getAdapter();
        h62 h62Var = l62Var.U;
        if (adapter == h62Var) {
            O = h62Var.E(i);
        } else {
            f62 f62Var = l62Var.T;
            O = f62Var.O(f62Var.S(i), f62Var.Q(i));
        }
        if (O == null) {
            return false;
        }
        l62Var.d0((k62) view, O);
        return true;
    }

    @Override // c62
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
