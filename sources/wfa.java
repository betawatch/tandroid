// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wfa implements zt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ kp7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ wfa(kp7 kp7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = kp7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // zt3
    public final void a(qsa qsaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                ((dha) kp7Var).L0((hha) view, iArr, f / 1000.0f);
                break;
            default:
                ((lga) kp7Var).d.L0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
