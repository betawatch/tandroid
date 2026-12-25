// default package

import java.util.UUID;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class xu2 implements y05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xu2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // y05
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gv2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((gs4) obj).a.await();
                return etc.a;
            default:
                ((ixc) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
