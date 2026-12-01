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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xu7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xu7(Object obj, byte b) {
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
        ckb ckbVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        shc shcVar;
        byte b2 = this.a;
        pi0 pi0Var = null;
        int i = 0;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ((zpb) obj).setChecked(!r10.e.h);
                break;
            case 1:
                ((sy7) obj).onBackPressed();
                break;
            case 2:
                ((k95) obj).run();
                break;
            case 3:
                Pattern pattern = ij.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = ve6.M0(2131750545, null);
                alertDialog$Builder.a.U = ve6.M0(2131750544, null);
                alertDialog$Builder.j(ve6.M0(2131751998, null), null);
                alertDialog$Builder.a.show();
                break;
            case 4:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                byte b4 = passcodeActivity.y;
                if (b4 != 1) {
                    if (b4 == 2) {
                        passcodeActivity.t0();
                        break;
                    }
                } else if (!passcodeActivity.F) {
                    passcodeActivity.u0();
                    break;
                } else {
                    passcodeActivity.t0();
                    break;
                }
                break;
            case 5:
                a38 a38Var = (a38) obj;
                if (!a38Var.a.getAnimatedDrawable().l0) {
                    a38Var.a.getAnimatedDrawable().I(0, false, false);
                    a38Var.a.d();
                    break;
                }
                break;
            case 6:
                ((PasskeysActivity) obj).d0(view);
                break;
            case 7:
                f58 f58Var = (f58) obj;
                if (!f58Var.K) {
                    int i2 = f58Var.N;
                    if ((i2 != 4 || f58Var.M != 2) && i2 != 0) {
                        f58Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + f58Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + f58Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + f58Var.L);
                            f58Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            ij.r0(f58Var.R, null, ve6.M0(2131747922, null), null);
                            return;
                        }
                    }
                }
                break;
            case 8:
                ((nhb) obj).S();
                break;
            case 9:
                ((fb8) obj).dismiss();
                break;
            case 10:
                fc8 fc8Var = (fc8) obj;
                ov1 ov1Var = fc8Var.I;
                if (ov1Var != null && ov1Var.V7()) {
                    ij.J(fc8Var.getParentActivity(), ov1Var.a(), new bc8(fc8Var, (byte) 3));
                    break;
                } else {
                    fc8Var.Z(fc8Var.b, fc8Var.c, true, 0);
                    fc8Var.finishFragment();
                    break;
                }
            case 11:
                uc8 uc8Var = (uc8) obj;
                uc8Var.d = uc8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                uc8Var.b(true);
                uc8Var.c.onClick(uc8Var);
                break;
            case 12:
                uc8 uc8Var2 = (uc8) view;
                int intValue = ((Integer) uc8Var2.getTag()).intValue();
                ld8 ld8Var = (ld8) ((c30) obj).e;
                if (intValue == ld8Var.E) {
                    ld8Var.O = uc8Var2.getCurrentColor();
                } else {
                    ld8Var.P = uc8Var2.getCurrentColor();
                }
                rh4 rh4Var = ld8Var.m0;
                if (rh4Var != null) {
                    rh4Var.b(false, false, false);
                }
                ld8Var.d();
                break;
            case 13:
                td8 td8Var = (td8) obj;
                ov1 ov1Var2 = td8Var.V;
                if (ov1Var2 != null && ov1Var2.V7()) {
                    ij.J(td8Var.getParentActivity(), ov1Var2.a(), new md8(td8Var, b3));
                    break;
                } else {
                    td8Var.i0(0, true);
                    break;
                }
                break;
            case 14:
                wd8 wd8Var = (wd8) obj;
                vd8 vd8Var = wd8Var.d;
                if (vd8Var != null) {
                    ((fc8) ((c30) ((d38) vd8Var).b).e).Y(wd8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 15:
                fh8 fh8Var = (fh8) obj;
                if (fh8Var != null) {
                    fh8Var.z(0, gl.M(64.0f), false);
                    break;
                }
                break;
            case 16:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((c30) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                qh8 qh8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = qh8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.s(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = qh8Var.D(indexOf, photoViewer.l0());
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
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((bi8) obj).a.E.url)));
                break;
            case 18:
                ((ni8) obj).s.getSwipeBack().b(true);
                break;
            case 19:
                ((un1) obj).run();
                break;
            case 20:
                lm8 lm8Var = (lm8) obj;
                boolean[] zArr = lm8Var.x;
                CharSequence[] charSequenceArr = lm8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    om8 om8Var = (om8) view.getParent();
                    yc9 H = lm8Var.c.H(om8Var);
                    if (H != null && (b = H.b()) != -1) {
                        int i3 = b - lm8Var.o0;
                        if (lm8Var.J && i3 < lm8Var.y) {
                            int i4 = -lm8Var.P;
                            lm8Var.P = i4;
                            gl.B3(i4, om8Var, null);
                            jx0.E.a();
                            break;
                        } else {
                            lm8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = lm8Var.E - 1;
                            lm8Var.E = i6;
                            if (lm8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = lm8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                lm8Var.r = iArr;
                            }
                            if (lm8Var.E == charSequenceArr.length - 1) {
                                lm8Var.b.i((lm8Var.o0 + charSequenceArr.length) - 1);
                            }
                            yc9 L = lm8Var.c.L(b - 1);
                            EditTextBoldCursor textView = om8Var.getTextView();
                            if (L != null) {
                                View view2 = L.a;
                                if (view2 instanceof om8) {
                                    ((om8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    lm8Var.j0();
                                    lm8Var.u0();
                                    ckbVar = lm8Var.R;
                                    if (ckbVar != null) {
                                        ckbVar.f();
                                        lm8Var.R.setDelegate(null);
                                    }
                                    lm8Var.b.g(lm8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                gl.u1(textView);
                                lm8Var.l0(true);
                            } else if (lm8Var.C0) {
                                lm8Var.l0(true);
                            }
                            textView.clearFocus();
                            lm8Var.j0();
                            lm8Var.u0();
                            ckbVar = lm8Var.R;
                            if (ckbVar != null) {
                            }
                            lm8Var.b.g(lm8Var.q0);
                        }
                    }
                }
                break;
            case 21:
                ((zm8) obj).b(true);
                break;
            case 22:
                ((zm8) ((mn0) obj).c).b(true);
                break;
            case 23:
                gn8 gn8Var = (gn8) ((jn8) obj);
                ln8 ln8Var = gn8Var.e.s;
                kn8 kn8Var = (kn8) gn8Var.getTag(R.id.object_tag);
                if (kn8Var.b.size() > 15) {
                    boolean z = kn8Var.e;
                    kn8Var.e = !z;
                    if (!z) {
                        kn8Var.f = 10;
                    }
                    ln8Var.y0(gn8Var);
                    ln8Var.i1.X(true);
                    break;
                }
                break;
            case 24:
                PremiumPreviewFragment.t0();
                PremiumPreviewFragment.n0(((aq8) obj).k2, null, "profile", null);
                break;
            case 25:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                kq8 kq8Var = (kq8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                kq8 kq8Var2 = premiumPreviewFragment.f;
                if (kq8Var2 != null && (tL_premiumSubscriptionOption = kq8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = ni0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        ue6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        pi0Var = new pi0();
                        pi0Var.b = str2;
                        pi0Var.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.n0(premiumPreviewFragment, kq8Var, "settings", pi0Var);
                break;
            case 26:
                final nq8 nq8Var = (nq8) obj;
                n8 n8Var = nq8Var.H2;
                if (!n8Var.a.R) {
                    n8Var.b(true);
                    String str3 = nq8Var.I2;
                    final Object[] objArr = null == true ? 1 : 0;
                    shc shcVar2 = new shc() { // from class: mq8
                        @Override // shc
                        public final void a(Object obj2) {
                            byte b5 = objArr;
                            nq8 nq8Var2 = nq8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    nq8Var2.H2.b(false);
                                    nq8Var2.dismiss();
                                    gl.e3(new lq8(nq8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    nq8Var2.H2.b(false);
                                    jn0.c((TLRPC.TL_error) obj2, (FrameLayout) nq8Var2.b, nq8Var2.H0, new lq8(nq8Var2, b6));
                                    break;
                            }
                        }
                    };
                    shc shcVar3 = new shc() { // from class: mq8
                        @Override // shc
                        public final void a(Object obj2) {
                            byte b5 = b3;
                            nq8 nq8Var2 = nq8Var;
                            byte b6 = 0;
                            switch (b5) {
                                case 0:
                                    nq8Var2.H2.b(false);
                                    nq8Var2.dismiss();
                                    gl.e3(new lq8(nq8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    nq8Var2.H2.b(false);
                                    jn0.c((TLRPC.TL_error) obj2, (FrameLayout) nq8Var2.b, nq8Var2.H0, new lq8(nq8Var2, b6));
                                    break;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(bgc.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str3;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new sn0(shcVar3, shcVar2, null == true ? 1 : 0), 2);
                    break;
                }
                break;
            case 27:
                ((qq8) obj).dismiss();
                break;
            case 28:
                zq8 zq8Var = ((yq8) obj).y;
                if (zq8Var.r && (shcVar = zq8Var.f) != null) {
                    shcVar.a(5);
                    break;
                }
                break;
            default:
                PrivacyControlActivity privacyControlActivity = ((ds8) obj).d;
                privacyControlActivity.showDialog(new np8((e) privacyControlActivity, 27, false));
                break;
        }
    }
}
