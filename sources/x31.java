// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x31 implements uc9 {
    public final /* synthetic */ y31 a;

    public x31(y31 y31Var) {
        this.a = y31Var;
    }

    @Override // uc9
    public final void B(View view, id9 id9Var, boolean z, boolean z2) {
        y31 y31Var = this.a;
        e eVar = y31Var.f;
        if (y31Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof yv1) && ((yv1) eVar).a() == b6f.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < y31Var.e.size(); i2++) {
            int keyAt = y31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            xa7 xa7Var = new xa7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(id9Var);
            eVar.getSendMessagesHelper().r0(xa7Var, arrayList, id9Var, false, false, y31Var.f, null);
            i = message.id;
        }
        y31Var.j();
        n41.e();
        nm.i3(new w31(this, id9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // uc9
    public final boolean J() {
        return true;
    }

    @Override // uc9
    public final boolean L() {
        return false;
    }

    @Override // uc9
    public final boolean n0() {
        return false;
    }

    @Override // uc9
    public final void b0() {
    }

    @Override // uc9
    public final void Z(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
