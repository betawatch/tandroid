// default package

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseIntArray;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class xp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xp7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a3 A[LOOP:1: B:93:0x019d->B:95:0x01a3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b9  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        dve Q0;
        String[] strArr;
        SparseIntArray T0;
        int[] iArr;
        int i2;
        cve i3;
        v68 v68Var;
        boolean z;
        Drawable drawable;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 1:
                ((NotificationsSettingsActivity) obj).I0();
                break;
            case 2:
                jq7.f(((c50) obj).a).k(45, new Object[0]);
                break;
            case 3:
                ((b82) obj).U();
                break;
            case 4:
                ((OldVideoPlayerRewinder) obj).lambda$incrementRewindCount$0();
                break;
            case 5:
                ((zw7) obj).run();
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = ((bx7) obj).m1;
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
                break;
            case 7:
                hx7 hx7Var = (hx7) obj;
                hx7Var.b.j3.O(true);
                hx7Var.g0(true);
                break;
            case 8:
                ((ly7) obj).c();
                break;
            case 9:
                i88 i88Var = ((z08) obj).b.a;
                if (i88Var != null) {
                    i88Var.O();
                    break;
                }
                break;
            case 10:
                a18 a18Var = ((z08) obj).b;
                if (a18Var.d == null) {
                    a18Var.L = null;
                    break;
                } else {
                    int currentColor = a18Var.f.getCurrentColor();
                    a18Var.l(a18Var.b, false, false);
                    xy d = a18Var.d(a18Var.b, currentColor, new RectF(a18Var.h));
                    a18Var.b();
                    wba wbaVar = a18Var.d;
                    RectF rectF = new RectF();
                    a18Var.h = rectF;
                    wbaVar.a(rectF);
                    a18Var.p(a18Var.e(wbaVar, currentColor, new RectF(a18Var.h)), false);
                    a18Var.p(d, false);
                    a18Var.e(wbaVar, currentColor, null);
                    a18Var.d = null;
                    a18Var.J = 0.0f;
                    a18Var.L = null;
                    break;
                }
            case 11:
                ((PasscodeActivity) ((xg6) obj).n).D0();
                break;
            case 12:
                try {
                    ((j28) obj).d.Q.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 13:
                ((PasskeysActivity) obj).g0();
                break;
            case 14:
                ((i48) ((kn5) obj).b).finishFragment();
                break;
            case 15:
                sk.u0(((z38) obj).e.getParentActivity(), md6.M0(2131743171, null), true);
                break;
            case 16:
                double currentTimeMillis = System.currentTimeMillis();
                e48 e48Var = ((d48) obj).b;
                double d2 = currentTimeMillis - e48Var.K;
                e48Var.K = currentTimeMillis;
                int i5 = (int) (e48Var.I - d2);
                e48Var.I = i5;
                if (i5 <= 1000) {
                    e48Var.r.setVisibility(0);
                    e48Var.n.setVisibility(8);
                    e48Var.q();
                    break;
                }
                break;
            case 17:
                d48 d48Var = (d48) obj;
                e48 e48Var2 = d48Var.b;
                int i6 = e48Var2.H;
                f48 f48Var = e48Var2.s;
                k27 k27Var = e48Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = e48Var2.Q;
                    if (i10 == 4 || i10 == 3) {
                        k27Var.setText(md6.a0("CallText", null, 2131752544, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        k27Var.setText(md6.a0("SmsText", null, 2131744787, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (f48Var != null) {
                        f48Var.c = 1.0f - (e48Var2.H / e48Var2.T);
                        f48Var.invalidate();
                        break;
                    }
                } else {
                    if (f48Var != null) {
                        f48Var.c = 1.0f;
                        f48Var.invalidate();
                    }
                    e48Var2.r();
                    int i11 = e48Var2.P;
                    if (i11 == 3) {
                        pm.C3(false);
                        jq7.e().n(e48Var2, jq7.q4);
                        e48Var2.M = false;
                        e48Var2.q();
                        e48Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = e48Var2.Q;
                        if (i12 == 4) {
                            k27Var.setText(md6.M0(2131752540, null));
                        } else if (i12 == 2) {
                            k27Var.setText(md6.M0(2131745100, null));
                        } else if (i12 == 3) {
                            pm.D3(false);
                            jq7.e().n(e48Var2, jq7.p4);
                            e48Var2.M = false;
                            e48Var2.q();
                            e48Var2.s();
                            break;
                        }
                        e48Var2.o();
                        y0e y0eVar = new y0e();
                        y0eVar.phone_number = e48Var2.a;
                        y0eVar.phone_code_hash = e48Var2.b;
                        i = ((e) e48Var2.U).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(y0eVar, new df5(d48Var, (byte) 15), 2);
                        break;
                    }
                }
                break;
            case 18:
                i4h.u(((s58) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 19:
                m mVar = ((q58) obj).a;
                mVar.p0();
                mVar.V0(true, false);
                mVar.R0(false);
                break;
            case 20:
                i4h.u(((s58) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 21:
                d78 d78Var = (d78) obj;
                d78Var.W = !d78Var.W;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (eve.Q0(string) == null || eve.Q0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (eve.Q0(string2) == null || !eve.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                dve dveVar = eve.I;
                if (string.equals(string2)) {
                    if (dveVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        Q0 = !d78Var.W ? eve.Q0(str2) : eve.Q0(str);
                        d78Var.w.clear();
                        strArr = new String[1];
                        String str3 = Q0.d;
                        T0 = str3 == null ? eve.T0(null, str3, strArr) : eve.T0(new File(Q0.b), null, strArr);
                        iArr = eve.Zl;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                d78Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < T0.size(); i2++) {
                            d78Var.w.put(T0.keyAt(i2), T0.valueAt(i2));
                        }
                        i3 = Q0.i(false);
                        if (i3 != null) {
                            i3.d(T0, d78Var.w);
                        }
                        v68Var = d78Var.h;
                        if (v68Var != null && v68Var.w != null) {
                            ll2 G = eve.G(Q0, d78Var.w, strArr[0], 0, true);
                            r68 r68Var = d78Var.h.w;
                            drawable = (BitmapDrawable) G.c;
                            if (drawable == null) {
                                drawable = (Drawable) G.b;
                            }
                            r68Var.setOverrideBackground(drawable);
                        }
                        z = d78Var.W;
                        if (d78Var.e0 != z) {
                            d78Var.e0 = z;
                            n39 n39Var = d78Var.X;
                            n39Var.L(z ? n39Var.e[0] : 0);
                            n39 n39Var2 = d78Var.X;
                            if (n39Var2 != null) {
                                n39Var2.start();
                            }
                        }
                        d78Var.R0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!d78Var.W) {
                }
                d78Var.w.clear();
                strArr = new String[1];
                String str32 = Q0.d;
                if (str32 == null) {
                }
                iArr = eve.Zl;
                if (iArr != null) {
                }
                while (i2 < T0.size()) {
                }
                i3 = Q0.i(false);
                if (i3 != null) {
                }
                v68Var = d78Var.h;
                if (v68Var != null) {
                    ll2 G2 = eve.G(Q0, d78Var.w, strArr[0], 0, true);
                    r68 r68Var2 = d78Var.h.w;
                    drawable = (BitmapDrawable) G2.c;
                    if (drawable == null) {
                    }
                    r68Var2.setOverrideBackground(drawable);
                }
                z = d78Var.W;
                if (d78Var.e0 != z) {
                }
                d78Var.R0();
                break;
            case 22:
                t68 t68Var = (t68) obj;
                v68 v68Var2 = t68Var.c;
                c78 c78Var = v68Var2.I;
                d78 d78Var2 = v68Var2.t0;
                if (c78Var != null && v68Var2.P.size() > 1) {
                    c78Var.a(1, true);
                    cwc cwcVar = (cwc) v68Var2.Q.get(1);
                    v68Var2.O = cwcVar;
                    pd9 pd9Var = v68Var2.N;
                    if (cwcVar == null) {
                        if (pd9Var != null) {
                            pd9Var.i();
                            v68Var2.N = null;
                        }
                    } else if (pd9Var == null || !pd9Var.b.contains(Long.valueOf(cwcVar.id))) {
                        i4 = ((e) d78Var2).currentAccount;
                        pd9 pd9Var2 = new pd9(i4, v68Var2.O.id, new w57(t68Var, (byte) 13));
                        pd9Var2.y = true;
                        v68Var2.N = pd9Var2;
                        pd9Var2.r(false);
                    }
                    v68Var2.e();
                    (d78Var2.M.getCurrentPosition() == 1 ? d78Var2.n : d78Var2.h).d();
                    break;
                }
                break;
            case 23:
                ((f88) obj).a.E0();
                break;
            case 24:
                f98 f98Var = ((m88) obj).y;
                b98 b98Var = f98Var.u1;
                if (b98Var != null) {
                    if (!f98Var.x1 && !f98Var.y1 && !f98Var.z1) {
                        v9b v9bVar = ((n9b) b98Var).d;
                        if (!v9bVar.r0.getCurrentPeerView().T0(true) && !v9bVar.r0.E(true)) {
                            v9bVar.o(true);
                            break;
                        }
                    } else if (f98Var.s1.e) {
                        ((u9b) f98Var.q2.c).loopBack();
                        break;
                    } else {
                        f98Var.A0 = 0L;
                        break;
                    }
                }
                break;
            case 25:
                ((n98) obj).m1.start();
                break;
            case 26:
                ((qa8) obj).a.invalidate();
                break;
            case 27:
                jg4 jg4Var = ((kb8) obj).c.p0;
                if (jg4Var != null) {
                    jg4Var.b(false, true, false);
                    break;
                }
                break;
            case 28:
                mb8 mb8Var = (mb8) obj;
                mb8Var.r = false;
                mb8Var.invalidate();
                break;
            default:
                wb8 wb8Var = (wb8) ((tn0) obj).c;
                wb8Var.m0(wb8Var.T.getSearchField());
                break;
        }
    }
}
