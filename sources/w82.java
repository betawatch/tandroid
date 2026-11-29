// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class w82 implements l42 {
    public final /* synthetic */ o22 a;
    public final /* synthetic */ y82 b;

    public w82(y82 y82Var, o22 o22Var) {
        this.b = y82Var;
        this.a = o22Var;
    }

    @Override // l42
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        hl9 hl9Var = this.b.r;
        if (!arrayList.isEmpty()) {
            hl9Var.Z1((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            s67 s67Var = (s67) arrayList3.get(0);
            hl9Var.getClass();
            if (s67Var != null && s67Var.F0() != null) {
                TLRPC.Document F0 = s67Var.F0();
                TLRPC.Message message = s67Var.k;
                hl9Var.a2(F0, message != null ? message.attachPath : null);
            }
        }
        this.a.a(true);
    }

    @Override // l42
    public final void y() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.b.Z1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // l42
    public final void S() {
    }

    @Override // l42
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
