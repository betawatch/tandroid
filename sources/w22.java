// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w22 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w22(int i, cq2 cq2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = cq2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        a87 a87Var;
        byte b = this.a;
        byte b2 = 14;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                gl.d3(new mi7((e32) obj, tLObject, i, b2));
                break;
            case 1:
                gl.d3(new ls6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                gl.d3(new ls6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                gl.d3(new k95(obj, (Object) tLObject, i, (byte) 9));
                break;
            case 4:
                gl.d3(new q79(obj, (Object) tLObject, i, (byte) 10));
                break;
            case 5:
                wza wzaVar = (wza) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                a87Var = new a87(wzaVar.a, message, false, false);
                                a87Var.K5();
                                if (a87Var == null) {
                                    gl.d3(new os9((Object) wzaVar, (Object) tLObject, (Object) a87Var, (byte) 26));
                                    break;
                                }
                            }
                        }
                    }
                }
                a87Var = null;
                if (a87Var == null) {
                }
                break;
            case 6:
                gl.d3(new q79((i2b) obj, i, tLObject, b2));
                break;
            case 7:
                gl.d3(new q79((Object) tLObject, i, obj, (byte) 19));
                break;
            case 8:
                wab wabVar = (wab) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(wabVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    gl.d3(new qka((Object) wabVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 5));
                    break;
                } else {
                    gl.d3(new tab(wabVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                gl.d3(new uuc(obj, i, (Object) tLObject, (byte) 6));
                break;
        }
    }

    public /* synthetic */ w22(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
