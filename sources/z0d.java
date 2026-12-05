// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z0d implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c1d b;
    public final /* synthetic */ k11 c;

    public /* synthetic */ z0d(c1d c1dVar, k11 k11Var, byte b) {
        this.a = b;
        this.b = c1dVar;
        this.c = k11Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        k11 k11Var = this.c;
        c1d c1dVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                k11Var.c(false);
                if (str == null) {
                    zo5 parentLayout = c1dVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof f2d) || (eVar instanceof j1d) || (eVar instanceof u2d) || (eVar instanceof c1d)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        c1dVar.finishFragment();
                        break;
                    } else {
                        c1dVar.finishFragment();
                        break;
                    }
                } else {
                    c41.b0(c1dVar).f0(str, false);
                    break;
                }
                break;
            default:
                k11Var.c(false);
                zo5 parentLayout2 = c1dVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof f2d) || (eVar2 instanceof j1d) || (eVar2 instanceof u2d)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    u31 I = c41.b0(c1dVar).I(R.raw.contact_check, ag6.M0(2131742783, null), ag6.M0(2131742781, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    c41.b0(c1dVar).f0(str, false);
                    break;
                }
        }
    }
}
