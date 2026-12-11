// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yka implements av3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ nu7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ yka(nu7 nu7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = nu7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // av3
    public final void a(zxa zxaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                ((gma) nu7Var).F0((jma) view, iArr, f / 1000.0f);
                break;
            default:
                ((nla) nu7Var).d.F0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
