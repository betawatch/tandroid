// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys7 b;

    public /* synthetic */ xs7(ys7 ys7Var, byte b) {
        this.a = b;
        this.b = ys7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ys7 ys7Var = this.b;
        switch (b) {
            case 0:
                ys7Var.f = null;
                Utilities.e.b(new sj7(ys7Var, new ArrayList(ys7Var.b.entrySet()), (byte) 15));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = ys7Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            zs7 zs7Var = new zs7();
                            zs7Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            zs7Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, zs7Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
                ul.e3(new sj7(ys7Var, linkedHashMap, (byte) 16));
                break;
        }
    }
}
