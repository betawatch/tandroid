// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;

    public /* synthetic */ wh3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01aa  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        r7 r7Var;
        int i;
        byte b = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                this.b.f0[0].d.f();
                break;
            case 1:
                yk3 yk3Var = this.b;
                SharedPreferences e1 = fg7.e1();
                long j = e1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                e1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                yk3Var.p5();
                break;
            case 2:
                yk3 yk3Var2 = this.b;
                UndoView v3 = yk3Var2.v3();
                if (v3 != null) {
                    v3.l(0L, 15, null, new wh3(yk3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.t4();
                break;
            case 4:
                yk3 yk3Var3 = this.b;
                yk3Var3.getClass();
                yk3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.V3();
                break;
            case 6:
                yk3 yk3Var4 = this.b;
                lg0 lg0Var = new lg0();
                lg0Var.a = true;
                yk3Var4.showAsSheet(new PrivacyControlActivity(11, false), lg0Var);
                break;
            case 7:
                yk3 yk3Var5 = this.b;
                yk3Var5.T4(false, true);
                if (yk3Var5.f0 != null) {
                    int i3 = 0;
                    while (true) {
                        xk3[] xk3VarArr = yk3Var5.f0;
                        if (i3 >= xk3VarArr.length) {
                            break;
                        } else {
                            if (xk3VarArr[i3].getVisibility() == 0) {
                                xk3 xk3Var = yk3Var5.f0[i3];
                                if (!xk3Var.d.H) {
                                    xk3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                yk3 yk3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", yk3Var6.a3);
                yk3Var6.presentFragment(new ap2(bundle));
                break;
            case 9:
                this.b.presentFragment(new cwc());
                break;
            case 10:
                this.b.presentFragment(new qga(null));
                break;
            case 11:
                yk3 yk3Var7 = this.b;
                if (!yk3Var7.b3.collapsed_in_dialogs) {
                    yk3Var7.getMessagesController().s5(yk3Var7.a3, true);
                    yk3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                yk3 yk3Var8 = this.b;
                if (yk3Var8.b3.collapsed_in_dialogs) {
                    yk3Var8.getMessagesController().s5(yk3Var8.a3, false);
                    yk3Var8.finishFragment();
                    break;
                }
                break;
            case 13:
                this.b.presentFragment(new bs());
                break;
            case 14:
                this.b.a5();
                break;
            case 15:
                yk3 yk3Var9 = this.b;
                if (!yk3.E4) {
                    yk3.E4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (ctb.O0(string) == null || ctb.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (ctb.O0(string2) == null || !ctb.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    btb btbVar = ctb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (btbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(btbVar.k());
                        btb O0 = !equals ? ctb.O0(str2) : ctb.O0(str);
                        r7Var = yk3Var9.l0;
                        if (r7Var != null) {
                            int[] iArr = {(yk3Var9.l0.getIconView().getMeasuredWidth() / 2) + r3, (yk3Var9.l0.getIconView().getMeasuredHeight() / 2) + r3};
                            r7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            nr7.e().k(nr7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        p31 b0 = p31.b0(yk3Var9);
                        hi3 hi3Var = new hi3(yk3Var9, b);
                        i = ctb.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? ve6.M0(2131753770, "AutoNightSystemModeOff") : ve6.M0(2131753775, "AutoNightModeOff"), ve6.M0(2131745215, "Settings"), 5000, false, hi3Var).j();
                                } catch (Exception e) {
                                    ae4.g(e, true);
                                }
                            }
                            ctb.o = 0;
                            ctb.u1();
                            ctb.A();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(btbVar.k());
                    if (!equals2) {
                    }
                    r7Var = yk3Var9.l0;
                    if (r7Var != null) {
                    }
                    p31 b02 = p31.b0(yk3Var9);
                    hi3 hi3Var2 = new hi3(yk3Var9, b);
                    i = ctb.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new w91(null));
                break;
            case 18:
                this.b.presentFragment(new sf5(new Bundle()));
                break;
            case 19:
                this.b.Z3();
                break;
            case 20:
                this.b.s4();
                break;
            case 21:
                this.b.p5();
                break;
            case 22:
                yk3 yk3Var10 = this.b;
                ArrayList arrayList = yk3Var10.K2;
                yk3Var10.O2 = true;
                if (yk3Var10.E2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(ui7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    yk3Var10.E2.q(yk3Var10, arrayList2, yk3Var10.D1.getFieldText(), false, yk3Var10.L2, yk3Var10.M2, yk3Var10.N2, null);
                    break;
                }
                break;
            case 23:
                yk3 yk3Var11 = this.b;
                ArrayList arrayList3 = yk3Var11.K2;
                yk3Var11.L2 = false;
                yk3Var11.O2 = false;
                if (yk3Var11.E2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(ui7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    yk3Var11.E2.q(yk3Var11, arrayList4, yk3Var11.D1.getFieldText(), false, yk3Var11.L2, yk3Var11.M2, yk3Var11.N2, null);
                    break;
                }
                break;
            case 24:
                yk3 yk3Var12 = this.b;
                yk3Var12.Y.r.requestFocus();
                gl.F3(yk3Var12.Y.r);
                break;
            case 25:
                this.b.presentFragment(new FiltersSetupActivity());
                break;
            case 26:
                this.b.T4(false, true);
                break;
            case 27:
                this.b.presentFragment(new bs());
                break;
            case 28:
                yk3 yk3Var13 = this.b;
                vi7 messagesStorage = yk3Var13.getMessagesStorage();
                messagesStorage.a.c(new sg7(messagesStorage, (byte) 21));
                Toast.makeText(yk3Var13.getParentActivity(), ve6.M0(2131751608, null), 0).show();
                break;
            default:
                fg7 messagesController = this.b.getMessagesController();
                messagesController.u1.b();
                messagesController.v1.b();
                break;
        }
    }
}
