// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class x95 implements xkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ l61 b;
    public final /* synthetic */ l61 c;
    public final /* synthetic */ hq7 d;
    public final /* synthetic */ ewb e;
    public final /* synthetic */ ha5 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ x95(l61 l61Var, l61 l61Var2, la5 la5Var, ha5 ha5Var, hq7 hq7Var, ewb ewbVar, qi4 qi4Var) {
        this.b = l61Var;
        this.c = l61Var2;
        this.g = la5Var;
        this.f = ha5Var;
        this.d = hq7Var;
        this.e = ewbVar;
        this.h = qi4Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                la5 la5Var = (la5) obj3;
                qi4 qi4Var = (qi4) obj2;
                Boolean bool = (Boolean) obj;
                l61 l61Var = this.b;
                l61Var.setEnabled(false);
                l61 l61Var2 = this.c;
                l61Var2.setEnabled(false);
                (bool.booleanValue() ? l61Var2 : l61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                hq7 hq7Var = this.d;
                ewb ewbVar = this.e;
                ha5 ha5Var = this.f;
                la5Var.e(ha5Var, booleanValue, new z95(l61Var, l61Var2, hq7Var, ewbVar, qi4Var, ha5Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                l61 l61Var3 = this.b;
                l61Var3.setLoading(false);
                l61 l61Var4 = this.c;
                l61Var4.setLoading(false);
                hq7 hq7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        m41.d0(str, hq7Var2.E, this.e);
                        ha5 ha5Var2 = this.f;
                        l61Var3.setEnabled(!ha5Var2.n && zArr2[0]);
                        if (!ha5Var2.n && !ha5Var2.o) {
                            z = true;
                        }
                        l61Var4.setEnabled(z);
                        break;
                    } else {
                        m41.c0(str);
                        break;
                    }
                } else {
                    hq7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ x95(l61 l61Var, l61 l61Var2, hq7 hq7Var, boolean[] zArr, ewb ewbVar, ha5 ha5Var, boolean[] zArr2) {
        this.b = l61Var;
        this.c = l61Var2;
        this.d = hq7Var;
        this.g = zArr;
        this.e = ewbVar;
        this.f = ha5Var;
        this.h = zArr2;
    }
}
