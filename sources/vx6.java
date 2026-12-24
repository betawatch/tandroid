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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ vx6(yx2 yx2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = yx2Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.util.ArrayList, kp6] */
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
                uz6 uz6Var = (uz6) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                ArrayList arrayList5 = (ArrayList) this.h;
                kp6 kp6Var = (kp6) this.n;
                kp6 kp6Var2 = (kp6) this.r;
                uz6Var.getMessagesController().m4(arrayList2, z2);
                uz6Var.getMessagesController().f4(arrayList3, z2);
                int size = arrayList4.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList4.get(i);
                    if ((fc7.r1(message) instanceof TLRPC.TL_messageMediaDocument) || (fc7.r1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i2++;
                    }
                    int i3 = i2;
                    arrayList5.add(new fc7(uz6Var.currentAccount, message, kp6Var, kp6Var2, false, i3 < 30));
                    i++;
                    i2 = i3;
                }
                bm.g3(new gy6(uz6Var, arrayList5, (byte) 0));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                yx2 yx2Var = (yx2) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                yx2Var.a0 = hashMap;
                yx2Var.Z = hashMap2;
                yx2Var.e = false;
                yx2Var.r = true;
                if (z3) {
                    yx2Var.h = true;
                }
                if (!yx2Var.x.isEmpty() && yx2Var.h) {
                    yx2Var.c(yx2Var.x, null, null, null);
                    yx2Var.x.clear();
                }
                bm.g3(new mx2(yx2Var, hashMap3, arrayList6, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new ex2(yx2Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                l61 l61Var = (l61) this.c;
                c cVar = (c) this.d;
                pb5 pb5Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                kb5 kb5Var = (kb5) this.f;
                TextView textView = (TextView) this.h;
                mf0 mf0Var = (mf0) this.n;
                TextView textView2 = (TextView) this.r;
                if (!z4) {
                    ArrayList arrayList7 = pb5Var.d;
                    int size2 = arrayList7.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj = arrayList7.get(i4);
                            i4++;
                            TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                            if (tonconnectsession2.id == tonconnectsession.id) {
                                kb5Var.e = tonconnectsession2;
                            }
                        }
                    }
                    TL_wallet.tonConnectSession tonconnectsession3 = kb5Var.e;
                    boolean z5 = (tonconnectsession3.manifest == null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing) ? false : true;
                    l61Var.setEnabled(z5 && !kb5Var.f);
                    TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                    if (tonconnectmanifest != null) {
                        str = null;
                        textView.setText(wi6.V(null, null, 2131742631, tonconnectmanifest.name));
                        TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                        if (webDocument != null) {
                            mf0Var.q(gu5.p(vbd.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = tonconnectsession3.manifest_error;
                    if (num == null) {
                        if (!z5) {
                            textView2.setText(wi6.M0((tonconnectsession3.closed || tonconnectsession3.closing) ? 2131742380 : 2131748448, str));
                            break;
                        } else {
                            pb5Var.getClass();
                            textView2.setText(wi6.M0(pb5.w(kb5Var) ? 2131742632 : 2131742634, str));
                            break;
                        }
                    } else {
                        textView2.setText(wi6.a0(str, str, 2131742390, num));
                        break;
                    }
                } else {
                    l61Var.setEnabled((!cVar.R() || cVar.A() == null || cVar.G() == null || l61Var.R) ? false : true);
                    break;
                }
                break;
            case 4:
                b97 b97Var = (b97) this.c;
                String str4 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str5 = (String) this.h;
                en7 en7Var = (en7) this.n;
                String str6 = (String) this.r;
                g97 g97Var = b97Var.W;
                if (str4.equals(b97Var.s0)) {
                    b97Var.v0 = 0;
                    if (z6 && tLObject == null) {
                        b97Var.T(false, user, str4, str5);
                    } else if (g97Var != null) {
                        g97Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z6 && tL_messages_botResults.cache_time != 0) {
                            en7Var.z1(str6, tL_messages_botResults);
                        }
                        b97Var.t0 = tL_messages_botResults.next_offset;
                        if (b97Var.U == null) {
                            b97Var.U = tL_messages_botResults.switch_pm;
                        }
                        b97Var.V = tL_messages_botResults.switch_webview;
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
                        if (b97Var.S == null || str5.length() == 0) {
                            b97Var.S = tL_messages_botResults.results;
                            b97Var.y0 = tL_messages_botResults.gallery;
                            z = false;
                        } else {
                            b97Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                b97Var.t0 = "";
                            }
                            z = true;
                        }
                        vn6 vn6Var = b97Var.q0;
                        if (vn6Var != null) {
                            bm.r(vn6Var);
                            r2 = 0;
                            b97Var.q0 = null;
                        } else {
                            r2 = 0;
                        }
                        b97Var.J = r2;
                        b97Var.B0 = r2;
                        b97Var.y = r2;
                        b97Var.E = r2;
                        b97Var.K = r2;
                        b97Var.R = r2;
                        b97Var.N = r2;
                        b97Var.O = r2;
                        b97Var.L = r2;
                        b97Var.Q = r2;
                        b97Var.p0 = false;
                        g97Var.a((b97Var.S.isEmpty() && b97Var.U == null && b97Var.V == null) ? false : true);
                        if (!z) {
                            b97Var.f();
                            break;
                        } else {
                            int i6 = (b97Var.U == null && b97Var.V == null) ? 0 : 1;
                            b97Var.g(((b97Var.S.size() - tL_messages_botResults.results.size()) + i6) - 1);
                            b97Var.p((b97Var.S.size() - tL_messages_botResults.results.size()) + i6, tL_messages_botResults.results.size());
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
                g16 g16Var = (g16) this.h;
                k0c k0cVar = (k0c) this.n;
                nv7 nv7Var = (nv7) this.r;
                linearLayout.removeAllViews();
                String lowerCase = editTextBoldCursor.getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = aic.n();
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
                            shc shcVar = (shc) obj2;
                            if (hashSet.contains(shcVar.a) && !arrayList8.contains(shcVar.a)) {
                                arrayList8.add(shcVar.a);
                            }
                        }
                    } else {
                        str2 = null;
                    }
                    ArrayList o = aic.o(str2);
                    int size4 = o.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = o.get(i8);
                        i8++;
                        shc shcVar2 = (shc) obj3;
                        ArrayList arrayList9 = o;
                        String str8 = shcVar2.a;
                        if (str8 != null && !arrayList8.contains(str8)) {
                            arrayList8.add(shcVar2.a);
                        }
                        o = arrayList9;
                    }
                    int size5 = arrayList8.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        Object obj4 = arrayList8.get(i9);
                        i9++;
                        String str9 = (String) obj4;
                        String H0 = qgc.H0(str9);
                        if (H0 == null) {
                            H0 = str9;
                            arrayList = arrayList8;
                            str3 = H0;
                        } else {
                            ArrayList arrayList10 = arrayList8;
                            str3 = str9;
                            arrayList = arrayList10;
                        }
                        d9f.a(g16Var, linearLayout, k0cVar, str3, H0, z7, hashSet, str7, nv7Var);
                        hashSet2.add(str3);
                        arrayList8 = arrayList;
                    }
                    if (!arrayList8.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), k0cVar), n6f.o(-1, 8));
                    }
                }
                int size6 = n.size();
                int i10 = 0;
                while (i10 < size6) {
                    Object obj5 = n.get(i10);
                    i10++;
                    shc shcVar3 = (shc) obj5;
                    if (!lowerCase.isEmpty() || !hashSet2.contains(shcVar3.a)) {
                        if (!lowerCase.isEmpty()) {
                            String str10 = shcVar3.b;
                            String lowerCase2 = str10 == null ? "" : str10.toLowerCase();
                            String str11 = shcVar3.c;
                            String lowerCase3 = str11 == null ? "" : str11.toLowerCase();
                            if (!lowerCase2.contains(lowerCase)) {
                                if (!lowerCase3.contains(lowerCase)) {
                                    String str12 = shcVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase)) {
                                    }
                                }
                            }
                        }
                        d9f.a(g16Var, linearLayout, k0cVar, shcVar3.a, shcVar3.b, z7, hashSet, str7, nv7Var);
                    }
                }
                break;
            default:
                pia piaVar = (pia) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z8 = this.b;
                fc7 fc7Var = (fc7) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                zv1 zv1Var = (zv1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.E = password;
                    TwoStepVerificationActivity.f0(password);
                    piaVar.m0(z8, fc7Var, keyboardButtonProto, twoStepVerificationActivity.e0(), twoStepVerificationActivity, zv1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vx6(pia piaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, fc7 fc7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, zv1 zv1Var) {
        this.a = (byte) 6;
        this.c = piaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = fc7Var;
        this.n = keyboardButtonProto;
        this.r = zv1Var;
    }

    public /* synthetic */ vx6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ vx6(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public /* synthetic */ vx6(boolean z, l61 l61Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, kb5 kb5Var, TextView textView, mf0 mf0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = l61Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = kb5Var;
        this.h = textView;
        this.n = mf0Var;
        this.r = textView2;
    }
}
