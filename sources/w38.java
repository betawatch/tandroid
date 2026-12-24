// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.widget.ImageView;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_updatePasswordSettings;
import org.telegram.tlgen.TLMethod_account_verifyPhone;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.tlgen.TLMethod_payments_sendPaymentForm;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w38(dh8 dh8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 12;
        this.d = dh8Var;
        this.b = tL_error;
        this.c = tLObject;
    }

    private final void a() {
        u69 u69Var = (u69) this.d;
        u69Var.V = new o69((e) this.b, (TL_wallet.card) this.c, (byte) 0);
        u69Var.dismiss();
    }

    /* JADX WARN: Code restructure failed: missing block: B:332:0x0882, code lost:
    
        if (r10 != 2) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x088c, code lost:
    
        if (r10 == 3) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0892, code lost:
    
        if (r1.N == 2) goto L295;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0899  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x08ef A[LOOP:6: B:355:0x08ea->B:357:0x08ef, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x08f9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x08a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        EditTextBoldCursor[] editTextBoldCursorArr;
        int i4;
        TLRPC.TL_availableReaction tL_availableReaction;
        boolean[] zArr;
        float f;
        ImageReceiver imageReceiver;
        TLRPC.TL_availableReaction tL_availableReaction2;
        qm qmVar;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        hb9 hb9Var;
        String str;
        int i5;
        String str2;
        wa9 wa9Var;
        int i6;
        int i7;
        ov1 ov1Var = null;
        boolean z = true;
        byte b = 0;
        int i8 = 0;
        switch (this.a) {
            case 0:
                ((y38) this.d).h0((TLObject) this.c, (TLRPC.TL_error) this.b);
                break;
            case 1:
                jb8 jb8Var = (jb8) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.c;
                jb8Var.B1();
                if (tL_error == null) {
                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jb8Var.getParentActivity());
                    alertDialog$Builder.a.U = wi6.a0("RestoreEmailSent", null, 2131745669, tL_auth_passwordRecovery.email_pattern);
                    alertDialog$Builder.a.S = wi6.M0(2131745667, null);
                    alertDialog$Builder.j(wi6.M0(2131747424, null), new yo6(jb8Var, tL_auth_passwordRecovery, (byte) 18));
                    Dialog showDialog = jb8Var.showDialog(alertDialog$Builder.a);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    jb8Var.Q1(wi6.M0(R.string.AppName, null), wi6.a0("FloodWaitTime", null, 2131750637, intValue < 60 ? wi6.G(intValue, "Seconds", new Object[0]) : wi6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    jb8Var.Q1(wi6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
            case 2:
                ((xq4) this.d).j0(((TLRPC.TL_error) this.b).text, (String) this.c);
                break;
            case 3:
                za8 za8Var = (za8) this.d;
                byte[] bArr = (byte[]) this.b;
                String str3 = (String) this.c;
                SecureRandom secureRandom = Utilities.b;
                jb8 jb8Var2 = za8Var.e;
                secureRandom.setSeed(jb8Var2.K.secure_random);
                TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings = new TLMethod_account_updatePasswordSettings();
                TL_account.Password password = jb8Var2.K;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    tLMethod_account_updatePasswordSettings.password = x2a.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                }
                tLMethod_account_updatePasswordSettings.new_settings = new TL_account.passwordInputSettings();
                byte[] k1 = jb8.k1();
                jb8Var2.d1 = k1;
                jb8Var2.c1 = Utilities.g(Utilities.o(32L, k1));
                TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = jb8Var2.K.new_secure_algo;
                if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                    TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                    byte[] m = Utilities.m(bm.k1(str3), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                    jb8Var2.f1 = m;
                    byte[] bArr2 = new byte[32];
                    System.arraycopy(m, 0, bArr2, 0, 32);
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(jb8Var2.f1, 32, bArr3, 0, 16);
                    byte[] bArr4 = jb8Var2.d1;
                    Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
                    tLMethod_account_updatePasswordSettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
                    TL_account.passwordInputSettings passwordinputsettings = tLMethod_account_updatePasswordSettings.new_settings;
                    TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
                    tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
                    tL_secureSecretSettings.secure_secret = jb8Var2.d1;
                    tL_secureSecretSettings.secure_secret_id = jb8Var2.c1;
                    passwordinputsettings.flags |= 4;
                }
                i = ((e) jb8Var2).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_updatePasswordSettings, new wa8(za8Var, b));
                break;
            case 4:
                fb8 fb8Var = (fb8) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLMethod_account_verifyPhone tLMethod_account_verifyPhone = (TLMethod_account_verifyPhone) this.c;
                int i9 = fb8Var.M;
                jb8 jb8Var3 = fb8Var.R;
                jb8Var3.B1();
                fb8Var.K = false;
                if (tL_error2 == null) {
                    fb8Var.r();
                    fb8Var.q();
                    jb8Var3.C1.c(jb8Var3.F, (String) jb8Var3.t1.get("phone"), null, null, null, null, null, null, null, null, new z98(jb8Var3, (byte) 6), null);
                    break;
                } else {
                    fb8Var.L = tL_error2.text;
                    if (i9 == 3) {
                        int i10 = fb8Var.N;
                        i2 = 4;
                        if (i10 != 4) {
                        }
                        fb8Var.p();
                        if (i9 == 2) {
                            bm.C3(true);
                            xw7.e().a(fb8Var, xw7.o4);
                        } else if (i9 == 3) {
                            bm.B3(true);
                            xw7.e().a(fb8Var, xw7.p4);
                        }
                        fb8Var.J = true;
                        if (i9 != 3) {
                            i4 = ((e) jb8Var3).currentAccount;
                            dk.c0(i4, tL_error2, jb8Var3, tLMethod_account_verifyPhone, new Object[0]);
                        }
                        jb8Var3.R1(true, false);
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                            i3 = 0;
                            while (true) {
                                editTextBoldCursorArr = fb8Var.d;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    editTextBoldCursorArr[0].requestFocus();
                                    break;
                                } else {
                                    editTextBoldCursorArr[i3].setText("");
                                    i3++;
                                }
                            }
                        } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                            fb8Var.c(true);
                            jb8Var3.O1(null, 0, true);
                            break;
                        }
                    } else {
                        i2 = 4;
                    }
                    if (i9 == 2) {
                        int i11 = fb8Var.N;
                        if (i11 != i2) {
                        }
                        fb8Var.p();
                        if (i9 == 2) {
                        }
                        fb8Var.J = true;
                        if (i9 != 3) {
                        }
                        jb8Var3.R1(true, false);
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        i3 = 0;
                        while (true) {
                            editTextBoldCursorArr = fb8Var.d;
                            if (i3 >= editTextBoldCursorArr.length) {
                            }
                            editTextBoldCursorArr[i3].setText("");
                            i3++;
                        }
                    }
                    if (i9 == i2) {
                        break;
                    }
                    if (i9 == 2) {
                    }
                    fb8Var.J = true;
                    if (i9 != 3) {
                    }
                    jb8Var3.R1(true, false);
                    if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    i3 = 0;
                    while (true) {
                        editTextBoldCursorArr = fb8Var.d;
                        if (i3 >= editTextBoldCursorArr.length) {
                        }
                        editTextBoldCursorArr[i3].setText("");
                        i3++;
                    }
                }
                break;
            case 5:
                p pVar = (p) this.d;
                TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = (TLRPC.TL_payments_validatedRequestedInfo) this.b;
                b08 b08Var = (b08) this.c;
                pVar.getClass();
                pVar.F0 = tL_payments_validatedRequestedInfo;
                b08Var.run();
                pVar.K0(false);
                pVar.O0(true, false);
                break;
            case 6:
                ((p) this.d).A0((TLRPC.TL_error) this.b, (TLMethod) this.c);
                break;
            case 7:
                ((p) this.d).v0((TLRPC.TL_error) this.b, (TLMethod_payments_sendPaymentForm) this.c);
                break;
            case 8:
                ((p) this.d).m0((TL_account.Password) this.b, (byte[]) this.c);
                break;
            case 9:
                bg8 bg8Var = (bg8) this.d;
                vf9 vf9Var = (vf9) this.b;
                View view = (View) this.c;
                vg8 vg8Var = bg8Var.a;
                vg8Var.V2 = true;
                ug8 ug8Var = vg8Var.p1;
                ImageReceiver imageReceiver2 = vg8Var.M2;
                boolean[] zArr2 = {false};
                cib cibVar = vg8Var.f0;
                cibVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new pl(cibVar, (byte) 2)).setDuration(150L).start();
                int M = bm.M(8.0f);
                cib cibVar2 = new cib(vg8Var.getContext(), vg8Var.Y0);
                vg8Var.f0 = cibVar2;
                cibVar2.setPadding(M, M, M, M);
                vg8Var.e0.addView(vg8Var.f0, n6f.e(40, 40, 3));
                qm qmVar2 = vg8Var.P2;
                if (qmVar2 != null) {
                    qmVar2.o(vg8Var);
                    vg8Var.P2 = null;
                }
                sm smVar = vg8Var.N2;
                if (smVar != null) {
                    smVar.d(vg8Var);
                    vg8Var.N2 = null;
                }
                vg8Var.Q2 = false;
                if (vf9Var.g != 0) {
                    vg8Var.Q2 = true;
                    qm qmVar3 = new qm(2, vg8Var.d2, vf9Var.g);
                    vg8Var.P2 = qmVar3;
                    qmVar3.b(vg8Var);
                } else if (vf9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(vg8Var.d2).r.get(vf9Var.f)) != null) {
                    vg8Var.O2.W(null, null, gu5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document3 = tL_availableReaction.around_animation;
                    String a = rf9.a();
                    gu5 b2 = gu5.b(document3);
                    zArr = zArr2;
                    f = 0.0f;
                    imageReceiver2.b0(b2, a, null, null, null, 0);
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().J(0, false, true);
                    }
                    vg8Var.f0.setReaction(vf9Var);
                    if (vg8Var.e1) {
                        TL_stories.StoryItem storyItem2 = ug8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new TL_stories.TL_storyViews();
                            }
                            TL_stories.StoryItem storyItem3 = ug8Var.a;
                            TL_stories.StoryViews storyViews = storyItem3.views;
                            storyViews.reactions_count++;
                            yf9.b(null, storyItem3.sent_reaction, storyViews);
                            vg8Var.c1(true);
                        }
                    }
                    if (vf9Var.g != 0 && (qmVar = vg8Var.f0.f) != null) {
                        sm a2 = sm.a(qmVar, false, true);
                        vg8Var.N2 = a2;
                        a2.f(vg8Var);
                    }
                    vg8Var.t1.i0(vg8Var.c1, ug8Var.a, vf9Var);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    vg8Var.getLocationInWindow(iArr2);
                    vg8Var.X2 = iArr[0] - iArr2[0];
                    vg8Var.Y2 = iArr[1] - iArr2[1];
                    vg8Var.Z2 = view.getMeasuredHeight();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    vg8Var.W2 = f;
                    vg8Var.invalidate();
                    cib cibVar3 = vg8Var.f0;
                    cibVar3.setAllowDrawReaction(false);
                    imageReceiver = cibVar3.e;
                    if (vf9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) uz6.e0(znc.t0).r.get(vf9Var.f)) != null) {
                        imageReceiver.b0(gu5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                        imageReceiver.L(0);
                    }
                    ofFloat.addUpdateListener(new hl(bg8Var, ofFloat, zArr, (byte) 4));
                    ofFloat.addListener(new k8(bg8Var, zArr, cibVar3, (byte) 10));
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                    vg8Var.Q0(false);
                    break;
                }
                zArr = zArr2;
                f = 0.0f;
                vg8Var.f0.setReaction(vf9Var);
                if (vg8Var.e1) {
                }
                if (vf9Var.g != 0) {
                    sm a22 = sm.a(qmVar, false, true);
                    vg8Var.N2 = a22;
                    a22.f(vg8Var);
                }
                vg8Var.t1.i0(vg8Var.c1, ug8Var.a, vf9Var);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                int[] iArr22 = new int[2];
                vg8Var.getLocationInWindow(iArr22);
                vg8Var.X2 = iArr3[0] - iArr22[0];
                vg8Var.Y2 = iArr3[1] - iArr22[1];
                vg8Var.Z2 = view.getMeasuredHeight();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                vg8Var.W2 = f;
                vg8Var.invalidate();
                cib cibVar32 = vg8Var.f0;
                cibVar32.setAllowDrawReaction(false);
                imageReceiver = cibVar32.e;
                if (vf9Var.g == 0) {
                    imageReceiver.b0(gu5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                    imageReceiver.L(0);
                }
                ofFloat2.addUpdateListener(new hl(bg8Var, ofFloat2, zArr, (byte) 4));
                ofFloat2.addListener(new k8(bg8Var, zArr, cibVar32, (byte) 10));
                ofFloat2.setDuration(220L);
                ofFloat2.start();
                vg8Var.Q0(false);
                break;
            case 10:
                lhb lhbVar = (lhb) this.d;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.b;
                cqc cqcVar = (cqc) this.c;
                while (b < lhbVar.i.size()) {
                    fc7 fc7Var = (fc7) lhbVar.i.get(b);
                    if (fc7Var != null && (storyItem = fc7Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        cqcVar.a(document2);
                        break;
                    } else {
                        b++;
                    }
                }
                cqcVar.a(null);
                break;
            case 11:
                qg8 qg8Var = (qg8) this.d;
                n83 n83Var = (n83) this.b;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.c;
                vg8 vg8Var2 = qg8Var.x;
                dk.P(vg8Var2.getContext(), null, n83Var, new ve8((Object) qg8Var, (Object) storyItem5, (Object) n83Var, (byte) (z ? 1 : 0)));
                qg8 qg8Var2 = vg8Var2.U0;
                if (qg8Var2 != null) {
                    qg8Var2.a();
                    break;
                }
                break;
            case 12:
                dh8 dh8Var = (dh8) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tL_error3 == null) {
                    dh8Var.n1 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull N0 = pk7.u1(dh8Var.a).N0(dh8Var.l1);
                    if (N0 != null) {
                        N0.exported_invite = dh8Var.n1;
                    }
                    dh8Var.k1.setLink(dh8Var.n1.link);
                }
                dh8Var.m1 = false;
                break;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                Bitmap bitmap = (Bitmap) this.b;
                gk8 gk8Var = (gk8) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.B4.d0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.l2(true, true);
                bm.r(gk8Var);
                bm.h3(gk8Var, 800L);
                break;
            case 14:
                PhotoViewer photoViewer2 = (PhotoViewer) this.d;
                iu5 iu5Var = (iu5) this.b;
                String str4 = (String) this.c;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                iu5Var.a();
                if (str4.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str4;
                    break;
                }
                break;
            case 15:
                PhotoViewer photoViewer3 = (PhotoViewer) this.d;
                boolean[] zArr3 = (boolean[]) this.b;
                bl8 bl8Var = (bl8) this.c;
                Drawable[] drawableArr3 = PhotoViewer.f9;
                if (!zArr3[0]) {
                    ImageView imageView = photoViewer3.x3;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    SurfaceView surfaceView = photoViewer3.D2;
                    if (surfaceView != null) {
                        surfaceView.setVisibility(4);
                    }
                    zArr3[0] = true;
                    bl8Var.run();
                    break;
                }
                break;
            case 16:
                bn8 bn8Var = (bn8) this.d;
                bn8 bn8Var2 = (bn8) this.b;
                int[] iArr4 = (int[]) this.c;
                PhotoViewer photoViewer4 = bn8Var.d;
                if (photoViewer4.E != null && bn8Var2 == photoViewer4.E8) {
                    photoViewer4.E8 = null;
                    photoViewer4.x8 = iArr4[5];
                    photoViewer4.p8 = iArr4[4];
                    photoViewer4.q8 = iArr4[7];
                    float f2 = photoViewer4.n8 / 8;
                    PhotoViewer photoViewer5 = bn8Var.d;
                    photoViewer4.y8 = (long) ((f2 * photoViewer5.p8) / 1000.0f);
                    boolean z2 = photoViewer5.r8;
                    PhotoViewer photoViewer6 = bn8Var.d;
                    if (z2) {
                        photoViewer6.i8 = iArr4[8];
                        photoViewer6.T2();
                        if (bn8Var.d.f8 > bn8Var.d.g8 - 1) {
                            PhotoViewer photoViewer7 = bn8Var.d;
                            photoViewer7.f8 = photoViewer7.g8 - 1;
                        }
                        PhotoViewer photoViewer8 = bn8Var.d;
                        if (!photoViewer8.I4) {
                            zrc zrcVar = photoViewer8.k1;
                            boolean z3 = photoViewer8.g8 > 1;
                            PhotoViewer photoViewer9 = bn8Var.d;
                            zrcVar.a(Math.min(photoViewer9.l8, bn8Var.d.m8), z3, photoViewer9.r);
                        }
                        if (l21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(bn8Var.d.g8);
                            sb.append(" w = ");
                            sb.append(bn8Var.d.j8);
                            sb.append(" h = ");
                            sb.append(bn8Var.d.k8);
                            sb.append(" r = ");
                            o40.q(bn8Var.d.i8, sb);
                        }
                        bn8Var.d.V7.invalidate();
                    } else {
                        if (!photoViewer6.I4) {
                            photoViewer6.k1.a(Math.min(photoViewer6.l8, bn8Var.d.m8), false, photoViewer6.r);
                        }
                        bn8Var.d.g8 = 0;
                    }
                    bn8Var.d.Q2();
                    bn8Var.d.K2();
                    break;
                }
                break;
            case 17:
                pv pvVar = (pv) this.d;
                String str5 = (String) this.b;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.c;
                ym8 ym8Var = (ym8) pvVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str5).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + ym8Var.x).put("platform", "DESKTOP"))).put("videoId", ym8Var.x).toString().getBytes("UTF-8"));
                    outputStream.close();
                    InputStream inputStream = httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    byte[] bArr5 = new byte[10240];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int read = inputStream.read(bArr5);
                        if (read == -1) {
                            byteArrayOutputStream.close();
                            inputStream.close();
                            JSONObject optJSONObject2 = new JSONObject(byteArrayOutputStream.toString("UTF-8")).optJSONObject("storyboards");
                            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("playerStoryboardSpecRenderer")) != null && (optString = optJSONObject.optString("spec")) != null) {
                                if (ym8Var.I == 0) {
                                    ym8Var.s = optString;
                                    break;
                                } else {
                                    ym8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr5, 0, read);
                        }
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
                break;
            case 18:
                ws8 ws8Var = (ws8) this.d;
                zv1 zv1Var = (zv1) this.b;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.c;
                fc7 fc7Var2 = ws8Var.I;
                byte[] bArr6 = pollAnswer.option;
                if (fc7Var2 != null && (message = fc7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    fc7.E0(message);
                    ov1Var = new ov1();
                    ov1Var.a = fc7Var2;
                    ov1Var.b = -1;
                    ov1Var.c = -1;
                    ov1Var.h = true;
                    ov1Var.e = bArr6;
                    ov1Var.f();
                }
                zv1Var.gc(fc7Var2, ov1Var);
                ws8Var.b(false);
                break;
            case 19:
                it8 it8Var = (it8) this.d;
                ht8 ht8Var = (ht8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (it8Var.isShowing()) {
                    it8Var.q1.remove(ht8Var);
                    if (tLObject3 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject3;
                        pk7.u1(it8Var.a).m4(tL_messages_votesList.users, false);
                        ht8Var.b.addAll(tL_messages_votesList.votes);
                        ht8Var.c = tL_messages_votesList.next_offset;
                        it8Var.z0(null);
                        it8Var.i1.X(true);
                        break;
                    }
                }
                break;
            case 20:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                premiumPreviewFragment.getClass();
                if (tL_error4 != null) {
                    j41.e0(tL_error4);
                    break;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolTrue)) {
                    m0c.x(null, 2131743356, j41.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) this.d;
                ArrayList arrayList = (ArrayList) this.b;
                HashSet hashSet = (HashSet) this.c;
                RectF rectF = ProfileActivity.g7;
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    TLRPC.User user = (TLRPC.User) arrayList.get(i12);
                    if (!hashSet.contains(Long.valueOf(user.id))) {
                        TLRPC.ChatFull chatFull = profileActivity.v2;
                        if (chatFull.participants == null) {
                            chatFull.participants = new TLRPC.TL_chatParticipants();
                        }
                        if (bf2.T(profileActivity.F2)) {
                            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                            TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                            tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                            tL_channelParticipant.inviter_id = profileActivity.getUserConfig().e();
                            tL_chatChannelParticipant.channelParticipant.peer = new TLRPC.TL_peerUser();
                            TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                            channelParticipant.peer.user_id = user.id;
                            channelParticipant.date = profileActivity.getConnectionsManager().getCurrentTime();
                            tL_chatChannelParticipant.user_id = user.id;
                            profileActivity.v2.participants.participants.add(tL_chatChannelParticipant);
                        } else {
                            TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                            tL_chatParticipant.user_id = user.id;
                            tL_chatParticipant.inviter_id = znc.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.v2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity.v2.participants_count++;
                        profileActivity.getMessagesController().l4(user, false, false);
                    }
                }
                profileActivity.m4(true, false);
                break;
            case 22:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                String str6 = (String) this.b;
                String str7 = (String) this.c;
                RectF rectF2 = ProfileActivity.g7;
                if (bm.g(str6)) {
                    j41.b0(profileActivity2).i(str7).j();
                    break;
                }
                break;
            case 23:
                ProfileActivity profileActivity3 = (ProfileActivity) this.d;
                sr1 sr1Var = (sr1) this.b;
                zv1 zv1Var2 = (zv1) this.c;
                RectF rectF3 = ProfileActivity.g7;
                v92 v92Var = sr1Var.e;
                ViewGroup viewGroup = (ViewGroup) zv1Var2.fragmentView;
                RectF rectF4 = rwc.h;
                rwc.c(v92Var, viewGroup, rectF4);
                profileActivity3.q6 = rectF4.left;
                profileActivity3.b2();
                break;
            case 24:
                j41.D((fh1) this.d, (TLRPC.User) this.b, ((TLRPC.Chat) this.c).title).j();
                break;
            case 25:
                mra mraVar = (mra) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                e eVar = (e) this.c;
                mraVar.J = -1;
                if (tL_error5 != null) {
                    j41.b0(eVar).g0(tL_error5, false);
                    break;
                }
                break;
            case 26:
                x49 x49Var = (x49) this.d;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.b;
                u35 u35Var = (u35) this.c;
                if (!x49Var.d && savedStarGift.pinned_to_top && !savedStarGift.unsaved) {
                    u35Var.d(false, true);
                    x49Var.e.r(savedStarGift, false, false);
                }
                savedStarGift.unsaved = !savedStarGift.unsaved;
                u35Var.i(savedStarGift, true, x49Var.d);
                x49Var.a.e.n(savedStarGift, savedStarGift.unsaved);
                TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = new TLMethod_payments_saveStarGift();
                tLMethod_payments_saveStarGift.stargift = x49Var.e.h(savedStarGift);
                tLMethod_payments_saveStarGift.unsave = savedStarGift.unsaved;
                ConnectionsManager.getInstance(x49Var.b).sendRequest(tLMethod_payments_saveStarGift, null);
                break;
            case 27:
                x49 x49Var2 = (x49) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.b;
                g16 g16Var = (g16) this.c;
                mra mraVar2 = x49Var2.a;
                mraVar2.e.k(x49Var2.e.d, savedStarGift2);
                g16Var.v();
                mraVar2.r();
                TL_stars.TL_starGiftCollection c = mraVar2.e.c(x49Var2.e.d);
                if (c != null) {
                    j41.b0(mraVar2.a).R(savedStarGift2.gift.getDocument(), bm.W2(wi6.a0(null, null, 2131749948, o6b.s1(savedStarGift2.gift), c.title))).j();
                    break;
                }
                break;
            case 28:
                a();
                break;
            default:
                sa9 sa9Var = (sa9) this.d;
                r99 r99Var = (r99) this.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.c;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = r99Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (hb9Var = sa9Var.d) != null && !sa9Var.isFinished) {
                    fb9 fb9Var = hb9Var.n;
                    if (fb9Var != null && fb9Var.a == 0 && (i7 = fb9Var.f) >= 0) {
                        String[] strArr = we0.a;
                        if (i7 < strArr.length) {
                            str = strArr[i7];
                            i5 = hb9Var.N7;
                            if (i5 >= 0) {
                                String[] strArr2 = we0.a;
                                if (i5 < strArr2.length) {
                                    str2 = strArr2[i5];
                                    if (we0.a(arrayList3)) {
                                        if (str2 != null) {
                                            i6 = 0;
                                            while (true) {
                                                String[] strArr3 = we0.a;
                                                if (i6 < strArr3.length) {
                                                    if (!str2.equals(strArr3[i6])) {
                                                        i6++;
                                                    }
                                                }
                                            }
                                        }
                                        i6 = hb9.G9;
                                        hb9Var.N7 = i6;
                                        if (str != null) {
                                            if (hb9Var.r != null) {
                                                hb9Var.r = null;
                                                hb9Var.s = 1.0f;
                                            }
                                            while (true) {
                                                String[] strArr4 = we0.a;
                                                if (i8 >= strArr4.length) {
                                                    i8 = hb9.G9;
                                                } else if (!str.equals(strArr4[i8])) {
                                                    i8++;
                                                }
                                            }
                                            hb9Var.n = hb9.t(i8);
                                            en4 en4Var = hb9Var.c;
                                            if (en4Var != null) {
                                                ((sa9) en4Var.b).Z();
                                            }
                                        }
                                        hb9Var.invalidate();
                                    }
                                    wa9Var = sa9Var.e;
                                    if (wa9Var != null && !wa9Var.F) {
                                        if (wa9Var.E) {
                                            wa9Var.j();
                                            break;
                                        } else if (!wa9Var.y) {
                                            TLRPC.ShareTheme shareTheme = wa9Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                wa9Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (we0.a(arrayList3)) {
                            }
                            wa9Var = sa9Var.e;
                            if (wa9Var != null) {
                            }
                        }
                    }
                    str = null;
                    i5 = hb9Var.N7;
                    if (i5 >= 0) {
                    }
                    str2 = null;
                    if (we0.a(arrayList3)) {
                    }
                    wa9Var = sa9Var.e;
                    if (wa9Var != null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ w38(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
