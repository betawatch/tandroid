// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.webkit.WebView;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.NotificationBadge$ZukHomeBadger;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vn7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        long j2;
        int i;
        int i2;
        TLRPC.Chat N0;
        String a0;
        v31 I;
        i58 i58Var;
        i58 i58Var2;
        long j3 = 0;
        String str = "";
        byte b = 2;
        switch (this.a) {
            case 0:
                xn7 xn7Var = (xn7) this.b;
                String str2 = (String) this.c;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + str2));
                intent.putExtra("sms_body", nd6.a0(null, null, 2131748838, "https://telegram.org/dl"));
                xn7Var.getContext().startActivity(intent);
                break;
            case 1:
                xn7 xn7Var2 = (xn7) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                xn7Var2.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.S2(user.id));
                    break;
                }
                break;
            case 2:
                ((i45) this.b).a((TLRPC.User) this.c);
                break;
            case 3:
                qo7 qo7Var = (qo7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = qo7Var.c;
                oo7[] oo7VarArr = qo7Var.b;
                HashSet hashSet = qo7Var.e;
                HashSet hashSet2 = qo7Var.d;
                if (!qo7Var.h) {
                    qo7Var.n = false;
                    if (tLObject instanceof TL_feed.TL_interestCategories) {
                        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
                        arrayList.clear();
                        arrayList.addAll(tL_interestCategories.categories);
                        if (!qo7Var.f && hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(tL_interestCategories.selected);
                            hashSet.clear();
                            hashSet.addAll(tL_interestCategories.selected);
                        }
                        qo7Var.K0(false);
                        qo7.J0(oo7VarArr[0]);
                        break;
                    } else {
                        qo7Var.r = true;
                        qo7.J0(oo7VarArr[0]);
                        break;
                    }
                }
                break;
            case 4:
                Intent intent2 = (Intent) this.b;
                Intent intent3 = (Intent) this.c;
                a.b.sendBroadcast(intent2);
                a.b.sendBroadcast(intent3);
                break;
            case 5:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 6:
                Uri uri = (Uri) this.b;
                File file = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
                if (file != null) {
                    try {
                        file.delete();
                        break;
                    } catch (Exception e3) {
                        fd4.g(e3, true);
                        return;
                    }
                }
                break;
            case 7:
                nr7 nr7Var = (nr7) this.b;
                if (nr7Var.s.remove((String) this.c)) {
                    nr7Var.Z(true);
                    break;
                }
                break;
            case 8:
                ((is8) this.b).x((HashSet) this.c);
                break;
            case 9:
                nr7 nr7Var2 = (nr7) this.b;
                zj6 zj6Var = (zj6) this.c;
                ArrayList arrayList2 = nr7Var2.b;
                ArrayList arrayList3 = nr7Var2.a;
                int m = zj6Var.m();
                int i3 = 0;
                boolean z = false;
                while (i3 < m) {
                    zj6Var.j(i3);
                    ArrayList arrayList4 = (ArrayList) zj6Var.n(i3);
                    int size = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            s67 s67Var = (s67) arrayList4.get(i4);
                            j = j3;
                            boolean z2 = s67Var.J;
                            TLRPC.Message message = s67Var.k;
                            if (z2) {
                                j2 = s67.B0(message);
                            } else {
                                long j4 = message.peer_id.channel_id;
                                j2 = j4 != j ? -j4 : j;
                            }
                            SparseArray sparseArray = (SparseArray) nr7Var2.c.f(j2);
                            if (sparseArray != null) {
                                s67 s67Var2 = (s67) sparseArray.get(s67Var.e1());
                                if (s67Var2 != null && (s67Var2.I || s67Var2.J)) {
                                    s67Var2 = null;
                                }
                                if (s67Var2 != null) {
                                    sparseArray.put(s67Var.e1(), s67Var);
                                    int indexOf = arrayList3.indexOf(s67Var2);
                                    if (indexOf >= 0) {
                                        arrayList3.set(indexOf, s67Var);
                                    }
                                    int indexOf2 = arrayList2.indexOf(s67Var2);
                                    if (indexOf2 >= 0) {
                                        arrayList2.set(indexOf2, s67Var);
                                    }
                                    z = true;
                                }
                                i4++;
                                j3 = j;
                            }
                        } else {
                            j = j3;
                        }
                    }
                    i3++;
                    j3 = j;
                }
                if (z) {
                    nr7Var2.Z(false);
                    break;
                }
                break;
            case 10:
                ((NotificationsCustomSettingsActivity) this.b).n0((ArrayList) this.c);
                break;
            case 11:
                my0[] my0VarArr = (my0[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                my0VarArr[0] = null;
                zs7.a = null;
                zArr[0] = true;
                break;
            case 12:
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.b;
                String str3 = (String) this.c;
                e S2 = LaunchActivity.S();
                d41 b0 = S2 != null ? d41.b0(S2) : d41.Y();
                TLRPC.Document document = starGift.getDocument();
                v31 q = document != null ? b0.q(document, str3) : b0.Q(R.raw.contact_check, 36, str3);
                q.u = true;
                q.j();
                break;
            case 13:
                ((aw7) this.b).Z(((ebc) this.c).d);
                break;
            case 14:
                mz7 mz7Var = (mz7) this.b;
                View view = (View) this.c;
                if (view instanceof m54) {
                    m54 m54Var = (m54) view;
                    m54Var.m();
                    mz7Var.C0(m54Var, true);
                    break;
                }
                break;
            case 15:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, nd6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 16:
                wz7 wz7Var = (wz7) this.b;
                cd9 cd9Var = (cd9) this.c;
                wz7Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) wz7Var.h(wz7Var.f(), true, false, false).c;
                RectF f = wz7Var.f();
                Object obj = wz7Var.a.b;
                wz7Var.w = new ry(byteBuffer, 0, f);
                wz7Var.a(false);
                cd9Var.run();
                break;
            case 17:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                for (vl2 vl2Var : passcodeActivity.n.f) {
                    vl2Var.D(0.0f);
                }
                runnable.run();
                break;
            case 18:
                y08 y08Var = (y08) this.b;
                a8 a8Var = (a8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) y08Var.c;
                a8Var.setText(nd6.M0(!passcodeActivity2.E ? 2131747348 : 2131747349, null));
                a8Var.setIcon(!passcodeActivity2.E ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.x0();
                if (passcodeActivity2.q0()) {
                    passcodeActivity2.h.setInputType(524417);
                    hm.T3(passcodeActivity2.s, true, 0.1f, true, false);
                    break;
                }
                break;
            case 19:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                break;
            case 20:
                ((kfc) this.b).a(null, ((Throwable) this.c).getMessage());
                break;
            case 21:
                j38 j38Var = (j38) this.b;
                jk7 jk7Var = (jk7) this.c;
                int[] iArr = j38Var.y;
                byte b2 = jk7Var.a;
                if (b2 == 2) {
                    if (!(j38Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = j38Var.H.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) j38Var.H.get(i5);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    j38Var.G = tL_secureRequiredType;
                                    j38Var.T1();
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                } else if (b2 == 1) {
                    if (!(j38Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = j38Var.H.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) j38Var.H.get(i6);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    j38Var.G = tL_secureRequiredType2;
                                    j38Var.T1();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b2 == 3) {
                    if (!(j38Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = j38Var.H.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) j38Var.H.get(i7);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    j38Var.G = tL_secureRequiredType3;
                                    j38Var.T1();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b2 == 4 && !(j38Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = j38Var.H.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) j38Var.H.get(i8);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                j38Var.G = tL_secureRequiredType4;
                                j38Var.T1();
                            } else {
                                i8++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(jk7Var.b)) {
                    j38Var.Z[0].setText(jk7Var.b);
                }
                if (!TextUtils.isEmpty(jk7Var.d)) {
                    j38Var.Z[1].setText(jk7Var.d);
                }
                if (!TextUtils.isEmpty(jk7Var.c)) {
                    j38Var.Z[2].setText(jk7Var.c);
                }
                if (!TextUtils.isEmpty(jk7Var.e)) {
                    j38Var.Z[7].setText(jk7Var.e);
                }
                int i9 = jk7Var.n;
                if (i9 != 0) {
                    if (i9 == 1) {
                        j38Var.x = "male";
                        j38Var.Z[4].setText(nd6.M0(2131747203, null));
                    } else if (i9 == 2) {
                        j38Var.x = "female";
                        j38Var.Z[4].setText(nd6.M0(2131747264, null));
                    }
                }
                if (!TextUtils.isEmpty(jk7Var.m)) {
                    String str4 = jk7Var.m;
                    j38Var.s = str4;
                    String str5 = (String) j38Var.Z0.get(str4);
                    if (str5 != null) {
                        j38Var.Z[5].setText(str5);
                    }
                }
                if (!TextUtils.isEmpty(jk7Var.l)) {
                    String str6 = jk7Var.l;
                    j38Var.w = str6;
                    String str7 = (String) j38Var.Z0.get(str6);
                    if (str7 != null) {
                        j38Var.Z[6].setText(str7);
                    }
                }
                int i10 = jk7Var.k;
                if (i10 > 0 && jk7Var.j > 0 && jk7Var.i > 0) {
                    j38Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i10), Integer.valueOf(jk7Var.j), Integer.valueOf(jk7Var.i)));
                }
                int i11 = jk7Var.h;
                if (i11 <= 0 || (i = jk7Var.g) <= 0 || (i2 = jk7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    j38Var.Z[8].setText(nd6.M0(2131747189, null));
                    break;
                } else {
                    iArr[0] = i2;
                    iArr[1] = i;
                    iArr[2] = i11;
                    j38Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i11), Integer.valueOf(jk7Var.g), Integer.valueOf(jk7Var.f)));
                    break;
                }
            case 22:
                j38 j38Var2 = (j38) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    j38Var2.K = password;
                    if (TwoStepVerificationActivity.b0(password, false)) {
                        TwoStepVerificationActivity.f0(j38Var2.K);
                        j38Var2.V1();
                        if (j38Var2.a0[0].getVisibility() == 0) {
                            j38Var2.Z[0].requestFocus();
                            hm.E3(j38Var2.Z[0]);
                        }
                        if (j38Var2.O0 == 1) {
                            j38Var2.E1(true);
                            break;
                        }
                    } else {
                        jk.u0(j38Var2.getParentActivity(), nd6.M0(2131743443, null), true);
                        break;
                    }
                }
                break;
            case 23:
                j38 j38Var3 = (j38) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    j38Var3.g1 = true;
                    j38Var3.N0(true);
                    j38Var3.finishFragment();
                    break;
                } else {
                    j38Var3.Q1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        jk.u0(j38Var3.getParentActivity(), nd6.M0(2131743443, null), true);
                        break;
                    } else {
                        j38Var3.P1(nd6.M0(R.string.AppName, null), tL_error.text);
                        break;
                    }
                }
            case 24:
                ((e38) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                break;
            case 25:
                p pVar = (p) this.b;
                View view2 = (View) this.c;
                pVar.J0(false);
                view2.callOnClick();
                break;
            case 26:
                p pVar2 = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar2.N0(true, false);
                if (tL_error2 == null) {
                    if (pVar2.getParentActivity() != null) {
                        f48 f48Var = pVar2.e0;
                        if (f48Var != null) {
                            hm.r(f48Var);
                            pVar2.e0 = null;
                        }
                        pVar2.i0();
                        break;
                    }
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    sv3 sv3Var = pVar2.T;
                    try {
                        sv3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    hm.A3(2.5f, sv3Var, null);
                    sv3 sv3Var2 = pVar2.T;
                    sv3Var2.a.setText("");
                    sv3Var2.setWillNotDraw(true);
                    break;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    pVar2.L0(nd6.M0(R.string.AppName, null), nd6.a0("FloodWaitTime", null, 2131750614, intValue < 60 ? nd6.G(intValue, "Seconds", new Object[0]) : nd6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    pVar2.L0(nd6.M0(R.string.AppName, null), tL_error2.text);
                    break;
                }
                break;
            case 27:
                ((p) this.b).v0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                break;
            case 28:
                p pVar3 = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                Context parentActivity = pVar3.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity != null) {
                    pVar3.b1 = true;
                    pVar3.g1 = 1;
                    TLRPC.InputInvoice inputInvoice = pVar3.c1;
                    boolean z3 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                    boolean z4 = z3 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                    boolean z5 = z3 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                    if (!z3 && (i58Var2 = pVar3.a1) != null) {
                        i58Var2.c(1);
                    }
                    pVar3.i0();
                    if (z3 && (i58Var = pVar3.a1) != null) {
                        i58Var.c(pVar3.g1);
                    }
                    long f0 = pVar3.f0();
                    if (f0 > 0) {
                        str = nec.l(pVar3.getMessagesController().Y1(Long.valueOf(f0)));
                    } else if (f0 < 0 && (N0 = pVar3.getMessagesController().N0(Long.valueOf(-f0))) != null) {
                        str = N0.title;
                    }
                    long e0 = pVar3.e0();
                    int i12 = z3 ? (z4 || z5) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M0 = z3 ? nd6.M0(z5 ? 2131744717 : z4 ? 2131744725 : 2131744784, null) : null;
                    if (!z3) {
                        a0 = nd6.a0(null, null, 2131747096, pVar3.S0[0], pVar3.r0);
                    } else if (z5) {
                        a0 = nd6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
                    } else {
                        a0 = nd6.K(z4 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) e0, ',', str);
                    }
                    SpannableStringBuilder S22 = hm.S2(a0);
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        d41 b02 = d41.b0(S3);
                        if (f0 == 0 || M0 == null || z5) {
                            String str8 = M0;
                            I = str8 != null ? b02.I(i12, str8, S22) : b02.Q(i12, 36, S22);
                        } else {
                            I = b02.L(i12, M0, S22, nd6.M0(2131743172, null), new q17(b, f0));
                        }
                        I.s = false;
                        I.j = 5000;
                        if (messageArr[0] != null) {
                            m83 m83Var = new m83(pVar3, I, z4, messageArr, (byte) 3);
                            z21 z21Var = I.e;
                            if (z21Var != null) {
                                z21Var.setOnClickListener(m83Var);
                            }
                        }
                        I.k(z5);
                        break;
                    }
                }
                break;
            default:
                p pVar4 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                rfc rfcVar = pVar4.e1;
                if (rfcVar != null) {
                    rfcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar4.J0(false);
                pVar4.A0 = true;
                pVar4.N0(true, true);
                cy2 cy2Var = pVar4.r;
                if (cy2Var != null) {
                    cy2Var.setVisibility(0);
                }
                r7 r7Var = pVar4.n;
                if (r7Var != null) {
                    r7Var.setEnabled(false);
                    pVar4.n.getContentView().setVisibility(4);
                }
                pVar4.getMessagesController().c4 = new kv2((Object) pVar4, (Object) pVar4.getParentLayout(), (Object) pVar4.getParentActivity(), (byte) 21);
                WebView webView = pVar4.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar4.x;
                    String str9 = tL_payments_paymentVerificationNeeded.url;
                    pVar4.y = str9;
                    webView2.loadUrl(str9);
                }
                pVar4.b1 = true;
                pVar4.g1 = 3;
                i58 i58Var3 = pVar4.a1;
                if (i58Var3 != null) {
                    i58Var3.c(3);
                    break;
                }
                break;
        }
    }
}
