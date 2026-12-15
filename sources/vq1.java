// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vq1 implements View.OnClickListener {
    public final /* synthetic */ oc7 a;
    public final /* synthetic */ gg9 b;
    public final /* synthetic */ LinearLayout c;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ gw1 f;

    public vq1(gw1 gw1Var, oc7 oc7Var, gg9 gg9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = gw1Var;
        this.a = oc7Var;
        this.b = gg9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        oc7 oc7Var = this.a;
        ArrayList arrayList = oc7Var.b;
        ArrayList arrayList2 = oc7Var.c;
        gw1 gw1Var = this.f;
        if (gw1Var.i9 == null || arrayList2.isEmpty()) {
            return;
        }
        if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
            TLObject tLObject = (TLObject) arrayList2.get(0);
            if (tLObject != null) {
                Bundle bundle = new Bundle();
                if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                } else if (tLObject instanceof TLRPC.Chat) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                }
                gw1Var.presentFragment(new ProfileActivity(bundle, null));
                gw1Var.L5(true);
                return;
            }
            return;
        }
        if (joa.Y0 > 0 && gw1Var.m1.getKeyboardHeight() < bm.M(20.0f)) {
            e41 t = new m41(x21.a(gw1Var.getParentActivity()), gw1Var.Ga).t(bm.V2(ki6.M0(2131748206, null)), null);
            gw1Var.C1 = t;
            t.j = 4000;
            t.j();
            joa.O(joa.Y0 - 1);
        }
        gg9 gg9Var = this.b;
        gg9Var.requestLayout();
        this.c.requestLayout();
        gg9Var.getAdapter().f();
        this.d.getSwipeBack().e(this.e[0]);
    }
}
