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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp3 b;

    public /* synthetic */ ym3(yp3 yp3Var, byte b) {
        this.a = b;
        this.b = yp3Var;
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
                this.b.i0[0].d.f();
                break;
            case 1:
                yp3 yp3Var = this.b;
                SharedPreferences g1 = wp7.g1();
                long j = g1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                g1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                yp3Var.y5();
                break;
            case 2:
                yp3 yp3Var2 = this.b;
                UndoView D3 = yp3Var2.D3();
                if (D3 != null) {
                    D3.l(0L, 15, null, new ym3(yp3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.C4();
                break;
            case 4:
                yp3 yp3Var3 = this.b;
                yp3Var3.getClass();
                yp3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.e4();
                break;
            case 6:
                yp3 yp3Var4 = this.b;
                ti0 ti0Var = new ti0();
                ti0Var.a = true;
                yp3Var4.showAsSheet(new PrivacyControlActivity(11, false), ti0Var);
                break;
            case 7:
                yp3 yp3Var5 = this.b;
                yp3Var5.c5(false, true);
                if (yp3Var5.i0 != null) {
                    int i3 = 0;
                    while (true) {
                        xp3[] xp3VarArr = yp3Var5.i0;
                        if (i3 >= xp3VarArr.length) {
                            break;
                        } else {
                            if (xp3VarArr[i3].getVisibility() == 0) {
                                xp3 xp3Var = yp3Var5.i0[i3];
                                if (!xp3Var.d.K) {
                                    xp3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                yp3 yp3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", yp3Var6.d3);
                yp3Var6.presentFragment(new hs2(bundle));
                break;
            case 9:
                this.b.presentFragment(new bwe());
                break;
            case 10:
                this.b.presentFragment(new jta(null));
                break;
            case 11:
                yp3 yp3Var7 = this.b;
                if (!yp3Var7.e3.collapsed_in_dialogs) {
                    yp3Var7.getMessagesController().z5(yp3Var7.d3, true);
                    yp3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                yp3 yp3Var8 = this.b;
                if (yp3Var8.e3.collapsed_in_dialogs) {
                    yp3Var8.getMessagesController().z5(yp3Var8.d3, false);
                    yp3Var8.finishFragment();
                    break;
                }
                break;
            case 13:
                this.b.presentFragment(new bu());
                break;
            case 14:
                this.b.j5();
                break;
            case 15:
                yp3 yp3Var9 = this.b;
                if (!yp3.I4) {
                    yp3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (fqd.Q0(string) == null || fqd.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (fqd.Q0(string2) == null || !fqd.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    eqd eqdVar = fqd.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (eqdVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(eqdVar.k());
                        eqd Q0 = !equals ? fqd.Q0(str2) : fqd.Q0(str);
                        t7Var = yp3Var9.o0;
                        if (t7Var != null) {
                            int[] iArr = {(yp3Var9.o0.getIconView().getMeasuredWidth() / 2) + r3, (yp3Var9.o0.getIconView().getMeasuredHeight() / 2) + r3};
                            t7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            q28.e().k(q28.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        w51 b0 = w51.b0(yp3Var9);
                        jn3 jn3Var = new jn3(yp3Var9, b);
                        i = fqd.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? oo6.M0(2131753739, "AutoNightSystemModeOff") : oo6.M0(2131753744, "AutoNightModeOff"), oo6.M0(2131745051, "Settings"), 5000, false, jn3Var).j();
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                }
                            }
                            fqd.o = 0;
                            fqd.v1();
                            fqd.x();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(eqdVar.k());
                    if (!equals2) {
                    }
                    t7Var = yp3Var9.o0;
                    if (t7Var != null) {
                    }
                    w51 b02 = w51.b0(yp3Var9);
                    jn3 jn3Var2 = new jn3(yp3Var9, b);
                    i = fqd.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new fc1(null));
                break;
            case 18:
                this.b.presentFragment(new to5(new Bundle()));
                break;
            case 19:
                this.b.i4();
                break;
            case 20:
                this.b.B4();
                break;
            case 21:
                this.b.y5();
                break;
            case 22:
                yp3 yp3Var10 = this.b;
                ArrayList arrayList = yp3Var10.N2;
                yp3Var10.R2 = true;
                if (yp3Var10.H2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(ls7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    yp3Var10.H2.s(yp3Var10, arrayList2, yp3Var10.G1.getFieldText(), false, yp3Var10.O2, yp3Var10.P2, yp3Var10.Q2, null);
                    break;
                }
                break;
            case 23:
                yp3 yp3Var11 = this.b;
                ArrayList arrayList3 = yp3Var11.N2;
                yp3Var11.O2 = false;
                yp3Var11.R2 = false;
                if (yp3Var11.H2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(ls7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    yp3Var11.H2.s(yp3Var11, arrayList4, yp3Var11.G1.getFieldText(), false, yp3Var11.O2, yp3Var11.P2, yp3Var11.Q2, null);
                    break;
                }
                break;
            case 24:
                yp3 yp3Var12 = this.b;
                yp3Var12.b0.r.requestFocus();
                an.J3(yp3Var12.b0.r);
                break;
            case 25:
                this.b.presentFragment(new FiltersSetupActivity());
                break;
            case 26:
                this.b.c5(false, true);
                break;
            case 27:
                this.b.presentFragment(new bu());
                break;
            case 28:
                yp3 yp3Var13 = this.b;
                ms7 messagesStorage = yp3Var13.getMessagesStorage();
                messagesStorage.a.b(new iq7(messagesStorage, (byte) 23));
                Toast.makeText(yp3Var13.getParentActivity(), oo6.M0(2131751574, null), 0).show();
                break;
            default:
                wp7 messagesController = this.b.getMessagesController();
                messagesController.z1.b();
                messagesController.A1.b();
                break;
        }
    }
}
