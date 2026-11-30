// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w77 extends ec2 {
    public int Md;
    public int Nd;
    public int Od;
    public final /* synthetic */ x77 Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w77(x77 x77Var, Context context, int i, kqb kqbVar) {
        super(context, i, true, null, kqbVar);
        this.Pd = x77Var;
        this.Md = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Nd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Od = -1;
    }

    @Override // ec2
    public final yra Y2() {
        return yra.d(1, this, this.Pd.F);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // ec2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.vb.x0 || i2 == 0 || this.Md == Integer.MAX_VALUE || i4 == 0 || this.Nd == Integer.MAX_VALUE) {
            return;
        }
        if (this.Od == (getMessageObject() == null ? 0 : getMessageObject().e1())) {
            if (!this.Pd.A0) {
                setTranslationY(-(i2 - this.Md));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(t43.h).start();
            }
            this.Md = getTop();
            this.Nd = getBottom();
            this.Od = getMessageObject() != null ? getMessageObject().e1() : 0;
        }
    }
}
