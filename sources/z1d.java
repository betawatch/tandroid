// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z1d implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c2d b;
    public final /* synthetic */ u11 c;

    public /* synthetic */ z1d(c2d c2dVar, u11 u11Var, byte b) {
        this.a = b;
        this.b = c2dVar;
        this.c = u11Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        u11 u11Var = this.c;
        c2d c2dVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                u11Var.c(false);
                if (str == null) {
                    jq5 parentLayout = c2dVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof i3d) || (eVar instanceof k2d) || (eVar instanceof w3d) || (eVar instanceof c2d)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        c2dVar.finishFragment();
                        break;
                    } else {
                        c2dVar.finishFragment();
                        break;
                    }
                } else {
                    m41.b0(c2dVar).f0(str, false);
                    break;
                }
                break;
            default:
                u11Var.c(false);
                jq5 parentLayout2 = c2dVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof i3d) || (eVar2 instanceof k2d) || (eVar2 instanceof w3d)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    e41 I = m41.b0(c2dVar).I(R.raw.contact_check, kh6.M0(2131742775, null), kh6.M0(2131742773, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    m41.b0(c2dVar).f0(str, false);
                    break;
                }
        }
    }
}
