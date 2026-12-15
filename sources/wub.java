// default package

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wub extends FrameLayout {
    public TextView a;
    public vub b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        vub vubVar = this.b;
        int i = this.d;
        j86 j86Var = (j86) vubVar;
        j86Var.getClass();
        ilc.h(i).a0 = null;
        byte b = 0;
        ilc.h(i).u(false);
        LaunchActivity launchActivity = j86Var.a;
        ArrayList arrayList = launchActivity.e0;
        byte b2 = 1;
        if (!arrayList.isEmpty()) {
            ((e) o40.h(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(bm.G).withEndAction(new g76(j86Var, b2)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new eh2(b));
    }

    public void setDelegate(vub vubVar) {
        this.b = vubVar;
    }
}
