// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vy1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ iua a;
    public final /* synthetic */ zfa b;

    public vy1(iua iuaVar, zfa zfaVar) {
        this.a = iuaVar;
        this.b = zfaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        iua iuaVar = this.a;
        iuaVar.post(new yo1(this, iuaVar, this.b, (byte) 10));
    }
}
