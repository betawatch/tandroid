// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v97 extends hc2 {
    public int Ye;
    public int Ze;
    public int af;
    public final /* synthetic */ w97 bf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v97(w97 w97Var, Context context, int i, wue wueVar) {
        super(context, i, true, null, wueVar);
        this.bf = w97Var;
        this.Ye = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Ze = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.af = -1;
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // hc2
    public final rsa m3() {
        return rsa.d(1, this, this.bf.I);
    }

    @Override // hc2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.Vb.x0 || i2 == 0 || this.Ye == Integer.MAX_VALUE || i4 == 0 || this.Ze == Integer.MAX_VALUE) {
            return;
        }
        if (this.af == (getMessageObject() == null ? 0 : getMessageObject().j1())) {
            if (!this.bf.D0) {
                setTranslationY(-(i2 - this.Ye));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(t43.h).start();
            }
            this.Ye = getTop();
            this.Ze = getBottom();
            this.af = getMessageObject() != null ? getMessageObject().j1() : 0;
        }
    }
}
