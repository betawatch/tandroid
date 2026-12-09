// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z65 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z65(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00de  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLObject tLObject2;
        boolean z;
        byte b;
        String str;
        int size;
        int i;
        byte b2;
        String[] strArr;
        byte b3 = this.a;
        byte b4 = 10;
        String str2 = null;
        byte b5 = 21;
        byte b6 = 12;
        byte b7 = 17;
        byte b8 = 20;
        byte b9 = 2;
        byte b10 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                bm.f3(new di4((b75) obj, tLObject, b7));
                break;
            case 1:
                bm.f3(new ii4((db5) obj, tL_error, tLObject, b8));
                break;
            case 2:
                zd5 zd5Var = (zd5) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    xi7.s1(zd5Var.b.j1.a).Z3((TLRPC.TL_updates) tLObject, false);
                    break;
                }
                break;
            case 3:
                bm.f3(new ui5((aj5) obj, tL_error, b10));
                break;
            case 4:
                bm.f3(new ui5((py5) obj, tLObject, (byte) 15));
                break;
            case 5:
                bm.f3(new ry5((az5) obj, tL_error, tLObject, (byte) 0));
                break;
            case 6:
                bm.f3(new g76((xb6) obj, tLObject, (byte) 5));
                break;
            case 7:
                bm.f3(new g76((bm6) obj, tL_error, (byte) 22));
                break;
            case 8:
                bm.f3(new ry5((rm6) obj, tL_error, tLObject, (byte) 26));
                break;
            case 9:
                bm.f3(new ry5((wm6) obj, tLObject, tL_error, false, (byte) 28));
                break;
            case 10:
                bm.f3(new fn6((byte) 16, obj, (Object) tL_error, tLObject));
                break;
            case 11:
                ((ConnectionsManager) obj).cleanup(false);
                bm.f3(new ke7(tLObject, (byte) 0));
                break;
            case 12:
                bm.f3(new jv2((Runnable) obj, b9));
                break;
            case 13:
                li7 li7Var = (li7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject).participant : null;
                boolean z2 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                li7Var.a(z2, tL_chatAdminRights, str2);
                break;
            case 14:
                bm.f3(new le7((ri7) obj, tLObject, (byte) 18));
                break;
            case 15:
                si7 si7Var = (si7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject).documents;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        TLRPC.Document document = arrayList2.get(i2);
                        i2++;
                        arrayList.add(si7Var.d(document));
                    }
                }
                bm.f3(new fn6((Object) si7Var, (Object) tLObject, (Object) arrayList, (byte) 28));
                break;
            case 16:
                bm.f3(new o97((NotificationsSettingsActivity) obj, (byte) 24));
                break;
            case 17:
                bm.f3(new sj7((n18) obj, tL_error, tLObject, b5));
                break;
            case 18:
                r88 r88Var = (r88) obj;
                if (tL_error != null && tL_error.text != null) {
                    bm.f3(new y38(r88Var, tL_error, b4));
                    break;
                }
                break;
            case 19:
                bm.f3(new kk8((nr8) obj, tLObject, (byte) 7));
                break;
            case 20:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                bm.f3(new wd8(premiumPreviewFragment, tL_error, tLObject, b4));
                break;
            case 21:
                bm.f3(new kk8((PrivacyControlActivity) obj, tLObject, b6));
                break;
            case 22:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject != null) {
                    bm.f3(new kk8(privacySettingsActivity, (TL_account.Password) tLObject, (byte) 14));
                    break;
                }
                break;
            case 23:
                o09 o09Var = (o09) obj;
                int i3 = o09Var.f;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    xi7.s1(i3).k4(tL_messages_webPage.users, false);
                    xi7.s1(i3).d4(tL_messages_webPage.chats, false);
                    tLObject2 = tL_messages_webPage.webpage;
                } else {
                    tLObject2 = tLObject;
                }
                if (tLObject2 instanceof TLRPC.WebPage) {
                    ArrayList arrayList3 = new ArrayList();
                    TLRPC.WebPage webPage = (TLRPC.WebPage) tLObject2;
                    TL_iv.Page page = webPage.cached_page;
                    if (page != null) {
                        int size3 = page.blocks.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size3) {
                                TL_iv.PageBlock pageBlock = webPage.cached_page.blocks.get(i4);
                                if (pageBlock instanceof TL_iv.pageBlockList) {
                                    if (i4 != 0) {
                                        TL_iv.PageBlock pageBlock2 = webPage.cached_page.blocks.get(i4 - 1);
                                        if (pageBlock2 instanceof TL_iv.pageBlockParagraph) {
                                            str = o.y(((TL_iv.pageBlockParagraph) pageBlock2).text).toString();
                                            TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                                            size = pageblocklist.items.size();
                                            i = b10;
                                            while (i < size) {
                                                TL_iv.PageListItem pageListItem = pageblocklist.items.get(i);
                                                if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                                                    TL_iv.TL_pageListItemText tL_pageListItemText = (TL_iv.TL_pageListItemText) pageListItem;
                                                    String C = o.C(tL_pageListItemText.text);
                                                    String charSequence = o.y(tL_pageListItemText.text).toString();
                                                    if (!TextUtils.isEmpty(C) && !TextUtils.isEmpty(charSequence)) {
                                                        b2 = b10;
                                                        if (str != null) {
                                                            strArr = new String[2];
                                                            strArr[b2] = kh6.M0(2131745132, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = kh6.M0(2131745132, null);
                                                        }
                                                        arrayList3.add(new ki7(charSequence, strArr, C));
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
                                i4++;
                                b10 = b;
                            } else {
                                b = b10;
                            }
                        }
                        o09Var.F = webPage;
                    } else {
                        b = 0;
                    }
                    bm.f3(new rz8(o09Var, arrayList3, b9));
                    z = b;
                } else {
                    z = 0;
                }
                o09Var.G = z;
                break;
            case 24:
                bm.f3(new rz8((i99) obj, tLObject, b5));
                break;
            case 25:
                ib9 ib9Var = (ib9) obj;
                if (tLObject instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject;
                    int i5 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    ib9Var.post(new qz8((Object) ib9Var, i5, (Object) tL_messages_messageReactionsList, (byte) 3));
                    break;
                }
                break;
            case 26:
                bm.f3(new mb9((vb9) obj, tLObject, b10));
                break;
            case 27:
                bm.f3(new hj9((rm9) obj, tLObject, b6));
                break;
            case 28:
                bm.f3(new hj9((mr9) obj, tLObject, b7));
                break;
            default:
                bm.f3(new hj9((tu9) obj, tLObject, b8));
                break;
        }
    }
}
