// default package

import android.hardware.Camera;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraInfo;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ x37(j03 j03Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = j03Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.util.ArrayList, mv6] */
    /* JADX WARN: Type inference failed for: r2v45 */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        boolean z;
        ?? r2;
        String str2;
        String str3;
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                x57 x57Var = (x57) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                ArrayList arrayList5 = (ArrayList) this.h;
                mv6 mv6Var = (mv6) this.n;
                mv6 mv6Var2 = (mv6) this.r;
                x57Var.getMessagesController().o4(arrayList2, z2);
                x57Var.getMessagesController().h4(arrayList3, z2);
                int size = arrayList4.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList4.get(i);
                    if ((fi7.r1(message) instanceof TLRPC.TL_messageMediaDocument) || (fi7.r1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i2++;
                    }
                    int i3 = i2;
                    arrayList5.add(new fi7(x57Var.currentAccount, message, mv6Var, mv6Var2, false, i3 < 30));
                    i++;
                    i2 = i3;
                }
                cn.g3(new i47(x57Var, arrayList5, (byte) 0));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                j03 j03Var = (j03) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                j03Var.d0 = hashMap;
                j03Var.c0 = hashMap2;
                j03Var.e = false;
                j03Var.r = true;
                if (z3) {
                    j03Var.h = true;
                }
                if (!j03Var.x.isEmpty() && j03Var.h) {
                    j03Var.c(j03Var.x, null, null, null);
                    j03Var.x.clear();
                }
                cn.g3(new wz2(j03Var, hashMap3, arrayList6, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new oz2(j03Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                f81 f81Var = (f81) this.c;
                c cVar = (c) this.d;
                fh5 fh5Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                ah5 ah5Var = (ah5) this.f;
                TextView textView = (TextView) this.h;
                yg0 yg0Var = (yg0) this.n;
                TextView textView2 = (TextView) this.r;
                if (!z4) {
                    ArrayList arrayList7 = fh5Var.d;
                    int size2 = arrayList7.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj = arrayList7.get(i4);
                            i4++;
                            TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                            if (tonconnectsession2.id == tonconnectsession.id) {
                                ah5Var.e = tonconnectsession2;
                            }
                        }
                    }
                    TL_wallet.tonConnectSession tonconnectsession3 = ah5Var.e;
                    boolean z5 = (tonconnectsession3.manifest == null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing) ? false : true;
                    f81Var.setEnabled(z5 && !ah5Var.f);
                    TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                    if (tonconnectmanifest != null) {
                        str = null;
                        textView.setText(xo6.V(null, null, 2131742600, tonconnectmanifest.name));
                        TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                        if (webDocument != null) {
                            yg0Var.q(xz5.p(kld.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = tonconnectsession3.manifest_error;
                    if (num == null) {
                        if (!z5) {
                            textView2.setText(xo6.M0((tonconnectsession3.closed || tonconnectsession3.closing) ? 2131742349 : 2131748415, str));
                            break;
                        } else {
                            fh5Var.getClass();
                            textView2.setText(xo6.M0(fh5.w(ah5Var) ? 2131742601 : 2131742603, str));
                            break;
                        }
                    } else {
                        textView2.setText(xo6.a0(str, str, 2131742359, num));
                        break;
                    }
                } else {
                    f81Var.setEnabled((!cVar.R() || cVar.A() == null || cVar.G() == null || f81Var.U) ? false : true);
                    break;
                }
                break;
            case 4:
                cf7 cf7Var = (cf7) this.c;
                String str4 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str5 = (String) this.h;
                et7 et7Var = (et7) this.n;
                String str6 = (String) this.r;
                hf7 hf7Var = cf7Var.Z;
                if (str4.equals(cf7Var.v0)) {
                    cf7Var.y0 = 0;
                    if (z6 && tLObject == null) {
                        cf7Var.T(false, user, str4, str5);
                    } else if (hf7Var != null) {
                        hf7Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z6 && tL_messages_botResults.cache_time != 0) {
                            et7Var.z1(str6, tL_messages_botResults);
                        }
                        cf7Var.w0 = tL_messages_botResults.next_offset;
                        if (cf7Var.X == null) {
                            cf7Var.X = tL_messages_botResults.switch_pm;
                        }
                        cf7Var.Y = tL_messages_botResults.switch_webview;
                        int i5 = 0;
                        while (i5 < tL_messages_botResults.results.size()) {
                            TLRPC.BotInlineResult botInlineResult = tL_messages_botResults.results.get(i5);
                            if (!(botInlineResult.document instanceof TLRPC.TL_document) && !(botInlineResult.photo instanceof TLRPC.TL_photo) && !"game".equals(botInlineResult.type) && botInlineResult.content == null && (botInlineResult.send_message instanceof TLRPC.TL_botInlineMessageMediaAuto)) {
                                tL_messages_botResults.results.remove(i5);
                                i5--;
                            }
                            botInlineResult.query_id = tL_messages_botResults.query_id;
                            i5++;
                        }
                        if (cf7Var.V == null || str5.length() == 0) {
                            cf7Var.V = tL_messages_botResults.results;
                            cf7Var.B0 = tL_messages_botResults.gallery;
                            z = false;
                        } else {
                            cf7Var.V.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                cf7Var.w0 = "";
                            }
                            z = true;
                        }
                        yt6 yt6Var = cf7Var.t0;
                        if (yt6Var != null) {
                            cn.r(yt6Var);
                            r2 = 0;
                            cf7Var.t0 = null;
                        } else {
                            r2 = 0;
                        }
                        cf7Var.M = r2;
                        cf7Var.E0 = r2;
                        cf7Var.y = r2;
                        cf7Var.H = r2;
                        cf7Var.N = r2;
                        cf7Var.U = r2;
                        cf7Var.Q = r2;
                        cf7Var.R = r2;
                        cf7Var.O = r2;
                        cf7Var.T = r2;
                        cf7Var.s0 = false;
                        hf7Var.a((cf7Var.V.isEmpty() && cf7Var.X == null && cf7Var.Y == null) ? false : true);
                        if (!z) {
                            cf7Var.f();
                            break;
                        } else {
                            int i6 = (cf7Var.X == null && cf7Var.Y == null) ? 0 : 1;
                            cf7Var.g(((cf7Var.V.size() - tL_messages_botResults.results.size()) + i6) - 1);
                            cf7Var.p((cf7Var.V.size() - tL_messages_botResults.results.size()) + i6, tL_messages_botResults.results.size());
                            break;
                        }
                    }
                }
                break;
            case 5:
                LinearLayout linearLayout = (LinearLayout) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                String str7 = (String) this.e;
                boolean z7 = this.b;
                HashSet hashSet = (HashSet) this.f;
                g76 g76Var = (g76) this.h;
                h8c h8cVar = (h8c) this.n;
                x18 x18Var = (x18) this.r;
                linearLayout.removeAllViews();
                String lowerCase = editTextBoldCursor.getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = hqc.n();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(str7);
                    if (z7) {
                        int size3 = n.size();
                        int i7 = 0;
                        str2 = null;
                        while (i7 < size3) {
                            Object obj2 = n.get(i7);
                            i7++;
                            zpc zpcVar = (zpc) obj2;
                            if (hashSet.contains(zpcVar.a) && !arrayList8.contains(zpcVar.a)) {
                                arrayList8.add(zpcVar.a);
                            }
                        }
                    } else {
                        str2 = null;
                    }
                    ArrayList o = hqc.o(str2);
                    int size4 = o.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = o.get(i8);
                        i8++;
                        zpc zpcVar2 = (zpc) obj3;
                        ArrayList arrayList9 = o;
                        String str8 = zpcVar2.a;
                        if (str8 != null && !arrayList8.contains(str8)) {
                            arrayList8.add(zpcVar2.a);
                        }
                        o = arrayList9;
                    }
                    int size5 = arrayList8.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        Object obj4 = arrayList8.get(i9);
                        i9++;
                        String str9 = (String) obj4;
                        String H0 = voc.H0(str9);
                        if (H0 == null) {
                            H0 = str9;
                            arrayList = arrayList8;
                            str3 = H0;
                        } else {
                            ArrayList arrayList10 = arrayList8;
                            str3 = str9;
                            arrayList = arrayList10;
                        }
                        ejf.a(g76Var, linearLayout, h8cVar, str3, H0, z7, hashSet, str7, x18Var);
                        hashSet2.add(str3);
                        arrayList8 = arrayList;
                    }
                    if (!arrayList8.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), h8cVar), mgf.o(-1, 8));
                    }
                }
                int size6 = n.size();
                int i10 = 0;
                while (i10 < size6) {
                    Object obj5 = n.get(i10);
                    i10++;
                    zpc zpcVar3 = (zpc) obj5;
                    if (!lowerCase.isEmpty() || !hashSet2.contains(zpcVar3.a)) {
                        if (!lowerCase.isEmpty()) {
                            String str10 = zpcVar3.b;
                            String lowerCase2 = str10 == null ? "" : str10.toLowerCase();
                            String str11 = zpcVar3.c;
                            String lowerCase3 = str11 == null ? "" : str11.toLowerCase();
                            if (!lowerCase2.contains(lowerCase)) {
                                if (!lowerCase3.contains(lowerCase)) {
                                    String str12 = zpcVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase)) {
                                    }
                                }
                            }
                        }
                        ejf.a(g76Var, linearLayout, h8cVar, zpcVar3.a, zpcVar3.b, z7, hashSet, str7, x18Var);
                    }
                }
                break;
            default:
                eqa eqaVar = (eqa) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z8 = this.b;
                fi7 fi7Var = (fi7) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                yx1 yx1Var = (yx1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    eqaVar.m0(z8, fi7Var, keyboardButtonProto, twoStepVerificationActivity.l0(), twoStepVerificationActivity, yx1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ x37(eqa eqaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, fi7 fi7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, yx1 yx1Var) {
        this.a = (byte) 6;
        this.c = eqaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = fi7Var;
        this.n = keyboardButtonProto;
        this.r = yx1Var;
    }

    public /* synthetic */ x37(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = serializable;
        this.b = z;
        this.e = obj2;
        this.f = obj3;
        this.h = serializable2;
        this.n = obj4;
        this.r = obj5;
    }

    public /* synthetic */ x37(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = serializable;
        this.h = obj4;
        this.n = obj5;
        this.r = obj6;
    }

    public /* synthetic */ x37(boolean z, f81 f81Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, ah5 ah5Var, TextView textView, yg0 yg0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = f81Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = ah5Var;
        this.h = textView;
        this.n = yg0Var;
        this.r = textView2;
    }
}
