// default package

import android.content.Context;
import android.graphics.Bitmap;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yic implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yic(int i, exc excVar, c cVar) {
        this.a = (byte) 1;
        this.b = i;
        this.c = excVar;
        this.d = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        z8d z8dVar;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                ajc ajcVar = (ajc) this.c;
                String str = (String) this.d;
                int i = this.b;
                ajcVar.c.remove(str);
                ConnectionsManager.getInstance(ajcVar.a).cancelRequest(i, true);
                break;
            case 1:
                int i2 = this.b;
                exc excVar = (exc) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new qc(objArr == true ? 1 : 0), new p((Object) excVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 2:
                Context context = (Context) this.c;
                int i3 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = kh7.s1(i3).n4.R1.f;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "https://tonviewer.com/";
                    } else if (!str3.endsWith("/")) {
                        str3 = str3.concat("/");
                    }
                    StringBuilder l = a10.l(str3, "transaction/");
                    l.append(Uri.encode(str2));
                    l11.w(context, l.toString(), false);
                    break;
                }
                break;
            case 3:
                ryc rycVar = (ryc) this.c;
                int i4 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (rycVar.f0 == i4) {
                    rycVar.i(bitmapArr);
                    rycVar.a.run();
                    break;
                }
                break;
            case 4:
                w0d w0dVar = (w0d) this.c;
                int i5 = this.b;
                b3d b3dVar = (b3d) this.d;
                int i6 = i5 + 1;
                ArrayList arrayList = w0dVar.w;
                if (i6 < arrayList.size()) {
                    ((b3d) arrayList.get(i6)).a.requestFocus();
                    break;
                } else {
                    pl.v1(b3dVar);
                    break;
                }
            case 5:
                u2d u2dVar = (u2d) this.c;
                int i7 = this.b;
                b3d b3dVar2 = (b3d) this.d;
                int i8 = i7 + 1;
                ArrayList arrayList2 = u2dVar.d;
                if (i8 < arrayList2.size()) {
                    ((b3d) arrayList2.get(i8)).a.requestFocus();
                    break;
                } else {
                    pl.v1(b3dVar2);
                    break;
                }
            case 6:
                int i9 = this.b;
                String str4 = (String) this.d;
                fkc fkcVar = (fkc) this.c;
                o3d[] o3dVarArr = o3d.f;
                o3d o3dVar = o3dVarArr[i9];
                if (o3dVar == null) {
                    o3dVar = new o3d(i9);
                    o3dVarArr[i9] = o3dVar;
                }
                o3dVar.d(str4, true, null, null, fkcVar);
                break;
            case 7:
                h4d h4dVar = (h4d) this.c;
                int i10 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = h4dVar.e;
                WallpapersListActivity wallpapersListActivity = h4dVar.F;
                ArrayList arrayList3 = h4dVar.d;
                if (i10 == h4dVar.w) {
                    h4dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        h4dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i11);
                            if ("photo".equals(botInlineResult.type) && !hashMap.containsKey(botInlineResult.id)) {
                                at6 at6Var = new at6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = ze4.x(photo.sizes, pl.Z0(false), false, null, false);
                                    TLRPC.PhotoSize x2 = ze4.x(botInlineResult.photo.sizes, rt7.q5, false, null, false);
                                    if (x != null) {
                                        at6Var.E = x.w;
                                        at6Var.F = x.h;
                                        at6Var.L = x;
                                        at6Var.K = botInlineResult.photo;
                                        at6Var.G = x.size;
                                        at6Var.M = x2;
                                        at6Var.B = botInlineResult.id;
                                        at6Var.H = false;
                                        arrayList3.add(at6Var);
                                        hashMap.put(at6Var.B, at6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i12);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                at6Var.E = documentAttribute.w;
                                                at6Var.F = documentAttribute.h;
                                            } else {
                                                i12++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        at6Var.D = webDocument.url;
                                    } else {
                                        at6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    at6Var.C = webDocument2.url;
                                    at6Var.G = webDocument2.size;
                                    at6Var.B = botInlineResult.id;
                                    at6Var.H = false;
                                    arrayList3.add(at6Var);
                                    hashMap.put(at6Var.B, at6Var);
                                }
                            }
                        }
                        h4dVar.f = size == arrayList3.size() || h4dVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i13 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i13 != 0) {
                            h4dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
                        }
                        wallpapersListActivity.I.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.O)) - ceil);
                    }
                    wallpapersListActivity.L.c();
                    break;
                }
                break;
            default:
                z zVar = (z) this.c;
                int i14 = this.b;
                String str5 = (String) this.d;
                if (!zVar.A && (z8dVar = zVar.R) != null) {
                    if (i14 != 13) {
                        boolean equals = "1".equals(str5);
                        if (z8dVar.z != equals) {
                            z8dVar.z = equals;
                            fcf fcfVar = z8dVar.d;
                            if (fcfVar != null) {
                                fcfVar.getClass();
                                t8d.F();
                                break;
                            }
                        }
                    } else if (z8dVar.d != null && !TextUtils.isEmpty(str5)) {
                        pl.g(str5);
                        e S = pl.E3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str5.length() > 80) {
                                str5 = str5.substring(0, 80).concat("…");
                            }
                            c41.b0(S).Q(R.raw.copy, 36, ag6.a0(null, null, 2131742365, str5)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ yic(int i, String str, fkc fkcVar) {
        this.a = (byte) 6;
        this.b = i;
        this.d = str;
        this.c = fkcVar;
    }

    public /* synthetic */ yic(ajc ajcVar, String str, int i) {
        this.a = (byte) 0;
        this.c = ajcVar;
        this.d = str;
        this.b = i;
    }

    public /* synthetic */ yic(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
