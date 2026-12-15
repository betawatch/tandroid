// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y3d implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b4d b;
    public final /* synthetic */ u11 c;

    public /* synthetic */ y3d(b4d b4dVar, u11 u11Var, byte b) {
        this.a = b;
        this.b = b4dVar;
        this.c = u11Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        u11 u11Var = this.c;
        b4d b4dVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                u11Var.c(false);
                if (str == null) {
                    ir5 parentLayout = b4dVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof f5d) || (eVar instanceof i4d) || (eVar instanceof t5d) || (eVar instanceof b4d)) {
                                ((ActionBarLayout) parentLayout).b0(eVar, false);
                            }
                        }
                        b4dVar.finishFragment();
                        break;
                    } else {
                        b4dVar.finishFragment();
                        break;
                    }
                } else {
                    m41.b0(b4dVar).f0(str, false);
                    break;
                }
                break;
            default:
                u11Var.c(false);
                ir5 parentLayout2 = b4dVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof f5d) || (eVar2 instanceof i4d) || (eVar2 instanceof t5d)) {
                            ((ActionBarLayout) parentLayout2).b0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    e41 I = m41.b0(b4dVar).I(R.raw.contact_check, ki6.M0(2131742744, null), ki6.M0(2131742742, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    m41.b0(b4dVar).f0(str, false);
                    break;
                }
        }
    }
}
