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
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ wr6(wu2 wu2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = wu2Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.util.ArrayList, xj6] */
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
                ut6 ut6Var = (ut6) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                ArrayList arrayList5 = (ArrayList) this.h;
                xj6 xj6Var = (xj6) this.n;
                xj6 xj6Var2 = (xj6) this.r;
                ut6Var.getMessagesController().o4(arrayList2, z2);
                ut6Var.getMessagesController().h4(arrayList3, z2);
                int size = arrayList4.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    a9c a9cVar = (a9c) arrayList4.get(i);
                    if ((n57.s1(a9cVar) instanceof kec) || (n57.s1(a9cVar) instanceof zec)) {
                        i2++;
                    }
                    int i3 = i2;
                    arrayList5.add(new n57(ut6Var.currentAccount, a9cVar, xj6Var, xj6Var2, false, i3 < 30));
                    i++;
                    i2 = i3;
                }
                pm.h3(new js6(ut6Var, arrayList5, (byte) 0));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                wu2 wu2Var = (wu2) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                wu2Var.d0 = hashMap;
                wu2Var.c0 = hashMap2;
                wu2Var.e = false;
                wu2Var.r = true;
                if (z3) {
                    wu2Var.h = true;
                }
                if (!wu2Var.x.isEmpty() && wu2Var.h) {
                    wu2Var.c(wu2Var.x, null, null, null);
                    wu2Var.x.clear();
                }
                pm.h3(new iu2(wu2Var, hashMap3, arrayList6, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new au2(wu2Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                e61 e61Var = (e61) this.c;
                c cVar = (c) this.d;
                e85 e85Var = cVar.g;
                y1d y1dVar = (y1d) this.e;
                a85 a85Var = (a85) this.f;
                TextView textView = (TextView) this.h;
                vf0 vf0Var = (vf0) this.n;
                TextView textView2 = (TextView) this.r;
                if (!z4) {
                    ArrayList arrayList7 = e85Var.d;
                    int size2 = arrayList7.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj = arrayList7.get(i4);
                            i4++;
                            y1d y1dVar2 = (y1d) obj;
                            if (y1dVar2.id == y1dVar.id) {
                                a85Var.e = y1dVar2;
                            }
                        }
                    }
                    y1d y1dVar3 = a85Var.e;
                    boolean z5 = (y1dVar3.manifest == null || y1dVar3.manifest_error != null || y1dVar3.closed || y1dVar3.closing) ? false : true;
                    e61Var.setEnabled(z5 && !a85Var.f);
                    v1d v1dVar = y1dVar3.manifest;
                    if (v1dVar != null) {
                        str = null;
                        textView.setText(md6.V(null, null, 2131742504, v1dVar.name));
                        scd scdVar = y1dVar3.manifest.icon;
                        if (scdVar != null) {
                            vf0Var.q(vo5.p(k6g.c(scdVar)), "76_76", null, y1dVar3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = y1dVar3.manifest_error;
                    if (num == null) {
                        if (!z5) {
                            textView2.setText(md6.M0((y1dVar3.closed || y1dVar3.closing) ? 2131742253 : 2131748415, str));
                            break;
                        } else {
                            e85Var.getClass();
                            textView2.setText(md6.M0(e85.w(a85Var) ? 2131742505 : 2131742507, str));
                            break;
                        }
                    } else {
                        textView2.setText(md6.a0(str, str, 2131742263, num));
                        break;
                    }
                } else {
                    e61Var.setEnabled((!cVar.R() || cVar.A() == null || cVar.G() == null || e61Var.U) ? false : true);
                    break;
                }
                break;
            case 4:
                u27 u27Var = (u27) this.c;
                String str4 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                w8d w8dVar = (w8d) this.f;
                String str5 = (String) this.h;
                hg7 hg7Var = (hg7) this.n;
                String str6 = (String) this.r;
                cu3 cu3Var = u27Var.Z;
                if (str4.equals(u27Var.v0)) {
                    u27Var.y0 = 0;
                    if (z6 && tLObject == null) {
                        u27Var.T(false, w8dVar, str4, str5);
                    } else if (cu3Var != null) {
                        cu3Var.E(false);
                    }
                    if (tLObject instanceof pld) {
                        old oldVar = (old) tLObject;
                        if (!z6 && oldVar.cache_time != 0) {
                            hg7Var.B1(str6, oldVar);
                        }
                        u27Var.w0 = oldVar.next_offset;
                        if (u27Var.X == null) {
                            u27Var.X = oldVar.switch_pm;
                        }
                        u27Var.Y = oldVar.switch_webview;
                        int i5 = 0;
                        while (i5 < oldVar.results.size()) {
                            ghb ghbVar = oldVar.results.get(i5);
                            if (!(ghbVar.document instanceof rsb) && !(ghbVar.photo instanceof TLRPC.TL_photo) && !"game".equals(ghbVar.type) && ghbVar.content == null && (ghbVar.send_message instanceof tgb)) {
                                oldVar.results.remove(i5);
                                i5--;
                            }
                            ghbVar.query_id = oldVar.query_id;
                            i5++;
                        }
                        if (u27Var.V == null || str5.length() == 0) {
                            u27Var.V = oldVar.results;
                            u27Var.B0 = oldVar.gallery;
                            z = false;
                        } else {
                            u27Var.V.addAll(oldVar.results);
                            if (oldVar.results.isEmpty()) {
                                u27Var.w0 = "";
                            }
                            z = true;
                        }
                        yh6 yh6Var = u27Var.t0;
                        if (yh6Var != null) {
                            pm.r(yh6Var);
                            r2 = 0;
                            u27Var.t0 = null;
                        } else {
                            r2 = 0;
                        }
                        u27Var.M = r2;
                        u27Var.E0 = r2;
                        u27Var.y = r2;
                        u27Var.H = r2;
                        u27Var.N = r2;
                        u27Var.U = r2;
                        u27Var.Q = r2;
                        u27Var.R = r2;
                        u27Var.O = r2;
                        u27Var.T = r2;
                        u27Var.s0 = false;
                        cu3Var.B((u27Var.V.isEmpty() && u27Var.X == null && u27Var.Y == null) ? false : true);
                        if (!z) {
                            u27Var.f();
                            break;
                        } else {
                            int i6 = (u27Var.X == null && u27Var.Y == null) ? 0 : 1;
                            u27Var.g(((u27Var.V.size() - oldVar.results.size()) + i6) - 1);
                            u27Var.p((u27Var.V.size() - oldVar.results.size()) + i6, oldVar.results.size());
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
                uv5 uv5Var = (uv5) this.h;
                ave aveVar = (ave) this.n;
                yo7 yo7Var = (yo7) this.r;
                linearLayout.removeAllViews();
                String lowerCase = editTextBoldCursor.getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList p = fcf.p();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(str7);
                    if (z7) {
                        int size3 = p.size();
                        int i7 = 0;
                        str2 = null;
                        while (i7 < size3) {
                            Object obj2 = p.get(i7);
                            i7++;
                            ybf ybfVar = (ybf) obj2;
                            if (hashSet.contains(ybfVar.a) && !arrayList8.contains(ybfVar.a)) {
                                arrayList8.add(ybfVar.a);
                            }
                        }
                    } else {
                        str2 = null;
                    }
                    ArrayList q = fcf.q(str2);
                    int size4 = q.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = q.get(i8);
                        i8++;
                        ybf ybfVar2 = (ybf) obj3;
                        ArrayList arrayList9 = q;
                        String str8 = ybfVar2.a;
                        if (str8 != null && !arrayList8.contains(str8)) {
                            arrayList8.add(ybfVar2.a);
                        }
                        q = arrayList9;
                    }
                    int size5 = arrayList8.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        Object obj4 = arrayList8.get(i9);
                        i9++;
                        String str9 = (String) obj4;
                        String I0 = qaf.I0(str9);
                        if (I0 == null) {
                            I0 = str9;
                            arrayList = arrayList8;
                            str3 = I0;
                        } else {
                            ArrayList arrayList10 = arrayList8;
                            str3 = str9;
                            arrayList = arrayList10;
                        }
                        m5i.a(uv5Var, linearLayout, aveVar, str3, I0, z7, hashSet, str7, yo7Var);
                        hashSet2.add(str3);
                        arrayList8 = arrayList;
                    }
                    if (!arrayList8.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), aveVar), f2i.o(-1, 8));
                    }
                }
                int size6 = p.size();
                int i10 = 0;
                while (i10 < size6) {
                    Object obj5 = p.get(i10);
                    i10++;
                    ybf ybfVar3 = (ybf) obj5;
                    if (!lowerCase.isEmpty() || !hashSet2.contains(ybfVar3.a)) {
                        if (!lowerCase.isEmpty()) {
                            String str10 = ybfVar3.b;
                            String lowerCase2 = str10 == null ? "" : str10.toLowerCase();
                            String str11 = ybfVar3.c;
                            String lowerCase3 = str11 == null ? "" : str11.toLowerCase();
                            if (!lowerCase2.contains(lowerCase)) {
                                if (!lowerCase3.contains(lowerCase)) {
                                    String str12 = ybfVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase)) {
                                    }
                                }
                            }
                        }
                        m5i.a(uv5Var, linearLayout, aveVar, ybfVar3.a, ybfVar3.b, z7, hashSet, str7, yo7Var);
                    }
                }
                break;
            default:
                u6a u6aVar = (u6a) this.c;
                bvb bvbVar = (bvb) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z8 = this.b;
                n57 n57Var = (n57) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                ku1 ku1Var = (ku1) this.r;
                if (bvbVar == null) {
                    oed oedVar = (oed) tLObject2;
                    twoStepVerificationActivity.H = oedVar;
                    TwoStepVerificationActivity.l0(oedVar);
                    u6aVar.m0(z8, n57Var, keyboardButtonProto, twoStepVerificationActivity.k0(), twoStepVerificationActivity, ku1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wr6(u6a u6aVar, bvb bvbVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, n57 n57Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ku1 ku1Var) {
        this.a = (byte) 6;
        this.c = u6aVar;
        this.d = bvbVar;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = n57Var;
        this.n = keyboardButtonProto;
        this.r = ku1Var;
    }

    public /* synthetic */ wr6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ wr6(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public /* synthetic */ wr6(boolean z, e61 e61Var, c cVar, y1d y1dVar, a85 a85Var, TextView textView, vf0 vf0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = e61Var;
        this.d = cVar;
        this.e = y1dVar;
        this.f = a85Var;
        this.h = textView;
        this.n = vf0Var;
        this.r = textView2;
    }
}
