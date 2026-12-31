// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zg5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0178  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, jxb jxbVar) {
        jqb jqbVar;
        boolean z;
        ?? r16;
        byte b;
        String str;
        int size;
        int i;
        byte b2;
        String[] strArr;
        yyb yybVar;
        TLObject tLObject2 = tLObject;
        byte b3 = this.a;
        byte b4 = 23;
        String str2 = null;
        byte b5 = 8;
        byte b6 = 13;
        byte b7 = 5;
        byte b8 = 3;
        byte b9 = 2;
        boolean z2 = true;
        boolean z3 = true;
        byte b10 = 0;
        int i2 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                pm.h3(new b85((ch5) obj, jxbVar, b5));
                break;
            case 1:
                pm.h3(new b85((qw5) obj, tLObject2, b4));
                break;
            case 2:
                pm.h3(new vv5((zw5) obj, jxbVar, tLObject2, b8));
                break;
            case 3:
                pm.h3(new b36((p96) obj, tLObject2, b6));
                break;
            case 4:
                pm.h3(new mj6((hk6) obj, jxbVar, b8));
                break;
            case 5:
                pm.h3(new dk6((yk6) obj, jxbVar, tLObject2, z2 ? 1 : 0));
                break;
            case 6:
                pm.h3(new dk6((dl6) obj, tLObject2, jxbVar, b7));
                break;
            case 7:
                pm.h3(new dk6((a97) obj, jxbVar, tLObject2, b4));
                break;
            case 8:
                ((ConnectionsManager) obj).cleanup(false);
                pm.h3(new oc7(tLObject2, (byte) 0));
                break;
            case 9:
                pm.h3(new mt2((Runnable) obj, b9));
                break;
            case 10:
                uf7 uf7Var = (uf7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject2 instanceof ghd ? ((ghd) tLObject2).participant : null;
                boolean z4 = (jxbVar != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    jqb jqbVar2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    jqbVar = jqbVar2;
                } else {
                    jqbVar = null;
                }
                uf7Var.a(z4, jqbVar, str2);
                break;
            case 11:
                pm.h3(new zf7((ag7) obj, tLObject2, (byte) 0));
                break;
            case 12:
                bg7 bg7Var = (bg7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject2 instanceof iud) {
                    ArrayList<TLRPC.Document> arrayList2 = ((iud) tLObject2).documents;
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Document document = arrayList2.get(i3);
                        i3++;
                        arrayList.add(bg7Var.d(document));
                    }
                }
                pm.h3(new xc7(bg7Var, tLObject2, arrayList, b7));
                break;
            case 13:
                pm.h3(new sr7((NotificationsSettingsActivity) obj, b9));
                break;
            case 14:
                pm.h3(new ky7((xz7) obj, jxbVar, tLObject2, b8));
                break;
            case 15:
                s68 s68Var = (s68) obj;
                if (jxbVar != null && jxbVar.text != null) {
                    pm.h3(new dr7(s68Var, jxbVar, (byte) 28));
                    break;
                }
                break;
            case 16:
                pm.h3(new y78((uo8) obj, tLObject2, (byte) 26));
                break;
            case 17:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                pm.h3(new ky7((Object) premiumPreviewFragment, (Object) jxbVar, (Object) tLObject2, (byte) 24));
                break;
            case 18:
                pm.h3(new as8((PrivacyControlActivity) obj, tLObject2, z3 ? 1 : 0));
                break;
            case 19:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject2 != null) {
                    pm.h3(new as8(privacySettingsActivity, (led) tLObject2, (byte) 4));
                    break;
                }
                break;
            case 20:
                gx8 gx8Var = (gx8) obj;
                int i4 = gx8Var.f;
                if (tLObject2 instanceof spd) {
                    spd spdVar = (spd) tLObject2;
                    gg7.w1(i4).o4(spdVar.users, false);
                    gg7.w1(i4).h4(spdVar.chats, false);
                    tLObject2 = spdVar.webpage;
                }
                if (tLObject2 instanceof tcd) {
                    ArrayList arrayList3 = new ArrayList();
                    tcd tcdVar = (tcd) tLObject2;
                    vjc vjcVar = tcdVar.cached_page;
                    if (vjcVar != null) {
                        int size3 = vjcVar.blocks.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size3) {
                                wjc wjcVar = tcdVar.cached_page.blocks.get(i5);
                                if (wjcVar instanceof dlc) {
                                    if (i5 != 0) {
                                        wjc wjcVar2 = tcdVar.cached_page.blocks.get(i5 - 1);
                                        if (wjcVar2 instanceof ilc) {
                                            str = l.y(((ilc) wjcVar2).text).toString();
                                            dlc dlcVar = (dlc) wjcVar;
                                            size = dlcVar.items.size();
                                            i = b10;
                                            while (i < size) {
                                                zlc zlcVar = dlcVar.items.get(i);
                                                if (zlcVar instanceof cmc) {
                                                    cmc cmcVar = (cmc) zlcVar;
                                                    String C = l.C(cmcVar.text);
                                                    String charSequence = l.y(cmcVar.text).toString();
                                                    if (!TextUtils.isEmpty(C) && !TextUtils.isEmpty(charSequence)) {
                                                        b2 = b10;
                                                        if (str != null) {
                                                            strArr = new String[2];
                                                            strArr[b2] = rf6.M0(2131744991, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = rf6.M0(2131744991, null);
                                                        }
                                                        arrayList3.add(new tf7(charSequence, strArr, C));
                                                        i++;
                                                        b10 = b2;
                                                    }
                                                }
                                                b2 = b10;
                                                i++;
                                                b10 = b2;
                                            }
                                            b = b10;
                                        }
                                    }
                                    str = null;
                                    dlc dlcVar2 = (dlc) wjcVar;
                                    size = dlcVar2.items.size();
                                    i = b10;
                                    while (i < size) {
                                    }
                                    b = b10;
                                } else {
                                    b = b10;
                                    if (!(wjcVar instanceof yjc)) {
                                    }
                                }
                                i5++;
                                b10 = b;
                            } else {
                                b = b10;
                            }
                        }
                        gx8Var.I = tcdVar;
                        r16 = b;
                    } else {
                        r16 = false;
                    }
                    pm.h3(new as8(gx8Var, arrayList3, (byte) 22));
                    z = r16;
                } else {
                    z = false;
                }
                gx8Var.J = z;
                break;
            case 21:
                pm.h3(new e49((c69) obj, tLObject2, (byte) 11));
                break;
            case 22:
                b89 b89Var = (b89) obj;
                if (tLObject2 instanceof nnd) {
                    nnd nndVar = (nnd) tLObject2;
                    int i6 = nndVar.count;
                    nndVar.users.size();
                    b89Var.post(new lw8(b89Var, i6, nndVar, b8));
                    break;
                }
                break;
            case 23:
                pm.h3(new e89((k89) obj, tLObject2, b10));
                break;
            case 24:
                pm.h3(new cj9((dj9) obj, tLObject2, b10));
                break;
            case 25:
                pm.h3(new cj9((rn9) obj, tLObject2, b7));
                break;
            case 26:
                pm.h3(new cj9((pq9) obj, tLObject2, b5));
                break;
            case 27:
                pm.h3(new yy8((qq9) obj, tLObject2, jxbVar, b6));
                break;
            case 28:
                iu9 iu9Var = (iu9) obj;
                int i7 = iu9Var.e;
                if (tLObject2 instanceof csd) {
                    csd csdVar = (csd) tLObject2;
                    gg7.w1(i7).o4(csdVar.users, false);
                    gg7.w1(i7).h4(csdVar.chats, false);
                    if (iu9Var.S != null && !iu9Var.w) {
                        while (true) {
                            if (i2 < csdVar.participants.size()) {
                                if (nth.n(csdVar.participants.get(i2).peer) == iu9Var.b) {
                                    iu9Var.y = csdVar.participants.get(i2);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        xyb xybVar = iu9Var.y;
                        if (xybVar != null && (yybVar = xybVar.video) != null) {
                            NativeInstance nativeInstance = iu9Var.S;
                            String str3 = yybVar.endpoint;
                            NativeInstance.SsrcGroup[] J = iu9.J(yybVar);
                            iu9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str3, J, iu9Var.T, nth.n(iu9Var.y.peer));
                            pm.h3(new cj9(iu9Var, iu9Var.y.video.endpoint, (byte) 18));
                            break;
                        } else {
                            pm.h3(new eu9(iu9Var, b9));
                            break;
                        }
                    }
                }
                break;
            default:
                pm.h3(new s2a((u5a) obj, tLObject2, b9));
                break;
        }
    }
}
