// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yvd implements View.OnClickListener {
    public final /* synthetic */ ri7 a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ pn9 c;
    public final /* synthetic */ LinearLayout d;
    public final /* synthetic */ w66 e;
    public final /* synthetic */ w66 f;
    public final /* synthetic */ bwd h;

    public yvd(bwd bwdVar, ri7 ri7Var, qx1 qx1Var, pn9 pn9Var, LinearLayout linearLayout, w66 w66Var, w66 w66Var2) {
        this.h = bwdVar;
        this.a = ri7Var;
        this.b = qx1Var;
        this.c = pn9Var;
        this.d = linearLayout;
        this.e = w66Var;
        this.f = w66Var2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ri7 ri7Var = this.a;
        ArrayList arrayList = ri7Var.b;
        ArrayList arrayList2 = ri7Var.c;
        if (arrayList2.isEmpty()) {
            return;
        }
        int size = arrayList2.size();
        bwd bwdVar = this.h;
        qx1 qx1Var = this.b;
        if (size == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
            TLObject tLObject = (TLObject) arrayList2.get(0);
            if (tLObject == null) {
                return;
            }
            Bundle bundle = new Bundle();
            if (tLObject instanceof TLRPC.User) {
                bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
            } else if (tLObject instanceof TLRPC.Chat) {
                bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
            }
            qx1Var.presentFragment(new ProfileActivity(bundle, null));
            bwdVar.b(false);
            return;
        }
        if (pwa.Y0 > 0 && qx1Var.q1.getKeyboardHeight() < an.M(20.0f)) {
            p51 t = new w51(i41.a(bwdVar.getContext()), bwdVar.a).t(an.X2(oo6.M0(2131748127, null)), null);
            qx1Var.G1 = t;
            t.j = 4000;
            t.j();
            pwa.Q(pwa.Y0 - 1);
        }
        pn9 pn9Var = this.c;
        pn9Var.requestLayout();
        this.d.requestLayout();
        pn9Var.getAdapter().f();
        this.e.N(this.f);
    }
}
