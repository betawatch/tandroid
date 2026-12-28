// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu7 b;

    public /* synthetic */ vu7(xu7 xu7Var, byte b) {
        this.a = b;
        this.b = xu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                xu7Var.f = null;
                Utilities.e.b(new wu7(xu7Var, new ArrayList(xu7Var.b.entrySet()), b2));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                byte b3 = 1;
                try {
                    File a = xu7Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            yu7 yu7Var = new yu7();
                            yu7Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            yu7Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, yu7Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                nm.h3(new wu7(xu7Var, linkedHashMap, b3));
                break;
        }
    }
}
