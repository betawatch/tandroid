// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class yv6 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ d1c b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ e1c e;
    public final /* synthetic */ Runnable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Cloneable h;
    public final /* synthetic */ Serializable i;

    public /* synthetic */ yv6(dy6 dy6Var, d1c d1cVar, long j, wn6 wn6Var, boolean z, e1c e1cVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = dy6Var;
        this.b = d1cVar;
        this.c = j;
        this.h = wn6Var;
        this.d = z;
        this.e = e1cVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Object obj = this.i;
        e1c e1cVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        d1c d1cVar = this.b;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                dy6 dy6Var = (dy6) obj2;
                wn6 wn6Var = (wn6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) obj;
                e1c.a(d1cVar);
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    int i = 0;
                    while (true) {
                        int size = messages_messages.messages.size();
                        ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
                        long j = this.c;
                        if (i < size) {
                            TLRPC.Message message = arrayList.get(i);
                            if (message.dialog_id == 0) {
                                message.dialog_id = j;
                            }
                            i++;
                        } else {
                            vs5.T(arrayList);
                            dy6Var.n(messages_messages.messages, wn6Var, messages_messages.users, messages_messages.chats, j, false);
                            dy6Var.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
                            dy6Var.X1(wn6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    e1c.c(e1cVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            default:
                cfb cfbVar = (cfb) obj2;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) obj;
                int i2 = cfbVar.a;
                e1c.a(d1cVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        pa7 pa7Var = (pa7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 >= size2) {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = cfb.d(pa7Var);
                                cfb.a(i2, j2, pa7Var, tL_storyItemDeleted);
                            } else if (tL_stories_stories.stories.get(i4).id == cfb.d(pa7Var)) {
                                cfb.a(i2, j2, pa7Var, tL_stories_stories.stories.get(i4));
                            } else {
                                i4++;
                            }
                        }
                        if (z) {
                            cfbVar.b.a.b(new xdb(cfbVar, arrayList2, (byte) 9));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        e1c.c(e1cVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
                    }
                }
                int i5 = iArr[c] - 1;
                iArr[c] = i5;
                if (i5 == 0) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yv6(cfb cfbVar, d1c d1cVar, ArrayList arrayList, long j, boolean z, e1c e1cVar, int[] iArr, Runnable runnable) {
        this.g = cfbVar;
        this.b = d1cVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = e1cVar;
        this.i = iArr;
        this.f = runnable;
    }
}
