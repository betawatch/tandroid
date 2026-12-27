// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z41 implements vk9 {
    public final /* synthetic */ a51 a;

    public z41(a51 a51Var) {
        this.a = a51Var;
    }

    @Override // vk9
    public final boolean E0() {
        return false;
    }

    @Override // vk9
    public final boolean S() {
        return false;
    }

    @Override // vk9
    public final void o(View view, kl9 kl9Var, boolean z, boolean z2) {
        a51 a51Var = this.a;
        e eVar = a51Var.f;
        if (a51Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof qx1) && ((qx1) eVar).a() == aee.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < a51Var.e.size(); i2++) {
            int keyAt = a51Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            hh7 hh7Var = new hh7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(kl9Var);
            eVar.getSendMessagesHelper().r0(hh7Var, arrayList, kl9Var, false, false, a51Var.f, null);
            i = message.id;
        }
        a51Var.j();
        p51.e();
        an.i3(new y41(this, kl9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // vk9
    public final boolean v() {
        return true;
    }

    @Override // vk9
    public final void w0() {
    }

    @Override // vk9
    public final void r0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
