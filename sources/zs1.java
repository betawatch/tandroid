// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zs1 extends tz4 {
    public final /* synthetic */ cv1 m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs1(cv1 cv1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.m1 = cv1Var;
    }

    @Override // tz4
    public final void E0() {
        cv1 cv1Var = this.m1;
        cv1Var.h6();
        UndoView undoView = cv1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        cv1Var.getMessagesController().v4(cv1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override // tz4
    public final void F0() {
        cv1 cv1Var = this.m1;
        cv1Var.getMessagesController().Q(cv1Var.getParentActivity(), cv1Var.e, cv1Var, new ce1(this, (byte) 9));
    }
}
