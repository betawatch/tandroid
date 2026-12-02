// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wd5 extends yd3 {
    public final /* synthetic */ yd5 F;

    public wd5(yd5 yd5Var) {
        this.F = yd5Var;
    }

    @Override // yd3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // sra
    public final void w(pd9 pd9Var) {
        fa9 fa9Var;
        xd5 xd5Var;
        yd5 yd5Var = this.F;
        vd5 vd5Var = yd5Var.T0;
        int b = pd9Var.b();
        List list = vd5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) vd5Var.c.get(b);
        }
        if (groupCallMessage == null || (fa9Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = pd9Var.a;
        if (!(view instanceof qd5) || (xd5Var = yd5Var.Y0) == null) {
            return;
        }
        ed5 ed5Var = ((gb5) xd5Var).a;
        ba9 ba9Var = new ba9(ed5Var.getContext(), null, ed5Var.z1, (qd5) view, null, 0.0f, 0.0f, fa9Var, ed5Var.a, 1, false);
        ba9.B = ba9Var;
        y99 y99Var = ba9Var.i;
        y99Var.setTag(R.id.parent_tag, 1);
        ed5Var.c.addView(y99Var);
        ba9Var.s = true;
        ba9Var.y = System.currentTimeMillis();
    }
}
