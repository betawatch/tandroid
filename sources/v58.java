// default package

import android.content.SharedPreferences;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;
import org.telegram.ui.v;
import org.telegram.ui.z;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v58(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0352 A[LOOP:2: B:211:0x034c->B:213:0x0352, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x031a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        vtb O0;
        String[] strArr;
        SparseIntArray R0;
        int[] iArr;
        int i2;
        utb i3;
        a98 a98Var;
        boolean z;
        Drawable drawable;
        int i4;
        os1 os1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                w58 w58Var = (w58) obj;
                x58 x58Var = w58Var.a;
                int i5 = x58Var.E;
                y58 y58Var = x58Var.s;
                xb xbVar = x58Var.n;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    int i9 = x58Var.N;
                    if (i9 == 4 || i9 == 3) {
                        xbVar.setText(qf6.a0("CallText", null, 2131752574, Integer.valueOf(i7), Integer.valueOf(i8)));
                    } else if (i9 == 2) {
                        xbVar.setText(qf6.a0("SmsText", null, 2131745008, Integer.valueOf(i7), Integer.valueOf(i8)));
                    }
                    if (y58Var != null) {
                        y58Var.c = 1.0f - (x58Var.E / x58Var.Q);
                        y58Var.invalidate();
                        break;
                    }
                } else {
                    if (y58Var != null) {
                        y58Var.c = 1.0f;
                        y58Var.invalidate();
                    }
                    x58Var.r();
                    int i10 = x58Var.M;
                    if (i10 == 3) {
                        pl.z3(false);
                        es7.e().n(x58Var, es7.k4);
                        x58Var.J = false;
                        x58Var.q();
                        x58Var.s();
                        break;
                    } else if (i10 == 2 || i10 == 4) {
                        int i11 = x58Var.N;
                        if (i11 == 4) {
                            xbVar.setText(qf6.M0(2131752570, null));
                        } else if (i11 == 2) {
                            xbVar.setText(qf6.M0(2131745290, null));
                        } else if (i11 == 3) {
                            pl.A3(false);
                            es7.e().n(x58Var, es7.j4);
                            x58Var.J = false;
                            x58Var.q();
                            x58Var.s();
                            break;
                        }
                        x58Var.o();
                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                        tL_auth_resendCode.phone_number = x58Var.a;
                        tL_auth_resendCode.phone_code_hash = x58Var.b;
                        i = ((e) x58Var.R).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new h55(w58Var, (byte) 17), 2);
                        break;
                    }
                }
                break;
            case 1:
                l11.u(((n78) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 2:
                p pVar = (p) ((ap3) obj).b;
                pVar.i0();
                pVar.N0(true, false);
                pVar.J0(false);
                break;
            case 3:
                l11.u(((n78) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 4:
                h98 h98Var = (h98) obj;
                h98Var.T = !h98Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (wtb.O0(string) == null || wtb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (wtb.O0(string2) == null || !wtb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                vtb vtbVar = wtb.I;
                if (string.equals(string2)) {
                    if (vtbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        O0 = !h98Var.T ? wtb.O0(str2) : wtb.O0(str);
                        h98Var.w.clear();
                        strArr = new String[1];
                        String str3 = O0.d;
                        R0 = str3 == null ? wtb.R0(null, str3, strArr) : wtb.R0(new File(O0.b), null, strArr);
                        iArr = wtb.hm;
                        if (iArr != null) {
                            for (int i12 = 0; i12 < iArr.length; i12++) {
                                h98Var.w.put(i12, iArr[i12]);
                            }
                        }
                        for (i2 = 0; i2 < R0.size(); i2++) {
                            h98Var.w.put(R0.keyAt(i2), R0.valueAt(i2));
                        }
                        i3 = O0.i(false);
                        if (i3 != null) {
                            i3.d(R0, h98Var.w);
                        }
                        a98Var = h98Var.h;
                        if (a98Var != null && a98Var.w != null) {
                            sn2 I = wtb.I(O0, h98Var.w, strArr[0], 0, true);
                            v88 v88Var = h98Var.h.w;
                            drawable = (BitmapDrawable) I.c;
                            if (drawable == null) {
                                drawable = (Drawable) I.b;
                            }
                            v88Var.setOverrideBackground(drawable);
                        }
                        z = h98Var.T;
                        if (h98Var.b0 != z) {
                            h98Var.b0 = z;
                            l79 l79Var = h98Var.U;
                            l79Var.L(z ? l79Var.e[0] : 0);
                            l79 l79Var2 = h98Var.U;
                            if (l79Var2 != null) {
                                l79Var2.start();
                            }
                        }
                        h98Var.J0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!h98Var.T) {
                }
                h98Var.w.clear();
                strArr = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = wtb.hm;
                if (iArr != null) {
                }
                while (i2 < R0.size()) {
                }
                i3 = O0.i(false);
                if (i3 != null) {
                }
                a98Var = h98Var.h;
                if (a98Var != null) {
                    sn2 I2 = wtb.I(O0, h98Var.w, strArr[0], 0, true);
                    v88 v88Var2 = h98Var.h.w;
                    drawable = (BitmapDrawable) I2.c;
                    if (drawable == null) {
                    }
                    v88Var2.setOverrideBackground(drawable);
                }
                z = h98Var.T;
                if (h98Var.b0 != z) {
                }
                h98Var.J0();
                break;
            case 5:
                y88 y88Var = (y88) obj;
                a98 a98Var2 = y88Var.c;
                g98 g98Var = a98Var2.F;
                h98 h98Var2 = a98Var2.q0;
                if (g98Var != null && a98Var2.M.size() > 1) {
                    g98Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) a98Var2.N.get(1);
                    a98Var2.L = starGift;
                    pi9 pi9Var = a98Var2.K;
                    if (starGift == null) {
                        if (pi9Var != null) {
                            pi9Var.i();
                            a98Var2.K = null;
                        }
                    } else if (pi9Var == null || !pi9Var.b.contains(Long.valueOf(starGift.id))) {
                        i4 = ((e) h98Var2).currentAccount;
                        pi9 pi9Var2 = new pi9(i4, a98Var2.L.id, new lm7(y88Var, (byte) 12));
                        pi9Var2.x = true;
                        a98Var2.K = pi9Var2;
                        pi9Var2.o(false);
                    }
                    a98Var2.e();
                    (h98Var2.J.getCurrentPosition() == 1 ? h98Var2.n : h98Var2.h).d();
                    break;
                }
                break;
            case 6:
                ((qa8) obj).a.M0();
                break;
            case 7:
                ob8 ob8Var = ((ta8) obj).y;
                jb8 jb8Var = ob8Var.K1;
                if (jb8Var != null) {
                    if (!ob8Var.N1 && !ob8Var.O1 && !ob8Var.P1) {
                        hib hibVar = ((yhb) jb8Var).d;
                        if (!hibVar.o0.getCurrentPeerView().b1(true) && !hibVar.o0.E(true)) {
                            hibVar.o(true);
                            break;
                        }
                    } else if (ob8Var.I1.e) {
                        ((gib) ob8Var.G2.c).loopBack();
                        break;
                    } else {
                        ob8Var.Q0 = 0L;
                        break;
                    }
                }
                break;
            case 8:
                ((wb8) obj).j1.start();
                break;
            case 9:
                ((dd8) obj).a.invalidate();
                break;
            case 10:
                mi4 mi4Var = ((yd8) obj).c.m0;
                if (mi4Var != null) {
                    mi4Var.b(false, true, false);
                    break;
                }
                break;
            case 11:
                ae8 ae8Var = (ae8) obj;
                ae8Var.r = false;
                ae8Var.invalidate();
                break;
            case 12:
                ke8 ke8Var = (ke8) ((an0) obj).c;
                ke8Var.g0(ke8Var.Q.getSearchField());
                break;
            case 13:
                ((fe8) obj).t0.M.f();
                break;
            case 14:
                ((di8) obj).invalidate();
                break;
            case 15:
                uz0 uz0Var = (uz0) obj;
                PhotoViewer photoViewer = (PhotoViewer) uz0Var.d;
                long j = uz0Var.a;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.C1(j);
                if (photoViewer.d2 == 1) {
                    long j2 = uz0Var.a;
                    photoViewer.d8 = j2;
                    if (photoViewer.c8 != j2) {
                        photoViewer.c8 = -1L;
                    }
                }
                uz0Var.c = null;
                break;
            case 16:
                PhotoViewer photoViewer2 = (PhotoViewer) ((qh3) obj).b;
                ImageView imageView = photoViewer2.E3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.E3.getParent()).removeView(photoViewer2.E3);
                    if (photoViewer2.D3 != null) {
                        ImageView imageView2 = photoViewer2.E3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        pl.y2(photoViewer2.D3);
                        photoViewer2.D3 = null;
                    }
                    photoViewer2.E3 = null;
                    break;
                }
                break;
            case 17:
                cw1 cw1Var = ((wg8) obj).S2.k4;
                if (cw1Var != null && (os1Var = cw1Var.a0) != null) {
                    os1Var.n1();
                    break;
                }
                break;
            case 18:
                PhotoViewer photoViewer3 = (PhotoViewer) ((v5) ((kb8) obj).b).c;
                photoViewer3.H2 = false;
                mlc mlcVar = photoViewer3.G2;
                if (mlcVar != null) {
                    mlcVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 19:
                PhotoViewer photoViewer4 = ((vf8) obj).a;
                photoViewer4.H2 = false;
                mlc mlcVar2 = photoViewer4.G2;
                if (mlcVar2 != null) {
                    mlcVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            case 20:
                PhotoViewer photoViewer5 = ((v) ((kb8) obj).b).r;
                photoViewer5.r7.e();
                Runnable runnable = photoViewer5.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.o4 = null;
                }
                photoViewer5.H1(true);
                break;
            case 21:
                PhotoViewer photoViewer6 = ((zg8) obj).b;
                Runnable runnable2 = photoViewer6.o4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.o4 = null;
                    break;
                }
                break;
            case 22:
                ((yh8) obj).y.e(true);
                break;
            case 23:
                ((ci8) obj).d = true;
                break;
            case 24:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int D = op8.D(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                int i13 = D + (!photoViewer7.s ? pl.m : 0);
                if (i13 != layoutParams.topMargin) {
                    layoutParams.topMargin = i13;
                    photoViewer7.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int D2 = op8.D(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                int i14 = D2 + (photoViewer8.s ? 0 : pl.m);
                if (layoutParams2.topMargin != i14) {
                    layoutParams2.topMargin = i14;
                    photoViewer8.P0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 25:
                ((oi8) obj).h = null;
                break;
            case 26:
                oi8 oi8Var = (oi8) ((up4) obj).c;
                oi8Var.d.p0(oi8Var.e, false);
                break;
            case 27:
                qh8 qh8Var = (qh8) obj;
                if (qh8Var.y) {
                    qh8Var.h("pollPosition();");
                }
                if (qh8Var.H) {
                    pl.f3(qh8Var.M, 500L);
                    break;
                }
                break;
            case 28:
                fe3 fe3Var = (fe3) obj;
                ArrayList arrayList = (ArrayList) fe3Var.c;
                for (int i15 = 0; i15 < arrayList.size(); i15++) {
                    sj8 sj8Var = (sj8) arrayList.get(i15);
                    ro4 ro4Var = sj8Var.e;
                    if (ro4Var != null && sj8Var.c == 1 && ro4Var.h && !ro4Var.N) {
                        if ((!ro4Var.d && ro4Var.b.B() && Settings.canDrawOverlays(ro4Var.c)) != ro4Var.g) {
                            ro4Var.m();
                            ro4Var.a();
                        }
                    }
                }
                fe3Var.d();
                break;
            default:
                ((oj8) obj).e0();
                break;
        }
    }
}
