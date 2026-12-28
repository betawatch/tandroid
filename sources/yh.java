// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yh(int i, v61 v61Var, dz0 dz0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = v61Var;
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
                nm.h3(new tf(tLObject, this.b, (v61) obj2, (dz0) obj, this.c, tL_error));
                break;
            case 1:
                nm.h3(new v00(obj2, obj, this.b, (Object) tLObject, this.c, (byte) 2));
                break;
            case 2:
                yd2 yd2Var = (yd2) obj2;
                xa7 xa7Var = (xa7) obj;
                if (tLObject != null) {
                    uhd uhdVar = (uhd) tLObject;
                    TL_stories.StoryItem storyItem = uhdVar.stories.size() > 0 ? uhdVar.stories.get(0) : null;
                    if (storyItem == null) {
                        storyItem = new TL_stories.TL_storyItemDeleted();
                    }
                    TL_stories.StoryItem storyItem2 = storyItem;
                    storyItem2.lastUpdateTime = System.currentTimeMillis();
                    storyItem2.id = i;
                    nm.h3(new kg7((Object) yd2Var, (Object) xa7Var, this.c, (Object) storyItem2, (byte) 6));
                    break;
                }
                break;
            case 3:
                nm.h3(new v00(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 5));
                break;
            case 4:
                nm.h3(new tf((ec7) obj2, tL_error, tLObject, this.c, this.b, (tub) obj));
                break;
            case 5:
                gj7 gj7Var = (gj7) obj2;
                k9d k9dVar = (k9d) obj;
                if (i == gj7Var.u2) {
                    gj7Var.t2 = 0;
                    vcd vcdVar = (vcd) tLObject;
                    if (vcdVar == null || vcdVar.dialogs.isEmpty()) {
                        nm.h3(new yg7(gj7Var, b2));
                    } else {
                        gj7Var.getMessagesStorage().r1(k9dVar.users, k9dVar.chats, true, true);
                        fbd fbdVar = new fbd();
                        fbdVar.chats = vcdVar.chats;
                        fbdVar.users = vcdVar.users;
                        fbdVar.dialogs = vcdVar.dialogs;
                        fbdVar.messages = vcdVar.messages;
                        gj7Var.getMessagesStorage().i1(fbdVar, 2);
                        nm.h3(new kg7((Object) gj7Var, (Object) k9dVar, (Object) vcdVar, this.c, (byte) 1));
                    }
                    gj7Var.s2 = false;
                    break;
                }
                break;
            case 6:
                nm.h3(new xd7(obj2, obj, this.b, this.c, (byte) 18));
                break;
            default:
                nm.h3(new v00(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 12));
                break;
        }
    }

    public /* synthetic */ yh(ec7 ec7Var, long j, int i, tub tubVar) {
        this.a = (byte) 4;
        this.d = ec7Var;
        this.c = j;
        this.b = i;
        this.e = tubVar;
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
