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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;

    public /* synthetic */ zm3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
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
                zp3 zp3Var = this.b;
                SharedPreferences g1 = kq7.g1();
                long j = g1.getLong("cache_hint_period", 604800000L);
                if (j <= 604800000) {
                    j = 2592000000L;
                }
                g1.edit().putLong("cache_hint_showafter", System.currentTimeMillis() + j).putLong("cache_hint_period", j).apply();
                zp3Var.y5();
                break;
            case 2:
                zp3 zp3Var2 = this.b;
                UndoView D3 = zp3Var2.D3();
                if (D3 != null) {
                    D3.l(0L, 15, null, new zm3(zp3Var2, (byte) 25));
                    break;
                }
                break;
            case 3:
                this.b.C4();
                break;
            case 4:
                zp3 zp3Var3 = this.b;
                zp3Var3.getClass();
                zp3Var3.presentFragment(new UserInfoActivity());
                break;
            case 5:
                this.b.e4();
                break;
            case 6:
                zp3 zp3Var4 = this.b;
                ti0 ti0Var = new ti0();
                ti0Var.a = true;
                zp3Var4.showAsSheet(new PrivacyControlActivity(11, false), ti0Var);
                break;
            case 7:
                zp3 zp3Var5 = this.b;
                zp3Var5.c5(false, true);
                if (zp3Var5.i0 != null) {
                    int i3 = 0;
                    while (true) {
                        yp3[] yp3VarArr = zp3Var5.i0;
                        if (i3 >= yp3VarArr.length) {
                            break;
                        } else {
                            if (yp3VarArr[i3].getVisibility() == 0) {
                                yp3 yp3Var = zp3Var5.i0[i3];
                                if (!yp3Var.d.K) {
                                    yp3Var.b(false);
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 8:
                zp3 zp3Var6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", zp3Var6.d3);
                zp3Var6.presentFragment(new is2(bundle));
                break;
            case 9:
                this.b.presentFragment(new pxe());
                break;
            case 10:
                this.b.presentFragment(new jua(null));
                break;
            case 11:
                zp3 zp3Var7 = this.b;
                if (!zp3Var7.e3.collapsed_in_dialogs) {
                    zp3Var7.getMessagesController().z5(zp3Var7.d3, true);
                    zp3Var7.finishFragment();
                    break;
                }
                break;
            case 12:
                zp3 zp3Var8 = this.b;
                if (zp3Var8.e3.collapsed_in_dialogs) {
                    zp3Var8.getMessagesController().z5(zp3Var8.d3, false);
                    zp3Var8.finishFragment();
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
                zp3 zp3Var9 = this.b;
                if (!zp3.I4) {
                    zp3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (ord.Q0(string) == null || ord.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (ord.Q0(string2) == null || !ord.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    nrd nrdVar = ord.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (nrdVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean equals = str.equals(nrdVar.k());
                        nrd Q0 = !equals ? ord.Q0(str2) : ord.Q0(str);
                        t7Var = zp3Var9.o0;
                        if (t7Var != null) {
                            int[] iArr = {(zp3Var9.o0.getIconView().getMeasuredWidth() / 2) + r3, (zp3Var9.o0.getIconView().getMeasuredHeight() / 2) + r3};
                            t7Var.getLocationInWindow(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            e38.e().k(e38.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), null, null, null, Boolean.TRUE);
                        }
                        x51 b0 = x51.b0(zp3Var9);
                        kn3 kn3Var = new kn3(zp3Var9, b);
                        i = ord.o;
                        if (i == 0) {
                            if (b0 != null) {
                                try {
                                    b0.J(R.raw.auto_night_off, i == 3 ? qo6.M0(2131753739, "AutoNightSystemModeOff") : qo6.M0(2131753744, "AutoNightModeOff"), qo6.M0(2131745051, "Settings"), 5000, false, kn3Var).j();
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                }
                            }
                            ord.o = 0;
                            ord.v1();
                            ord.x();
                            break;
                        }
                    }
                    str = string;
                    boolean equals2 = str.equals(nrdVar.k());
                    if (!equals2) {
                    }
                    t7Var = zp3Var9.o0;
                    if (t7Var != null) {
                    }
                    x51 b02 = x51.b0(zp3Var9);
                    kn3 kn3Var2 = new kn3(zp3Var9, b);
                    i = ord.o;
                    if (i == 0) {
                    }
                }
                break;
            case 16:
                this.b.presentFragment(new ContactsActivity(null));
                break;
            case 17:
                this.b.presentFragment(new gc1(null));
                break;
            case 18:
                this.b.presentFragment(new vo5(new Bundle()));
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
                zp3 zp3Var10 = this.b;
                ArrayList arrayList = zp3Var10.N2;
                zp3Var10.R2 = true;
                if (zp3Var10.H2 != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        arrayList2.add(zs7.a(((Long) arrayList.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    zp3Var10.H2.s(zp3Var10, arrayList2, zp3Var10.G1.getFieldText(), false, zp3Var10.O2, zp3Var10.P2, zp3Var10.Q2, null);
                    break;
                }
                break;
            case 23:
                zp3 zp3Var11 = this.b;
                ArrayList arrayList3 = zp3Var11.N2;
                zp3Var11.O2 = false;
                zp3Var11.R2 = false;
                if (zp3Var11.H2 != null && !arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    while (i2 < arrayList3.size()) {
                        arrayList4.add(zs7.a(((Long) arrayList3.get(i2)).longValue(), 0L));
                        i2++;
                    }
                    zp3Var11.H2.s(zp3Var11, arrayList4, zp3Var11.G1.getFieldText(), false, zp3Var11.O2, zp3Var11.P2, zp3Var11.Q2, null);
                    break;
                }
                break;
            case 24:
                zp3 zp3Var12 = this.b;
                zp3Var12.b0.r.requestFocus();
                an.J3(zp3Var12.b0.r);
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
                zp3 zp3Var13 = this.b;
                at7 messagesStorage = zp3Var13.getMessagesStorage();
                messagesStorage.a.b(new xq7(messagesStorage, (byte) 23));
                Toast.makeText(zp3Var13.getParentActivity(), qo6.M0(2131751574, null), 0).show();
                break;
            default:
                kq7 messagesController = this.b.getMessagesController();
                messagesController.z1.b();
                messagesController.A1.b();
                break;
        }
    }
}
