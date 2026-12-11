// default package

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;
import org.telegram.ui.v;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w48(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0269 A[LOOP:1: B:148:0x0263->B:150:0x0269, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0231  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        iwb P0;
        String[] strArr;
        SparseIntArray S0;
        int[] iArr;
        int i2;
        hwb i3;
        lb8 lb8Var;
        boolean z;
        Drawable drawable;
        int i4;
        ws1 ws1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                x48 x48Var = ((v48) obj).b;
                if (x48Var.d == null) {
                    x48Var.L = null;
                    break;
                } else {
                    int currentColor = x48Var.f.getCurrentColor();
                    x48Var.l(x48Var.b, false, false);
                    ny d = x48Var.d(x48Var.b, currentColor, new RectF(x48Var.h));
                    x48Var.b();
                    oka okaVar = x48Var.d;
                    RectF rectF = new RectF();
                    x48Var.h = rectF;
                    okaVar.a(rectF);
                    x48Var.p(x48Var.e(okaVar, currentColor, new RectF(x48Var.h)), false);
                    x48Var.p(d, false);
                    x48Var.e(okaVar, currentColor, null);
                    x48Var.d = null;
                    x48Var.J = 0.0f;
                    x48Var.L = null;
                    break;
                }
            case 1:
                ((PasscodeActivity) ((xk6) obj).n).w0();
                break;
            case 2:
                try {
                    ((j68) obj).d.N.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 3:
                ((PasskeysActivity) obj).b0();
                break;
            case 4:
                ((x78) obj).a.finishFragment();
                break;
            case 5:
                ck.u0(((c88) obj).e.getParentActivity(), jh6.M0(2131743394, null), true);
                break;
            case 6:
                double currentTimeMillis = System.currentTimeMillis();
                i88 i88Var = (i88) ((gz3) obj).b;
                double d2 = currentTimeMillis - i88Var.H;
                i88Var.H = currentTimeMillis;
                int i5 = (int) (i88Var.F - d2);
                i88Var.F = i5;
                if (i5 <= 1000) {
                    i88Var.r.setVisibility(0);
                    i88Var.n.setVisibility(8);
                    i88Var.q();
                    break;
                }
                break;
            case 7:
                h88 h88Var = (h88) obj;
                i88 i88Var2 = h88Var.a;
                int i6 = i88Var2.E;
                j88 j88Var = i88Var2.s;
                zb zbVar = i88Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = i88Var2.N;
                    if (i10 == 4 || i10 == 3) {
                        zbVar.setText(jh6.a0("CallText", null, 2131752576, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        zbVar.setText(jh6.a0("SmsText", null, 2131744945, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (j88Var != null) {
                        j88Var.c = 1.0f - (i88Var2.E / i88Var2.Q);
                        j88Var.invalidate();
                        break;
                    }
                } else {
                    if (j88Var != null) {
                        j88Var.c = 1.0f;
                        j88Var.invalidate();
                    }
                    i88Var2.r();
                    int i11 = i88Var2.M;
                    if (i11 == 3) {
                        am.A3(false);
                        ru7.e().n(i88Var2, ru7.m4);
                        i88Var2.J = false;
                        i88Var2.q();
                        i88Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = i88Var2.N;
                        if (i12 == 4) {
                            zbVar.setText(jh6.M0(2131752572, null));
                        } else if (i12 == 2) {
                            zbVar.setText(jh6.M0(2131745227, null));
                        } else if (i12 == 3) {
                            am.B3(false);
                            ru7.e().n(i88Var2, ru7.l4);
                            i88Var2.J = false;
                            i88Var2.q();
                            i88Var2.s();
                            break;
                        }
                        i88Var2.o();
                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                        tL_auth_resendCode.phone_number = i88Var2.a;
                        tL_auth_resendCode.phone_code_hash = i88Var2.b;
                        i = ((e) i88Var2.R).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new z65(h88Var, (byte) 18), 2);
                        break;
                    }
                }
                break;
            case 8:
                v11.u(((y98) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 9:
                p pVar = (p) ((w64) obj).b;
                pVar.j0();
                pVar.O0(true, false);
                pVar.K0(false);
                break;
            case 10:
                v11.u(((y98) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 11:
                sb8 sb8Var = (sb8) obj;
                sb8Var.T = !sb8Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (jwb.P0(string) == null || jwb.P0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (jwb.P0(string2) == null || !jwb.P0(string2).o()) {
                    string2 = "Dark Blue";
                }
                iwb iwbVar = jwb.I;
                if (string.equals(string2)) {
                    if (iwbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        P0 = !sb8Var.T ? jwb.P0(str2) : jwb.P0(str);
                        sb8Var.w.clear();
                        strArr = new String[1];
                        String str3 = P0.d;
                        S0 = str3 == null ? jwb.S0(null, str3, strArr) : jwb.S0(new File(P0.b), null, strArr);
                        iArr = jwb.fm;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                sb8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < S0.size(); i2++) {
                            sb8Var.w.put(S0.keyAt(i2), S0.valueAt(i2));
                        }
                        i3 = P0.i(false);
                        if (i3 != null) {
                            i3.d(S0, sb8Var.w);
                        }
                        lb8Var = sb8Var.h;
                        if (lb8Var != null && lb8Var.w != null) {
                            ao2 I = jwb.I(P0, sb8Var.w, strArr[0], 0, true);
                            gb8 gb8Var = sb8Var.h.w;
                            drawable = (BitmapDrawable) I.c;
                            if (drawable == null) {
                                drawable = (Drawable) I.b;
                            }
                            gb8Var.setOverrideBackground(drawable);
                        }
                        z = sb8Var.T;
                        if (sb8Var.b0 != z) {
                            sb8Var.b0 = z;
                            z99 z99Var = sb8Var.U;
                            z99Var.L(z ? z99Var.e[0] : 0);
                            z99 z99Var2 = sb8Var.U;
                            if (z99Var2 != null) {
                                z99Var2.start();
                            }
                        }
                        sb8Var.K0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!sb8Var.T) {
                }
                sb8Var.w.clear();
                strArr = new String[1];
                String str32 = P0.d;
                if (str32 == null) {
                }
                iArr = jwb.fm;
                if (iArr != null) {
                }
                while (i2 < S0.size()) {
                }
                i3 = P0.i(false);
                if (i3 != null) {
                }
                lb8Var = sb8Var.h;
                if (lb8Var != null) {
                    ao2 I2 = jwb.I(P0, sb8Var.w, strArr[0], 0, true);
                    gb8 gb8Var2 = sb8Var.h.w;
                    drawable = (BitmapDrawable) I2.c;
                    if (drawable == null) {
                    }
                    gb8Var2.setOverrideBackground(drawable);
                }
                z = sb8Var.T;
                if (sb8Var.b0 != z) {
                }
                sb8Var.K0();
                break;
            case 12:
                jb8 jb8Var = (jb8) obj;
                lb8 lb8Var2 = jb8Var.c;
                rb8 rb8Var = lb8Var2.F;
                sb8 sb8Var2 = lb8Var2.q0;
                if (rb8Var != null && lb8Var2.M.size() > 1) {
                    rb8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) lb8Var2.N.get(1);
                    lb8Var2.L = starGift;
                    sk9 sk9Var = lb8Var2.K;
                    if (starGift == null) {
                        if (sk9Var != null) {
                            sk9Var.i();
                            lb8Var2.K = null;
                        }
                    } else if (sk9Var == null || !sk9Var.k(starGift.id)) {
                        i4 = ((e) sb8Var2).currentAccount;
                        sk9 sk9Var2 = new sk9(i4, lb8Var2.L.id, new vn7(jb8Var, (byte) 11));
                        sk9Var2.w = true;
                        lb8Var2.K = sk9Var2;
                        sk9Var2.p(false);
                    }
                    lb8Var2.e();
                    (sb8Var2.J.getCurrentPosition() == 1 ? sb8Var2.n : sb8Var2.h).d();
                    break;
                }
                break;
            case 13:
                ((cd8) obj).a.E0();
                break;
            case 14:
                zd8 zd8Var = ((fd8) obj).y;
                vd8 vd8Var = zd8Var.q1;
                if (vd8Var != null) {
                    if (!zd8Var.t1 && !zd8Var.u1 && !zd8Var.v1) {
                        ukb ukbVar = ((lkb) vd8Var).d;
                        if (!ukbVar.o0.getCurrentPeerView().T0(true) && !ukbVar.o0.E(true)) {
                            ukbVar.o(true);
                            break;
                        }
                    } else if (zd8Var.o1.e) {
                        ((tkb) zd8Var.m2.c).loopBack();
                        break;
                    } else {
                        zd8Var.w0 = 0L;
                        break;
                    }
                }
                break;
            case 15:
                ((he8) obj).j1.start();
                break;
            case 16:
                ((of8) obj).a.invalidate();
                break;
            case 17:
                cj4 cj4Var = ((jg8) obj).c.m0;
                if (cj4Var != null) {
                    cj4Var.b(false, true, false);
                    break;
                }
                break;
            case 18:
                lg8 lg8Var = (lg8) obj;
                lg8Var.r = false;
                lg8Var.invalidate();
                break;
            case 19:
                vg8 vg8Var = (vg8) ((ln0) obj).c;
                vg8Var.h0(vg8Var.Q.getSearchField());
                break;
            case 20:
                ((qg8) obj).W.M.f();
                break;
            case 21:
                ((qk8) obj).invalidate();
                break;
            case 22:
                e01 e01Var = (e01) obj;
                PhotoViewer photoViewer = (PhotoViewer) e01Var.d;
                long j = e01Var.a;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.C1(j);
                if (photoViewer.d2 == 1) {
                    long j2 = e01Var.a;
                    photoViewer.e8 = j2;
                    if (photoViewer.d8 != j2) {
                        photoViewer.d8 = -1L;
                    }
                }
                e01Var.c = null;
                break;
            case 23:
                PhotoViewer photoViewer2 = (PhotoViewer) ((ai3) obj).b;
                ImageView imageView = photoViewer2.E3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.E3.getParent()).removeView(photoViewer2.E3);
                    if (photoViewer2.D3 != null) {
                        ImageView imageView2 = photoViewer2.E3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        am.z2(photoViewer2.D3);
                        photoViewer2.D3 = null;
                    }
                    photoViewer2.E3 = null;
                    break;
                }
                break;
            case 24:
                hw1 hw1Var = ((gj8) obj).S2.k4;
                if (hw1Var != null && (ws1Var = hw1Var.a0) != null) {
                    ws1Var.n1();
                    break;
                }
                break;
            case 25:
                PhotoViewer photoViewer3 = (PhotoViewer) ((hj8) ((j48) obj).b).c;
                photoViewer3.H2 = false;
                tnc tncVar = photoViewer3.G2;
                if (tncVar != null) {
                    tncVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 26:
                PhotoViewer photoViewer4 = ((gi8) obj).a;
                photoViewer4.H2 = false;
                tnc tncVar2 = photoViewer4.G2;
                if (tncVar2 != null) {
                    tncVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            case 27:
                PhotoViewer photoViewer5 = ((v) ((j48) obj).b).r;
                photoViewer5.r7.e();
                Runnable runnable = photoViewer5.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.o4 = null;
                }
                photoViewer5.H1(true);
                break;
            case 28:
                PhotoViewer photoViewer6 = ((kj8) obj).b;
                Runnable runnable2 = photoViewer6.o4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.o4 = null;
                    break;
                }
                break;
            default:
                ((kk8) obj).y.e(true);
                break;
        }
    }
}
