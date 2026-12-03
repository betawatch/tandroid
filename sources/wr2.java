// default package

import java.util.UUID;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
