// default package

import java.util.UUID;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class xr2 implements lu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xr2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lu4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gs2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((fm4) obj).a.await();
                return gfc.a;
            default:
                ((wic) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
