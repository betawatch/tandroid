// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;

    public /* synthetic */ vi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gk3 gk3Var;
        gk3 gk3Var2;
        ArrayList arrayList;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                rl3 rl3Var = this.b;
                rl3Var.k5(true, false, true, false);
                rl3Var.Z.b(true);
                ol.e3(new pi3(rl3Var, (byte) 24), 100L);
                break;
            case 1:
                rl3 rl3Var2 = this.b;
                if (rl3Var2.H0 && (gk3Var = rl3Var2.F0) != null && !gk3Var.g()) {
                    rl3Var2.R4(true, true);
                    break;
                } else {
                    rl3Var2.l5();
                    break;
                }
                break;
            case 2:
                rl3 rl3Var3 = this.b;
                if (rl3Var3.H0 && (gk3Var2 = rl3Var3.F0) != null && !gk3Var2.g()) {
                    rl3Var3.R4(true, true);
                    break;
                } else {
                    rl3Var3.l5();
                    break;
                }
                break;
            case 3:
                rl3 rl3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", rl3Var4.a3);
                rl3Var4.presentFragment(new yp2(bundle));
                break;
            case 4:
                rl3 rl3Var5 = this.b;
                ArrayList arrayList2 = rl3Var5.K2;
                if (rl3Var5.E2 != null && !arrayList2.isEmpty()) {
                    rl3Var5.O2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(nj7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    rl3Var5.E2.r(rl3Var5, arrayList3, rl3Var5.D1.getFieldText(), false, rl3Var5.L2, rl3Var5.M2, rl3Var5.N2, null);
                    break;
                }
                break;
            case 5:
                this.b.A3(true);
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                rl3 rl3Var6 = this.b;
                rl3Var6.A0.setIsEditing(false);
                rl3Var6.d5(false);
                break;
            case 8:
                rl3 rl3Var7 = this.b;
                rl3Var7.showDialog(new cq8((e) rl3Var7, 2, true));
                break;
            case 9:
                rl3 rl3Var8 = this.b;
                rl3Var8.getContactsController().B();
                rl3Var8.f5();
                break;
            case 10:
                this.b.E4(view);
                break;
            case 11:
                rl3 rl3Var9 = this.b;
                if (rl3Var9.z3() && (arrayList = rl3Var9.F2) != null && !arrayList.isEmpty() && rl3Var9.getParentActivity() != null) {
                    ks6 ks6Var = (ks6) rl3Var9.F2.get(0);
                    zj3 zj3Var = rl3Var9.D1;
                    CharSequence fieldText = zj3Var != null ? zj3Var.getFieldText() : ks6Var.a;
                    ArrayList arrayList4 = rl3Var9.F2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((ks6) obj).a = fieldText;
                    }
                    PhotoViewer.r0().T1(null, rl3Var9, rl3Var9.getResourceProvider());
                    PhotoViewer.r0().v7 = true;
                    PhotoViewer.r0().w7 = fieldText;
                    ArrayList arrayList5 = new ArrayList(rl3Var9.F2);
                    boolean[] zArr = new boolean[rl3Var9.F2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.r0().o1(arrayList5, 0, 0, false, new uk3(rl3Var9, zArr), null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.f4 = true;
                    CheckBox checkBox = r0.O0;
                    if (checkBox != null) {
                        checkBox.setVisibility(8);
                    }
                    PhotoViewer.CounterView counterView = r0.P0;
                    if (counterView != null) {
                        counterView.setVisibility(8);
                        break;
                    }
                }
                break;
            case 12:
                this.b.h4();
                break;
            case 13:
                this.b.m4();
                break;
            case 14:
                this.b.o4();
                break;
            case 15:
                rl3 rl3Var10 = this.b;
                rl3Var10.showDialog((ky0) qj.l(rl3Var10.getParentActivity(), of6.M0(2131751195, null), of6.M0(2131751200, null), null, new qi3(rl3Var10, (byte) 1), new pi3(rl3Var10, (byte) 6), false, false, rl3Var10.getResourceProvider()).a);
                break;
            case 16:
                this.b.r4();
                break;
            case 17:
                this.b.s4();
                break;
            case 18:
                rl3 rl3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.k0 = true;
                rl3Var11.presentFragment(premiumPreviewFragment);
                ol.e3(new pi3(rl3Var11, (byte) 20), 250L);
                break;
            case 19:
                this.b.i4();
                break;
            case 20:
                this.b.G4();
                break;
            case 21:
                rl3 rl3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.k0 = true;
                rl3Var12.presentFragment(premiumPreviewFragment2);
                ol.e3(new pi3(rl3Var12, (byte) 3), 250L);
                break;
            case 22:
                rl3 rl3Var13 = this.b;
                rl3Var13.presentFragment(new x71());
                ol.e3(new pi3(rl3Var13, b), 250L);
                break;
            case 23:
                this.b.F4();
                break;
            case 24:
                this.b.v4();
                break;
            case 25:
                this.b.j4();
                break;
            case 26:
                rl3 rl3Var14 = this.b;
                k11.u(rl3Var14.getParentActivity(), rl3Var14.getMessagesController().l4.y2.f);
                break;
            case 27:
                this.b.k4();
                break;
            default:
                this.b.P3();
                break;
        }
    }
}
