// default package

import android.os.Bundle;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vq4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l6f b;

    public /* synthetic */ vq4(l6f l6fVar, byte b) {
        this.a = b;
        this.b = l6fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l6f l6fVar = this.b;
        switch (b) {
            case 0:
                if (l6fVar.getParentLayout() != null) {
                    l6fVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", l6fVar.a);
                    wu1 wu1Var = new wu1(bundle);
                    wu1Var.Sa = true;
                    l6fVar.presentFragment(wu1Var);
                    break;
                }
                break;
            case 1:
                l6fVar.F0();
                l6fVar.K0();
                break;
            case 2:
                l6fVar.F0();
                break;
            case 3:
                l6fVar.a1(true);
                break;
            case 4:
                l6fVar.E0 = null;
                l6fVar.h1(true, false);
                break;
            case 5:
                l6fVar.finishPreviewFragment();
                break;
            default:
                l6fVar.R.postOnAnimation(new vq4(l6fVar, (byte) 2));
                break;
        }
    }
}
