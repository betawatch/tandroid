// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xc7 extends yd2 {
    public int je;
    public int ke;
    public int le;
    public final /* synthetic */ yc7 me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc7(yc7 yc7Var, Context context, int i, rxb rxbVar) {
        super(context, i, true, null, rxbVar);
        this.me = yc7Var;
        this.je = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.ke = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.le = -1;
    }

    @Override // yd2
    public final yya Y2() {
        return yya.d(1, this, this.me.F);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // yd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.Ab.x0 || i2 == 0 || this.je == Integer.MAX_VALUE || i4 == 0 || this.ke == Integer.MAX_VALUE) {
            return;
        }
        if (this.le == (getMessageObject() == null ? 0 : getMessageObject().f1())) {
            if (!this.me.A0) {
                setTranslationY(-(i2 - this.je));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(f73.h).start();
            }
            this.je = getTop();
            this.ke = getBottom();
            this.le = getMessageObject() != null ? getMessageObject().f1() : 0;
        }
    }
}
