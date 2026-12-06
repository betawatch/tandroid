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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class v55 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v55(Object obj, byte b) {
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
        byte b4 = 27;
        byte b5 = 11;
        String str2 = null;
        byte b6 = 4;
        byte b7 = 9;
        byte b8 = 12;
        byte b9 = 2;
        char c = 1;
        char c2 = 1;
        byte b10 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                ul.e3(new zh4((x55) obj, tLObject, (byte) 14));
                break;
            case 1:
                ul.e3(new ei4(obj, (Object) tL_error, (Object) tLObject, (byte) 21));
                break;
            case 2:
                uc5 uc5Var = (uc5) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    qh7.s1(uc5Var.b.j1.a).Z3((TLRPC.TL_updates) tLObject, false);
                    break;
                }
                break;
            case 3:
                ul.e3(new zh4((wh5) obj, tL_error, b4));
                break;
            case 4:
                ul.e3(new uh5((lx5) obj, tLObject, b8));
                break;
            case 5:
                ul.e3(new dx5((vx5) obj, tL_error, tLObject, c == true ? 1 : 0));
                break;
            case 6:
                ul.e3(new j86((sa6) obj, tLObject, b9));
                break;
            case 7:
                ul.e3(new j86((vk6) obj, tL_error, (byte) 19));
                break;
            case 8:
                ul.e3(new dx5((ll6) obj, tL_error, tLObject, b4));
                break;
            case 9:
                ul.e3(new dx5((rl6) obj, tLObject, tL_error, false, (byte) 29));
                break;
            case 10:
                ul.e3(new ql6((oa7) obj, tL_error, tLObject, (byte) 17));
                break;
            case 11:
                ((ConnectionsManager) obj).cleanup(false);
                ul.e3(new fd7(tLObject, (byte) 0));
                break;
            case 12:
                ul.e3(new ev2((Runnable) obj, b9));
                break;
            case 13:
                eh7 eh7Var = (eh7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject).participant : null;
                boolean z2 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                eh7Var.a(z2, tL_chatAdminRights, str2);
                break;
            case 14:
                ul.e3(new od7((kh7) obj, tLObject, (byte) 15));
                break;
            case 15:
                lh7 lh7Var = (lh7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject).documents;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        TLRPC.Document document = arrayList2.get(i2);
                        i2++;
                        arrayList.add(lh7Var.d(document));
                    }
                }
                ul.e3(new ql6(lh7Var, tLObject, arrayList, (byte) 29));
                break;
            case 16:
                ul.e3(new ub7((NotificationsSettingsActivity) obj, (byte) 20));
                break;
            case 17:
                ul.e3(new ci7(obj, (Object) tL_error, (Object) tLObject, (byte) 22));
                break;
            case 18:
                m78 m78Var = (m78) obj;
                if (tL_error != null && tL_error.text != null) {
                    ul.e3(new b58(m78Var, tL_error, (byte) 7));
                    break;
                }
                break;
            case 19:
                ul.e3(new yo8((iq8) obj, tLObject, b6));
                break;
            case 20:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                ul.e3(new ic8(premiumPreviewFragment, tL_error, tLObject, b5));
                break;
            case 21:
                ul.e3(new yo8((PrivacyControlActivity) obj, tLObject, b7));
                break;
            case 22:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject != null) {
                    ul.e3(new yo8(privacySettingsActivity, (TL_account.Password) tLObject, b5));
                    break;
                }
                break;
            case 23:
                gz8 gz8Var = (gz8) obj;
                int i3 = gz8Var.f;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    qh7.s1(i3).k4(tL_messages_webPage.users, false);
                    qh7.s1(i3).d4(tL_messages_webPage.chats, false);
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
                                                            strArr[b2] = fg6.M0(2131745141, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = fg6.M0(2131745141, null);
                                                        }
                                                        arrayList3.add(new dh7(charSequence, strArr, C));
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
                        gz8Var.F = webPage;
                    } else {
                        b = 0;
                    }
                    ul.e3(new yo8(gz8Var, arrayList3, (byte) 29));
                    z = b;
                } else {
                    z = 0;
                }
                gz8Var.G = z;
                break;
            case 24:
                ul.e3(new zy8((d89) obj, tLObject, (byte) 18));
                break;
            case 25:
                da9 da9Var = (da9) obj;
                if (tLObject instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject;
                    int i5 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    da9Var.post(new j69((Object) da9Var, i5, (Object) tL_messages_messageReactionsList, (byte) (c2 == true ? 1 : 0)));
                    break;
                }
                break;
            case 26:
                ul.e3(new ga9((pa9) obj, tLObject, b10));
                break;
            case 27:
                ul.e3(new si9((xl9) obj, tLObject, b6));
                break;
            case 28:
                ul.e3(new si9((rq9) obj, tLObject, b7));
                break;
            default:
                ul.e3(new si9((xt9) obj, tLObject, b8));
                break;
        }
    }
}
