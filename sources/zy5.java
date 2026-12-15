// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ zf9 h;

    public /* synthetic */ zy5(zf9 zf9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = zf9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        rxb rxbVar;
        byte b = this.a;
        zf9 zf9Var = this.h;
        switch (b) {
            case 0:
                jz5 jz5Var = ((ez5) zf9Var).c;
                mtb.b(jz5Var.getContext(), jz5Var.a, -jz5Var.W1, this.b, this.c, this.d, this.e, this.f, jz5Var.H0);
                break;
            case 1:
                ProfileActivity profileActivity = ((v09) zf9Var).f;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                rxbVar = ((e) profileActivity).resourceProvider;
                mtb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, rxbVar);
                break;
            default:
                nsa nsaVar = ((yqa) zf9Var).f;
                mtb.b(nsaVar.getContext(), nsaVar.y1.getCurrentAccount(), nsaVar.m1, this.b, this.c, this.d, this.e, this.f, nsaVar.I1);
                break;
        }
    }
}
