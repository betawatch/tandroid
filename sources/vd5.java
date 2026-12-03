// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vd5 extends yd3 {
    public final /* synthetic */ xd5 F;

    public vd5(xd5 xd5Var) {
        this.F = xd5Var;
    }

    @Override // yd3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // rra
    public final void w(od9 od9Var) {
        ea9 ea9Var;
        wd5 wd5Var;
        xd5 xd5Var = this.F;
        ud5 ud5Var = xd5Var.T0;
        int b = od9Var.b();
        List list = ud5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) ud5Var.c.get(b);
        }
        if (groupCallMessage == null || (ea9Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = od9Var.a;
        if (!(view instanceof pd5) || (wd5Var = xd5Var.Y0) == null) {
            return;
        }
        dd5 dd5Var = ((fb5) wd5Var).a;
        aa9 aa9Var = new aa9(dd5Var.getContext(), null, dd5Var.z1, (pd5) view, null, 0.0f, 0.0f, ea9Var, dd5Var.a, 1, false);
        aa9.B = aa9Var;
        x99 x99Var = aa9Var.i;
        x99Var.setTag(R.id.parent_tag, 1);
        dd5Var.c.addView(x99Var);
        aa9Var.s = true;
        aa9Var.y = System.currentTimeMillis();
    }
}
