// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z97 extends yc2 {
    public int Md;
    public int Nd;
    public int Od;
    public final /* synthetic */ aa7 Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z97(aa7 aa7Var, Context context, int i, ysb ysbVar) {
        super(context, i, true, null, ysbVar);
        this.Pd = aa7Var;
        this.Md = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Nd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Od = -1;
    }

    @Override // yc2
    public final kua Y2() {
        return kua.d(1, this, this.Pd.F);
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
