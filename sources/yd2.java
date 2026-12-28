// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yd2 {
    public final yv1 a;
    public final ArrayList b = new ArrayList(10);
    public final ArrayList c = new ArrayList(10);
    public final ArrayList d = new ArrayList(10);
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public yd2(yv1 yv1Var) {
        this.a = yv1Var;
    }

    public final void a(ku1 ku1Var, int i, int i2, long j) {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        final yd2 yd2Var = this;
        ArrayList G = ku1Var.G();
        yv1 yv1Var = yd2Var.a;
        if (yv1Var.f8() || i < 0 || i2 < 0) {
            return;
        }
        int i3 = ku1Var.N;
        int i4 = (i2 - i3) - 10;
        int i5 = (i - i3) + 10;
        final byte b = 0;
        if (i4 < 0) {
            i4 = 0;
        }
        if (i5 > G.size()) {
            i5 = G.size();
        }
        ArrayList arrayList = yd2Var.b;
        arrayList.clear();
        ArrayList arrayList2 = yd2Var.c;
        arrayList2.clear();
        ArrayList arrayList3 = yd2Var.d;
        arrayList3.clear();
        while (i4 < i5) {
            xa7 xa7Var = (xa7) G.get(i4);
            if (yv1Var.q4 != xa7Var && xa7Var.j1() > 0 && ((xa7Var.k.action == null || xa7Var.z()) && j - xa7Var.E > 15000)) {
                xa7Var.E = j;
                arrayList.add(xa7Var);
            }
            if (yv1Var.q4 != xa7Var && xa7Var.j1() > 0 && ((xa7Var.A2() || ((messageMedia = xa7Var.k.media) != null && (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty() && (xa7Var.k.media.extended_media.get(0) instanceof gfc))) && j - xa7Var.F > 30000)) {
                xa7Var.F = j;
                arrayList2.add(xa7Var);
            }
            int i6 = xa7Var.D;
            if (i6 == 23 || i6 == 24 || xa7Var.k.replyStory != null) {
                TL_stories.StoryItem storyItem2 = (i6 == 23 || i6 == 24) ? xa7Var.k.media.storyItem : xa7Var.k.replyStory;
                if (storyItem2 != null && !(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && j - storyItem2.lastUpdateTime > 300000) {
                    storyItem2.lastUpdateTime = j;
                    arrayList3.add(xa7Var);
                }
            }
            i4++;
        }
        long a = yv1Var.a();
        if (!arrayList.isEmpty()) {
            czd czdVar = new czd();
            czdVar.id = new ArrayList<>();
            czdVar.peer = yv1Var.getMessagesController().n1(a);
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                czdVar.id.add(Integer.valueOf(((xa7) arrayList.get(i7)).j1()));
            }
            final byte b2 = 1;
            Integer valueOf = Integer.valueOf(yv1Var.getConnectionsManager().sendRequest(czdVar, new RequestDelegate(yd2Var) { // from class: xd2
                public final /* synthetic */ yd2 b;

                {
                    this.b = yd2Var;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b3 = b2;
                    yd2 yd2Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (tL_error == null) {
                                yd2Var2.a.getMessagesController().f4((ezc) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                ezc ezcVar = (ezc) tLObject;
                                for (int i8 = 0; i8 < ezcVar.updates.size(); i8++) {
                                    if (ezcVar.updates.get(i8) instanceof xvc) {
                                        ((xvc) ezcVar.updates.get(i8)).updateUnreadState = false;
                                    }
                                }
                                yd2Var2.a.getMessagesController().f4(ezcVar, false);
                                break;
                            }
                            break;
                    }
                }
            }));
            ArrayList arrayList4 = yd2Var.e;
            arrayList4.add(valueOf);
            if (arrayList4.size() > 5) {
                yv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList4.remove(0)).intValue(), true);
            }
        }
        long a2 = yv1Var.a();
        boolean isEmpty = arrayList2.isEmpty();
        ArrayList arrayList5 = yd2Var.f;
        if (!isEmpty) {
            myd mydVar = new myd();
            mydVar.peer = yv1Var.getMessagesController().n1(a2);
            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                mydVar.id.add(Integer.valueOf(((xa7) arrayList2.get(i8)).j1()));
            }
            arrayList5.add(Integer.valueOf(yv1Var.getConnectionsManager().sendRequest(mydVar, new RequestDelegate(yd2Var) { // from class: xd2
                public final /* synthetic */ yd2 b;

                {
                    this.b = yd2Var;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b3 = b;
                    yd2 yd2Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (tL_error == null) {
                                yd2Var2.a.getMessagesController().f4((ezc) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                ezc ezcVar = (ezc) tLObject;
                                for (int i82 = 0; i82 < ezcVar.updates.size(); i82++) {
                                    if (ezcVar.updates.get(i82) instanceof xvc) {
                                        ((xvc) ezcVar.updates.get(i82)).updateUnreadState = false;
                                    }
                                }
                                yd2Var2.a.getMessagesController().f4(ezcVar, false);
                                break;
                            }
                            break;
                    }
                }
            })));
            if (arrayList5.size() > 10) {
                yv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
            }
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        int i9 = 0;
        while (i9 < arrayList3.size()) {
            nae naeVar = new nae();
            xa7 xa7Var2 = (xa7) arrayList3.get(i9);
            new TL_stories.TL_storyItem();
            int i10 = xa7Var2.D;
            if (i10 == 23 || i10 == 24) {
                TLRPC.MessageMedia messageMedia2 = xa7Var2.k.media;
                TL_stories.StoryItem storyItem3 = messageMedia2.storyItem;
                storyItem3.dialogId = messageMedia2.user_id;
                storyItem = storyItem3;
            } else {
                TLRPC.Message message = xa7Var2.k;
                TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                if (messageReplyHeader != null) {
                    storyItem = message.replyStory;
                    storyItem.dialogId = fj3.n(messageReplyHeader.peer);
                } else {
                    i9++;
                    yd2Var = this;
                }
            }
            long j2 = storyItem.dialogId;
            naeVar.peer = yv1Var.getMessagesController().n1(j2);
            naeVar.id.add(Integer.valueOf(storyItem.id));
            arrayList5.add(Integer.valueOf(yv1Var.getConnectionsManager().sendRequest(naeVar, new yh((Object) yd2Var, storyItem.id, (Object) xa7Var2, j2, (byte) 2))));
            i9++;
            yd2Var = this;
        }
        if (arrayList5.size() > 10) {
            yv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
        }
    }
}
