// default package

import android.os.Bundle;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class y95 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y95(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        int i;
        byte b = this.a;
        el1 el1Var = null;
        byte b2 = 8;
        int i2 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                pm.h3(new x95((Object) tLObject, obj3, obj2, obj, (byte) 1));
                break;
            case 1:
                ff5 ff5Var = (ff5) obj3;
                String str = (String) obj;
                gf5 gf5Var = ff5Var.r;
                if (Objects.equals(ff5Var.h, (String) obj2) && (tLObject instanceof ind)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<vzc> arrayList2 = ((ind) tLObject).sets;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        vzc vzcVar = arrayList2.get(i3);
                        i3++;
                        vzc vzcVar2 = vzcVar;
                        npd npdVar = new npd();
                        uzc uzcVar = vzcVar2.set;
                        npdVar.set = uzcVar;
                        npdVar.documents = vzcVar2.covers;
                        if (!gf5Var.R || uzcVar.emojis) {
                            arrayList.add(npdVar);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    i = ((e) gf5Var).currentAccount;
                    ArrayList u0 = ut6.e0(i).u0(gf5Var.k0());
                    int size2 = u0.size();
                    while (i2 < size2) {
                        Object obj4 = u0.get(i2);
                        i2++;
                        jpd jpdVar = (jpd) obj4;
                        String str2 = jpdVar.set.short_name;
                        Locale locale = Locale.ROOT;
                        if (str2.toLowerCase(locale).contains(trim) || jpdVar.set.title.toLowerCase(locale).contains(trim)) {
                            arrayList3.add(jpdVar);
                        }
                    }
                    pm.h3(new x95((Object) ff5Var, (Object) arrayList, (Object) arrayList3, (Object) str, (byte) 4));
                    break;
                }
                break;
            case 2:
                String str3 = LaunchActivity.I1;
                pm.h3(new xy4(obj3, (Object) tLObject, obj2, obj, (Object) bvbVar, (byte) 14));
                break;
            case 3:
                String str4 = LaunchActivity.I1;
                pm.h3(new xy4(obj3, obj2, (Object) tLObject, obj, (Object) bvbVar, (byte) 12));
                break;
            case 4:
                String str5 = LaunchActivity.I1;
                pm.h3(new xy4(obj3, (Object) tLObject, obj2, obj, (Object) bvbVar, (byte) 11));
                break;
            case 5:
                pm.h3(new xy4(obj3, bvbVar, (Object) tLObject, obj2, obj, (byte) 15));
                break;
            case 6:
                pm.h3(new vt5((qe6) obj3, (bf[]) obj2, (gfc) obj, (byte) 24));
                break;
            case 7:
                pm.h3(new xy4((mla) obj3, tLObject, (Bundle) obj2, bvbVar, (TLMethod) obj, (byte) 17));
                break;
            case 8:
                pm.h3(new xy4((mla) obj3, tLObject, (Bundle) obj2, bvbVar, (TLMethod) obj, (byte) 19));
                break;
            case 9:
                pm.h3(new xy4((mla) obj3, tLObject, (Bundle) obj2, bvbVar, (TLMethod) obj, (byte) 18));
                break;
            case 10:
                pm.h3(new xy4(obj3, (Object) tLObject, obj2, obj, (Object) bvbVar, (byte) 21));
                break;
            case 11:
                ((fm6) obj3).e((dm6) obj2, (mne) obj, tLObject, bvbVar);
                break;
            case 12:
                ((fm6) obj3).e((dm6) obj2, (one) obj, tLObject, bvbVar);
                break;
            case 13:
                ((AtomicReference) obj3).set(tLObject);
                ((AtomicReference) obj2).set(bvbVar);
                ((CountDownLatch) obj).countDown();
                break;
            case 14:
                ut6 ut6Var = (ut6) obj3;
                g9e g9eVar = (g9e) obj;
                if (bvbVar != null && ud4.r(bvbVar.text) && obj2 != null) {
                    ut6Var.getFileRefController().u(new Object[]{g9eVar}, obj2);
                    break;
                } else {
                    pm.h3(new kt6(ut6Var, b2));
                    break;
                }
            case 15:
                ut6 ut6Var2 = (ut6) obj3;
                qee qeeVar = (qee) obj;
                if (bvbVar != null && ud4.r(bvbVar.text) && obj2 != null) {
                    ut6Var2.getFileRefController().u(new Object[]{qeeVar}, obj2);
                    break;
                }
                break;
            case 16:
                pm.h3(new az6(bvbVar, (e61) obj3, (r71) obj2, (Runnable) obj, (byte) 5));
                break;
            case 17:
                o77 o77Var = (o77) obj3;
                String str6 = (String) obj2;
                vle vleVar = (vle) obj;
                o77Var.getClass();
                if (tLObject instanceof kzc) {
                    try {
                        el1Var = tza.l0(new JSONObject(((kzc) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof mzc) {
                    pm.h3(new tz6(o77Var, (mzc) tLObject, (byte) 5));
                }
                pm.h3(new xy4((Object) o77Var, bvbVar, (Object) el1Var, (Object) str6, (Object) vleVar, (byte) 22));
                break;
            case 18:
                m77 m77Var = (m77) obj3;
                String str7 = (String) obj2;
                py pyVar = (py) obj;
                if (tLObject instanceof kzc) {
                    try {
                        el1Var = tza.l0(new JSONObject(((kzc) tLObject).json.data), m77Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof mzc) {
                    Toast.makeText(m77Var.getContext(), ((mzc) tLObject).error, 1).show();
                }
                pm.h3(new az6(m77Var, el1Var, str7, pyVar, (byte) 6));
                break;
            case 19:
                rd7 rd7Var = (rd7) obj3;
                e eVar = (e) obj2;
                a8e a8eVar = (a8e) obj;
                if (bvbVar == null) {
                    if (tLObject instanceof qnd) {
                        qnd qndVar = (qnd) tLObject;
                        rd7Var.d4(qndVar.updates, false);
                        pm.h3(new he2(rd7Var, qndVar, b2));
                        break;
                    }
                } else {
                    pm.h3(new v97(rd7Var, bvbVar, eVar, a8eVar, (byte) 1));
                    break;
                }
                break;
            case 20:
                rd7 rd7Var2 = (rd7) obj3;
                e eVar2 = (e) obj2;
                f2e f2eVar = (f2e) obj;
                if (bvbVar == null) {
                    k8d k8dVar = (k8d) tLObject;
                    rd7Var2.d4(k8dVar, false);
                    pm.h3(new tz6(rd7Var2, k8dVar, (byte) 23));
                    break;
                } else {
                    pm.h3(new v97(rd7Var2, bvbVar, eVar2, f2eVar, (byte) 2));
                    break;
                }
            case 21:
                pm.h3(new xy4(obj3, bvbVar, (Object) tLObject, obj2, obj, (byte) 25));
                break;
            case 22:
                rd7 rd7Var3 = (rd7) obj3;
                pee peeVar = (pee) obj;
                if (bvbVar != null && ud4.r(bvbVar.text)) {
                    rd7Var3.getFileRefController().u(new Object[]{peeVar}, obj2);
                    break;
                }
                break;
            case 23:
                rd7 rd7Var4 = (rd7) obj3;
                nlb nlbVar = (nlb) obj2;
                String str8 = (String) obj;
                if (dja.b(xfb.b, tLObject) && nlbVar != null) {
                    pm.h3(new ka7(rd7Var4, nlbVar, str8, (byte) 4));
                    break;
                }
                break;
            case 24:
                rd7 rd7Var5 = (rd7) obj3;
                jlb jlbVar = (jlb) obj2;
                w8d w8dVar = (w8d) obj;
                if (tLObject != null) {
                    ald aldVar = (ald) tLObject;
                    boolean T = lc2.T(jlbVar);
                    int i4 = aldVar.pts;
                    int i5 = aldVar.pts_count;
                    if (T) {
                        rd7Var5.a4(i4, i5, jlbVar.id);
                    } else {
                        rd7Var5.b4(i4, -1, i5);
                    }
                    rd7Var5.getMessagesStorage().k2(jlbVar != null ? -jlbVar.id : w8dVar.id, null, false, 0, 0, false, null);
                    break;
                }
                break;
            case 25:
                rd7 rd7Var6 = (rd7) obj3;
                xa7 xa7Var = (xa7) obj2;
                x92 x92Var = (x92) obj;
                rd7Var6.getClass();
                if (tLObject == null) {
                    if (bvbVar != null && !"CHAT_NOT_MODIFIED".equals(bvbVar.text)) {
                        if (x92Var != null) {
                            x92Var.run();
                            break;
                        }
                    } else if (xa7Var != null) {
                        xa7Var.run();
                        break;
                    }
                } else {
                    rd7Var6.d4((k8d) tLObject, false);
                    pm.h3(new vb7(rd7Var6, (byte) 7));
                    if (xa7Var != null) {
                        xa7Var.run();
                        break;
                    }
                }
                break;
            case 26:
                pm.h3(new wf7((xm7) obj3, (kid) tLObject, (czb) obj2, bvbVar, (n5e) obj, (byte) 1));
                break;
            case 27:
                pm.h3(new az6((m7g) obj3, (fv) obj2, tLObject, (s75) obj, (byte) 14));
                break;
            case 28:
                pm.h3(new wf7((e48) obj3, bvbVar, (Bundle) obj2, tLObject, (y0e) obj, (byte) 4));
                break;
            default:
                m mVar = (m) obj3;
                qo7 qo7Var = (qo7) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                mVar.getClass();
                if (!(tLObject instanceof fsd)) {
                    pm.h3(new uv7((Object) mVar, (Object) bvbVar, (Object) tLMethod, (byte) 9));
                    break;
                } else {
                    pm.h3(new uv7(mVar, (fsd) tLObject, qo7Var, b2));
                    break;
                }
        }
    }
}
