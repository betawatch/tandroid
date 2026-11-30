// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class za5 extends ic3 {
    public final /* synthetic */ bb5 F;

    public za5(bb5 bb5Var) {
        this.F = bb5Var;
    }

    @Override // ic3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // ooa
    public final void w(na9 na9Var) {
        e79 e79Var;
        ab5 ab5Var;
        bb5 bb5Var = this.F;
        ya5 ya5Var = bb5Var.T0;
        int b = na9Var.b();
        List list = ya5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) ya5Var.c.get(b);
        }
        if (groupCallMessage == null || (e79Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = na9Var.a;
        if (!(view instanceof ta5) || (ab5Var = bb5Var.Y0) == null) {
            return;
        }
        ha5 ha5Var = ((k85) ab5Var).a;
        a79 a79Var = new a79(ha5Var.getContext(), null, ha5Var.D1, (ta5) view, null, 0.0f, 0.0f, e79Var, ha5Var.a, 1, false);
        a79.B = a79Var;
        x69 x69Var = a79Var.i;
        x69Var.setTag(R.id.parent_tag, 1);
        ha5Var.c.addView(x69Var);
        a79Var.s = true;
        a79Var.y = System.currentTimeMillis();
    }
}
