// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y87 extends fc2 {
    public int Md;
    public int Nd;
    public int Od;
    public final /* synthetic */ z87 Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y87(z87 z87Var, Context context, int i, trb trbVar) {
        super(context, i, true, null, trbVar);
        this.Pd = z87Var;
        this.Md = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Nd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Od = -1;
    }

    @Override // fc2
    public final gta Y2() {
        return gta.d(1, this, this.Pd.F);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // fc2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.vb.x0 || i2 == 0 || this.Md == Integer.MAX_VALUE || i4 == 0 || this.Nd == Integer.MAX_VALUE) {
            return;
        }
        if (this.Od == (getMessageObject() == null ? 0 : getMessageObject().e1())) {
            if (!this.Pd.A0) {
                setTranslationY(-(i2 - this.Md));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(v43.h).start();
            }
            this.Md = getTop();
            this.Nd = getBottom();
            this.Od = getMessageObject() != null ? getMessageObject().e1() : 0;
        }
    }
}
