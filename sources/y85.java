// default package

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class y85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ y85(hs1 hs1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, ecf ecfVar, o8 o8Var, ArrayList arrayList2) {
        this.a = (byte) 5;
        this.b = hs1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = ecfVar;
        this.s = o8Var;
        this.f = arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        sw6 sw6Var;
        boolean z;
        View view;
        String A0;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                aa5 aa5Var = (aa5) this.b;
                v75 v75Var = (v75) this.h;
                u1d u1dVar = (u1d) this.e;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                JSONArray jSONArray = (JSONArray) this.n;
                r8d r8dVar = (r8d) this.r;
                evd evdVar = (evd) this.s;
                ye2 ye2Var = (ye2) this.f;
                aa5Var.getClass();
                try {
                    pm.h3(new vb7((Object) aa5Var, str2, (Object) bArr, (Object) aa5.s(v75Var, u1dVar, str2, bArr, jSONArray, r8dVar.domain, null, evdVar, aa5Var.f.getCurrentTime()), (Object) ye2Var, (Object) u1dVar, (byte) 16));
                    break;
                } catch (Exception e) {
                    ye2Var.a(null, aa5.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final aa5 aa5Var2 = (aa5) this.b;
                final String str3 = (String) this.c;
                final byte[] bArr2 = (byte[]) this.d;
                final u1d u1dVar2 = (u1d) this.e;
                String str4 = (String) ((r7g) this.s).a;
                final ye2 ye2Var2 = (ye2) this.f;
                final v75 v75Var2 = (v75) this.h;
                final JSONArray jSONArray2 = (JSONArray) this.n;
                final r8d r8dVar2 = (r8d) this.r;
                c cVar = aa5Var2.b;
                if (!TextUtils.equals(str3, cVar.A()) || !Arrays.equals(bArr2, cVar.G()) || ((str = u1dVar2.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    ye2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    koe koeVar = new koe();
                    koeVar.session_id = u1dVar2.id;
                    koeVar.client_id = str4;
                    aa5Var2.f.sendRequestTyped(koeVar, new mc((byte) 0), new rjf() { // from class: t95
                        @Override // rjf
                        public final void a(Object obj, Object obj2) {
                            aa5 aa5Var3 = aa5.this;
                            ye2 ye2Var3 = ye2Var2;
                            v75 v75Var3 = v75Var2;
                            u1d u1dVar3 = u1dVar2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            r8d r8dVar3 = r8dVar2;
                            evd evdVar2 = (evd) obj;
                            jxb jxbVar = (jxb) obj2;
                            aa5Var3.getClass();
                            if (jxbVar != null || evdVar2 == null) {
                                ye2Var3.a(null, aa5.z(jxbVar, "registerKey"));
                            } else {
                                Utilities.e.b(new y85(aa5Var3, v75Var3, u1dVar3, str5, bArr3, jSONArray3, r8dVar3, evdVar2, ye2Var3, (byte) 0));
                            }
                        }
                    });
                    break;
                }
                break;
            case 2:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.b;
                ArrayList arrayList = (ArrayList) this.h;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.n;
                ArrayList arrayList6 = (ArrayList) this.r;
                ArrayList arrayList7 = (ArrayList) this.s;
                ArrayList arrayList8 = (ArrayList) this.f;
                notificationsCustomSettingsActivity.getMessagesController().o4(arrayList, true);
                notificationsCustomSettingsActivity.getMessagesController().h4(arrayList2, true);
                notificationsCustomSettingsActivity.getMessagesController().l4(arrayList3);
                int i = notificationsCustomSettingsActivity.s;
                if (i == 1) {
                    notificationsCustomSettingsActivity.x = arrayList4;
                } else if (i == 0) {
                    notificationsCustomSettingsActivity.x = arrayList5;
                } else if (i == 3) {
                    notificationsCustomSettingsActivity.x = arrayList6;
                    notificationsCustomSettingsActivity.w = arrayList7;
                } else {
                    notificationsCustomSettingsActivity.x = arrayList8;
                }
                notificationsCustomSettingsActivity.x0(true);
                break;
            case 3:
                r8d r8dVar3 = (r8d) this.r;
                sy0 sy0Var = (sy0) this.b;
                sy0[] sy0VarArr = (sy0[]) this.h;
                Context context = (Context) this.e;
                int[] iArr = (int[]) this.c;
                wue wueVar = (wue) this.d;
                boolean[] zArr = (boolean[]) this.n;
                v7c[] v7cVarArr = (v7c[]) this.s;
                rg rgVar = (rg) this.f;
                if (!r8dVar3.request_wallet) {
                    gw7.a = sy0Var;
                    sy0Var.show();
                    break;
                } else {
                    ep7 D = aa5.D(context, iArr[0], null, r8dVar3, wueVar, new o95(sy0VarArr, zArr, v7cVarArr, r8dVar3, sy0Var, rgVar, (byte) 5), new dr7(sy0VarArr, zArr, (byte) 12));
                    sy0VarArr[0] = D;
                    gw7.a = D;
                    break;
                }
            case 4:
                File file = (File) this.b;
                st9 st9Var = (st9) this.h;
                r9f[] r9fVarArr = (r9f[]) this.e;
                HandlerThread handlerThread = (HandlerThread) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.n;
                File file2 = (File) this.r;
                Handler handler = (Handler) this.s;
                rr9 rr9Var = (rr9) this.f;
                try {
                    Uri fromFile = Uri.fromFile(file);
                    ww6 ww6Var = ww6.g;
                    lw6 lw6Var = new lw6();
                    ow6 ow6Var = new ow6();
                    List list = Collections.EMPTY_LIST;
                    mp4 mp4Var = vr5.b;
                    wd9 wd9Var = wd9.e;
                    qw6 qw6Var = new qw6();
                    tw6 tw6Var = tw6.d;
                    a7i.q(ow6Var.b == null || ow6Var.a != null);
                    if (fromFile != null) {
                        sw6Var = new sw6(fromFile, null, ow6Var.a != null ? new pw6(ow6Var) : null, null, list, null, wd9Var, -9223372036854775807L);
                    } else {
                        sw6Var = null;
                    }
                    ww6 ww6Var2 = new ww6("", new nw6(lw6Var), sw6Var, new rw6(qw6Var), ex6.M, tw6Var);
                    sw3 sw3Var = new sw3();
                    sw3Var.a = ww6Var2;
                    sw6 sw6Var2 = ww6Var2.b;
                    sw3Var.d = sw6Var2 == null ? -9223372036854775807L : pjf.X(sw6Var2.h);
                    sw3Var.e = -2147483647;
                    sw3Var.f = ax3.c;
                    sw3Var.g = bj5.d;
                    mp4 mp4Var2 = vr5.b;
                    sw3Var.h = wd9.e;
                    sw3Var.f = new ax3(Collections.EMPTY_LIST, Collections.singletonList(new qr9(st9Var, 0L, true)));
                    tw3 tw3Var = new tw3(sw3Var);
                    p9f p9fVar = new p9f(a.b);
                    Looper looper = handlerThread.getLooper();
                    p9fVar.l = looper;
                    pb6 pb6Var = p9fVar.g;
                    xjb xjbVar = pb6Var.a;
                    nb6 nb6Var = pb6Var.d;
                    a7i.q(xjbVar != null || nb6Var == null);
                    p9fVar.g = new pb6(pb6Var.e, looper, looper.getThread(), xjbVar, nb6Var, pb6Var.j);
                    String n = rj7.n("video/avc");
                    a7i.h(rj7.m(n), "Not a video MIME type: %s", n);
                    p9fVar.b = n;
                    p9fVar.g.a(new sr9(zArr2, countDownLatch));
                    r9f a = p9fVar.a();
                    r9fVarArr[0] = a;
                    a.e(tw3Var, file2.getAbsolutePath());
                    handler.post(rr9Var);
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    countDownLatch.countDown();
                    return;
                }
            default:
                final hs1 hs1Var = (hs1) this.b;
                boolean[] zArr3 = (boolean[]) this.h;
                String str5 = (String) this.c;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ArrayList arrayList9 = (ArrayList) this.d;
                String str6 = (String) this.n;
                final ecf ecfVar = (ecf) this.r;
                final o8 o8Var = (o8) this.s;
                ArrayList arrayList10 = (ArrayList) this.f;
                if (!zArr3[0]) {
                    if (str5 != null && (A0 = paf.A0(paf.H0(str5, null, null))) != null) {
                        c8 c8Var = new c8(2, hs1Var.d, hs1Var.getContext(), false, false);
                        c8Var.setChecked(true);
                        c8Var.setText(A0);
                        linearLayout.addView(c8Var);
                    }
                    int size = arrayList9.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        xbf xbfVar = (xbf) arrayList9.get(i2);
                        final String str7 = xbfVar.a;
                        if (TextUtils.equals(str7, str6)) {
                            i2 = i3;
                        } else {
                            c8 c8Var2 = new c8(2, hs1Var.d, hs1Var.getContext(), false, false);
                            if (str5 == null || !str5.equals(str7)) {
                                z = z2 ? 1 : 0;
                            } else {
                                z = z2 ? 1 : 0;
                                z2 = true;
                            }
                            c8Var2.setChecked(z2);
                            c8Var2.setText(xbfVar.b);
                            if (z2) {
                                view = c8Var2;
                            } else {
                                view = c8Var2;
                                final byte b = 0;
                                view.setOnClickListener(new View.OnClickListener() { // from class: abf
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b2 = b;
                                        o8 o8Var2 = o8Var;
                                        String str8 = str7;
                                        ecf ecfVar2 = ecfVar;
                                        hs1 hs1Var2 = hs1Var;
                                        switch (b2) {
                                            case 0:
                                                ecfVar2.S(hs1Var2.b, str8);
                                                o8Var2.d(true);
                                                hs1Var2.b();
                                                break;
                                            default:
                                                ecfVar2.S(hs1Var2.b, str8);
                                                o8Var2.d(true);
                                                hs1Var2.b();
                                                break;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(view);
                            i2 = i3;
                            z2 = z;
                        }
                    }
                    int i4 = z2 ? 1 : 0;
                    linearLayout.addView(new l8(hs1Var.getContext(), hs1Var.d), g2i.o(-1, 8));
                    int size2 = arrayList10.size();
                    int i5 = i4;
                    while (i5 < size2) {
                        Object obj = arrayList10.get(i5);
                        i5++;
                        xbf xbfVar2 = (xbf) obj;
                        final String str8 = xbfVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            boolean z3 = (str5 == null || !str5.equals(str8)) ? i4 : 1;
                            c8 c8Var3 = new c8(2, hs1Var.d, hs1Var.getContext(), false, false);
                            c8Var3.setChecked(z3);
                            c8Var3.setText(xbfVar2.b);
                            if (z3 == 0) {
                                final byte b2 = 1;
                                c8Var3.setOnClickListener(new View.OnClickListener() { // from class: abf
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b22 = b2;
                                        o8 o8Var2 = o8Var;
                                        String str82 = str8;
                                        ecf ecfVar2 = ecfVar;
                                        hs1 hs1Var2 = hs1Var;
                                        switch (b22) {
                                            case 0:
                                                ecfVar2.S(hs1Var2.b, str82);
                                                o8Var2.d(true);
                                                hs1Var2.b();
                                                break;
                                            default:
                                                ecfVar2.S(hs1Var2.b, str82);
                                                o8Var2.d(true);
                                                hs1Var2.b();
                                                break;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(c8Var3);
                        }
                    }
                    zArr3[i4] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ y85(aa5 aa5Var, String str, byte[] bArr, u1d u1dVar, r7g r7gVar, ye2 ye2Var, v75 v75Var, JSONArray jSONArray, r8d r8dVar) {
        this.a = (byte) 1;
        this.b = aa5Var;
        this.c = str;
        this.d = bArr;
        this.e = u1dVar;
        this.s = r7gVar;
        this.f = ye2Var;
        this.h = v75Var;
        this.n = jSONArray;
        this.r = r8dVar;
    }

    public /* synthetic */ y85(r8d r8dVar, sy0 sy0Var, sy0[] sy0VarArr, Context context, int[] iArr, wue wueVar, boolean[] zArr, v7c[] v7cVarArr, rg rgVar) {
        this.a = (byte) 3;
        this.r = r8dVar;
        this.b = sy0Var;
        this.h = sy0VarArr;
        this.e = context;
        this.c = iArr;
        this.d = wueVar;
        this.n = zArr;
        this.s = v7cVarArr;
        this.f = rgVar;
    }

    public /* synthetic */ y85(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.e = obj3;
        this.c = obj4;
        this.d = obj5;
        this.n = obj6;
        this.r = obj7;
        this.s = obj8;
        this.f = obj9;
    }
}
