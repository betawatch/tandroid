// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y95 implements glc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ l61 b;
    public final /* synthetic */ l61 c;
    public final /* synthetic */ uq7 d;
    public final /* synthetic */ iwb e;
    public final /* synthetic */ ia5 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ y95(l61 l61Var, l61 l61Var2, ma5 ma5Var, ia5 ia5Var, uq7 uq7Var, iwb iwbVar, ii4 ii4Var) {
        this.b = l61Var;
        this.c = l61Var2;
        this.g = ma5Var;
        this.f = ia5Var;
        this.d = uq7Var;
        this.e = iwbVar;
        this.h = ii4Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                ma5 ma5Var = (ma5) obj3;
                ii4 ii4Var = (ii4) obj2;
                Boolean bool = (Boolean) obj;
                l61 l61Var = this.b;
                l61Var.setEnabled(false);
                l61 l61Var2 = this.c;
                l61Var2.setEnabled(false);
                (bool.booleanValue() ? l61Var2 : l61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                uq7 uq7Var = this.d;
                iwb iwbVar = this.e;
                ia5 ia5Var = this.f;
                ma5Var.e(ia5Var, booleanValue, new aa5(l61Var, l61Var2, uq7Var, iwbVar, ii4Var, ia5Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                l61 l61Var3 = this.b;
                l61Var3.setLoading(false);
                l61 l61Var4 = this.c;
                l61Var4.setLoading(false);
                uq7 uq7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        m41.d0(str, uq7Var2.E, this.e);
                        ia5 ia5Var2 = this.f;
                        l61Var3.setEnabled(!ia5Var2.n && zArr2[0]);
                        if (!ia5Var2.n && !ia5Var2.o) {
                            z = true;
                        }
                        l61Var4.setEnabled(z);
                        break;
                    } else {
                        m41.c0(str);
                        break;
                    }
                } else {
                    uq7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ y95(l61 l61Var, l61 l61Var2, uq7 uq7Var, boolean[] zArr, iwb iwbVar, ia5 ia5Var, boolean[] zArr2) {
        this.b = l61Var;
        this.c = l61Var2;
        this.d = uq7Var;
        this.g = zArr;
        this.e = iwbVar;
        this.f = ia5Var;
        this.h = zArr2;
    }
}
