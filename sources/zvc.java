// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zvc implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cwc b;
    public final /* synthetic */ m01 c;

    public /* synthetic */ zvc(cwc cwcVar, m01 m01Var, byte b) {
        this.a = b;
        this.b = cwcVar;
        this.c = m01Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        m01 m01Var = this.c;
        cwc cwcVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                m01Var.c(false);
                if (str == null) {
                    vl5 parentLayout = cwcVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof hxc) || (eVar instanceof jwc) || (eVar instanceof oxc) || (eVar instanceof cwc)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        cwcVar.finishFragment();
                        break;
                    } else {
                        cwcVar.finishFragment();
                        break;
                    }
                } else {
                    e31.b0(cwcVar).f0(str, false);
                    break;
                }
                break;
            default:
                m01Var.c(false);
                vl5 parentLayout2 = cwcVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof hxc) || (eVar2 instanceof jwc) || (eVar2 instanceof oxc)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    w21 I = e31.b0(cwcVar).I(R.raw.contact_check, sc6.M0(2131742834, null), sc6.M0(2131742832, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    e31.b0(cwcVar).f0(str, false);
                    break;
                }
        }
    }
}
