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
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xac(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        hmd hmdVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                ((yac) this.c).b((short[]) this.d, this.b);
                break;
            case 1:
                ecc eccVar = (ecc) this.c;
                kn1 kn1Var = (kn1) this.d;
                int i = this.b;
                zw1 zw1Var = kn1Var.b;
                int i2 = zw1.Td;
                zw1Var.Xa(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                eccVar.b(z);
                break;
            case 2:
                ug7 ug7Var = (ug7) this.c;
                ve2 ve2Var = (ve2) this.d;
                int i3 = this.b;
                HashMap hashMap = nlc.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(nlc.v(ug7Var)));
                }
                if (ve2Var != null) {
                    ve2Var.Y(3);
                }
                v18.f(i3).k(v18.C1, ug7Var);
                v18.f(i3).k(v18.G1, new Object[0]);
                break;
            case 3:
                luc lucVar = (luc) this.c;
                String str = (String) this.d;
                int i4 = this.b;
                lucVar.c.remove(str);
                ConnectionsManager.getInstance(lucVar.a).cancelRequest(i4, true);
                break;
            case 4:
                jz1 jz1Var = (jz1) this.c;
                String str2 = (String) this.d;
                int i5 = this.b;
                jz1Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str2);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    pj4.g(e, true);
                    j = 0;
                }
                cm.f3(new zj7(jz1Var, i5, mediaMetadataRetriever, j));
                break;
            case 5:
                int i6 = this.b;
                kad kadVar = (kad) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new tc(objArr == true ? 1 : 0), new o((Object) kadVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 6:
                Context context = (Context) this.c;
                int i7 = this.b;
                String str3 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str3)) {
                    String str4 = ep7.s1(i7).q4.Q1.f;
                    if (TextUtils.isEmpty(str4)) {
                        str4 = "https://tonviewer.com/";
                    } else if (!str4.endsWith("/")) {
                        str4 = str4.concat("/");
                    }
                    StringBuilder l = y40.l(str4, "transaction/");
                    l.append(Uri.encode(str3));
                    l21.w(context, l.toString(), false);
                    break;
                }
                break;
            case 7:
                xbd xbdVar = (xbd) this.c;
                int i8 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (xbdVar.f0 == i8) {
                    xbdVar.i(bitmapArr);
                    xbdVar.a.run();
                    break;
                }
                break;
            case 8:
                ced cedVar = (ced) this.c;
                int i9 = this.b;
                igd igdVar = (igd) this.d;
                int i10 = i9 + 1;
                ArrayList arrayList = cedVar.w;
                if (i10 < arrayList.size()) {
                    ((igd) arrayList.get(i10)).a.requestFocus();
                    break;
                } else {
                    cm.w1(igdVar);
                    break;
                }
            case 9:
                bgd bgdVar = (bgd) this.c;
                int i11 = this.b;
                igd igdVar2 = (igd) this.d;
                int i12 = i11 + 1;
                ArrayList arrayList2 = bgdVar.d;
                if (i12 < arrayList2.size()) {
                    ((igd) arrayList2.get(i12)).a.requestFocus();
                    break;
                } else {
                    cm.w1(igdVar2);
                    break;
                }
            case 10:
                int i13 = this.b;
                String str5 = (String) this.c;
                yvc yvcVar = (yvc) this.d;
                vgd[] vgdVarArr = vgd.f;
                vgd vgdVar = vgdVarArr[i13];
                if (vgdVar == null) {
                    vgdVar = new vgd(i13);
                    vgdVarArr[i13] = vgdVar;
                }
                vgdVar.d(str5, true, null, null, yvcVar);
                break;
            case 11:
                ohd ohdVar = (ohd) this.c;
                int i14 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = ohdVar.e;
                WallpapersListActivity wallpapersListActivity = ohdVar.I;
                ArrayList arrayList3 = ohdVar.d;
                if (i14 == ohdVar.w) {
                    ohdVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        ohdVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i15 = 0; i15 < size2; i15++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i15);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                t07 t07Var = new t07();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = kj4.x(photo.sizes, cm.a1(false), false, null, false);
                                    TLRPC.PhotoSize x2 = kj4.x(botInlineResult.photo.sizes, v18.q5, false, null, false);
                                    if (x != null) {
                                        t07Var.E = x.w;
                                        t07Var.F = x.h;
                                        t07Var.L = x;
                                        t07Var.K = botInlineResult.photo;
                                        t07Var.G = x.size;
                                        t07Var.M = x2;
                                        t07Var.B = botInlineResult.id;
                                        t07Var.H = false;
                                        arrayList3.add(t07Var);
                                        hashMap2.put(t07Var.B, t07Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i16 = 0;
                                    while (true) {
                                        if (i16 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i16);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                t07Var.E = documentAttribute.w;
                                                t07Var.F = documentAttribute.h;
                                            } else {
                                                i16++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        t07Var.D = webDocument.url;
                                    } else {
                                        t07Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    t07Var.C = webDocument2.url;
                                    t07Var.G = webDocument2.size;
                                    t07Var.B = botInlineResult.id;
                                    t07Var.H = false;
                                    arrayList3.add(t07Var);
                                    hashMap2.put(t07Var.B, t07Var);
                                }
                            }
                        }
                        ohdVar.f = size == arrayList3.size() || ohdVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i17 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i17 != 0) {
                            ohdVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
                        }
                        wallpapersListActivity.L.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.R)) - ceil);
                    }
                    wallpapersListActivity.O.c();
                    break;
                }
                break;
            default:
                z zVar = (z) this.c;
                int i18 = this.b;
                String str6 = (String) this.d;
                if (!zVar.A && (hmdVar = zVar.R) != null) {
                    if (i18 != 13) {
                        boolean equals = "1".equals(str6);
                        if (hmdVar.z != equals) {
                            hmdVar.z = equals;
                            wld wldVar = hmdVar.d;
                            if (wldVar != null) {
                                wldVar.getClass();
                                amd.F();
                                break;
                            }
                        }
                    } else if (hmdVar.d != null && !TextUtils.isEmpty(str6)) {
                        cm.g(str6);
                        e S = cm.F3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str6.length() > 80) {
                                str6 = str6.substring(0, 80).concat("…");
                            }
                            d51.b0(S).Q(R.raw.copy, 36, on6.a0(null, null, 2131742285, str6)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ xac(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ xac(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
