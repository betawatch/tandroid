// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.widget.ImageView;
import androidx.car.app.IOnDoneCallback;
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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yf8(fm8 fm8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 8;
        this.b = fm8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    private final void a() {
        we6 we6Var = (we6) this.b;
        bq9 bq9Var = (bq9) this.c;
        String str = (String) this.d;
        if (we6Var != null) {
            try {
                if (((gf6) we6Var).b.compareTo(ve6.c) >= 0) {
                    bq9Var.a();
                    return;
                }
            } catch (u51 e) {
                Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str), e);
                return;
            }
        }
        Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + bq9Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:352:0x08e7, code lost:
    
        if (r10 != 2) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x08f1, code lost:
    
        if (r10 == 3) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x08f7, code lost:
    
        if (r1.Q == 2) goto L310;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x091d  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0954 A[LOOP:6: B:375:0x094f->B:377:0x0954, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x095e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x090b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00eb  */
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
        rm rmVar;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        hg9 hg9Var;
        String str;
        int i5;
        String str2;
        xf9 xf9Var;
        int i6;
        int i7;
        byte b = 4;
        ow1 ow1Var = null;
        boolean z = true;
        byte b2 = 0;
        int i8 = 0;
        switch (this.a) {
            case 0:
                bg8 bg8Var = (bg8) this.b;
                byte[] bArr = (byte[]) this.c;
                String str3 = (String) this.d;
                SecureRandom secureRandom = Utilities.b;
                lg8 lg8Var = bg8Var.e;
                secureRandom.setSeed(lg8Var.N.secure_random);
                TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
                TL_account.Password password = lg8Var.N;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    updatepasswordsettings.password = q8a.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                }
                updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
                byte[] r1 = lg8.r1();
                lg8Var.g1 = r1;
                lg8Var.f1 = Utilities.g(Utilities.o(32L, r1));
                TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = lg8Var.N.new_secure_algo;
                if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                    TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                    byte[] m = Utilities.m(cm.j1(str3), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                    lg8Var.i1 = m;
                    byte[] bArr2 = new byte[32];
                    System.arraycopy(m, 0, bArr2, 0, 32);
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(lg8Var.i1, 32, bArr3, 0, 16);
                    byte[] bArr4 = lg8Var.g1;
                    Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
                    updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
                    TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
                    TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
                    tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
                    tL_secureSecretSettings.secure_secret = lg8Var.g1;
                    tL_secureSecretSettings.secure_secret_id = lg8Var.f1;
                    passwordinputsettings.flags |= 4;
                }
                i = ((e) lg8Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(updatepasswordsettings, new xf8(bg8Var, b2));
                break;
            case 1:
                hg8 hg8Var = (hg8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
                int i9 = hg8Var.P;
                lg8 lg8Var2 = hg8Var.U;
                lg8Var2.I1();
                hg8Var.N = false;
                if (tL_error == null) {
                    hg8Var.r();
                    hg8Var.q();
                    lg8Var2.F1.c(lg8Var2.I, (String) lg8Var2.w1.get("phone"), null, null, null, null, null, null, null, null, new ye8(lg8Var2, (byte) 6), null);
                    break;
                } else {
                    hg8Var.O = tL_error.text;
                    if (i9 == 3) {
                        int i10 = hg8Var.Q;
                        i2 = 4;
                        if (i10 != 4) {
                        }
                        hg8Var.p();
                        if (i9 == 2) {
                            cm.B3(true);
                            v18.e().a(hg8Var, v18.l4);
                        } else if (i9 == 3) {
                            cm.A3(true);
                            v18.e().a(hg8Var, v18.m4);
                        }
                        hg8Var.M = true;
                        if (i9 != 3) {
                            i4 = ((e) lg8Var2).currentAccount;
                            ek.c0(i4, tL_error, lg8Var2, verifyphone, new Object[0]);
                        }
                        lg8Var2.Y1(true, false);
                        if (!tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            i3 = 0;
                            while (true) {
                                editTextBoldCursorArr = hg8Var.d;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    editTextBoldCursorArr[0].requestFocus();
                                    break;
                                } else {
                                    editTextBoldCursorArr[i3].setText("");
                                    i3++;
                                }
                            }
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            hg8Var.c(true);
                            lg8Var2.V1(null, 0, true);
                            break;
                        }
                    } else {
                        i2 = 4;
                    }
                    if (i9 == 2) {
                        int i11 = hg8Var.Q;
                        if (i11 != i2) {
                        }
                        hg8Var.p();
                        if (i9 == 2) {
                        }
                        hg8Var.M = true;
                        if (i9 != 3) {
                        }
                        lg8Var2.Y1(true, false);
                        if (!tL_error.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        i3 = 0;
                        while (true) {
                            editTextBoldCursorArr = hg8Var.d;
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
                    hg8Var.M = true;
                    if (i9 != 3) {
                    }
                    lg8Var2.Y1(true, false);
                    if (!tL_error.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    i3 = 0;
                    while (true) {
                        editTextBoldCursorArr = hg8Var.d;
                        if (i3 >= editTextBoldCursorArr.length) {
                        }
                        editTextBoldCursorArr[i3].setText("");
                        i3++;
                    }
                }
                break;
            case 2:
                p pVar = (p) this.b;
                TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = (TLRPC.TL_payments_validatedRequestedInfo) this.c;
                j18 j18Var = (j18) this.d;
                pVar.getClass();
                pVar.I0 = tL_payments_validatedRequestedInfo;
                j18Var.run();
                pVar.R0(false);
                pVar.V0(true, false);
                break;
            case 3:
                ((p) this.b).t0((TL_account.Password) this.d, (byte[]) this.c);
                break;
            case 4:
                ((p) this.b).C0((TLRPC.TL_error) this.c, (TLRPC.TL_payments_sendPaymentForm) this.d);
                break;
            case 5:
                dl8 dl8Var = (dl8) this.b;
                vk9 vk9Var = (vk9) this.c;
                View view = (View) this.d;
                xl8 xl8Var = dl8Var.a;
                xl8Var.Y2 = true;
                wl8 wl8Var = xl8Var.s1;
                ImageReceiver imageReceiver2 = xl8Var.P2;
                boolean[] zArr2 = {false};
                znb znbVar = xl8Var.i0;
                znbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new ql(znbVar, (byte) 2)).setDuration(150L).start();
                int M = cm.M(8.0f);
                znb znbVar2 = new znb(xl8Var.getContext(), xl8Var.b1);
                xl8Var.i0 = znbVar2;
                znbVar2.setPadding(M, M, M, M);
                xl8Var.h0.addView(xl8Var.i0, zdf.e(40, 40, 3));
                rm rmVar2 = xl8Var.S2;
                if (rmVar2 != null) {
                    rmVar2.o(xl8Var);
                    xl8Var.S2 = null;
                }
                tm tmVar = xl8Var.Q2;
                if (tmVar != null) {
                    tmVar.d(xl8Var);
                    xl8Var.Q2 = null;
                }
                xl8Var.T2 = false;
                if (vk9Var.g != 0) {
                    xl8Var.T2 = true;
                    rm rmVar3 = new rm(2, xl8Var.g2, vk9Var.g);
                    xl8Var.S2 = rmVar3;
                    rmVar3.b(xl8Var);
                } else if (vk9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(xl8Var.g2).r.get(vk9Var.f)) != null) {
                    xl8Var.R2.X(null, null, qy5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document3 = tL_availableReaction.around_animation;
                    String a = rk9.a();
                    qy5 b3 = qy5.b(document3);
                    zArr = zArr2;
                    f = 0.0f;
                    imageReceiver2.c0(b3, a, null, null, null, 0);
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().J(0, false, true);
                    }
                    xl8Var.i0.setReaction(vk9Var);
                    if (xl8Var.h1) {
                        TL_stories.StoryItem storyItem2 = wl8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new TL_stories.TL_storyViews();
                            }
                            TL_stories.StoryItem storyItem3 = wl8Var.a;
                            TL_stories.StoryViews storyViews = storyItem3.views;
                            storyViews.reactions_count++;
                            yk9.b(null, storyItem3.sent_reaction, storyViews);
                            xl8Var.c1(true);
                        }
                    }
                    if (vk9Var.g != 0 && (rmVar = xl8Var.i0.f) != null) {
                        tm a2 = tm.a(rmVar, false, true);
                        xl8Var.Q2 = a2;
                        a2.f(xl8Var);
                    }
                    xl8Var.w1.i0(xl8Var.f1, wl8Var.a, vk9Var);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    xl8Var.getLocationInWindow(iArr2);
                    xl8Var.a3 = iArr[0] - iArr2[0];
                    xl8Var.b3 = iArr[1] - iArr2[1];
                    xl8Var.c3 = view.getMeasuredHeight();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    xl8Var.Z2 = f;
                    xl8Var.invalidate();
                    znb znbVar3 = xl8Var.i0;
                    znbVar3.setAllowDrawReaction(false);
                    imageReceiver = znbVar3.e;
                    if (vk9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) l47.d0(ztc.w0).r.get(vk9Var.f)) != null) {
                        imageReceiver.c0(qy5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                        imageReceiver.L(0);
                    }
                    ofFloat.addUpdateListener(new il(dl8Var, ofFloat, zArr, (byte) 4));
                    ofFloat.addListener(new k8(dl8Var, zArr, znbVar3, (byte) 10));
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                    xl8Var.Q0(false);
                    break;
                }
                zArr = zArr2;
                f = 0.0f;
                xl8Var.i0.setReaction(vk9Var);
                if (xl8Var.h1) {
                }
                if (vk9Var.g != 0) {
                    tm a22 = tm.a(rmVar, false, true);
                    xl8Var.Q2 = a22;
                    a22.f(xl8Var);
                }
                xl8Var.w1.i0(xl8Var.f1, wl8Var.a, vk9Var);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                int[] iArr22 = new int[2];
                xl8Var.getLocationInWindow(iArr22);
                xl8Var.a3 = iArr3[0] - iArr22[0];
                xl8Var.b3 = iArr3[1] - iArr22[1];
                xl8Var.c3 = view.getMeasuredHeight();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                xl8Var.Z2 = f;
                xl8Var.invalidate();
                znb znbVar32 = xl8Var.i0;
                znbVar32.setAllowDrawReaction(false);
                imageReceiver = znbVar32.e;
                if (vk9Var.g == 0) {
                    imageReceiver.c0(qy5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                    imageReceiver.L(0);
                }
                ofFloat2.addUpdateListener(new il(dl8Var, ofFloat2, zArr, (byte) 4));
                ofFloat2.addListener(new k8(dl8Var, zArr, znbVar32, (byte) 10));
                ofFloat2.setDuration(220L);
                ofFloat2.start();
                xl8Var.Q0(false);
                break;
            case 6:
                inb inbVar = (inb) this.b;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.c;
                yvc yvcVar = (yvc) this.d;
                while (b2 < inbVar.i.size()) {
                    ug7 ug7Var = (ug7) inbVar.i.get(b2);
                    if (ug7Var != null && (storyItem = ug7Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        yvcVar.a(document2);
                        break;
                    } else {
                        b2++;
                    }
                }
                yvcVar.a(null);
                break;
            case 7:
                sl8 sl8Var = (sl8) this.b;
                y93 y93Var = (y93) this.c;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.d;
                xl8 xl8Var2 = sl8Var.x;
                ek.P(xl8Var2.getContext(), null, y93Var, new xj8((Object) sl8Var, (Object) storyItem5, (Object) y93Var, (byte) (z ? 1 : 0)));
                sl8 sl8Var2 = xl8Var2.X0;
                if (sl8Var2 != null) {
                    sl8Var2.a();
                    break;
                }
                break;
            case 8:
                fm8 fm8Var = (fm8) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error2 == null) {
                    fm8Var.q1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = ep7.s1(fm8Var.a).N0(fm8Var.o1);
                    if (N0 != null) {
                        N0.exported_invite = fm8Var.q1;
                    }
                    fm8Var.n1.setLink(fm8Var.q1.link);
                }
                fm8Var.p1 = false;
                break;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                hp8 hp8Var = (hp8) this.d;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.E4.e0(bitmap);
                photoViewer.v5.setUndoCutState(true);
                photoViewer.k2(true, true);
                cm.r(hp8Var);
                cm.g3(hp8Var, 800L);
                break;
            case 10:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                sy5 sy5Var = (sy5) this.c;
                String str4 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                sy5Var.a();
                if (str4.equals(photoViewer2.E4.U)) {
                    photoViewer2.y4 = (byte) 2;
                    photoViewer2.z4 = str4;
                    break;
                }
                break;
            case 11:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                bq8 bq8Var = (bq8) this.d;
                Drawable[] drawableArr3 = PhotoViewer.i9;
                if (!zArr3[0]) {
                    ImageView imageView = photoViewer3.A3;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    SurfaceView surfaceView = photoViewer3.G2;
                    if (surfaceView != null) {
                        surfaceView.setVisibility(4);
                    }
                    zArr3[0] = true;
                    bq8Var.run();
                    break;
                }
                break;
            case 12:
                as8 as8Var = (as8) this.b;
                as8 as8Var2 = (as8) this.c;
                int[] iArr4 = (int[]) this.d;
                PhotoViewer photoViewer4 = as8Var.d;
                if (photoViewer4.H != null && as8Var2 == photoViewer4.H8) {
                    photoViewer4.H8 = null;
                    photoViewer4.A8 = iArr4[5];
                    photoViewer4.s8 = iArr4[4];
                    photoViewer4.t8 = iArr4[7];
                    float f2 = photoViewer4.q8 / 8;
                    PhotoViewer photoViewer5 = as8Var.d;
                    photoViewer4.B8 = (long) ((f2 * photoViewer5.s8) / 1000.0f);
                    boolean z2 = photoViewer5.u8;
                    PhotoViewer photoViewer6 = as8Var.d;
                    if (z2) {
                        photoViewer6.l8 = iArr4[8];
                        photoViewer6.S2();
                        if (as8Var.d.i8 > as8Var.d.j8 - 1) {
                            PhotoViewer photoViewer7 = as8Var.d;
                            photoViewer7.i8 = photoViewer7.j8 - 1;
                        }
                        PhotoViewer photoViewer8 = as8Var.d;
                        if (!photoViewer8.L4) {
                            vxc vxcVar = photoViewer8.n1;
                            boolean z3 = photoViewer8.j8 > 1;
                            PhotoViewer photoViewer9 = as8Var.d;
                            vxcVar.a(Math.min(photoViewer9.o8, as8Var.d.p8), z3, photoViewer9.r);
                        }
                        if (g31.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(as8Var.d.j8);
                            sb.append(" w = ");
                            sb.append(as8Var.d.m8);
                            sb.append(" h = ");
                            sb.append(as8Var.d.n8);
                            sb.append(" r = ");
                            y40.q(as8Var.d.l8, sb);
                        }
                        as8Var.d.Y7.invalidate();
                    } else {
                        if (!photoViewer6.L4) {
                            photoViewer6.n1.a(Math.min(photoViewer6.o8, as8Var.d.p8), false, photoViewer6.r);
                        }
                        as8Var.d.j8 = 0;
                    }
                    as8Var.d.P2();
                    as8Var.d.J2();
                    break;
                }
                break;
            case 13:
                rv rvVar = (rv) this.b;
                String str5 = (String) this.d;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.c;
                yr8 yr8Var = (yr8) rvVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str5).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + yr8Var.x).put("platform", "DESKTOP"))).put("videoId", yr8Var.x).toString().getBytes("UTF-8"));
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
                                if (yr8Var.L == 0) {
                                    yr8Var.s = optString;
                                    break;
                                } else {
                                    yr8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr5, 0, read);
                        }
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
                break;
            case 14:
                iv8 iv8Var = (iv8) this.b;
                x0d x0dVar = (x0d) this.c;
                kyc kycVar = (kyc) this.d;
                ew4 ew4Var = iv8Var.c;
                ew4Var.getClass();
                x0dVar.k0(new z0d(kycVar, ew4Var));
                break;
            case 15:
                xx8 xx8Var = (xx8) this.b;
                zw1 zw1Var = (zw1) this.c;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                ug7 ug7Var2 = xx8Var.L;
                byte[] bArr6 = pollAnswer.option;
                if (ug7Var2 != null && (message = ug7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    ug7.B0(message);
                    ow1Var = new ow1();
                    ow1Var.a = ug7Var2;
                    ow1Var.b = -1;
                    ow1Var.c = -1;
                    ow1Var.h = true;
                    ow1Var.e = bArr6;
                    ow1Var.f();
                }
                zw1Var.kc(ug7Var2, ow1Var);
                xx8Var.b(false);
                break;
            case 16:
                jy8 jy8Var = (jy8) this.b;
                iy8 iy8Var = (iy8) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (jy8Var.isShowing()) {
                    jy8Var.t1.remove(iy8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        ep7.s1(jy8Var.a).k4(tL_messages_votesList.users, false);
                        iy8Var.b.addAll(tL_messages_votesList.votes);
                        iy8Var.c = tL_messages_votesList.next_offset;
                        jy8Var.x0(null);
                        jy8Var.l1.X(true);
                        break;
                    }
                }
                break;
            case 17:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                premiumPreviewFragment.getClass();
                if (tL_error3 != null) {
                    d51.e0(tL_error3);
                    break;
                } else if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    cyb.v(null, 2131743401, d51.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 18:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.d;
                RectF rectF = ProfileActivity.v7;
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    TLRPC.User user = (TLRPC.User) arrayList.get(i12);
                    if (!hashSet.contains(Long.valueOf(user.id))) {
                        TLRPC.ChatFull chatFull = profileActivity.y2;
                        if (chatFull.participants == null) {
                            chatFull.participants = new TLRPC.TL_chatParticipants();
                        }
                        if (dg2.T(profileActivity.I2)) {
                            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                            TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                            tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                            tL_channelParticipant.inviter_id = profileActivity.getUserConfig().e();
                            tL_chatChannelParticipant.channelParticipant.peer = new TLRPC.TL_peerUser();
                            TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                            channelParticipant.peer.user_id = user.id;
                            channelParticipant.date = profileActivity.getConnectionsManager().getCurrentTime();
                            tL_chatChannelParticipant.user_id = user.id;
                            profileActivity.y2.participants.participants.add(tL_chatChannelParticipant);
                        } else {
                            TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                            tL_chatParticipant.user_id = user.id;
                            tL_chatParticipant.inviter_id = ztc.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.y2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity.y2.participants_count++;
                        profileActivity.getMessagesController().j4(user, false, false);
                    }
                }
                profileActivity.r4(true, false);
                break;
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str6 = (String) this.d;
                String str7 = (String) this.c;
                RectF rectF2 = ProfileActivity.v7;
                if (cm.g(str6)) {
                    d51.b0(profileActivity2).i(str7).j();
                    break;
                }
                break;
            case 20:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                ss1 ss1Var = (ss1) this.c;
                zw1 zw1Var2 = (zw1) this.d;
                RectF rectF3 = ProfileActivity.v7;
                za2 za2Var = ss1Var.e;
                ViewGroup viewGroup = (ViewGroup) zw1Var2.fragmentView;
                RectF rectF4 = s3d.h;
                s3d.c(za2Var, viewGroup, rectF4);
                profileActivity3.F6 = rectF4.left;
                profileActivity3.k2();
                break;
            case 21:
                d51.D((ci1) this.b, (TLRPC.User) this.c, ((TLRPC.Chat) this.d).title).j();
                break;
            case 22:
                mxa mxaVar = (mxa) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                e eVar = (e) this.d;
                mxaVar.M = -1;
                if (tL_error4 != null) {
                    d51.b0(eVar).g0(tL_error4, false);
                    break;
                }
                break;
            case 23:
                aa9 aa9Var = (aa9) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                o75 o75Var = (o75) this.d;
                if (!aa9Var.d && savedStarGift.pinned_to_top && !savedStarGift.unsaved) {
                    o75Var.d(false, true);
                    aa9Var.e.r(savedStarGift, false, false);
                }
                savedStarGift.unsaved = !savedStarGift.unsaved;
                o75Var.i(savedStarGift, true, aa9Var.d);
                aa9Var.a.e.n(savedStarGift, savedStarGift.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = aa9Var.e.h(savedStarGift);
                savestargift.unsave = savedStarGift.unsaved;
                ConnectionsManager.getInstance(aa9Var.b).sendRequest(savestargift, null);
                break;
            case 24:
                aa9 aa9Var2 = (aa9) this.b;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.c;
                y56 y56Var = (y56) this.d;
                mxa mxaVar2 = aa9Var2.a;
                mxaVar2.e.k(aa9Var2.e.d, savedStarGift2);
                y56Var.v();
                mxaVar2.r();
                TL_stars.TL_starGiftCollection c = mxaVar2.e.c(aa9Var2.e.d);
                if (c != null) {
                    d51.b0(mxaVar2.a).R(savedStarGift2.gift.getDocument(), cm.V2(on6.a0(null, null, 2131749961, pcb.q1(savedStarGift2.gift), c.title))).j();
                    break;
                }
                break;
            case 25:
                sb9 sb9Var = (sb9) this.b;
                sb9Var.Y = new mb9((e) this.c, (TL_wallet.card) this.d, b2);
                sb9Var.dismiss();
                break;
            case 26:
                tf9 tf9Var = (tf9) this.b;
                qe9 qe9Var = (qe9) this.c;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = qe9Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (hg9Var = tf9Var.d) != null && !tf9Var.isFinished) {
                    fg9 fg9Var = hg9Var.n;
                    if (fg9Var != null && fg9Var.a == 0 && (i7 = fg9Var.f) >= 0) {
                        String[] strArr = hf0.a;
                        if (i7 < strArr.length) {
                            str = strArr[i7];
                            i5 = hg9Var.Q7;
                            if (i5 >= 0) {
                                String[] strArr2 = hf0.a;
                                if (i5 < strArr2.length) {
                                    str2 = strArr2[i5];
                                    if (hf0.a(arrayList3)) {
                                        if (str2 != null) {
                                            i6 = 0;
                                            while (true) {
                                                String[] strArr3 = hf0.a;
                                                if (i6 < strArr3.length) {
                                                    if (!str2.equals(strArr3[i6])) {
                                                        i6++;
                                                    }
                                                }
                                            }
                                            hg9Var.Q7 = i6;
                                            if (str != null) {
                                                if (hg9Var.r != null) {
                                                    hg9Var.r = null;
                                                    hg9Var.s = 1.0f;
                                                }
                                                while (true) {
                                                    String[] strArr4 = hf0.a;
                                                    if (i8 >= strArr4.length) {
                                                        i8 = hg9.J9;
                                                    } else if (!str.equals(strArr4[i8])) {
                                                        i8++;
                                                    }
                                                }
                                                hg9Var.n = hg9.t(i8);
                                                d99 d99Var = hg9Var.c;
                                                if (d99Var != null) {
                                                    ((tf9) d99Var.b).g0();
                                                }
                                            }
                                            hg9Var.invalidate();
                                        }
                                        i6 = hg9.J9;
                                        hg9Var.Q7 = i6;
                                        if (str != null) {
                                        }
                                        hg9Var.invalidate();
                                    }
                                    xf9Var = tf9Var.e;
                                    if (xf9Var != null && !xf9Var.I) {
                                        if (xf9Var.H) {
                                            xf9Var.j();
                                            break;
                                        } else if (!xf9Var.y) {
                                            TLRPC.ShareTheme shareTheme = xf9Var.L;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                xf9Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (hf0.a(arrayList3)) {
                            }
                            xf9Var = tf9Var.e;
                            if (xf9Var != null) {
                            }
                        }
                    }
                    str = null;
                    i5 = hg9Var.Q7;
                    if (i5 >= 0) {
                    }
                    str2 = null;
                    if (hf0.a(arrayList3)) {
                    }
                    xf9Var = tf9Var.e;
                    if (xf9Var != null) {
                    }
                }
                break;
            case 27:
                hg9 hg9Var2 = (hg9) this.b;
                eg9 eg9Var = (eg9) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!eg9Var.G && bitmap2 != null) {
                    eg9Var.D = bitmap2;
                    hg9Var2.invalidate();
                    break;
                }
                break;
            case 28:
                a();
                break;
            default:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str8 = (String) this.d;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new xj8(iOnDoneCallback, ((bq9) this.c).a(), str8, b));
                    break;
                } catch (RuntimeException e2) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e2);
                    nhc.n(e2);
                } catch (u51 e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    return;
                }
        }
    }

    public /* synthetic */ yf8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ yf8(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }
}
