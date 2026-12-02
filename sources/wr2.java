// default package

import java.util.UUID;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class wr2 implements ku4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wr2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ku4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fs2) obj).reportFullyDrawn();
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
