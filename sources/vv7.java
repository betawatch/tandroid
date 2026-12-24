// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv7 b;

    public /* synthetic */ vv7(wv7 wv7Var, byte b) {
        this.a = b;
        this.b = wv7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wv7 wv7Var = this.b;
        switch (b) {
            case 0:
                wv7Var.f = null;
                Utilities.e.b(new im7(wv7Var, new ArrayList(wv7Var.b.entrySet()), (byte) 21));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = wv7Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            xv7 xv7Var = new xv7();
                            xv7Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            xv7Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, xv7Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                bm.g3(new im7(wv7Var, linkedHashMap, (byte) 22));
                break;
        }
    }
}
