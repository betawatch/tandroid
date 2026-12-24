// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zb2 extends hqb {
    public final /* synthetic */ byte S = 0;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb2(ewc ewcVar) {
        super(null, false);
        this.T = ewcVar;
    }

    @Override // hqb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                ac2 ac2Var = (ac2) view;
                ac2Var.L.getOrCreateStoryViewer().H(ac2Var.getContext(), j, new af1(this, (byte) 23));
                break;
            case 1:
                ((zk9) view).b(j);
                break;
            default:
                ewc ewcVar = (ewc) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(ewcVar.getContext(), j, cqb.a((uo9) ewcVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb2(zk9 zk9Var, h8c h8cVar) {
        super(h8cVar, false);
        this.T = zk9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb2(ac2 ac2Var) {
        super(null, true);
        this.T = ac2Var;
    }
}
