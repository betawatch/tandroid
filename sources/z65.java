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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        byte b4 = 18;
        String str2 = null;
        byte b5 = 17;
        byte b6 = 2;
        byte b7 = 12;
        byte b8 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                am.f3(new ci4((b75) obj, tLObject, b5));
                break;
            case 1:
                am.f3(new qi4(obj, (Object) tL_error, (Object) tLObject, (byte) 19));
                break;
            case 2:
                zd5 zd5Var = (zd5) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    li7.s1(zd5Var.b.j1.a).Z3((TLRPC.TL_updates) tLObject, false);
                    break;
                }
                break;
            case 3:
                am.f3(new ti5((zi5) obj, tL_error, (byte) 0));
                break;
            case 4:
                am.f3(new ti5((ny5) obj, tLObject, (byte) 15));
                break;
            case 5:
                am.f3(new qi4(obj, (Object) tL_error, (Object) tLObject, (byte) 29));
                break;
            case 6:
                am.f3(new b76((wb6) obj, tLObject, (byte) 5));
                break;
            case 7:
                am.f3(new b76((am6) obj, tL_error, (byte) 23));
                break;
            case 8:
                am.f3(new ty5((qm6) obj, tL_error, tLObject, (byte) 28));
                break;
            case 9:
                am.f3(new vm6((wm6) obj, tLObject, tL_error, b8));
                break;
            case 10:
                am.f3(new vm6(b4, (hb7) obj, tL_error, tLObject));
                break;
            case 11:
                ((ConnectionsManager) obj).cleanup(false);
                am.f3(new yd7(tLObject, (byte) 0));
                break;
            case 12:
                am.f3(new hv2((Runnable) obj, b6));
                break;
            case 13:
                yh7 yh7Var = (yh7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject).participant : null;
                boolean z2 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                yh7Var.a(z2, tL_chatAdminRights, str2);
                break;
            case 14:
                am.f3(new zd7((ei7) obj, tLObject, b4));
                break;
            case 15:
                gi7 gi7Var = (gi7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject).documents;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        TLRPC.Document document = arrayList2.get(i2);
                        i2++;
                        arrayList.add(gi7Var.d(document));
                    }
                }
                am.f3(new fi7(gi7Var, tLObject, arrayList, (byte) 0));
                break;
            case 16:
                am.f3(new qa7((NotificationsSettingsActivity) obj, (byte) 22));
                break;
            case 17:
                am.f3(new fi7((c18) obj, tL_error, tLObject, false, (byte) 23));
                break;
            case 18:
                h88 h88Var = (h88) obj;
                if (tL_error != null && tL_error.text != null) {
                    am.f3(new m38(h88Var, tL_error, (byte) 10));
                    break;
                }
                break;
            case 19:
                am.f3(new bk8((dr8) obj, tLObject, (byte) 7));
                break;
            case 20:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                am.f3(new p98(premiumPreviewFragment, tL_error, tLObject, b7));
                break;
            case 21:
                am.f3(new bk8((PrivacyControlActivity) obj, tLObject, b7));
                break;
            case 22:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject != null) {
                    am.f3(new bk8(privacySettingsActivity, (TL_account.Password) tLObject, (byte) 14));
                    break;
                }
                break;
            case 23:
                e09 e09Var = (e09) obj;
                int i3 = e09Var.f;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    li7.s1(i3).k4(tL_messages_webPage.users, false);
                    li7.s1(i3).d4(tL_messages_webPage.chats, false);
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
                                            i = b8;
                                            while (i < size) {
                                                TL_iv.PageListItem pageListItem = pageblocklist.items.get(i);
                                                if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                                                    TL_iv.TL_pageListItemText tL_pageListItemText = (TL_iv.TL_pageListItemText) pageListItem;
                                                    String C = o.C(tL_pageListItemText.text);
                                                    String charSequence = o.y(tL_pageListItemText.text).toString();
                                                    if (!TextUtils.isEmpty(C) && !TextUtils.isEmpty(charSequence)) {
                                                        b2 = b8;
                                                        if (str != null) {
                                                            strArr = new String[2];
                                                            strArr[b2] = jh6.M0(2131745118, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = jh6.M0(2131745118, null);
                                                        }
                                                        arrayList3.add(new xh7(charSequence, strArr, C));
                                                        i++;
                                                        b8 = b2;
                                                    }
                                                }
                                                b2 = b8;
                                                i++;
                                                b8 = b2;
                                            }
                                            b = b8;
                                        }
                                    }
                                    str = null;
                                    TL_iv.pageBlockList pageblocklist2 = (TL_iv.pageBlockList) pageBlock;
                                    size = pageblocklist2.items.size();
                                    i = b8;
                                    while (i < size) {
                                    }
                                    b = b8;
                                } else {
                                    b = b8;
                                    if (!(pageBlock instanceof TL_iv.pageBlockAnchor)) {
                                    }
                                }
                                i4++;
                                b8 = b;
                            } else {
                                b = b8;
                            }
                        }
                        e09Var.F = webPage;
                    } else {
                        b = 0;
                    }
                    am.f3(new iz8(e09Var, arrayList3, b6));
                    z = b;
                } else {
                    z = 0;
                }
                e09Var.G = z;
                break;
            case 24:
                am.f3(new iz8((z89) obj, tLObject, (byte) 21));
                break;
            case 25:
                za9 za9Var = (za9) obj;
                if (tLObject instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject;
                    int i5 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    za9Var.post(new hz8((Object) za9Var, i5, (Object) tL_messages_messageReactionsList, (byte) 3));
                    break;
                }
                break;
            case 26:
                am.f3(new db9((mb9) obj, tLObject, b8));
                break;
            case 27:
                am.f3(new yi9((jm9) obj, tLObject, b7));
                break;
            case 28:
                am.f3(new yi9((fr9) obj, tLObject, b5));
                break;
            default:
                am.f3(new yi9((ku9) obj, tLObject, (byte) 20));
                break;
        }
    }
}
