// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y31 implements me9 {
    public final /* synthetic */ z31 a;

    public y31(z31 z31Var) {
        this.a = z31Var;
    }

    @Override // me9
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        z31 z31Var = this.a;
        e eVar = z31Var.f;
        if (z31Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof yv1) && ((yv1) eVar).a() == t9f.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < z31Var.e.size(); i2++) {
            int keyAt = z31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            dc7 dc7Var = new dc7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(af9Var);
            eVar.getSendMessagesHelper().r0(dc7Var, arrayList, af9Var, false, false, z31Var.f, null);
            i = message.id;
        }
        z31Var.j();
        o41.e();
        nm.i3(new x31(this, af9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // me9
    public final boolean J() {
        return true;
    }

    @Override // me9
    public final boolean L() {
        return false;
    }

    @Override // me9
    public final boolean n0() {
        return false;
    }

    @Override // me9
    public final void b0() {
    }

    @Override // me9
    public final void a0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
