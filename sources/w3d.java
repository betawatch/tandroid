// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w3d implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z3d b;
    public final /* synthetic */ u11 c;

    public /* synthetic */ w3d(z3d z3dVar, u11 u11Var, byte b) {
        this.a = b;
        this.b = z3dVar;
        this.c = u11Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        u11 u11Var = this.c;
        z3d z3dVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                u11Var.c(false);
                if (str == null) {
                    gr5 parentLayout = z3dVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof d5d) || (eVar instanceof g4d) || (eVar instanceof r5d) || (eVar instanceof z3d)) {
                                ((ActionBarLayout) parentLayout).b0(eVar, false);
                            }
                        }
                        z3dVar.finishFragment();
                        break;
                    } else {
                        z3dVar.finishFragment();
                        break;
                    }
                } else {
                    m41.b0(z3dVar).f0(str, false);
                    break;
                }
                break;
            default:
                u11Var.c(false);
                gr5 parentLayout2 = z3dVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof d5d) || (eVar2 instanceof g4d) || (eVar2 instanceof r5d)) {
                            ((ActionBarLayout) parentLayout2).b0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    e41 I = m41.b0(z3dVar).I(R.raw.contact_check, ii6.M0(2131742744, null), ii6.M0(2131742742, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    m41.b0(z3dVar).f0(str, false);
                    break;
                }
        }
    }
}
