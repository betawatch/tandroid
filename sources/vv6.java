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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ vv6(px2 px2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = px2Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.util.ArrayList, vn6] */
    /* JADX WARN: Type inference failed for: r6v17 */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        boolean z;
        ?? r6;
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        String str3;
        ArrayList arrayList3;
        switch (this.a) {
            case 0:
                rx6 rx6Var = (rx6) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                vn6 vn6Var = (vn6) this.n;
                vn6 vn6Var2 = (vn6) this.r;
                rx6Var.getMessagesController().k4(arrayList4, z2);
                rx6Var.getMessagesController().d4(arrayList5, z2);
                int size = arrayList6.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList6.get(i);
                    if ((ca7.o1(message) instanceof TLRPC.TL_messageMediaDocument) || (ca7.o1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i2++;
                    }
                    int i3 = i2;
                    arrayList7.add(new ca7(rx6Var.currentAccount, message, vn6Var, vn6Var2, false, i3 < 30));
                    i++;
                    i2 = i3;
                }
                am.f3(new gw6(rx6Var, arrayList7, (byte) 0));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                px2 px2Var = (px2) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList8 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                px2Var.a0 = hashMap;
                px2Var.Z = hashMap2;
                px2Var.e = false;
                px2Var.r = true;
                if (z3) {
                    px2Var.h = true;
                }
                if (!px2Var.x.isEmpty() && px2Var.h) {
                    px2Var.c(px2Var.x, null, null, null);
                    px2Var.x.clear();
                }
                am.f3(new cx2(px2Var, hashMap3, arrayList8, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new uw2(px2Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                l61 l61Var = (l61) this.c;
                c cVar = (c) this.d;
                la5 la5Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                ga5 ga5Var = (ga5) this.f;
                TextView textView = (TextView) this.h;
                lf0 lf0Var = (lf0) this.n;
                TextView textView2 = (TextView) this.r;
                if (!z4) {
                    ArrayList arrayList9 = la5Var.d;
                    int size2 = arrayList9.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj = arrayList9.get(i4);
                            i4++;
                            TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                            if (tonconnectsession2.id == tonconnectsession.id) {
                                ga5Var.e = tonconnectsession2;
                            }
                        }
                    }
                    TL_wallet.tonConnectSession tonconnectsession3 = ga5Var.e;
                    boolean z5 = (tonconnectsession3.manifest == null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing) ? false : true;
                    l61Var.setEnabled(z5 && !ga5Var.f);
                    TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                    if (tonconnectmanifest != null) {
                        str = null;
                        textView.setText(jh6.V(null, null, 2131742730, tonconnectmanifest.name));
                        TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                        if (webDocument != null) {
                            lf0Var.q(vs5.p(g6d.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = tonconnectsession3.manifest_error;
                    if (num == null) {
                        if (!z5) {
                            textView2.setText(jh6.M0((tonconnectsession3.closed || tonconnectsession3.closing) ? 2131742483 : 2131748506, str));
                            break;
                        } else {
                            la5Var.getClass();
                            textView2.setText(jh6.M0(la5.w(ga5Var) ? 2131742731 : 2131742733, str));
                            break;
                        }
                    } else {
                        textView2.setText(jh6.a0(str, str, 2131742493, num));
                        break;
                    }
                } else {
                    l61Var.setEnabled((!cVar.P() || cVar.y() == null || cVar.E() == null || l61Var.R) ? false : true);
                    break;
                }
                break;
            case 4:
                y67 y67Var = (y67) this.c;
                String str4 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str5 = (String) this.h;
                zk7 zk7Var = (zk7) this.n;
                String str6 = (String) this.r;
                d77 d77Var = y67Var.W;
                if (str4.equals(y67Var.s0)) {
                    y67Var.v0 = 0;
                    if (z6 && tLObject == null) {
                        y67Var.T(false, user, str4, str5);
                    } else if (d77Var != null) {
                        d77Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z6 && tL_messages_botResults.cache_time != 0) {
                            zk7Var.x1(str6, tL_messages_botResults);
                        }
                        y67Var.t0 = tL_messages_botResults.next_offset;
                        if (y67Var.U == null) {
                            y67Var.U = tL_messages_botResults.switch_pm;
                        }
                        y67Var.V = tL_messages_botResults.switch_webview;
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
                        if (y67Var.S == null || str5.length() == 0) {
                            y67Var.S = tL_messages_botResults.results;
                            y67Var.y0 = tL_messages_botResults.gallery;
                            z = false;
                        } else {
                            y67Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                y67Var.t0 = "";
                            }
                            z = true;
                        }
                        vm6 vm6Var = y67Var.q0;
                        if (vm6Var != null) {
                            am.r(vm6Var);
                            r6 = 0;
                            y67Var.q0 = null;
                        } else {
                            r6 = 0;
                        }
                        y67Var.J = r6;
                        y67Var.B0 = r6;
                        y67Var.y = r6;
                        y67Var.E = r6;
                        y67Var.K = r6;
                        y67Var.R = r6;
                        y67Var.N = r6;
                        y67Var.O = r6;
                        y67Var.L = r6;
                        y67Var.Q = r6;
                        y67Var.p0 = false;
                        d77Var.a((y67Var.S.isEmpty() && y67Var.U == null && y67Var.V == null) ? false : true);
                        if (!z) {
                            y67Var.f();
                            break;
                        } else {
                            int i6 = (y67Var.U == null && y67Var.V == null) ? 0 : 1;
                            y67Var.g(((y67Var.S.size() - tL_messages_botResults.results.size()) + i6) - 1);
                            y67Var.p((y67Var.S.size() - tL_messages_botResults.results.size()) + i6, tL_messages_botResults.results.size());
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
                uz5 uz5Var = (uz5) this.h;
                ewb ewbVar = (ewb) this.n;
                ht7 ht7Var = (ht7) this.r;
                linearLayout.removeAllViews();
                String lowerCase = editTextBoldCursor.getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = hdc.n();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.add(str7);
                    if (z7) {
                        int size3 = n.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj2 = n.get(i7);
                            i7++;
                            zcc zccVar = (zcc) obj2;
                            if (hashSet.contains(zccVar.a) && !arrayList10.contains(zccVar.a)) {
                                arrayList10.add(zccVar.a);
                            }
                        }
                    }
                    boolean[] zArr2 = null;
                    ArrayList o = hdc.o(null);
                    int size4 = o.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = o.get(i8);
                        i8++;
                        zcc zccVar2 = (zcc) obj3;
                        ArrayList arrayList11 = o;
                        String str8 = zccVar2.a;
                        if (str8 != null && !arrayList10.contains(str8)) {
                            arrayList10.add(zccVar2.a);
                        }
                        o = arrayList11;
                    }
                    int size5 = arrayList10.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        Object obj4 = arrayList10.get(i9);
                        i9++;
                        String str9 = (String) obj4;
                        int i10 = size5;
                        boolean[] zArr3 = zArr2;
                        String A0 = xbc.A0(xbc.F0(str9, zArr3, zArr3, true));
                        if (A0 == null) {
                            arrayList2 = n;
                            str3 = str9;
                            arrayList3 = arrayList10;
                            str2 = str3;
                        } else {
                            ArrayList arrayList12 = arrayList10;
                            str2 = A0;
                            arrayList2 = n;
                            str3 = str9;
                            arrayList3 = arrayList12;
                        }
                        p3f.a(uz5Var, linearLayout, ewbVar, str3, str2, z7, hashSet, str7, ht7Var);
                        hashSet2.add(str3);
                        n = arrayList2;
                        arrayList10 = arrayList3;
                        zArr2 = null;
                        size5 = i10;
                    }
                    arrayList = n;
                    if (!arrayList10.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), ewbVar), b1f.o(-1, 8));
                    }
                } else {
                    arrayList = n;
                }
                int size6 = arrayList.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj5 = arrayList.get(i11);
                    i11++;
                    zcc zccVar3 = (zcc) obj5;
                    if (!lowerCase.isEmpty() || !hashSet2.contains(zccVar3.a)) {
                        if (!lowerCase.isEmpty()) {
                            String str10 = zccVar3.b;
                            String lowerCase2 = str10 == null ? "" : str10.toLowerCase();
                            String str11 = zccVar3.c;
                            String lowerCase3 = str11 == null ? "" : str11.toLowerCase();
                            if (!lowerCase2.contains(lowerCase)) {
                                if (!lowerCase3.contains(lowerCase)) {
                                    String str12 = zccVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase)) {
                                    }
                                }
                            }
                        }
                        p3f.a(uz5Var, linearLayout, ewbVar, zccVar3.a, zccVar3.b, z7, hashSet, str7, ht7Var);
                    }
                }
                break;
            default:
                ifa ifaVar = (ifa) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z8 = this.b;
                ca7 ca7Var = (ca7) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                hw1 hw1Var = (hw1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.E = password;
                    TwoStepVerificationActivity.g0(password);
                    ifaVar.m0(z8, ca7Var, keyboardButtonProto, twoStepVerificationActivity.f0(), twoStepVerificationActivity, hw1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vv6(ifa ifaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, ca7 ca7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, hw1 hw1Var) {
        this.a = (byte) 6;
        this.c = ifaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = ca7Var;
        this.n = keyboardButtonProto;
        this.r = hw1Var;
    }

    public /* synthetic */ vv6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ vv6(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public /* synthetic */ vv6(boolean z, l61 l61Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, ga5 ga5Var, TextView textView, lf0 lf0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = l61Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = ga5Var;
        this.h = textView;
        this.n = lf0Var;
        this.r = textView2;
    }
}
