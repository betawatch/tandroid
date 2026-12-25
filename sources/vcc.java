// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_payments_getOnrampProviders;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vcc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vcc(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        mnd mndVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                adc adcVar = (adc) this.c;
                go1 go1Var = (go1) this.d;
                int i = this.b;
                wx1 wx1Var = go1Var.b;
                int i2 = wx1.Xd;
                wx1Var.bb(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                adcVar.b(z);
                break;
            case 1:
                qh7 qh7Var = (qh7) this.c;
                wf2 wf2Var = (wf2) this.d;
                int i3 = this.b;
                HashMap hashMap = jmc.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(jmc.v(qh7Var)));
                }
                if (wf2Var != null) {
                    wf2Var.V(3);
                }
                v28.f(i3).k(v28.C1, qh7Var);
                v28.f(i3).k(v28.G1, new Object[0]);
                break;
            case 2:
                kvc kvcVar = (kvc) this.c;
                String str = (String) this.d;
                int i4 = this.b;
                kvcVar.c.remove(str);
                ConnectionsManager.getInstance(kvcVar.a).cancelRequest(i4, true);
                break;
            case 3:
                int i5 = this.b;
                String str2 = (String) this.c;
                long j2 = ((TLRPC.User) this.d).id;
                String d = gwc.d(i5, str2);
                gwc.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i5).getCurrentTime()).putLong(d.concat("_bot"), j2).remove(d.concat("_accepted")).commit();
                break;
            case 4:
                f02 f02Var = (f02) this.c;
                String str3 = (String) this.d;
                int i6 = this.b;
                f02Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str3);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    rk4.g(e, true);
                    j = 0;
                }
                cn.g3(new vk7(f02Var, i6, mediaMetadataRetriever, j));
                break;
            case 5:
                int i7 = this.b;
                nbd nbdVar = (nbd) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i7);
                connectionsManager.sendRequestTyped(new TLMethod_payments_getOnrampProviders(), new oc(objArr == true ? 1 : 0), new lfd(nbdVar, cVar, connectionsManager));
                break;
            case 6:
                Context context = (Context) this.c;
                int i8 = this.b;
                String str4 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str4)) {
                    String str5 = cq7.w1(i8).r4.V1.f;
                    if (TextUtils.isEmpty(str5)) {
                        str5 = "https://tonviewer.com/";
                    } else if (!str5.endsWith("/")) {
                        str5 = str5.concat("/");
                    }
                    StringBuilder l = y50.l(str5, "transaction/");
                    l.append(Uri.encode(str4));
                    k31.w(context, l.toString(), false);
                    break;
                }
                break;
            case 7:
                add addVar = (add) this.c;
                int i9 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (addVar.f0 == i9) {
                    addVar.i(bitmapArr);
                    addVar.a.run();
                    break;
                }
                break;
            case 8:
                hfd hfdVar = (hfd) this.c;
                int i10 = this.b;
                nhd nhdVar = (nhd) this.d;
                int i11 = i10 + 1;
                ArrayList arrayList = hfdVar.w;
                if (i11 < arrayList.size()) {
                    ((nhd) arrayList.get(i11)).a.requestFocus();
                    break;
                } else {
                    cn.x1(nhdVar);
                    break;
                }
            case 9:
                ghd ghdVar = (ghd) this.c;
                int i12 = this.b;
                nhd nhdVar2 = (nhd) this.d;
                int i13 = i12 + 1;
                ArrayList arrayList2 = ghdVar.d;
                if (i13 < arrayList2.size()) {
                    ((nhd) arrayList2.get(i13)).a.requestFocus();
                    break;
                } else {
                    cn.x1(nhdVar2);
                    break;
                }
            case 10:
                int i14 = this.b;
                String str6 = (String) this.c;
                cxc cxcVar = (cxc) this.d;
                aid[] aidVarArr = aid.f;
                aid aidVar = aidVarArr[i14];
                if (aidVar == null) {
                    aidVar = new aid(i14);
                    aidVarArr[i14] = aidVar;
                }
                aidVar.d(str6, true, null, null, cxcVar);
                break;
            case 11:
                tid tidVar = (tid) this.c;
                int i15 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = tidVar.e;
                WallpapersListActivity wallpapersListActivity = tidVar.I;
                ArrayList arrayList3 = tidVar.d;
                if (i15 == tidVar.w) {
                    tidVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        tidVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i16 = 0; i16 < size2; i16++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i16);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                p17 p17Var = new p17();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = mk4.y(photo.sizes, cn.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = mk4.y(botInlineResult.photo.sizes, v28.q5, false, null, false);
                                    if (y != null) {
                                        p17Var.E = y.w;
                                        p17Var.F = y.h;
                                        p17Var.L = y;
                                        p17Var.K = botInlineResult.photo;
                                        p17Var.G = y.size;
                                        p17Var.M = y2;
                                        p17Var.B = botInlineResult.id;
                                        p17Var.H = false;
                                        arrayList3.add(p17Var);
                                        hashMap2.put(p17Var.B, p17Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i17);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                p17Var.E = documentAttribute.w;
                                                p17Var.F = documentAttribute.h;
                                            } else {
                                                i17++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        p17Var.D = webDocument.url;
                                    } else {
                                        p17Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    p17Var.C = webDocument2.url;
                                    p17Var.G = webDocument2.size;
                                    p17Var.B = botInlineResult.id;
                                    p17Var.H = false;
                                    arrayList3.add(p17Var);
                                    hashMap2.put(p17Var.B, p17Var);
                                }
                            }
                        }
                        tidVar.f = size == arrayList3.size() || tidVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i18 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i18 != 0) {
                            tidVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
                        }
                        wallpapersListActivity.L.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.R)) - ceil);
                    }
                    wallpapersListActivity.O.c();
                    break;
                }
                break;
            default:
                z zVar = (z) this.c;
                int i19 = this.b;
                String str7 = (String) this.d;
                if (!zVar.A && (mndVar = zVar.R) != null) {
                    if (i19 != 13) {
                        boolean equals = "1".equals(str7);
                        if (mndVar.z != equals) {
                            mndVar.z = equals;
                            cnd cndVar = mndVar.d;
                            if (cndVar != null) {
                                cndVar.getClass();
                                gnd.E();
                                break;
                            }
                        }
                    } else if (mndVar.d != null && !TextUtils.isEmpty(str7)) {
                        cn.g(str7);
                        e T = cn.G3() ? LaunchActivity.T() : null;
                        if (T != null) {
                            if (str7.length() > 80) {
                                str7 = str7.substring(0, 80).concat("…");
                            }
                            b61.b0(T).Q(R.raw.copy, 36, uo6.a0(null, null, 2131742212, str7)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ vcc(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ vcc(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
