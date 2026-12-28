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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wj5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017d  */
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
        e1c e1cVar;
        TLObject tLObject2 = tLObject;
        byte b3 = this.a;
        byte b4 = 4;
        byte b5 = 23;
        byte b6 = 21;
        String str2 = null;
        byte b7 = 13;
        byte b8 = 27;
        byte b9 = 3;
        byte b10 = 2;
        boolean z2 = true;
        byte b11 = 0;
        int i2 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                nm.h3(new va5((ck5) obj, tL_error, (byte) 8));
                break;
            case 1:
                nm.h3(new va5((b06) obj, tLObject2, b5));
                break;
            case 2:
                nm.h3(new oz5((k06) obj, tL_error, tLObject2, b10));
                break;
            case 3:
                nm.h3(new j66((zc6) obj, tLObject2, b7));
                break;
            case 4:
                nm.h3(new vm6(obj, (Object) tL_error, (byte) (z2 ? 1 : 0)));
                break;
            case 5:
                nm.h3(new in6(obj, (Object) tL_error, (Object) tLObject2, (byte) 0));
                break;
            case 6:
                nm.h3(new in6(obj, tLObject2, (Object) tL_error, b4));
                break;
            case 7:
                nm.h3(new in6(obj, (Object) tL_error, (Object) tLObject2, (byte) 22));
                break;
            case 8:
                ((ConnectionsManager) obj).cleanup(false);
                nm.h3(new tf7(tLObject2, (byte) 0));
                break;
            case 9:
                nm.h3(new av2((Runnable) obj, b10));
                break;
            case 10:
                vi7 vi7Var = (vi7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject2 instanceof k6d ? ((k6d) tLObject2).participant : null;
                boolean z3 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                vi7Var.a(z3, tL_chatAdminRights, str2);
                break;
            case 11:
                nm.h3(new d77((aj7) obj, tLObject2, b8));
                break;
            case 12:
                bj7 bj7Var = (bj7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject2 instanceof tid) {
                    ArrayList<TLRPC.Document> arrayList2 = ((tid) tLObject2).documents;
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Document document = arrayList2.get(i3);
                        i3++;
                        arrayList.add(bj7Var.d(document));
                    }
                }
                nm.h3(new jg7(bj7Var, tLObject2, arrayList, b4));
                break;
            case 13:
                nm.h3(new su7((NotificationsSettingsActivity) obj, b9));
                break;
            case 14:
                nm.h3(new o28(obj, (Object) tL_error, (Object) tLObject2, (byte) 0));
                break;
            case 15:
                p98 p98Var = (p98) obj;
                if (tL_error != null && tL_error.text != null) {
                    nm.h3(new wu7(p98Var, tL_error, b5));
                    break;
                }
                break;
            case 16:
                nm.h3(new nd8((zr8) obj, tLObject2, b6));
                break;
            case 17:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                nm.h3(new o28(premiumPreviewFragment, tL_error, tLObject2, b6));
                break;
            case 18:
                nm.h3(new nd8((PrivacyControlActivity) obj, tLObject2, (byte) 26));
                break;
            case 19:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject2 != null) {
                    nm.h3(new nd8(privacySettingsActivity, (p3d) tLObject2, (byte) 28));
                    break;
                }
                break;
            case 20:
                s09 s09Var = (s09) obj;
                int i4 = s09Var.f;
                if (tLObject2 instanceof ked) {
                    ked kedVar = (ked) tLObject2;
                    gj7.w1(i4).q4(kedVar.users, false);
                    gj7.w1(i4).j4(kedVar.chats, false);
                    tLObject2 = kedVar.webpage;
                }
                if (tLObject2 instanceof j2d) {
                    ArrayList arrayList3 = new ArrayList();
                    j2d j2dVar = (j2d) tLObject2;
                    fhc fhcVar = j2dVar.cached_page;
                    if (fhcVar != null) {
                        int size3 = fhcVar.blocks.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size3) {
                                TL_iv.PageBlock pageBlock = j2dVar.cached_page.blocks.get(i5);
                                if (pageBlock instanceof TL_iv.pageBlockList) {
                                    if (i5 != 0) {
                                        TL_iv.PageBlock pageBlock2 = j2dVar.cached_page.blocks.get(i5 - 1);
                                        if (pageBlock2 instanceof TL_iv.pageBlockParagraph) {
                                            str = l.y(((TL_iv.pageBlockParagraph) pageBlock2).text).toString();
                                            TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                                            size = pageblocklist.items.size();
                                            i = b11;
                                            while (i < size) {
                                                hhc hhcVar = pageblocklist.items.get(i);
                                                if (hhcVar instanceof khc) {
                                                    khc khcVar = (khc) hhcVar;
                                                    String C = l.C(khcVar.text);
                                                    String charSequence = l.y(khcVar.text).toString();
                                                    if (!TextUtils.isEmpty(C) && !TextUtils.isEmpty(charSequence)) {
                                                        b2 = b11;
                                                        if (str != null) {
                                                            strArr = new String[2];
                                                            strArr[b2] = ki6.M0(2131745024, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = ki6.M0(2131745024, null);
                                                        }
                                                        arrayList3.add(new ui7(charSequence, strArr, C));
                                                        i++;
                                                        b11 = b2;
                                                    }
                                                }
                                                b2 = b11;
                                                i++;
                                                b11 = b2;
                                            }
                                            b = b11;
                                        }
                                    }
                                    str = null;
                                    TL_iv.pageBlockList pageblocklist2 = (TL_iv.pageBlockList) pageBlock;
                                    size = pageblocklist2.items.size();
                                    i = b11;
                                    while (i < size) {
                                    }
                                    b = b11;
                                } else {
                                    b = b11;
                                    if (!(pageBlock instanceof TL_iv.pageBlockAnchor)) {
                                    }
                                }
                                i5++;
                                b11 = b;
                            } else {
                                b = b11;
                            }
                        }
                        s09Var.I = j2dVar;
                        r16 = b;
                    } else {
                        r16 = false;
                    }
                    nm.h3(new fw8(s09Var, arrayList3, (byte) 17));
                    z = r16;
                } else {
                    z = false;
                }
                s09Var.J = z;
                break;
            case 21:
                nm.h3(new e89((q99) obj, tLObject2, (byte) 6));
                break;
            case 22:
                qb9 qb9Var = (qb9) obj;
                if (tLObject2 instanceof mcd) {
                    mcd mcdVar = (mcd) tLObject2;
                    int i6 = mcdVar.count;
                    mcdVar.users.size();
                    qb9Var.post(new wz8(qb9Var, i6, mcdVar, b9));
                    break;
                }
                break;
            case 23:
                nm.h3(new ub9((dc9) obj, tLObject2, b11));
                break;
            case 24:
                nm.h3(new e89((xm9) obj, tLObject2, (byte) 25));
                break;
            case 25:
                nm.h3(new or9((qr9) obj, tLObject2, b11));
                break;
            case 26:
                nm.h3(new or9((uu9) obj, tLObject2, b9));
                break;
            case 27:
                nm.h3(new d89(obj, (Object) tLObject2, (Object) tL_error, (byte) 11));
                break;
            case 28:
                ny9 ny9Var = (ny9) obj;
                int i7 = ny9Var.e;
                if (tLObject2 instanceof ogd) {
                    ogd ogdVar = (ogd) tLObject2;
                    gj7.w1(i7).q4(ogdVar.users, false);
                    gj7.w1(i7).j4(ogdVar.chats, false);
                    if (ny9Var.S != null && !ny9Var.w) {
                        while (true) {
                            if (i2 < ogdVar.participants.size()) {
                                if (fj3.n(ogdVar.participants.get(i2).peer) == ny9Var.b) {
                                    ny9Var.y = ogdVar.participants.get(i2);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        d1c d1cVar = ny9Var.y;
                        if (d1cVar != null && (e1cVar = d1cVar.video) != null) {
                            NativeInstance nativeInstance = ny9Var.S;
                            String str3 = e1cVar.endpoint;
                            NativeInstance.SsrcGroup[] J = ny9.J(e1cVar);
                            ny9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str3, J, ny9Var.T, fj3.n(ny9Var.y.peer));
                            nm.h3(new or9(ny9Var, ny9Var.y.video.endpoint, b7));
                            break;
                        } else {
                            nm.h3(new jy9(ny9Var, b10));
                            break;
                        }
                    }
                }
                break;
            default:
                nm.h3(new or9((z9a) obj, tLObject2, b8));
                break;
        }
    }
}
