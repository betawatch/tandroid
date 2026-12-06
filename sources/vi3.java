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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl3 b;

    public /* synthetic */ vi3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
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
        t7 t7Var;
        int i;
        byte b = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                this.b.f0[0].d.f();
                break;
            case 1:
                xl3 xl3Var = this.b;
                SharedPreferences e1 = qh7.e1();
                long j = e1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                e1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                xl3Var.q5();
                break;
            case 2:
                xl3 xl3Var2 = this.b;
                UndoView v3 = xl3Var2.v3();
                if (v3 != null) {
                    v3.l(0L, 15, null, new vi3(xl3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.u4();
                break;
            case 4:
                xl3 xl3Var3 = this.b;
                xl3Var3.getClass();
                xl3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.W3();
                break;
            case 6:
                xl3 xl3Var4 = this.b;
                eh0 eh0Var = new eh0();
                eh0Var.a = true;
                xl3Var4.showAsSheet(new PrivacyControlActivity(11, false), eh0Var);
                break;
            case 7:
                xl3 xl3Var5 = this.b;
                xl3Var5.U4(false, true);
                if (xl3Var5.f0 != null) {
                    int i3 = 0;
                    while (true) {
                        wl3[] wl3VarArr = xl3Var5.f0;
                        if (i3 >= wl3VarArr.length) {
                            break;
                        } else {
                            if (wl3VarArr[i3].getVisibility() == 0) {
                                wl3 wl3Var = xl3Var5.f0[i3];
                                if (!wl3Var.d.H) {
                                    wl3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                xl3 xl3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", xl3Var6.a3);
                xl3Var6.presentFragment(new sp2(bundle));
                break;
            case 9:
                this.b.presentFragment(new wyc());
                break;
            case 10:
                this.b.presentFragment(new yia(null));
                break;
            case 11:
                xl3 xl3Var7 = this.b;
                if (!xl3Var7.b3.collapsed_in_dialogs) {
                    xl3Var7.getMessagesController().t5(xl3Var7.a3, true);
                    xl3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                xl3 xl3Var8 = this.b;
                if (xl3Var8.b3.collapsed_in_dialogs) {
                    xl3Var8.getMessagesController().t5(xl3Var8.a3, false);
                    xl3Var8.finishFragment();
                    break;
                }
                break;
            case 13:
                this.b.presentFragment(new us());
                break;
            case 14:
                this.b.b5();
                break;
            case 15:
                xl3 xl3Var9 = this.b;
                if (!xl3.F4) {
                    xl3.F4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (svb.P0(string) == null || svb.P0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (svb.P0(string2) == null || !svb.P0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    rvb rvbVar = svb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (rvbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(rvbVar.k());
                        rvb P0 = !equals ? svb.P0(str2) : svb.P0(str);
                        t7Var = xl3Var9.l0;
                        if (t7Var != null) {
                            int[] iArr = {(xl3Var9.l0.getIconView().getMeasuredWidth() / 2) + r3, (xl3Var9.l0.getIconView().getMeasuredHeight() / 2) + r3};
                            t7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            yt7.e().k(yt7.y4, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        h41 b0 = h41.b0(xl3Var9);
                        gj3 gj3Var = new gj3(xl3Var9, b);
                        i = svb.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? fg6.M0(2131753770, "AutoNightSystemModeOff") : fg6.M0(2131753775, "AutoNightModeOff"), fg6.M0(2131745168, "Settings"), 5000, false, gj3Var).j();
                                } catch (Exception e) {
                                    if4.g(e, true);
                                }
                            }
                            svb.o = 0;
                            svb.w1();
                            svb.A();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(rvbVar.k());
                    if (!equals2) {
                    }
                    t7Var = xl3Var9.l0;
                    if (t7Var != null) {
                    }
                    h41 b02 = h41.b0(xl3Var9);
                    gj3 gj3Var2 = new gj3(xl3Var9, b);
                    i = svb.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new oa1(null));
                break;
            case 18:
                this.b.presentFragment(new ah5(new Bundle()));
                break;
            case 19:
                this.b.a4();
                break;
            case 20:
                this.b.t4();
                break;
            case 21:
                this.b.q5();
                break;
            case 22:
                xl3 xl3Var10 = this.b;
                ArrayList arrayList = xl3Var10.K2;
                xl3Var10.O2 = true;
                if (xl3Var10.E2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(fk7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    xl3Var10.E2.s(xl3Var10, arrayList2, xl3Var10.D1.getFieldText(), false, xl3Var10.L2, xl3Var10.M2, xl3Var10.N2, null);
                    break;
                }
                break;
            case 23:
                xl3 xl3Var11 = this.b;
                ArrayList arrayList3 = xl3Var11.K2;
                xl3Var11.L2 = false;
                xl3Var11.O2 = false;
                if (xl3Var11.E2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(fk7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    xl3Var11.E2.s(xl3Var11, arrayList4, xl3Var11.D1.getFieldText(), false, xl3Var11.L2, xl3Var11.M2, xl3Var11.N2, null);
                    break;
                }
                break;
            case 24:
                xl3 xl3Var12 = this.b;
                xl3Var12.Y.r.requestFocus();
                ul.G3(xl3Var12.Y.r);
                break;
            case 25:
                this.b.presentFragment(new FiltersSetupActivity());
                break;
            case 26:
                this.b.U4(false, true);
                break;
            case 27:
                this.b.presentFragment(new us());
                break;
            case 28:
                xl3 xl3Var13 = this.b;
                gk7 messagesStorage = xl3Var13.getMessagesStorage();
                messagesStorage.a.b(new di7(messagesStorage, (byte) 22));
                Toast.makeText(xl3Var13.getParentActivity(), fg6.M0(2131751609, null), 0).show();
                break;
            default:
                qh7 messagesController = this.b.getMessagesController();
                messagesController.w1.b();
                messagesController.x1.b();
                break;
        }
    }
}
