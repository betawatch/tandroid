// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zpa extends rg9 {
    public final /* synthetic */ tpa a;

    public zpa(tpa tpaVar) {
        this.a = tpaVar;
    }

    @Override // rg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        if (!(view instanceof wsa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        wsa wsaVar = (wsa) view;
        tpa tpaVar = this.a;
        tpaVar.n.getClass();
        int T = RecyclerView.T(wsaVar);
        int i = tpaVar.r.J;
        wsaVar.b0 = T < i;
        int i2 = T % i;
        wsaVar.W = i2 == 0;
        wsaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
