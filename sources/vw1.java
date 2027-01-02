// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vw1 implements v69, qk {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ vw1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ud udVar = chatActivityEnterView.Z1;
        l lVar = chatActivityEnterView.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (z) {
            return;
        }
        cxf cxfVar = chatActivityEnterView.V1;
        if (cxfVar != null) {
            w69 w69Var = chatActivityEnterView.l1;
            cxfVar.c(Math.round(Math.max(1.0f, (w69Var.w - w69Var.s) * w69Var.r)));
        }
        pm.r(udVar);
        pm.i3(udVar, 300L);
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.M1(z, i, i2, 0L, true);
        h77 h77Var = chatActivityEnterView.P0;
        if (h77Var != null) {
            h77Var.g();
            chatActivityEnterView.P0 = null;
        }
    }
}
