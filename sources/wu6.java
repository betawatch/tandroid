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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ wu6(ix2 ix2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = ix2Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.util.ArrayList, lm6] */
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
                sw6 sw6Var = (sw6) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                ArrayList arrayList5 = (ArrayList) this.h;
                lm6 lm6Var = (lm6) this.n;
                lm6 lm6Var2 = (lm6) this.r;
                sw6Var.getMessagesController().k4(arrayList2, z2);
                sw6Var.getMessagesController().d4(arrayList3, z2);
                int size = arrayList4.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList4.get(i);
                    if ((e97.o1(message) instanceof TLRPC.TL_messageMediaDocument) || (e97.o1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i2++;
                    }
                    int i3 = i2;
                    arrayList5.add(new e97(sw6Var.currentAccount, message, lm6Var, lm6Var2, false, i3 < 30));
                    i++;
                    i2 = i3;
                }
                pl.e3(new hv6(sw6Var, arrayList5, (byte) 0));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                ix2 ix2Var = (ix2) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                ix2Var.a0 = hashMap;
                ix2Var.Z = hashMap2;
                ix2Var.e = false;
                ix2Var.r = true;
                if (z3) {
                    ix2Var.h = true;
                }
                if (!ix2Var.x.isEmpty() && ix2Var.h) {
                    ix2Var.c(ix2Var.x, null, null, null);
                    ix2Var.x.clear();
                }
                pl.e3(new uw2(ix2Var, hashMap3, arrayList6, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new mw2(ix2Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                b61 b61Var = (b61) this.c;
                c cVar = (c) this.d;
                b95 b95Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                w85 w85Var = (w85) this.f;
                TextView textView = (TextView) this.h;
                bf0 bf0Var = (bf0) this.n;
                TextView textView2 = (TextView) this.r;
                if (!z4) {
                    ArrayList arrayList7 = b95Var.d;
                    int size2 = arrayList7.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj = arrayList7.get(i4);
                            i4++;
                            TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                            if (tonconnectsession2.id == tonconnectsession.id) {
                                w85Var.e = tonconnectsession2;
                            }
                        }
                    }
                    TL_wallet.tonConnectSession tonconnectsession3 = w85Var.e;
                    boolean z5 = (tonconnectsession3.manifest == null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing) ? false : true;
                    b61Var.setEnabled(z5 && !w85Var.f);
                    TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                    if (tonconnectmanifest != null) {
                        str = null;
                        textView.setText(ag6.V(null, null, 2131742752, tonconnectmanifest.name));
                        TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                        if (webDocument != null) {
                            bf0Var.q(lr5.p(q5d.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = tonconnectsession3.manifest_error;
                    if (num == null) {
                        if (!z5) {
                            textView2.setText(ag6.M0((tonconnectsession3.closed || tonconnectsession3.closing) ? 2131742505 : 2131748522, str));
                            break;
                        } else {
                            b95Var.getClass();
                            textView2.setText(ag6.M0(b95.w(w85Var) ? 2131742753 : 2131742755, str));
                            break;
                        }
                    } else {
                        textView2.setText(ag6.a0(str, str, 2131742515, num));
                        break;
                    }
                } else {
                    b61Var.setEnabled((!cVar.P() || cVar.y() == null || cVar.E() == null || b61Var.R) ? false : true);
                    break;
                }
                break;
            case 4:
                a67 a67Var = (a67) this.c;
                String str4 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str5 = (String) this.h;
                ak7 ak7Var = (ak7) this.n;
                String str6 = (String) this.r;
                f67 f67Var = a67Var.W;
                if (str4.equals(a67Var.s0)) {
                    a67Var.v0 = 0;
                    if (z6 && tLObject == null) {
                        a67Var.T(false, user, str4, str5);
                    } else if (f67Var != null) {
                        f67Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z6 && tL_messages_botResults.cache_time != 0) {
                            ak7Var.x1(str6, tL_messages_botResults);
                        }
                        a67Var.t0 = tL_messages_botResults.next_offset;
                        if (a67Var.U == null) {
                            a67Var.U = tL_messages_botResults.switch_pm;
                        }
                        a67Var.V = tL_messages_botResults.switch_webview;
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
                        if (a67Var.S == null || str5.length() == 0) {
                            a67Var.S = tL_messages_botResults.results;
                            a67Var.y0 = tL_messages_botResults.gallery;
                            z = false;
                        } else {
                            a67Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                a67Var.t0 = "";
                            }
                            z = true;
                        }
                        ll6 ll6Var = a67Var.q0;
                        if (ll6Var != null) {
                            pl.r(ll6Var);
                            r2 = 0;
                            a67Var.q0 = null;
                        } else {
                            r2 = 0;
                        }
                        a67Var.J = r2;
                        a67Var.B0 = r2;
                        a67Var.y = r2;
                        a67Var.E = r2;
                        a67Var.K = r2;
                        a67Var.R = r2;
                        a67Var.N = r2;
                        a67Var.O = r2;
                        a67Var.L = r2;
                        a67Var.Q = r2;
                        a67Var.p0 = false;
                        f67Var.a((a67Var.S.isEmpty() && a67Var.U == null && a67Var.V == null) ? false : true);
                        if (!z) {
                            a67Var.f();
                            break;
                        } else {
                            int i6 = (a67Var.U == null && a67Var.V == null) ? 0 : 1;
                            a67Var.g(((a67Var.S.size() - tL_messages_botResults.results.size()) + i6) - 1);
                            a67Var.p((a67Var.S.size() - tL_messages_botResults.results.size()) + i6, tL_messages_botResults.results.size());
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
                ny5 ny5Var = (ny5) this.h;
                hvb hvbVar = (hvb) this.n;
                hs7 hs7Var = (hs7) this.r;
                linearLayout.removeAllViews();
                String lowerCase = editTextBoldCursor.getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = ncc.n();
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
                            fcc fccVar = (fcc) obj2;
                            if (hashSet.contains(fccVar.a) && !arrayList8.contains(fccVar.a)) {
                                arrayList8.add(fccVar.a);
                            }
                        }
                    } else {
                        str2 = null;
                    }
                    ArrayList o = ncc.o(str2);
                    int size4 = o.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = o.get(i8);
                        i8++;
                        fcc fccVar2 = (fcc) obj3;
                        ArrayList arrayList9 = o;
                        String str8 = fccVar2.a;
                        if (str8 != null && !arrayList8.contains(str8)) {
                            arrayList8.add(fccVar2.a);
                        }
                        o = arrayList9;
                    }
                    int size5 = arrayList8.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        Object obj4 = arrayList8.get(i9);
                        i9++;
                        String str9 = (String) obj4;
                        String G0 = dbc.G0(str9);
                        if (G0 == null) {
                            G0 = str9;
                            arrayList = arrayList8;
                            str3 = G0;
                        } else {
                            ArrayList arrayList10 = arrayList8;
                            str3 = str9;
                            arrayList = arrayList10;
                        }
                        z2f.a(ny5Var, linearLayout, hvbVar, str3, G0, z7, hashSet, str7, hs7Var);
                        hashSet2.add(str3);
                        arrayList8 = arrayList;
                    }
                    if (!arrayList8.isEmpty()) {
                        linearLayout.addView(new k8(linearLayout.getContext(), hvbVar), j0f.o(-1, 8));
                    }
                }
                int size6 = n.size();
                int i10 = 0;
                while (i10 < size6) {
                    Object obj5 = n.get(i10);
                    i10++;
                    fcc fccVar3 = (fcc) obj5;
                    if (!lowerCase.isEmpty() || !hashSet2.contains(fccVar3.a)) {
                        if (!lowerCase.isEmpty()) {
                            String str10 = fccVar3.b;
                            String lowerCase2 = str10 == null ? "" : str10.toLowerCase();
                            String str11 = fccVar3.c;
                            String lowerCase3 = str11 == null ? "" : str11.toLowerCase();
                            if (!lowerCase2.contains(lowerCase)) {
                                if (!lowerCase3.contains(lowerCase)) {
                                    String str12 = fccVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase)) {
                                    }
                                }
                            }
                        }
                        z2f.a(ny5Var, linearLayout, hvbVar, fccVar3.a, fccVar3.b, z7, hashSet, str7, hs7Var);
                    }
                }
                break;
            default:
                kea keaVar = (kea) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z8 = this.b;
                e97 e97Var = (e97) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                bw1 bw1Var = (bw1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    keaVar.m0(z8, e97Var, keyboardButtonProto, twoStepVerificationActivity.e0(), twoStepVerificationActivity, bw1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wu6(kea keaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, e97 e97Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, bw1 bw1Var) {
        this.a = (byte) 6;
        this.c = keaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = e97Var;
        this.n = keyboardButtonProto;
        this.r = bw1Var;
    }

    public /* synthetic */ wu6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ wu6(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public /* synthetic */ wu6(boolean z, b61 b61Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, w85 w85Var, TextView textView, bf0 bf0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = b61Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = w85Var;
        this.h = textView;
        this.n = bf0Var;
        this.r = textView2;
    }
}
