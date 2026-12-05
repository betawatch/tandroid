// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ sd9 h;

    public /* synthetic */ vw5(sd9 sd9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = sd9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        hvb hvbVar;
        byte b = this.a;
        sd9 sd9Var = this.h;
        switch (b) {
            case 0:
                gx5 gx5Var = ((bx5) sd9Var).c;
                crb.b(gx5Var.getContext(), gx5Var.a, -gx5Var.W1, this.b, this.c, this.d, this.e, this.f, gx5Var.H0);
                break;
            case 1:
                ProfileActivity profileActivity = ((my8) sd9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                hvbVar = ((e) profileActivity).resourceProvider;
                crb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, hvbVar);
                break;
            default:
                bqa bqaVar = ((poa) sd9Var).f;
                crb.b(bqaVar.getContext(), bqaVar.y1.getCurrentAccount(), bqaVar.m1, this.b, this.c, this.d, this.e, this.f, bqaVar.I1);
                break;
        }
    }
}
