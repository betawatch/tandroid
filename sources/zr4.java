// default package

import android.os.Bundle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f8c b;

    public /* synthetic */ zr4(f8c f8cVar, byte b) {
        this.a = b;
        this.b = f8cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f8c f8cVar = this.b;
        switch (b) {
            case 0:
                if (f8cVar.getParentLayout() != null) {
                    f8cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", f8cVar.a);
                    kw1 kw1Var = new kw1(bundle);
                    kw1Var.Ia = true;
                    f8cVar.presentFragment(kw1Var);
                    break;
                }
                break;
            case 1:
                f8cVar.y0();
                f8cVar.C0();
                break;
            case 2:
                f8cVar.y0();
                break;
            case 3:
                f8cVar.S0(true);
                break;
            case 4:
                f8cVar.B0 = null;
                f8cVar.Z0(true, false);
                break;
            case 5:
                f8cVar.finishPreviewFragment();
                break;
            default:
                f8cVar.O.postOnAnimation(new zr4(f8cVar, (byte) 2));
                break;
        }
    }
}
