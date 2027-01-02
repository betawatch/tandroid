// default package

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class wo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wo0(jx9 jx9Var, xpb xpbVar, eub eubVar, a9c a9cVar, n57 n57Var, String str) {
        this.a = (byte) 15;
        this.e = jx9Var;
        this.b = xpbVar;
        this.c = eubVar;
        this.d = a9cVar;
        this.f = n57Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24, types: [int] */
    /* JADX WARN: Type inference failed for: r5v42 */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        dsb dsbVar;
        TLRPC.Photo photo;
        byte b = this.a;
        String str = "";
        byte b2 = 4;
        final int i = 0;
        i = 0;
        final byte b3 = 1;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                pm.h3(new lb7(bvbVar, (xjf) obj5, tLObject, (rd7) obj4, (r0c) obj3, (e) obj2, (xjf) obj, (byte) 3));
                break;
            case 1:
                pm.h3(new lb7(bvbVar, (xjf) obj5, tLObject, (rd7) obj4, (r0c) obj3, (e) obj2, (xjf) obj, (byte) 2));
                break;
            case 2:
                pm.h3(new h97((Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 5));
                break;
            case 3:
                pm.h3(new h97(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 7));
                break;
            case 4:
                pm.h3(new lb7((ku1) obj5, bvbVar, (TLObject) obj4, tLObject, (um1) obj3, (String) obj2, (mq1) obj));
                break;
            case 5:
                pm.h3(new lb7((wt1) obj5, (bf) obj4, tLObject, (HashSet) obj3, (l0c) obj2, (n57) obj, bvbVar));
                break;
            case 6:
                String str2 = LaunchActivity.I1;
                pm.h3(new lb7((LaunchActivity) obj5, (bf) obj4, bvbVar, (String) obj3, (Bundle) obj2, tLObject, (jyd) obj));
                break;
            case 7:
                df6 df6Var = (df6) obj5;
                cf6 cf6Var = (cf6) obj4;
                int[] iArr = (int[]) obj3;
                d9e d9eVar = (d9e) obj2;
                j1c j1cVar = (j1c) obj;
                if (bvbVar == null) {
                    if ((d9eVar.flags & 8) != 0) {
                        cf6Var.g = j1cVar.proximity_notification_radius;
                    }
                    k8d k8dVar = (k8d) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < k8dVar.updates.size()) {
                        e2d e2dVar = k8dVar.updates.get(i2);
                        if (e2dVar instanceof c4d) {
                            cf6Var.h.k = ((c4d) e2dVar).message;
                        } else if (e2dVar instanceof z3d) {
                            cf6Var.h.k = ((z3d) e2dVar).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        df6Var.l(cf6Var, 0);
                    }
                    df6Var.getMessagesController().d4(k8dVar, false);
                    break;
                } else if (bvbVar.text.equals("MESSAGE_ID_INVALID")) {
                    df6Var.b.remove(cf6Var);
                    df6Var.a.l(cf6Var.a);
                    df6Var.l(cf6Var, 1);
                    df6Var.J.delete(iArr[0]);
                    pm.h3(new ye6(df6Var, cf6Var, b3));
                    break;
                }
                break;
            case 8:
                zi6 zi6Var = (zi6) obj5;
                s5c s5cVar = (s5c) obj4;
                Purchase purchase = (Purchase) obj3;
                xge xgeVar = (xge) obj2;
                x95 x95Var = (x95) obj;
                if (!(tLObject instanceof k8d)) {
                    if (bvbVar != null) {
                        pm.h3(new rw5(x95Var, (byte) 22));
                        break;
                    }
                } else {
                    k8d k8dVar2 = (k8d) tLObject;
                    ArrayList A0 = rd7.A0(k8dVar2, d7d.class);
                    int size = A0.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj6 = A0.get(i3);
                        i3++;
                        pm.h3(new yh6(zi6Var, s5cVar, (d7d) obj6, (byte) 6));
                    }
                    zi6Var.w.getMessagesController().d4(k8dVar2, false);
                    vj0.h().d(purchase, xgeVar.purpose, null);
                    pm.h3(new vi6(zi6Var, b2));
                    break;
                }
                break;
            case 9:
                pm.h3(new h97((Object) bvbVar, obj5, obj4, obj3, obj2, obj, (byte) 22));
                break;
            case 10:
                final rd7 rd7Var = (rd7) obj4;
                i1d i1dVar = (i1d) obj5;
                final dve dveVar = (dve) obj3;
                c6c c6cVar = (c6c) obj2;
                final cve cveVar = (cve) obj;
                String l = i1dVar != null ? i1dVar.title : dveVar.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf > 0) {
                    l = l.substring(0, lastIndexOf);
                }
                if (tLObject == null) {
                    pm.h3(new yh6(rd7Var, dveVar, cveVar, (byte) 26));
                    break;
                } else {
                    dsb dsbVar2 = (dsb) tLObject;
                    izb izbVar = new izb(i);
                    izbVar.access_hash = dsbVar2.access_hash;
                    izbVar.id = dsbVar2.id;
                    izbVar.file_reference = dsbVar2.file_reference;
                    if (i1dVar != null && i1dVar.creator) {
                        ozd ozdVar = new ozd();
                        d6c d6cVar = new d6c();
                        d6cVar.id = i1dVar.id;
                        d6cVar.access_hash = i1dVar.access_hash;
                        ozdVar.theme = d6cVar;
                        ozdVar.slug = i1dVar.slug;
                        ozdVar.title = l;
                        ozdVar.document = izbVar;
                        if (c6cVar != null) {
                            ArrayList<c6c> arrayList = new ArrayList<>();
                            ozdVar.settings = arrayList;
                            arrayList.add(c6cVar);
                        }
                        ozdVar.format = "android";
                        rd7Var.getConnectionsManager().sendRequest(ozdVar, new RequestDelegate() { // from class: w97
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, bvb bvbVar2) {
                                switch (b3) {
                                    case 0:
                                        final byte b4 = 0;
                                        final rd7 rd7Var2 = rd7Var;
                                        final dve dveVar2 = dveVar;
                                        final cve cveVar2 = cveVar;
                                        pm.h3(new Runnable() { // from class: wa7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b5 = b4;
                                                cve cveVar3 = cveVar2;
                                                dve dveVar3 = dveVar2;
                                                TLObject tLObject3 = tLObject2;
                                                rd7 rd7Var3 = rd7Var2;
                                                switch (b5) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof i1d)) {
                                                            rd7Var3.getNotificationCenter().k(jq7.O2, dveVar3, cveVar3);
                                                            break;
                                                        } else {
                                                            eve.I1(dveVar3, cveVar3, (i1d) tLObject3, rd7Var3.currentAccount, false);
                                                            rd7Var3.l2(dveVar3, cveVar3, dveVar3 == eve.J);
                                                            rd7Var3.getNotificationCenter().k(jq7.N2, dveVar3, cveVar3);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof i1d)) {
                                                            rd7Var3.getNotificationCenter().k(jq7.O2, dveVar3, cveVar3);
                                                            break;
                                                        } else {
                                                            eve.I1(dveVar3, cveVar3, (i1d) tLObject3, rd7Var3.currentAccount, false);
                                                            rd7Var3.getNotificationCenter().k(jq7.N2, dveVar3, cveVar3);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b5 = 1;
                                        final rd7 rd7Var3 = rd7Var;
                                        final dve dveVar3 = dveVar;
                                        final cve cveVar3 = cveVar;
                                        pm.h3(new Runnable() { // from class: wa7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b52 = b5;
                                                cve cveVar32 = cveVar3;
                                                dve dveVar32 = dveVar3;
                                                TLObject tLObject3 = tLObject2;
                                                rd7 rd7Var32 = rd7Var3;
                                                switch (b52) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof i1d)) {
                                                            rd7Var32.getNotificationCenter().k(jq7.O2, dveVar32, cveVar32);
                                                            break;
                                                        } else {
                                                            eve.I1(dveVar32, cveVar32, (i1d) tLObject3, rd7Var32.currentAccount, false);
                                                            rd7Var32.l2(dveVar32, cveVar32, dveVar32 == eve.J);
                                                            rd7Var32.getNotificationCenter().k(jq7.N2, dveVar32, cveVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof i1d)) {
                                                            rd7Var32.getNotificationCenter().k(jq7.O2, dveVar32, cveVar32);
                                                            break;
                                                        } else {
                                                            eve.I1(dveVar32, cveVar32, (i1d) tLObject3, rd7Var32.currentAccount, false);
                                                            rd7Var32.getNotificationCenter().k(jq7.N2, dveVar32, cveVar32);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        dwd dwdVar = new dwd();
                        dwdVar.document = izbVar;
                        if (i1dVar != null && !TextUtils.isEmpty(i1dVar.slug)) {
                            str = i1dVar.slug;
                        }
                        dwdVar.slug = str;
                        dwdVar.title = l;
                        if (c6cVar != null) {
                            ArrayList<c6c> arrayList2 = new ArrayList<>();
                            dwdVar.settings = arrayList2;
                            arrayList2.add(c6cVar);
                        }
                        rd7Var.getConnectionsManager().sendRequest(dwdVar, new RequestDelegate() { // from class: w97
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, bvb bvbVar2) {
                                switch (i) {
                                    case 0:
                                        final byte b4 = 0;
                                        final rd7 rd7Var2 = rd7Var;
                                        final dve dveVar2 = dveVar;
                                        final cve cveVar2 = cveVar;
                                        pm.h3(new Runnable() { // from class: wa7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b52 = b4;
                                                cve cveVar32 = cveVar2;
                                                dve dveVar32 = dveVar2;
                                                TLObject tLObject3 = tLObject2;
                                                rd7 rd7Var32 = rd7Var2;
                                                switch (b52) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof i1d)) {
                                                            rd7Var32.getNotificationCenter().k(jq7.O2, dveVar32, cveVar32);
                                                            break;
                                                        } else {
                                                            eve.I1(dveVar32, cveVar32, (i1d) tLObject3, rd7Var32.currentAccount, false);
                                                            rd7Var32.l2(dveVar32, cveVar32, dveVar32 == eve.J);
                                                            rd7Var32.getNotificationCenter().k(jq7.N2, dveVar32, cveVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof i1d)) {
                                                            rd7Var32.getNotificationCenter().k(jq7.O2, dveVar32, cveVar32);
                                                            break;
                                                        } else {
                                                            eve.I1(dveVar32, cveVar32, (i1d) tLObject3, rd7Var32.currentAccount, false);
                                                            rd7Var32.getNotificationCenter().k(jq7.N2, dveVar32, cveVar32);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b5 = 1;
                                        final rd7 rd7Var3 = rd7Var;
                                        final dve dveVar3 = dveVar;
                                        final cve cveVar3 = cveVar;
                                        pm.h3(new Runnable() { // from class: wa7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b52 = b5;
                                                cve cveVar32 = cveVar3;
                                                dve dveVar32 = dveVar3;
                                                TLObject tLObject3 = tLObject2;
                                                rd7 rd7Var32 = rd7Var3;
                                                switch (b52) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof i1d)) {
                                                            rd7Var32.getNotificationCenter().k(jq7.O2, dveVar32, cveVar32);
                                                            break;
                                                        } else {
                                                            eve.I1(dveVar32, cveVar32, (i1d) tLObject3, rd7Var32.currentAccount, false);
                                                            rd7Var32.l2(dveVar32, cveVar32, dveVar32 == eve.J);
                                                            rd7Var32.getNotificationCenter().k(jq7.N2, dveVar32, cveVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof i1d)) {
                                                            rd7Var32.getNotificationCenter().k(jq7.O2, dveVar32, cveVar32);
                                                            break;
                                                        } else {
                                                            eve.I1(dveVar32, cveVar32, (i1d) tLObject3, rd7Var32.currentAccount, false);
                                                            rd7Var32.getNotificationCenter().k(jq7.N2, dveVar32, cveVar32);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
                break;
            case 11:
                rd7 rd7Var2 = (rd7) obj4;
                bf bfVar = (bf) obj5;
                nq1 nq1Var = (nq1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    pm.h3(new h97((Object) rd7Var2, (Object) bfVar, (Object) nq1Var, (Object) tLObject, (Object) eVar, (Object) bundle, (byte) 23));
                    break;
                }
                break;
            case 12:
                pm.h3(new h97(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 25));
                break;
            case 13:
                pm.h3(new lb7((r38) obj5, tLObject, (String) obj4, (vtc) obj3, (vz0) obj2, bvbVar, (u38) obj));
                break;
            case 14:
                jx9 jx9Var = (jx9) obj5;
                Activity activity = (Activity) obj4;
                bf bfVar2 = (bf) obj3;
                byte[] bArr = (byte[]) obj2;
                w8d w8dVar = (w8d) obj;
                if (bvbVar != null) {
                    jx9Var.f.clear();
                    pm.h3(new gx9(jx9Var, activity, bfVar2, b3));
                    break;
                } else {
                    pm.h3(new ct9(jx9Var, activity, bfVar2, tLObject, bArr, w8dVar, (byte) 2));
                    break;
                }
            case 15:
                jx9 jx9Var2 = (jx9) obj5;
                xpb xpbVar = (xpb) obj4;
                eub eubVar = (eub) obj3;
                a9c a9cVar = (a9c) obj2;
                n57 n57Var = (n57) obj;
                if (bvbVar == null && (xpbVar.action instanceof fqb)) {
                    eub c1 = jx9Var2.getMessagesController().c1(Integer.valueOf(eubVar.id));
                    eub eubVar2 = c1 == null ? eubVar : c1;
                    byte[] bArr2 = eubVar2.key_hash;
                    if (bArr2 == null) {
                        byte[] bArr3 = eubVar2.auth_key;
                        Typeface typeface = pm.a;
                        byte[] bArr4 = new byte[16];
                        System.arraycopy(Utilities.n(bArr3), 0, bArr4, 0, 16);
                        eubVar2.key_hash = bArr4;
                        bArr2 = bArr4;
                    }
                    if (bArr2.length == 16) {
                        try {
                            byte[] o = Utilities.o(r0.length, eubVar.auth_key, 0);
                            byte[] bArr5 = new byte[36];
                            System.arraycopy(eubVar.key_hash, 0, bArr5, 0, 16);
                            System.arraycopy(o, 0, bArr5, 16, 20);
                            eubVar2.key_hash = bArr5;
                            jx9Var2.getMessagesStorage().c2(eubVar2);
                        } catch (Throwable th) {
                            xc4.g(th, true);
                        }
                    }
                    jx9Var2.a.remove(Integer.valueOf(eubVar2.id));
                    int i4 = eubVar2.layer;
                    Typeface typeface2 = pm.a;
                    eubVar2.layer = (i4 & (-65536)) | jq7.g2;
                    hg7 messagesStorage = jx9Var2.getMessagesStorage();
                    messagesStorage.a.b(new ge7(messagesStorage, eubVar2, (byte) 2));
                }
                if (bvbVar != null) {
                    jx9Var2.getMessagesStorage().S0(0, a9cVar);
                    pm.h3(new hf9(jx9Var2, a9cVar, (byte) 27));
                    break;
                } else {
                    String str3 = a9cVar.attachPath;
                    cpd cpdVar = (cpd) tLObject;
                    b9c b9cVar = a9cVar.action;
                    if (b9cVar instanceof TLRPC.TL_messageEncryptedAction) {
                        ypb ypbVar = b9cVar.encryptedAction;
                        if ((ypbVar instanceof jqb) || (ypbVar instanceof kqb)) {
                            a9cVar.date = cpdVar.date;
                        }
                    }
                    qub qubVar = cpdVar instanceof dpd ? ((dpd) cpdVar).file : null;
                    if (n57Var != null && (qubVar instanceof rub)) {
                        a9c a9cVar2 = n57Var.k;
                        fec fecVar = a9cVar2.media;
                        if ((fecVar instanceof zec) && (photo = fecVar.photo) != null) {
                            qnc qncVar = (qnc) b50.g(1, photo.sizes);
                            String str4 = qncVar.location.volume_id + "_" + qncVar.location.local_id;
                            TLRPC.TL_fileEncryptedLocation tL_fileEncryptedLocation = new TLRPC.TL_fileEncryptedLocation();
                            qncVar.location = tL_fileEncryptedLocation;
                            nqb nqbVar = xpbVar.media;
                            tL_fileEncryptedLocation.key = nqbVar.key;
                            tL_fileEncryptedLocation.iv = nqbVar.iv;
                            tL_fileEncryptedLocation.dc_id = qubVar.dc_id;
                            tL_fileEncryptedLocation.volume_id = qubVar.id;
                            tL_fileEncryptedLocation.secret = qubVar.access_hash;
                            tL_fileEncryptedLocation.local_id = qubVar.key_fingerprint;
                            String str5 = qncVar.location.volume_id + "_" + qncVar.location.local_id;
                            File file = new File(sc4.B(4), str4.concat(".jpg"));
                            jx9Var2.getFileLoader().getClass();
                            file.renameTo(sc4.L(qncVar));
                            uo5.z().O(str4, str5, vo5.h(qncVar, a9cVar2.media.photo), true);
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(a9cVar2);
                            jx9Var2.getMessagesStorage().p1(arrayList3, false, true, false, 0, false, 0, 0L);
                        } else if ((fecVar instanceof kec) && (dsbVar = fecVar.document) != null) {
                            fecVar.document = new TLRPC.TL_documentEncrypted();
                            dsb dsbVar3 = a9cVar2.media.document;
                            dsbVar3.id = qubVar.id;
                            dsbVar3.access_hash = qubVar.access_hash;
                            dsbVar3.date = dsbVar.date;
                            dsbVar3.attributes = dsbVar.attributes;
                            dsbVar3.mime_type = dsbVar.mime_type;
                            dsbVar3.size = qubVar.size;
                            nqb nqbVar2 = xpbVar.media;
                            dsbVar3.key = nqbVar2.key;
                            dsbVar3.iv = nqbVar2.iv;
                            ArrayList<qnc> arrayList4 = dsbVar.thumbs;
                            dsbVar3.thumbs = arrayList4;
                            dsbVar3.dc_id = qubVar.dc_id;
                            if (arrayList4.isEmpty()) {
                                vnc vncVar = new vnc();
                                vncVar.type = "s";
                                a9cVar2.media.document.thumbs.add(vncVar);
                            }
                            String str6 = a9cVar2.attachPath;
                            if (str6 != null && str6.startsWith(sc4.B(4).getAbsolutePath())) {
                                File file2 = new File(a9cVar2.attachPath);
                                sc4 fileLoader = jx9Var2.getFileLoader();
                                dsb dsbVar4 = a9cVar2.media.document;
                                fileLoader.getClass();
                                if (file2.renameTo(sc4.L(dsbVar4))) {
                                    n57Var.z0 = n57Var.y0;
                                    n57Var.y0 = false;
                                    a9cVar2.attachPath = "";
                                }
                            }
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(a9cVar2);
                            jx9Var2.getMessagesStorage().p1(arrayList5, false, true, false, 0, false, 0, 0L);
                        }
                        i = n57Var.t1();
                    }
                    jx9Var2.getMessagesStorage().a.b(new g56((Object) jx9Var2, (Object) a9cVar, (Object) cpdVar, i, (byte) 28));
                    break;
                }
                break;
            case 16:
                pm.h3(new ct9((m1a) obj5, bvbVar, (yyb) obj4, (w8d) obj3, (TwoStepVerificationActivity) obj2, (o2e) obj, (byte) 3));
                break;
            case 17:
                pm.h3(new ct9((u6a) obj5, tLObject, (c1c) obj4, (k6a) obj3, (String) obj2, (n57) obj, (byte) 6));
                break;
            case 18:
                pm.h3(new lb7((nva) obj5, tLObject, (n57) obj4, (n0c) obj3, (xjf) obj2, (d41) obj, bvbVar));
                break;
            case 19:
                pm.h3(new ct9((i2b) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 14));
                break;
            default:
                pm.h3(new ct9((int[]) obj5, tLObject, (rd7) obj4, (w8d[]) obj3, (u5g) obj2, (w42) obj, (byte) 19));
                break;
        }
    }

    public /* synthetic */ wo0(rd7 rd7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public /* synthetic */ wo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
