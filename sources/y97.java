// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class y97 extends yc2 {
    public int Md;
    public int Nd;
    public int Od;
    public final /* synthetic */ z97 Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y97(z97 z97Var, Context context, int i, atb atbVar) {
        super(context, i, true, null, atbVar);
        this.Pd = z97Var;
        this.Md = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Nd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Od = -1;
    }

    @Override // yc2
    public final lua Y2() {
        return lua.d(1, this, this.Pd.F);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // yc2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.vb.x0 || i2 == 0 || this.Md == Integer.MAX_VALUE || i4 == 0 || this.Nd == Integer.MAX_VALUE) {
            return;
        }
        if (this.Od == (getMessageObject() == null ? 0 : getMessageObject().e1())) {
            if (!this.Pd.A0) {
                setTranslationY(-(i2 - this.Md));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(q53.h).start();
            }
            this.Md = getTop();
            this.Nd = getBottom();
            this.Od = getMessageObject() != null ? getMessageObject().e1() : 0;
        }
    }
}
