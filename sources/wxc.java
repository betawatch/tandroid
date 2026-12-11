// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class wxc implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l61 b;
    public final /* synthetic */ vy0 c;
    public final /* synthetic */ ewb d;

    public /* synthetic */ wxc(l61 l61Var, vy0 vy0Var, ewb ewbVar, byte b) {
        this.a = b;
        this.b = l61Var;
        this.c = vy0Var;
        this.d = ewbVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        ewb ewbVar = this.d;
        vy0 vy0Var = this.c;
        l61 l61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                l61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new m41(vy0Var.E, ewbVar).f0(str, false);
                    break;
                } else {
                    vy0Var.dismiss();
                    break;
                }
            default:
                l61Var.setLoading(false);
                if (str == null) {
                    vy0Var.dismiss();
                    break;
                } else {
                    new m41(vy0Var.E, ewbVar).f0(str, false);
                    break;
                }
        }
    }
}
