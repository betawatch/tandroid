// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class yh implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yh(int i, w61 w61Var, dz0 dz0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = w61Var;
        this.e = dz0Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = this.b;
        byte b2 = 0;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                nm.h3(new tf(tLObject, this.b, (w61) obj2, (dz0) obj, this.c, tL_error));
                break;
            case 1:
                nm.h3(new v00(obj2, obj, this.b, (Object) tLObject, this.c, (byte) 2));
                break;
            case 2:
                zd2 zd2Var = (zd2) obj2;
                dc7 dc7Var = (dc7) obj;
                if (tLObject != null) {
                    okd okdVar = (okd) tLObject;
                    TL_stories.StoryItem storyItem = okdVar.stories.size() > 0 ? okdVar.stories.get(0) : null;
                    if (storyItem == null) {
                        storyItem = new TL_stories.TL_storyItemDeleted();
                    }
                    TL_stories.StoryItem storyItem2 = storyItem;
                    storyItem2.lastUpdateTime = System.currentTimeMillis();
                    storyItem2.id = i;
                    nm.h3(new qh7((Object) zd2Var, (Object) dc7Var, this.c, (Object) storyItem2, (byte) 6));
                    break;
                }
                break;
            case 3:
                nm.h3(new v00(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 5));
                break;
            case 4:
                nm.h3(new tf((kd7) obj2, tL_error, tLObject, this.c, this.b, (bxb) obj));
                break;
            case 5:
                mk7 mk7Var = (mk7) obj2;
                ecd ecdVar = (ecd) obj;
                if (i == mk7Var.u2) {
                    mk7Var.t2 = 0;
                    ofd ofdVar = (ofd) tLObject;
                    if (ofdVar == null || ofdVar.dialogs.isEmpty()) {
                        nm.h3(new ei7(mk7Var, b2));
                    } else {
                        mk7Var.getMessagesStorage().s1(ecdVar.users, ecdVar.chats, true, true);
                        zdd zddVar = new zdd();
                        zddVar.chats = ofdVar.chats;
                        zddVar.users = ofdVar.users;
                        zddVar.dialogs = ofdVar.dialogs;
                        zddVar.messages = ofdVar.messages;
                        mk7Var.getMessagesStorage().j1(zddVar, 2);
                        nm.h3(new qh7((Object) mk7Var, (Object) ecdVar, (Object) ofdVar, this.c, (byte) 1));
                    }
                    mk7Var.s2 = false;
                    break;
                }
                break;
            case 6:
                nm.h3(new v00((xm9) obj2, this.b, tLObject, (String) obj, this.c));
                break;
            case 7:
                nm.h3(new ef7(obj2, obj, this.b, this.c, (byte) 18));
                break;
            default:
                nm.h3(new v00(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 13));
                break;
        }
    }

    public /* synthetic */ yh(kd7 kd7Var, long j, int i, bxb bxbVar) {
        this.a = (byte) 4;
        this.d = kd7Var;
        this.c = j;
        this.b = i;
        this.e = bxbVar;
    }

    public /* synthetic */ yh(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public /* synthetic */ yh(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
