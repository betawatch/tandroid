// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yja implements uu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ nt7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ yja(nt7 nt7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = nt7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // uu3
    public final void a(axa axaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                ((fla) nt7Var).F0((ila) view, iArr, f / 1000.0f);
                break;
            default:
                ((nka) nt7Var).d.F0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
