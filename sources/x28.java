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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x28(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019d A[LOOP:1: B:93:0x0197->B:95:0x019d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        k8c Q0;
        String[] strArr;
        SparseIntArray T0;
        int[] iArr;
        int i2;
        j8c i3;
        wk8 wk8Var;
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
                    tk4.g(e, true);
                    return;
                }
            case 1:
                ((NotificationsSettingsActivity) obj).I0();
                break;
            case 2:
                j38.f(((w58) obj).a).k(45, new Object[0]);
                break;
            case 3:
                ((ic2) obj).V();
                break;
            case 4:
                ((OldVideoPlayerRewinder) obj).lambda$incrementRewindCount$0();
                break;
            case 5:
                ((ca8) obj).run();
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = ((fa8) obj).m1;
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                break;
            case 7:
                la8 la8Var = (la8) obj;
                la8Var.a.j3.O(true);
                la8Var.h0(true);
                break;
            case 8:
                ((pb8) obj).c();
                break;
            case 9:
                dw8 dw8Var = ((ge8) obj).b.a;
                if (dw8Var != null) {
                    dw8Var.k2();
                    break;
                }
                break;
            case 10:
                he8 he8Var = ((ge8) obj).b;
                if (he8Var.d == null) {
                    he8Var.L = null;
                    break;
                } else {
                    int currentColor = he8Var.f.getCurrentColor();
                    he8Var.l(he8Var.b, false, false);
                    tz d = he8Var.d(he8Var.b, currentColor, new RectF(he8Var.h));
                    he8Var.b();
                    sva svaVar = he8Var.d;
                    RectF rectF = new RectF();
                    he8Var.h = rectF;
                    svaVar.a(rectF);
                    he8Var.p(he8Var.e(svaVar, currentColor, new RectF(he8Var.h)), false);
                    he8Var.p(d, false);
                    he8Var.e(svaVar, currentColor, null);
                    he8Var.d = null;
                    he8Var.J = 0.0f;
                    he8Var.L = null;
                    break;
                }
            case 11:
                ((PasscodeActivity) ((ms6) obj).n).D0();
                break;
            case 12:
                try {
                    ((tf8) obj).d.Q.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 13:
                ((PasskeysActivity) obj).h0();
                break;
            case 14:
                ((hh8) obj).a.finishFragment();
                break;
            case 15:
                el.u0(((mh8) obj).e.getParentActivity(), xo6.M0(2131743266, null), true);
                break;
            case 16:
                double currentTimeMillis = System.currentTimeMillis();
                sh8 sh8Var = (sh8) ((z34) obj).b;
                double d2 = currentTimeMillis - sh8Var.K;
                sh8Var.K = currentTimeMillis;
                int i5 = (int) (sh8Var.I - d2);
                sh8Var.I = i5;
                if (i5 <= 1000) {
                    sh8Var.r.setVisibility(0);
                    sh8Var.n.setVisibility(8);
                    sh8Var.q();
                    break;
                }
                break;
            case 17:
                rh8 rh8Var = (rh8) obj;
                sh8 sh8Var2 = rh8Var.a;
                int i6 = sh8Var2.H;
                th8 th8Var = sh8Var2.s;
                ac acVar = sh8Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = sh8Var2.Q;
                    if (i10 == 4 || i10 == 3) {
                        acVar.setText(xo6.a0("CallText", null, 2131752544, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        acVar.setText(xo6.a0("SmsText", null, 2131744819, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (th8Var != null) {
                        th8Var.c = 1.0f - (sh8Var2.H / sh8Var2.T);
                        th8Var.invalidate();
                        break;
                    }
                } else {
                    if (th8Var != null) {
                        th8Var.c = 1.0f;
                        th8Var.invalidate();
                    }
                    sh8Var2.r();
                    int i11 = sh8Var2.P;
                    if (i11 == 3) {
                        cn.B3(false);
                        j38.e().n(sh8Var2, j38.q4);
                        sh8Var2.M = false;
                        sh8Var2.q();
                        sh8Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = sh8Var2.Q;
                        if (i12 == 4) {
                            acVar.setText(xo6.M0(2131752540, null));
                        } else if (i12 == 2) {
                            acVar.setText(xo6.M0(2131745130, null));
                        } else if (i12 == 3) {
                            cn.C3(false);
                            j38.e().n(sh8Var2, j38.p4);
                            sh8Var2.M = false;
                            sh8Var2.q();
                            sh8Var2.s();
                            break;
                        }
                        sh8Var2.o();
                        TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                        tLMethod_auth_resendCode.phone_number = sh8Var2.a;
                        tLMethod_auth_resendCode.phone_code_hash = sh8Var2.b;
                        i = ((e) sh8Var2.U).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_resendCode, new uk5(rh8Var, (byte) 16), 2);
                        break;
                    }
                }
                break;
            case 18:
                m31.u(((kj8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 19:
                p pVar = (p) ((lo4) obj).b;
                pVar.p0();
                pVar.V0(true, false);
                pVar.R0(false);
                break;
            case 20:
                m31.u(((kj8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 21:
                dl8 dl8Var = (dl8) obj;
                dl8Var.W = !dl8Var.W;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (l8c.Q0(string) == null || l8c.Q0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (l8c.Q0(string2) == null || !l8c.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                k8c k8cVar = l8c.I;
                if (string.equals(string2)) {
                    if (k8cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        Q0 = !dl8Var.W ? l8c.Q0(str2) : l8c.Q0(str);
                        dl8Var.w.clear();
                        strArr = new String[1];
                        String str3 = Q0.d;
                        T0 = str3 == null ? l8c.T0(null, str3, strArr) : l8c.T0(new File(Q0.b), null, strArr);
                        iArr = l8c.Zl;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                dl8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < T0.size(); i2++) {
                            dl8Var.w.put(T0.keyAt(i2), T0.valueAt(i2));
                        }
                        i3 = Q0.i(false);
                        if (i3 != null) {
                            i3.d(T0, dl8Var.w);
                        }
                        wk8Var = dl8Var.h;
                        if (wk8Var != null && wk8Var.w != null) {
                            rq2 G = l8c.G(Q0, dl8Var.w, strArr[0], 0, true);
                            rk8 rk8Var = dl8Var.h.w;
                            drawable = (BitmapDrawable) G.c;
                            if (drawable == null) {
                                drawable = (Drawable) G.b;
                            }
                            rk8Var.setOverrideBackground(drawable);
                        }
                        z = dl8Var.W;
                        if (dl8Var.e0 != z) {
                            dl8Var.e0 = z;
                            vj9 vj9Var = dl8Var.X;
                            vj9Var.L(z ? vj9Var.e[0] : 0);
                            vj9 vj9Var2 = dl8Var.X;
                            if (vj9Var2 != null) {
                                vj9Var2.start();
                            }
                        }
                        dl8Var.R0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!dl8Var.W) {
                }
                dl8Var.w.clear();
                strArr = new String[1];
                String str32 = Q0.d;
                if (str32 == null) {
                }
                iArr = l8c.Zl;
                if (iArr != null) {
                }
                while (i2 < T0.size()) {
                }
                i3 = Q0.i(false);
                if (i3 != null) {
                }
                wk8Var = dl8Var.h;
                if (wk8Var != null) {
                    rq2 G2 = l8c.G(Q0, dl8Var.w, strArr[0], 0, true);
                    rk8 rk8Var2 = dl8Var.h.w;
                    drawable = (BitmapDrawable) G2.c;
                    if (drawable == null) {
                    }
                    rk8Var2.setOverrideBackground(drawable);
                }
                z = dl8Var.W;
                if (dl8Var.e0 != z) {
                }
                dl8Var.R0();
                break;
            case 22:
                uk8 uk8Var = (uk8) obj;
                wk8 wk8Var2 = uk8Var.c;
                cl8 cl8Var = wk8Var2.I;
                dl8 dl8Var2 = wk8Var2.t0;
                if (cl8Var != null && wk8Var2.P.size() > 1) {
                    cl8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) wk8Var2.Q.get(1);
                    wk8Var2.O = starGift;
                    pu9 pu9Var = wk8Var2.N;
                    if (starGift == null) {
                        if (pu9Var != null) {
                            pu9Var.i();
                            wk8Var2.N = null;
                        }
                    } else if (pu9Var == null || !pu9Var.k(starGift.id)) {
                        i4 = ((e) dl8Var2).currentAccount;
                        pu9 pu9Var2 = new pu9(i4, wk8Var2.O.id, new sj7(uk8Var, (byte) 12));
                        pu9Var2.x = true;
                        wk8Var2.N = pu9Var2;
                        pu9Var2.q(false);
                    }
                    wk8Var2.e();
                    (dl8Var2.M.getCurrentPosition() == 1 ? dl8Var2.n : dl8Var2.h).d();
                    break;
                }
                break;
            case 23:
                ((nm8) obj).a.E0();
                break;
            case 24:
                jn8 jn8Var = ((qm8) obj).y;
                fn8 fn8Var = jn8Var.u1;
                if (fn8Var != null) {
                    if (!jn8Var.x1 && !jn8Var.y1 && !jn8Var.z1) {
                        lwb lwbVar = ((cwb) fn8Var).d;
                        if (!lwbVar.r0.getCurrentPeerView().T0(true) && !lwbVar.r0.E(true)) {
                            lwbVar.o(true);
                            break;
                        }
                    } else if (jn8Var.s1.e) {
                        ((kwb) jn8Var.q2.c).loopBack();
                        break;
                    } else {
                        jn8Var.A0 = 0L;
                        break;
                    }
                }
                break;
            case 25:
                ((rn8) obj).m1.start();
                break;
            case 26:
                ((yo8) obj).a.invalidate();
                break;
            case 27:
                ko4 ko4Var = ((sp8) obj).c.p0;
                if (ko4Var != null) {
                    ko4Var.b(false, true, false);
                    break;
                }
                break;
            case 28:
                up8 up8Var = (up8) obj;
                up8Var.r = false;
                up8Var.invalidate();
                break;
            default:
                gq8 gq8Var = (gq8) ((cp0) obj).c;
                gq8Var.n0(gq8Var.T.getSearchField());
                break;
        }
    }
}
