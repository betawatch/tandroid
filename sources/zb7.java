// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import java.util.Locale;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zb7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zb7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x015e  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int b;
        uob uobVar;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        byte b2 = this.a;
        byte b3 = 2;
        oj0 oj0Var = null;
        int i = 0;
        byte b4 = 1;
        Object obj = this.b;
        switch (b2) {
            case 0:
                bc7 bc7Var = (bc7) obj;
                bc7.b(bc7Var.getContext(), bc7Var.a, bc7Var.n, false, bc7Var.y, new z97(bc7Var, b3), bc7Var.c);
                break;
            case 1:
                id7 id7Var = (id7) obj;
                long j = id7Var.b;
                if (!id7Var.n.y4()) {
                    if (id7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) id7Var.getParentLayout().getFragmentStack().get(id7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof gw1) && ((gw1) eVar).e.id == j) {
                            id7Var.finishFragment();
                            break;
                        }
                    }
                    Bundle k = a37.k(j, "chat_id");
                    k.putInt("message_id", id7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    id7Var.presentFragment(new gw1(k));
                    break;
                }
                break;
            case 2:
                ((ld7) obj).dismiss();
                break;
            case 3:
                ((iu7) obj).l0();
                break;
            case 4:
                ((tub) obj).setChecked(!r10.e.h);
                break;
            case 5:
                ((u28) obj).onBackPressed();
                break;
            case 6:
                ((tc5) obj).run();
                break;
            case 7:
                Pattern pattern = dk.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Context) obj);
                alertDialog$Builder.a.S = fi6.M0(2131750547, null);
                alertDialog$Builder.a.U = fi6.M0(2131750546, null);
                alertDialog$Builder.j(fi6.M0(2131752000, null), null);
                alertDialog$Builder.a.show();
                break;
            case 8:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                byte b5 = passcodeActivity.y;
                if (b5 != 1) {
                    if (b5 == 2) {
                        passcodeActivity.v0();
                        break;
                    }
                } else if (!passcodeActivity.F) {
                    passcodeActivity.w0();
                    break;
                } else {
                    passcodeActivity.v0();
                    break;
                }
                break;
            case 9:
                d78 d78Var = (d78) obj;
                if (!d78Var.a.getAnimatedDrawable().l0) {
                    d78Var.a.getAnimatedDrawable().J(0, false, false);
                    d78Var.a.d();
                    break;
                }
                break;
            case 10:
                ((PasskeysActivity) obj).f0(view);
                break;
            case 11:
                k98 k98Var = (k98) obj;
                if (!k98Var.K) {
                    int i2 = k98Var.N;
                    if ((i2 != 4 || k98Var.M != 2) && i2 != 0) {
                        k98Var.s();
                        break;
                    } else {
                        try {
                            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                            Locale locale = Locale.US;
                            String str = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Android registration/login issue " + str + " " + k98Var.a);
                            intent.putExtra("android.intent.extra.TEXT", "Phone: " + k98Var.a + "\nApp version: " + str + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault() + "\nError: " + k98Var.L);
                            k98Var.getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                            break;
                        } catch (Exception unused) {
                            dk.r0(k98Var.R, null, fi6.M0(2131747845, null), null);
                            return;
                        }
                    }
                }
                break;
            case 12:
                ((gmb) obj).S();
                break;
            case 13:
                ((jf8) obj).dismiss();
                break;
            case 14:
                jg8 jg8Var = (jg8) obj;
                gw1 gw1Var = jg8Var.I;
                if (gw1Var != null && gw1Var.T7()) {
                    dk.J(jg8Var.getParentActivity(), gw1Var.a(), new fg8(jg8Var, (byte) 3));
                    break;
                } else {
                    jg8Var.b0(jg8Var.b, jg8Var.c, true, 0);
                    jg8Var.finishFragment();
                    break;
                }
                break;
            case 15:
                yg8 yg8Var = (yg8) obj;
                yg8Var.d = yg8Var.e[((Integer) ((RadioButton) view).getTag()).intValue()];
                yg8Var.b(true);
                yg8Var.c.onClick(yg8Var);
                break;
            case 16:
                yg8 yg8Var2 = (yg8) view;
                int intValue = ((Integer) yg8Var2.getTag()).intValue();
                oh8 oh8Var = (oh8) ((t82) obj).e;
                if (intValue == oh8Var.E) {
                    oh8Var.O = yg8Var2.getCurrentColor();
                } else {
                    oh8Var.P = yg8Var2.getCurrentColor();
                }
                pj4 pj4Var = oh8Var.m0;
                if (pj4Var != null) {
                    pj4Var.b(false, false, false);
                }
                oh8Var.d();
                break;
            case 17:
                wh8 wh8Var = (wh8) obj;
                gw1 gw1Var2 = wh8Var.V;
                if (gw1Var2 != null && gw1Var2.T7()) {
                    dk.J(wh8Var.getParentActivity(), gw1Var2.a(), new ph8(wh8Var, b4));
                    break;
                } else {
                    wh8Var.k0(0, true);
                    break;
                }
            case 18:
                zh8 zh8Var = (zh8) obj;
                yh8 yh8Var = zh8Var.d;
                if (yh8Var != null) {
                    ((jg8) ((t82) ((u78) yh8Var).b).e).a0(zh8Var.b[((Integer) view.getTag()).intValue()]);
                    break;
                }
                break;
            case 19:
                jl8 jl8Var = (jl8) obj;
                if (jl8Var != null) {
                    jl8Var.z(0, bm.M(64.0f), false);
                    break;
                }
                break;
            case 20:
                Object tag = ((View) view.getParent()).getTag();
                PhotoViewer photoViewer = (PhotoViewer) ((t82) obj).e;
                int indexOf = photoViewer.g7.indexOf(tag);
                ul8 ul8Var = photoViewer.d;
                if (indexOf < 0) {
                    int R = ul8Var.R(tag);
                    if (R >= 0) {
                        photoViewer.q1.s(R);
                        if (R == 0) {
                            photoViewer.q1.g(0);
                        }
                        photoViewer.O2();
                        break;
                    }
                } else {
                    int D = ul8Var.D(indexOf, photoViewer.l0());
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
            case 21:
                view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((fm8) obj).a.E.url)));
                break;
            case 22:
                ((qm8) obj).s.getSwipeBack().b(true);
                break;
            case 23:
                ((oo1) obj).run();
                break;
            case 24:
                nq8 nq8Var = (nq8) obj;
                boolean[] zArr = nq8Var.x;
                CharSequence[] charSequenceArr = nq8Var.w;
                if (view.getTag() == null) {
                    view.setTag(1);
                    qq8 qq8Var = (qq8) view.getParent();
                    bh9 I = nq8Var.c.I(qq8Var);
                    if (I != null && (b = I.b()) != -1) {
                        int i3 = b - nq8Var.o0;
                        if (nq8Var.J && i3 < nq8Var.y) {
                            int i4 = -nq8Var.P;
                            nq8Var.P = i4;
                            bm.D3(i4, qq8Var, null);
                            gy0.E.a();
                            break;
                        } else {
                            nq8Var.b.s(b);
                            int i5 = i3 + 1;
                            System.arraycopy(charSequenceArr, i5, charSequenceArr, i3, (charSequenceArr.length - 1) - i3);
                            System.arraycopy(zArr, i5, zArr, i3, (zArr.length - 1) - i3);
                            charSequenceArr[charSequenceArr.length - 1] = null;
                            zArr[zArr.length - 1] = false;
                            int i6 = nq8Var.E - 1;
                            nq8Var.E = i6;
                            if (nq8Var.r != null) {
                                int[] iArr = new int[i6];
                                while (i < i6) {
                                    iArr[i] = nq8Var.r[i >= i3 ? i + 1 : i];
                                    i++;
                                }
                                nq8Var.r = iArr;
                            }
                            if (nq8Var.E == charSequenceArr.length - 1) {
                                nq8Var.b.i((nq8Var.o0 + charSequenceArr.length) - 1);
                            }
                            bh9 M = nq8Var.c.M(b - 1);
                            EditTextBoldCursor textView = qq8Var.getTextView();
                            if (M != null) {
                                View view2 = M.a;
                                if (view2 instanceof qq8) {
                                    ((qq8) view2).getTextView().requestFocus();
                                    textView.clearFocus();
                                    nq8Var.l0();
                                    nq8Var.w0();
                                    uobVar = nq8Var.R;
                                    if (uobVar != null) {
                                        uobVar.f();
                                        nq8Var.R.setDelegate(null);
                                    }
                                    nq8Var.b.g(nq8Var.q0);
                                    break;
                                }
                            }
                            if (textView.isFocused()) {
                                bm.w1(textView);
                                nq8Var.n0(true);
                            } else if (nq8Var.C0) {
                                nq8Var.n0(true);
                            }
                            textView.clearFocus();
                            nq8Var.l0();
                            nq8Var.w0();
                            uobVar = nq8Var.R;
                            if (uobVar != null) {
                            }
                            nq8Var.b.g(nq8Var.q0);
                        }
                    }
                }
                break;
            case 25:
                ((ar8) obj).b(true);
                break;
            case 26:
                ((ar8) ((ko0) obj).c).b(true);
                break;
            case 27:
                hr8 hr8Var = (hr8) ((kr8) obj);
                mr8 mr8Var = hr8Var.e.s;
                lr8 lr8Var = (lr8) hr8Var.getTag(R.id.object_tag);
                if (lr8Var.b.size() > 15) {
                    boolean z = lr8Var.e;
                    lr8Var.e = !z;
                    if (!z) {
                        lr8Var.f = 10;
                    }
                    mr8Var.y0(hr8Var);
                    mr8Var.i1.X(true);
                    break;
                }
                break;
            case 28:
                PremiumPreviewFragment.v0();
                PremiumPreviewFragment.p0(((bu8) obj).k2, null, "profile", null);
                break;
            default:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                lu8 lu8Var = (lu8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                lu8 lu8Var2 = premiumPreviewFragment.f;
                if (lu8Var2 != null && (tL_premiumSubscriptionOption = lu8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str2 = mj0.h().f;
                    if (TextUtils.isEmpty(str2)) {
                        ei6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        oj0Var = new oj0();
                        oj0Var.b = str2;
                        oj0Var.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.p0(premiumPreviewFragment, lu8Var, "settings", oj0Var);
                break;
        }
    }
}
