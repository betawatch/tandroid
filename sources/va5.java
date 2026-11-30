// default package

import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class va5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ GroupCallMessagesController b;
    public final /* synthetic */ long c;
    public final /* synthetic */ GroupCallMessage d;

    public /* synthetic */ va5(GroupCallMessagesController groupCallMessagesController, long j, GroupCallMessage groupCallMessage, byte b) {
        this.a = b;
        this.b = groupCallMessagesController;
        this.c = j;
        this.d = groupCallMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        GroupCallMessage groupCallMessage = this.d;
        long j = this.c;
        GroupCallMessagesController groupCallMessagesController = this.b;
        switch (b) {
            case 0:
                groupCallMessagesController.lambda$processUpdate$0(j, groupCallMessage);
                break;
            case 1:
                groupCallMessagesController.lambda$processUpdate$1(j, groupCallMessage);
                break;
            default:
                groupCallMessagesController.lambda$processUpdate$2(j, groupCallMessage);
                break;
        }
    }
}
