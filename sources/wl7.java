// default package

import android.app.Activity;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ wl7(dk4 dk4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, zl4 zl4Var) {
        this.e = dk4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = zl4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zl4 zl4Var;
        zl4 zl4Var2;
        String str;
        n6c n6cVar;
        switch (this.a) {
            case 0:
                wp7 wp7Var = (wp7) this.e;
                e eVar = (e) this.f;
                e31 e31Var = (e31) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (eVar == null) {
                    eVar = LaunchActivity.T();
                }
                if (eVar != null) {
                    if (e31Var != null) {
                        e31Var.b();
                    }
                    if (!zArr[0]) {
                        String I1 = wp7Var.I1(user.restriction_reason);
                        if (!TextUtils.isEmpty(I1)) {
                            wp7.m5(I1, eVar);
                            break;
                        } else if (!user.bot_has_main_app) {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                an.x1(eVar.getFragmentView());
                                int i = wp7Var.currentAccount;
                                long j = user.id;
                                z4f b = z4f.b(i, j, j, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity = LaunchActivity.N1;
                                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().l(b) == null) {
                                    nz0 nz0Var = new nz0(eVar.getContext(), eVar.getResourceProvider());
                                    nz0Var.B(false);
                                    nz0Var.F0 = true;
                                    nz0Var.p0 = eVar.getParentActivity();
                                    nz0Var.x(eVar, b);
                                    nz0Var.show();
                                    break;
                                }
                            } else {
                                eVar.presentFragment(qx1.ra(user.id));
                                break;
                            }
                        } else {
                            long j2 = user.id;
                            if (eVar instanceof qx1) {
                                j2 = ((qx1) eVar).a();
                            } else if (eVar instanceof ProfileActivity) {
                                j2 = ((ProfileActivity) eVar).a();
                            }
                            if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                            }
                            an.x1(eVar.getFragmentView());
                            z4f b2 = z4f.b(wp7Var.currentAccount, j2, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity2 = LaunchActivity.N1;
                            if (launchActivity2 == null || launchActivity2.P() == null || LaunchActivity.N1.P().l(b2) == null) {
                                nz0 nz0Var2 = new nz0(eVar.getContext(), eVar.getResourceProvider());
                                nz0Var2.B(true);
                                nz0Var2.F0 = false;
                                nz0Var2.p0 = eVar.getParentActivity();
                                nz0Var2.x(eVar, b2);
                                nz0Var2.show();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                dk4 dk4Var = (dk4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                zl4 zl4Var3 = (zl4) this.s;
                gk4 gk4Var = dk4Var.d;
                if (z3) {
                    gk4Var.n.remove(str3);
                } else {
                    gk4Var.h.remove(str3);
                }
                gk4 gk4Var2 = dk4Var.d;
                if (z4) {
                    int i2 = gk4Var2.s - 1;
                    gk4Var2.s = i2;
                    if (i2 < 1 && (zl4Var2 = (zl4) gk4Var2.f.poll()) != null) {
                        dk4Var.d.s++;
                        zl4Var2.c();
                    }
                } else {
                    int i3 = gk4Var2.r - 1;
                    gk4Var2.r = i3;
                    if (i3 < 1 && (zl4Var = (zl4) gk4Var2.e.poll()) != null) {
                        dk4Var.d.r++;
                        zl4Var.c();
                    }
                }
                vy5 vy5Var = dk4Var.d.I;
                if (vy5Var != null) {
                    Utilities.d.b(new ru0(vy5Var, vy5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, zl4Var3.t));
                    break;
                }
                break;
            case 2:
                y08 y08Var = (y08) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                cn7 cn7Var = (cn7) this.f;
                String str4 = (String) this.c;
                hh7 hh7Var = (hh7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                nj6 nj6Var = (nj6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    cn7Var.run();
                    f31.p(str4);
                    break;
                } else if (!y08Var.c(hh7Var, characterStyle)) {
                    y08Var.f(nj6Var, hh7Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                rg8 rg8Var = (rg8) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                kf8 kf8Var = (kf8) this.h;
                boolean z7 = this.b;
                w6c w6cVar = (w6c) this.n;
                w6c w6cVar2 = (w6c) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                hf8 hf8Var = (hf8) this.s;
                String str5 = null;
                if (tL_error == null) {
                    if (!z7) {
                        if (z8) {
                            rg8Var.S1(w6cVar2);
                        }
                        rg8Var.S1(w6cVar);
                    } else if (w6cVar != null) {
                        rg8Var.S1(w6cVar);
                    } else {
                        rg8Var.S1(w6cVar2);
                    }
                    if (rg8Var.b == 8) {
                        qg8 qg8Var = (qg8) rg8Var.u1.remove(w6cVar2);
                        if (qg8Var != null) {
                            rg8Var.g0.removeView(qg8Var);
                            View childAt = rg8Var.g0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof qg8) {
                                ((qg8) childAt).setNeedDivider(false);
                            }
                        }
                        rg8Var.c2();
                    } else {
                        if (w6cVar == null || arrayList2 == null || arrayList2.size() <= 1) {
                            str = null;
                        } else {
                            int size = arrayList2.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size) {
                                    str = null;
                                } else {
                                    w6c w6cVar3 = (w6c) arrayList2.get(i4);
                                    TLRPC.TL_secureValue t1 = rg8Var.t1(w6cVar3, false);
                                    if (t1 != null) {
                                        n6c n6cVar2 = t1.data;
                                        str = n6cVar2 != null ? rg8.i1(n6cVar2.data, rg8Var.j1(n6cVar2.secret, n6cVar2.data_hash), t1.data.data_hash) : null;
                                        w6cVar = w6cVar3;
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            if (w6cVar == null) {
                                w6cVar = (w6c) arrayList2.get(0);
                            }
                        }
                        if (z8) {
                            rg8Var.W1(w6cVar2, null, null, w6cVar, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            w6c w6cVar4 = w6cVar;
                            TLRPC.TL_secureValue t12 = rg8Var.t1(w6cVar2, false);
                            if (t12 != null && (n6cVar = t12.data) != null) {
                                str5 = rg8.i1(n6cVar.data, rg8Var.j1(n6cVar.secret, n6cVar.data_hash), t12.data.data_hash);
                            }
                            rg8Var.W1(w6cVar2, null, str5, w6cVar4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (hf8Var != null) {
                        hf8Var.run();
                        break;
                    }
                } else {
                    if (kf8Var != null) {
                        String str7 = tL_error.text;
                        kf8Var.b.I1();
                    }
                    rg8Var.X1(oo6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wl7(wp7 wp7Var, e eVar, e31 e31Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = wp7Var;
        this.f = eVar;
        this.h = e31Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public /* synthetic */ wl7(y08 y08Var, boolean z, boolean z2, cn7 cn7Var, Activity activity, String str, hh7 hh7Var, CharacterStyle characterStyle, nj6 nj6Var, ArrayList arrayList) {
        this.e = y08Var;
        this.b = z;
        this.d = z2;
        this.f = cn7Var;
        this.c = str;
        this.h = hh7Var;
        this.n = characterStyle;
        this.r = nj6Var;
        this.s = arrayList;
    }

    public /* synthetic */ wl7(rg8 rg8Var, TLRPC.TL_error tL_error, kf8 kf8Var, boolean z, w6c w6cVar, w6c w6cVar2, boolean z2, ArrayList arrayList, hf8 hf8Var) {
        this.e = rg8Var;
        this.f = tL_error;
        this.h = kf8Var;
        this.b = z;
        this.n = w6cVar;
        this.r = w6cVar2;
        this.d = z2;
        this.c = arrayList;
        this.s = hf8Var;
    }
}
