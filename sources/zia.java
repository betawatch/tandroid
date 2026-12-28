// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zia extends UndoView {
    public final /* synthetic */ SessionsActivity n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zia(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.n0 = sessionsActivity;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void d(int i, boolean z) {
        int i2;
        if (!z && getCurrentInfoObject() != null) {
            aqb aqbVar = (aqb) getCurrentInfoObject();
            uld uldVar = new uld();
            uldVar.hash = aqbVar.hash;
            i2 = ((e) this.n0).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(uldVar, new eh7(this, aqbVar, (byte) 23));
        }
        super.d(i, z);
    }
}
