// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.location.Address;
import android.location.Geocoder;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.telegram.ui.s;
import org.telegram.ui.v;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y38(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        TLRPC.Chat M0;
        String a0;
        e41 I;
        ua8 ua8Var;
        ua8 ua8Var2;
        fkb fkbVar;
        ykb ykbVar;
        ys1 ys1Var;
        String str = "";
        byte b = 2;
        int i3 = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                y48 y48Var = (y48) this.b;
                View view = (View) this.c;
                if (view instanceof r64) {
                    r64 r64Var = (r64) view;
                    r64Var.m();
                    y48Var.x0(r64Var, true);
                    break;
                }
                break;
            case 1:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, kh6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 2:
                i58 i58Var = (i58) this.b;
                ni9 ni9Var = (ni9) this.c;
                i58Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) i58Var.h(i58Var.f(), true, false, false).c;
                RectF f = i58Var.f();
                Object obj = i58Var.a.b;
                i58Var.w = new oy(byteBuffer, 0, f);
                i58Var.a(false);
                ni9Var.run();
                break;
            case 3:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                nm2[] nm2VarArr = passcodeActivity.n.f;
                int length = nm2VarArr.length;
                while (i3 < length) {
                    nm2VarArr[i3].E(0.0f);
                    i3++;
                }
                runnable.run();
                break;
            case 4:
                k68 k68Var = (k68) this.b;
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) k68Var.c;
                c8Var.setText(kh6.M0(!passcodeActivity2.E ? 2131747319 : 2131747320, null));
                c8Var.setIcon(!passcodeActivity2.E ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.x0();
                if (passcodeActivity2.q0()) {
                    passcodeActivity2.h.setInputType(524417);
                    bm.W3(passcodeActivity2.s, true, 0.1f, true, false);
                    break;
                }
                break;
            case 5:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                break;
            case 6:
                ((zkc) this.b).a(null, ((Throwable) this.c).getMessage());
                break;
            case 7:
                w88 w88Var = (w88) this.b;
                eo7 eo7Var = (eo7) this.c;
                int[] iArr = w88Var.y;
                byte b3 = eo7Var.a;
                if (b3 == 2) {
                    if (!(w88Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size = w88Var.H.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) w88Var.H.get(i4);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    w88Var.G = tL_secureRequiredType;
                                    w88Var.T1();
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                } else if (b3 == 1) {
                    if (!(w88Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size2 = w88Var.H.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) w88Var.H.get(i5);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    w88Var.G = tL_secureRequiredType2;
                                    w88Var.T1();
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                } else if (b3 == 3) {
                    if (!(w88Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size3 = w88Var.H.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) w88Var.H.get(i6);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    w88Var.G = tL_secureRequiredType3;
                                    w88Var.T1();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b3 == 4 && !(w88Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size4 = w88Var.H.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size4) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) w88Var.H.get(i7);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                w88Var.G = tL_secureRequiredType4;
                                w88Var.T1();
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(eo7Var.b)) {
                    w88Var.Z[0].setText(eo7Var.b);
                }
                if (!TextUtils.isEmpty(eo7Var.d)) {
                    w88Var.Z[1].setText(eo7Var.d);
                }
                if (!TextUtils.isEmpty(eo7Var.c)) {
                    w88Var.Z[2].setText(eo7Var.c);
                }
                if (!TextUtils.isEmpty(eo7Var.e)) {
                    w88Var.Z[7].setText(eo7Var.e);
                }
                int i8 = eo7Var.n;
                if (i8 != 0) {
                    if (i8 == 1) {
                        w88Var.x = "male";
                        w88Var.Z[4].setText(kh6.M0(2131747174, null));
                    } else if (i8 == 2) {
                        w88Var.x = "female";
                        w88Var.Z[4].setText(kh6.M0(2131747235, null));
                    }
                }
                if (!TextUtils.isEmpty(eo7Var.m)) {
                    String str2 = eo7Var.m;
                    w88Var.s = str2;
                    String str3 = (String) w88Var.Z0.get(str2);
                    if (str3 != null) {
                        w88Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(eo7Var.l)) {
                    String str4 = eo7Var.l;
                    w88Var.w = str4;
                    String str5 = (String) w88Var.Z0.get(str4);
                    if (str5 != null) {
                        w88Var.Z[6].setText(str5);
                    }
                }
                int i9 = eo7Var.k;
                if (i9 > 0 && eo7Var.j > 0 && eo7Var.i > 0) {
                    w88Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i9), Integer.valueOf(eo7Var.j), Integer.valueOf(eo7Var.i)));
                }
                int i10 = eo7Var.h;
                if (i10 <= 0 || (i = eo7Var.g) <= 0 || (i2 = eo7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    w88Var.Z[8].setText(kh6.M0(2131747160, null));
                    break;
                } else {
                    iArr[0] = i2;
                    iArr[1] = i;
                    iArr[2] = i10;
                    w88Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i10), Integer.valueOf(eo7Var.g), Integer.valueOf(eo7Var.f)));
                    break;
                }
                break;
            case 8:
                w88 w88Var2 = (w88) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    w88Var2.K = password;
                    if (TwoStepVerificationActivity.b0(password, false)) {
                        TwoStepVerificationActivity.f0(w88Var2.K);
                        w88Var2.V1();
                        if (w88Var2.a0[0].getVisibility() == 0) {
                            w88Var2.Z[0].requestFocus();
                            bm.H3(w88Var2.Z[0]);
                        }
                        if (w88Var2.O0 == 1) {
                            w88Var2.E1(true);
                            break;
                        }
                    } else {
                        dk.u0(w88Var2.getParentActivity(), kh6.M0(2131743408, null), true);
                        break;
                    }
                }
                break;
            case 9:
                w88 w88Var3 = (w88) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    w88Var3.g1 = true;
                    w88Var3.N0(true);
                    w88Var3.finishFragment();
                    break;
                } else {
                    w88Var3.Q1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(w88Var3.getParentActivity(), kh6.M0(2131743408, null), true);
                        break;
                    } else {
                        w88Var3.P1(kh6.M0(R.string.AppName, null), tL_error.text);
                        break;
                    }
                }
            case 10:
                ((r88) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                break;
            case 11:
                p pVar = (p) this.b;
                View view2 = (View) this.c;
                pVar.J0(false);
                view2.callOnClick();
                break;
            case 12:
                p pVar2 = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar2.N0(true, false);
                if (tL_error2 == null) {
                    if (pVar2.getParentActivity() != null) {
                        s98 s98Var = pVar2.e0;
                        if (s98Var != null) {
                            bm.r(s98Var);
                            pVar2.e0 = null;
                        }
                        pVar2.i0();
                        break;
                    }
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    zw3 zw3Var = pVar2.T;
                    try {
                        zw3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    bm.D3(2.5f, zw3Var, null);
                    zw3 zw3Var2 = pVar2.T;
                    zw3Var2.a.setText("");
                    zw3Var2.setWillNotDraw(true);
                    break;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    pVar2.L0(kh6.M0(R.string.AppName, null), kh6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? kh6.G(intValue, "Seconds", new Object[0]) : kh6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    pVar2.L0(kh6.M0(R.string.AppName, null), tL_error2.text);
                    break;
                }
                break;
            case 13:
                ((p) this.b).v0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                break;
            case 14:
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
                    boolean z = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                    boolean z2 = z && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                    boolean z3 = z && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                    if (!z && (ua8Var2 = pVar3.a1) != null) {
                        ua8Var2.d(1);
                    }
                    pVar3.i0();
                    if (z && (ua8Var = pVar3.a1) != null) {
                        ua8Var.d(pVar3.g1);
                    }
                    long f0 = pVar3.f0();
                    if (f0 > 0) {
                        str = bkc.l(pVar3.getMessagesController().X1(Long.valueOf(f0)));
                    } else if (f0 < 0 && (M0 = pVar3.getMessagesController().M0(Long.valueOf(-f0))) != null) {
                        str = M0.title;
                    }
                    long e0 = pVar3.e0();
                    int i11 = z ? (z2 || z3) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M02 = z ? kh6.M0(z3 ? 2131744682 : z2 ? 2131744690 : 2131744749, null) : null;
                    if (!z) {
                        a0 = kh6.a0(null, null, 2131747067, pVar3.S0[0], pVar3.r0);
                    } else if (z3) {
                        a0 = kh6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
                    } else {
                        a0 = kh6.K(z2 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) e0, ',', str);
                    }
                    SpannableStringBuilder V2 = bm.V2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        m41 b0 = m41.b0(S);
                        if (f0 == 0 || M02 == null || z3) {
                            String str6 = M02;
                            I = str6 != null ? b0.I(i11, str6, V2) : b0.Q(i11, 36, V2);
                        } else {
                            I = b0.L(i11, M02, V2, kh6.M0(2131743137, null), new l57(b, f0));
                        }
                        I.s = false;
                        I.j = 5000;
                        if (messageArr[0] != null) {
                            n93 n93Var = new n93(pVar3, I, z2, messageArr, (byte) 4);
                            i31 i31Var = I.e;
                            if (i31Var != null) {
                                i31Var.setOnClickListener(n93Var);
                            }
                        }
                        I.k(z3);
                        break;
                    }
                }
                break;
            case 15:
                p pVar4 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                glc glcVar = pVar4.e1;
                if (glcVar != null) {
                    glcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar4.J0(false);
                pVar4.A0 = true;
                pVar4.N0(true, true);
                dz2 dz2Var = pVar4.r;
                if (dz2Var != null) {
                    dz2Var.setVisibility(0);
                }
                t7 t7Var = pVar4.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar4.n.getContentView().setVisibility(4);
                }
                pVar4.getMessagesController().e4 = new lw2((Object) pVar4, (Object) pVar4.getParentLayout(), (Object) pVar4.getParentActivity(), (byte) 21);
                WebView webView = pVar4.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar4.x;
                    String str7 = tL_payments_paymentVerificationNeeded.url;
                    pVar4.y = str7;
                    webView2.loadUrl(str7);
                }
                pVar4.b1 = true;
                pVar4.g1 = 3;
                ua8 ua8Var3 = pVar4.a1;
                if (ua8Var3 != null) {
                    ua8Var3.d(3);
                    break;
                }
                break;
            case 16:
                bc8 bc8Var = (bc8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size5 = arrayList.size();
                while (i3 < size5) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    xi7 messagesController = bc8Var.getMessagesController();
                    messagesController.z4++;
                    messagesController.A4++;
                    bc8Var.getConnectionsManager().sendRequest((TL_account.updateColor) obj2, new id7(messagesController, (byte) 26));
                }
                break;
            case 17:
                ie8 ie8Var = (ie8) this.b;
                yl5 yl5Var = (yl5) this.c;
                ie8Var.removeView(yl5Var);
                if (ie8Var.D1 == yl5Var) {
                    ie8Var.D1 = null;
                    break;
                }
                break;
            case 18:
                ie8 ie8Var2 = (ie8) this.b;
                gkb D = gkb.D((Activity) this.c, ie8Var2.c2);
                k40 k40Var = ie8Var2.m2;
                long j = (k40Var == null || (ykbVar = (ykb) k40Var.c) == null) ? 0L : ykbVar.currentPosition;
                File f2 = ie8Var2.o1.f();
                TL_stories.StoryItem storyItem = ie8Var2.o1.a;
                pgb pgbVar = new pgb();
                pgbVar.n = true;
                pgbVar.t = storyItem.media;
                int i12 = pgbVar.a;
                pgbVar.q = xi7.s1(i12).y1(storyItem.dialogId);
                pgbVar.r = storyItem.id;
                pgbVar.s = storyItem.caption;
                pgbVar.L = f2;
                pgbVar.M = false;
                pgbVar.k0 = 720;
                pgbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                    pgbVar.K = false;
                    if (f2 != null) {
                        pgbVar.h(f2.getAbsolutePath());
                    }
                } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    pgbVar.K = true;
                    TLRPC.Document document = messageMedia2.document;
                    if (document != null && document.attributes != null) {
                        int i13 = 0;
                        while (true) {
                            if (i13 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i13);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    pgbVar.k0 = documentAttribute.w;
                                    pgbVar.l0 = documentAttribute.h;
                                    pgbVar.i = documentAttribute.duration;
                                } else {
                                    i13++;
                                }
                            }
                        }
                    }
                    TLRPC.Document document2 = storyItem.media.document;
                    if (document2 != null) {
                        String str8 = storyItem.firstFramePath;
                        if (str8 != null) {
                            pgbVar.N = str8;
                        } else if (document2.thumbs != null) {
                            for (int i14 = 0; i14 < storyItem.media.document.thumbs.size(); i14++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i14);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    pgbVar.O = vs5.B(null, photoSize.bytes);
                                } else {
                                    hf4.H(i12);
                                    File L = hf4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        pgbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                pgbVar.z();
                pgbVar.e(storyItem);
                zjb d = bkb.d(ie8Var2.j0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i15 = D.c;
                if (!D.d) {
                    if (xi7.s1(i15).x2()) {
                        i5.b(i15);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (fkbVar = D.n) != null && fkbVar.getParent() == null) {
                            bm.v3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = pgbVar;
                        mib.a(i15, pgbVar);
                        pgb pgbVar2 = D.L1;
                        D.P1 = (pgbVar2 == null || !pgbVar2.K) ? 0 : 1;
                        D.t0.g = false;
                        if (d != null) {
                            D.G = d;
                            D.K = d.a;
                            rectF.set(d.c);
                            D.H = d.b;
                            D.G.e();
                        } else {
                            D.K = false;
                            float M = bm.M(100.0f);
                            Point point = bm.q;
                            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
                            D.H = bm.M(8.0f);
                        }
                        D.r.c();
                        tjb tjbVar = D.i0;
                        boolean z4 = D.K;
                        tjbVar.setBackgroundColor((z4 || !z4) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        bm.h2(D.b);
                        pgb pgbVar3 = D.L1;
                        if (pgbVar3 != null) {
                            D.d1.setText(pgbVar3.C0);
                        }
                        D.K(new pib(D, (byte) 20), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new pc8(ie8Var2, (byte) 12);
                D.S = new q75(ie8Var2, D, b2);
                break;
            case 19:
                ((qkb) ((de8) this.b).x.q1).h(new ys8(((zkb) this.c).f, 14, false));
                break;
            case 20:
                ((qh8) this.b).s((Bitmap) this.c);
                break;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                g83 g83Var = (g83) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                kj5.U0(photoViewer.F, photoViewer.l4, g83Var, null);
                break;
            case 22:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                pj8 pj8Var = (pj8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (pj8Var.getWindow() != null) {
                    pj8Var.r0(true);
                    kw1 kw1Var = photoViewer2.k4;
                    if (kw1Var != null && (ys1Var = kw1Var.a0) != null) {
                        ys1Var.M0(false);
                        break;
                    }
                }
                break;
            case 23:
                ddc ddcVar = (ddc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.f9;
                ddcVar.a(bitmap);
                break;
            case 24:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                dk8 dk8Var = (dk8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.f9;
                dk8Var.e.h();
                dk8Var.c.postRunnable(new lm6(b));
                photoViewer3.f0.removeView(photoViewer3.O1);
                break;
            case 25:
                fn fnVar = (fn) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.f9;
                ArrayList arrayList2 = fnVar.h;
                cn cnVar = fnVar.n;
                if (cnVar != null) {
                    arrayList2.add(cnVar);
                }
                cn cnVar2 = fnVar.r;
                if (cnVar2 != null) {
                    arrayList2.add(cnVar2);
                }
                cn cnVar3 = fnVar.s;
                if (cnVar3 != null) {
                    arrayList2.add(cnVar3);
                }
                fnVar.n = new cn(bitmap2);
                fnVar.r = null;
                fnVar.s = null;
                fnVar.t();
                break;
            case 26:
                sj8 sj8Var = (sj8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = sj8Var.c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                yk8 yk8Var = photoViewer4.F2;
                if (yk8Var != null) {
                    yk8Var.setOutlineProvider(null);
                    break;
                }
                break;
            case 27:
                zj8 zj8Var = (zj8) this.b;
                doc docVar = (doc) this.c;
                if (docVar.U() > 0 && docVar.S() >= docVar.U() - 590) {
                    zj8Var.a.f0.invalidate();
                    break;
                }
                break;
            case 28:
                s sVar = (s) this.b;
                dk8 dk8Var2 = (dk8) this.c;
                dk8Var2.e.h();
                dk8Var2.c.postRunnable(new lm6(b));
                try {
                    sVar.b.f0.removeView(dk8Var2);
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                v vVar = (v) this.b;
                AnimatorSet animatorSet = (AnimatorSet) this.c;
                vVar.r.r7.d();
                animatorSet.start();
                break;
        }
    }
}
