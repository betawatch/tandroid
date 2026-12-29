// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yj5(Object obj, byte b) {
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
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean z;
        ?? r16;
        byte b;
        String str;
        int size;
        int i;
        byte b2;
        String[] strArr;
        v3c v3cVar;
        TLObject tLObject2 = tLObject;
        byte b3 = this.a;
        byte b4 = 23;
        String str2 = null;
        byte b5 = 8;
        byte b6 = 13;
        byte b7 = 5;
        byte b8 = 2;
        byte b9 = 3;
        boolean z2 = true;
        boolean z3 = true;
        byte b10 = 0;
        int i2 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                nm.h3(new va5((ek5) obj, tL_error, b5));
                break;
            case 1:
                nm.h3(new va5((c06) obj, tLObject2, b4));
                break;
            case 2:
                nm.h3(new hz5((l06) obj, tL_error, tLObject2, b9));
                break;
            case 3:
                nm.h3(new m66((dd6) obj, tLObject2, b6));
                break;
            case 4:
                nm.h3(new dn6((yn6) obj, tL_error, b9));
                break;
            case 5:
                nm.h3(new un6((po6) obj, tL_error, tLObject2, z2 ? 1 : 0));
                break;
            case 6:
                nm.h3(new un6((uo6) obj, tLObject2, tL_error, b7));
                break;
            case 7:
                nm.h3(new un6((ed7) obj, tL_error, tLObject2, b4));
                break;
            case 8:
                ((ConnectionsManager) obj).cleanup(false);
                nm.h3(new ah7(tLObject2, (byte) 0));
                break;
            case 9:
                nm.h3(new bv2((Runnable) obj, b8));
                break;
            case 10:
                ak7 ak7Var = (ak7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject2 instanceof e9d ? ((e9d) tLObject2).participant : null;
                boolean z4 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                ak7Var.a(z4, tL_chatAdminRights, str2);
                break;
            case 11:
                nm.h3(new fk7((gk7) obj, tLObject2, (byte) 0));
                break;
            case 12:
                hk7 hk7Var = (hk7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject2 instanceof nld) {
                    ArrayList<TLRPC.Document> arrayList2 = ((nld) tLObject2).documents;
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Document document = arrayList2.get(i3);
                        i3++;
                        arrayList.add(hk7Var.d(document));
                    }
                }
                nm.h3(new kh7(hk7Var, tLObject2, arrayList, b7));
                break;
            case 13:
                nm.h3(new kv7((NotificationsSettingsActivity) obj, b7));
                break;
            case 14:
                nm.h3(new s28((h48) obj, tL_error, tLObject2, b9));
                break;
            case 15:
                hb8 hb8Var = (hb8) obj;
                if (tL_error != null && tL_error.text != null) {
                    nm.h3(new lv7(hb8Var, tL_error, (byte) 28));
                    break;
                }
                break;
            case 16:
                nm.h3(new oc8((rt8) obj, tLObject2, (byte) 26));
                break;
            case 17:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                nm.h3(new s28((Object) premiumPreviewFragment, (Object) tL_error, (Object) tLObject2, (byte) 24));
                break;
            case 18:
                nm.h3(new zw8((PrivacyControlActivity) obj, tLObject2, z3 ? 1 : 0));
                break;
            case 19:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject2 != null) {
                    nm.h3(new zw8(privacySettingsActivity, (j6d) tLObject2, b9));
                    break;
                }
                break;
            case 20:
                j29 j29Var = (j29) obj;
                int i4 = j29Var.f;
                if (tLObject2 instanceof ehd) {
                    ehd ehdVar = (ehd) tLObject2;
                    mk7.w1(i4).o4(ehdVar.users, false);
                    mk7.w1(i4).h4(ehdVar.chats, false);
                    tLObject2 = ehdVar.webpage;
                }
                if (tLObject2 instanceof d5d) {
                    ArrayList arrayList3 = new ArrayList();
                    d5d d5dVar = (d5d) tLObject2;
                    xjc xjcVar = d5dVar.cached_page;
                    if (xjcVar != null) {
                        int size3 = xjcVar.blocks.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size3) {
                                TL_iv.PageBlock pageBlock = d5dVar.cached_page.blocks.get(i5);
                                if (pageBlock instanceof TL_iv.pageBlockList) {
                                    if (i5 != 0) {
                                        TL_iv.PageBlock pageBlock2 = d5dVar.cached_page.blocks.get(i5 - 1);
                                        if (pageBlock2 instanceof TL_iv.pageBlockParagraph) {
                                            str = l.y(((TL_iv.pageBlockParagraph) pageBlock2).text).toString();
                                            TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                                            size = pageblocklist.items.size();
                                            i = b10;
                                            while (i < size) {
                                                zjc zjcVar = pageblocklist.items.get(i);
                                                if (zjcVar instanceof ckc) {
                                                    ckc ckcVar = (ckc) zjcVar;
                                                    String C = l.C(ckcVar.text);
                                                    String charSequence = l.y(ckcVar.text).toString();
                                                    if (!TextUtils.isEmpty(C) && !TextUtils.isEmpty(charSequence)) {
                                                        b2 = b10;
                                                        if (str != null) {
                                                            strArr = new String[2];
                                                            strArr[b2] = fj6.M0(2131744991, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = fj6.M0(2131744991, null);
                                                        }
                                                        arrayList3.add(new zj7(charSequence, strArr, C));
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
                                    TL_iv.pageBlockList pageblocklist2 = (TL_iv.pageBlockList) pageBlock;
                                    size = pageblocklist2.items.size();
                                    i = b10;
                                    while (i < size) {
                                    }
                                    b = b10;
                                } else {
                                    b = b10;
                                    if (!(pageBlock instanceof TL_iv.pageBlockAnchor)) {
                                    }
                                }
                                i5++;
                                b10 = b;
                            } else {
                                b = b10;
                            }
                        }
                        j29Var.I = d5dVar;
                        r16 = b;
                    } else {
                        r16 = false;
                    }
                    nm.h3(new zw8(j29Var, arrayList3, (byte) 22));
                    z = r16;
                } else {
                    z = false;
                }
                j29Var.J = z;
                break;
            case 21:
                nm.h3(new n99((jb9) obj, tLObject2, (byte) 11));
                break;
            case 22:
                jd9 jd9Var = (jd9) obj;
                if (tLObject2 instanceof gfd) {
                    gfd gfdVar = (gfd) tLObject2;
                    int i6 = gfdVar.count;
                    gfdVar.users.size();
                    jd9Var.post(new n19(jd9Var, i6, gfdVar, b9));
                    break;
                }
                break;
            case 23:
                nm.h3(new md9((vd9) obj, tLObject2, b10));
                break;
            case 24:
                nm.h3(new po9((qo9) obj, tLObject2, b10));
                break;
            case 25:
                nm.h3(new po9((it9) obj, tLObject2, b7));
                break;
            case 26:
                nm.h3(new po9((ow9) obj, tLObject2, b5));
                break;
            case 27:
                nm.h3(new e49((pw9) obj, tLObject2, tL_error, b6));
                break;
            case 28:
                g0a g0aVar = (g0a) obj;
                int i7 = g0aVar.e;
                if (tLObject2 instanceof ijd) {
                    ijd ijdVar = (ijd) tLObject2;
                    mk7.w1(i7).o4(ijdVar.users, false);
                    mk7.w1(i7).h4(ijdVar.chats, false);
                    if (g0aVar.S != null && !g0aVar.w) {
                        while (true) {
                            if (i2 < ijdVar.participants.size()) {
                                if (gj3.n(ijdVar.participants.get(i2).peer) == g0aVar.b) {
                                    g0aVar.y = ijdVar.participants.get(i2);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        u3c u3cVar = g0aVar.y;
                        if (u3cVar != null && (v3cVar = u3cVar.video) != null) {
                            NativeInstance nativeInstance = g0aVar.S;
                            String str3 = v3cVar.endpoint;
                            NativeInstance.SsrcGroup[] J = g0a.J(v3cVar);
                            g0aVar.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str3, J, g0aVar.T, gj3.n(g0aVar.y.peer));
                            nm.h3(new po9(g0aVar, g0aVar.y.video.endpoint, (byte) 18));
                            break;
                        } else {
                            nm.h3(new c0a(g0aVar, b8));
                            break;
                        }
                    }
                }
                break;
            default:
                nm.h3(new t8a((uba) obj, tLObject2, b8));
                break;
        }
    }
}
