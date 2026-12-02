// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yu7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b6  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int b;
        dkb dkbVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        vhc vhcVar;
        byte b2 = this.a;
        pi0 pi0Var = null;
        int i = 0;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ((bqb) obj).setChecked(!r10.e.h);
                break;
            case 1:
                ((ty7) obj).onBackPressed();
                break;
            case 2:
                ((j95) obj).run();
                break;
            case 3:
                Pattern pattern = ij.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = ue6.M0(2131750545, null);
                alertDialog$Builder.a.U = ue6.M0(2131750544, null);
                alertDialog$Builder.j(ue6.M0(2131751998, null), null);
                alertDialog$Builder.a.show();
                break;
            case 4:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                byte b4 = passcodeActivity.y;
                if (b4 != 1) {
                    if (b4 == 2) {
                        passcodeActivity.u0();
                        break;
                    }
                } else if (!passcodeActivity.F) {
                    passcodeActivity.v0();
                    break;
                } else {
                    passcodeActivity.u0();
                    break;
                }
                break;
            case 5:
                b38 b38Var = (b38) obj;
                if (!b38Var.a.getAnimatedDrawable().l0) {
                    b38Var.a.getAnimatedDrawable().I(0, false, false);
                    b38Var.a.d();
                    break;
                }
                break;
            case 6:
                ((PasskeysActivity) obj).e0(view);
                break;
            case 7:
                h58 h58Var = (h58) obj;
                if (!h58Var.K) {
                    int i2 = h58Var.N;
                    if ((i2 != 4 || h58Var.M != 2) && i2 != 0) {
                        h58Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + h58Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + h58Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + h58Var.L);
                            h58Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            ij.r0(h58Var.R, null, ue6.M0(2131747917, null), null);
                            return;
                        }
                    }
                }
                break;
            case 8:
                ((ohb) obj).S();
                break;
            case 9:
                ((gb8) obj).dismiss();
                break;
            case 10:
                gc8 gc8Var = (gc8) obj;
                ov1 ov1Var = gc8Var.I;
                if (ov1Var != null && ov1Var.W7()) {
                    ij.J(gc8Var.getParentActivity(), ov1Var.a(), new cc8(gc8Var, (byte) 3));
                    break;
                } else {
                    gc8Var.a0(gc8Var.b, gc8Var.c, true, 0);
                    gc8Var.finishFragment();
                    break;
                }
            case 11:
                vc8 vc8Var = (vc8) obj;
                vc8Var.d = vc8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                vc8Var.b(true);
                vc8Var.c.onClick(vc8Var);
                break;
            case 12:
                vc8 vc8Var2 = (vc8) view;
                int intValue = ((Integer) vc8Var2.getTag()).intValue();
                md8 md8Var = (md8) ((c30) obj).e;
                if (intValue == md8Var.E) {
                    md8Var.O = vc8Var2.getCurrentColor();
                } else {
                    md8Var.P = vc8Var2.getCurrentColor();
                }
                qh4 qh4Var = md8Var.m0;
                if (qh4Var != null) {
                    qh4Var.b(false, false, false);
                }
                md8Var.d();
                break;
            case 13:
                ud8 ud8Var = (ud8) obj;
                ov1 ov1Var2 = ud8Var.V;
                if (ov1Var2 != null && ov1Var2.W7()) {
                    ij.J(ud8Var.getParentActivity(), ov1Var2.a(), new nd8(ud8Var, b3));
                    break;
                } else {
                    ud8Var.j0(0, true);
                    break;
                }
                break;
            case 14:
                xd8 xd8Var = (xd8) obj;
                wd8 wd8Var = xd8Var.d;
                if (wd8Var != null) {
                    ((gc8) ((c30) ((s38) wd8Var).b).e).Z(xd8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 15:
                gh8 gh8Var = (gh8) obj;
                if (gh8Var != null) {
                    gh8Var.z(0, gl.M(64.0f), false);
                    break;
                }
                break;
            case 16:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((c30) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                rh8 rh8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = rh8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.s(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = rh8Var.D(indexOf, photoViewer.l0());
                    boolean w = photoViewer.d.w(indexOf);
                    if (indexOf == photoViewer.O4) {
                        photoViewer.O0.b(w, true);
                    }
                    if (D >= 0) {
                        photoViewer.q1.s(D);
                        if (D == 0) {
                            photoViewer.q1.g(0);
                        }
                    }
                    photoViewer.O2();
                    break;
                }
                break;
            case 17:
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((ci8) obj).a.E.url)));
                break;
            case 18:
                ((oi8) obj).s.getSwipeBack().b(true);
                break;
            case 19:
                ((un1) obj).run();
                break;
            case 20:
                mm8 mm8Var = (mm8) obj;
                boolean[] zArr = mm8Var.x;
                CharSequence[] charSequenceArr = mm8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    pm8 pm8Var = (pm8) view.getParent();
                    zc9 H = mm8Var.c.H(pm8Var);
                    if (H != null && (b = H.b()) != -1) {
                        int i3 = b - mm8Var.o0;
                        if (mm8Var.J && i3 < mm8Var.y) {
                            int i4 = -mm8Var.P;
                            mm8Var.P = i4;
                            gl.B3(i4, pm8Var, null);
                            jx0.E.a();
                            break;
                        } else {
                            mm8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = mm8Var.E - 1;
                            mm8Var.E = i6;
                            if (mm8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = mm8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                mm8Var.r = iArr;
                            }
                            if (mm8Var.E == charSequenceArr.length - 1) {
                                mm8Var.b.i((mm8Var.o0 + charSequenceArr.length) - 1);
                            }
                            zc9 L = mm8Var.c.L(b - 1);
                            EditTextBoldCursor textView = pm8Var.getTextView();
                            if (L != null) {
                                View view2 = L.a;
                                if (view2 instanceof pm8) {
                                    ((pm8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    mm8Var.k0();
                                    mm8Var.v0();
                                    dkbVar = mm8Var.R;
                                    if (dkbVar != null) {
                                        dkbVar.f();
                                        mm8Var.R.setDelegate(null);
                                    }
                                    mm8Var.b.g(mm8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                gl.u1(textView);
                                mm8Var.m0(true);
                            } else if (mm8Var.C0) {
                                mm8Var.m0(true);
                            }
                            textView.clearFocus();
                            mm8Var.k0();
                            mm8Var.v0();
                            dkbVar = mm8Var.R;
                            if (dkbVar != null) {
                            }
                            mm8Var.b.g(mm8Var.q0);
                        }
                    }
                }
                break;
            case 21:
                ((an8) obj).b(true);
                break;
            case 22:
                ((an8) ((mn0) obj).c).b(true);
                break;
            case 23:
                hn8 hn8Var = (hn8) ((kn8) obj);
                mn8 mn8Var = hn8Var.e.s;
                ln8 ln8Var = (ln8) hn8Var.getTag(R.id.object_tag);
                if (ln8Var.b.size() > 15) {
                    boolean z = ln8Var.e;
                    ln8Var.e = !z;
                    if (!z) {
                        ln8Var.f = 10;
                    }
                    mn8Var.y0(hn8Var);
                    mn8Var.i1.X(true);
                    break;
                }
                break;
            case 24:
                PremiumPreviewFragment.u0();
                PremiumPreviewFragment.o0(((bq8) obj).k2, null, "profile", null);
                break;
            case 25:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                lq8 lq8Var = (lq8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                lq8 lq8Var2 = premiumPreviewFragment.f;
                if (lq8Var2 != null && (tL_premiumSubscriptionOption = lq8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = ni0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        te6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        pi0Var = new pi0();
                        pi0Var.b = str2;
                        pi0Var.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.o0(premiumPreviewFragment, lq8Var, "settings", pi0Var);
                break;
            case 26:
                final oq8 oq8Var = (oq8) obj;
                n8 n8Var = oq8Var.H2;
                if (!n8Var.a.R) {
                    n8Var.b(true);
                    String str3 = oq8Var.I2;
                    final Object[] objArr = null == true ? 1 : 0;
                    vhc vhcVar2 = new vhc() { // from class: nq8
                        @Override // vhc
                        public final void a(Object obj2) {
                            byte b5 = objArr;
                            oq8 oq8Var2 = oq8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    oq8Var2.H2.b(false);
                                    oq8Var2.dismiss();
                                    gl.e3(new mq8(oq8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    oq8Var2.H2.b(false);
                                    jn0.c((TLRPC.TL_error) obj2, (FrameLayout) oq8Var2.b, oq8Var2.H0, new mq8(oq8Var2, b6));
                                    break;
                            }
                        }
                    };
                    vhc vhcVar3 = new vhc() { // from class: nq8
                        @Override // vhc
                        public final void a(Object obj2) {
                            byte b5 = b3;
                            oq8 oq8Var2 = oq8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    oq8Var2.H2.b(false);
                                    oq8Var2.dismiss();
                                    gl.e3(new mq8(oq8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    oq8Var2.H2.b(false);
                                    jn0.c((TLRPC.TL_error) obj2, (FrameLayout) oq8Var2.b, oq8Var2.H0, new mq8(oq8Var2, b6));
                                    break;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(dgc.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str3;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new sn0(vhcVar3, vhcVar2, null == true ? 1 : 0), 2);
                    break;
                }
                break;
            case 27:
                ((rq8) obj).dismiss();
                break;
            case 28:
                ar8 ar8Var = ((zq8) obj).y;
                if (ar8Var.r && (vhcVar = ar8Var.f) != null) {
                    vhcVar.a(5);
                    break;
                }
                break;
            default:
                PrivacyControlActivity privacyControlActivity = ((fs8) obj).d;
                privacyControlActivity.showDialog(new op8((e) privacyControlActivity, 27, false));
                break;
        }
    }
}
