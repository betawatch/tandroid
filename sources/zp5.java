// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zp5 extends gg8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ cq5 b;

    public zp5(cq5 cq5Var, ArrayList arrayList) {
        this.b = cq5Var;
        this.a = arrayList;
    }

    @Override // gg8, mg8
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((uq6) this.a.get(0));
    }

    @Override // gg8, mg8
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bq5 bq5Var = this.b.b;
        if (bq5Var == null) {
            return null;
        }
        return bq5Var.getCloseIntoObject();
    }

    @Override // gg8, mg8
    public final boolean T() {
        return false;
    }

    @Override // gg8, mg8
    public final boolean y() {
        return false;
    }
}
