// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
        z77 z77Var;
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                gl.d3(new li7(obj, (Object) tLObject, i, (byte) 14));
                break;
            case 1:
                gl.d3(new ks6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                gl.d3(new ks6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                gl.d3(new j95(obj, (Object) tLObject, i, (byte) 9));
                break;
            case 4:
                gl.d3(new z39(obj, (Object) tLObject, i, (byte) 11));
                break;
            case 5:
                xza xzaVar = (xza) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                z77Var = new z77(xzaVar.a, message, false, false);
                                z77Var.K5();
                                if (z77Var == null) {
                                    gl.d3(new sr9((Object) xzaVar, (Object) tLObject, (Object) z77Var, (byte) 27));
                                    break;
                                }
                            }
                        }
                    }
                }
                z77Var = null;
                if (z77Var == null) {
                }
                break;
            case 6:
                gl.d3(new z39(obj, i, (Object) tLObject, (byte) 15));
                break;
            case 7:
                gl.d3(new z39((Object) tLObject, i, obj, (byte) 20));
                break;
            case 8:
                xab xabVar = (xab) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(xabVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    gl.d3(new dka((Object) xabVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 6));
                    break;
                } else {
                    gl.d3(new uab(xabVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                gl.d3(new ogc((t1d) obj, i, tLObject, (byte) 7));
                break;
        }
    }

    public /* synthetic */ w22(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
