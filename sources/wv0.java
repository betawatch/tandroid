// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wv0(df dfVar, long j, k5 k5Var, ds7 ds7Var) {
        this.a = (byte) 2;
        this.d = dfVar;
        this.b = j;
        this.c = k5Var;
        this.e = ds7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                an.h3(new fn7((bw0) obj3, (df) obj2, tLObject, this.b, (ege) obj));
                break;
            case 1:
                an.h3(new hp1(obj3, (Object) tLObject, obj2, (TLObject) tL_error, obj, this.b, (byte) 2));
                break;
            case 2:
                an.h3(new fn7(obj2, (Object) tLObject, this.b, obj3, obj, (byte) 8));
                break;
            case 3:
                an.h3(new fn7(obj3, (Object) tLObject, this.b, obj2, obj, (byte) 10));
                break;
            case 4:
                wp7 wp7Var = (wp7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        wp7Var.h0(j, iArr[0], inputPeer);
                    }
                    wp7Var.d4(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    ms7 messagesStorage = wp7Var.getMessagesStorage();
                    messagesStorage.a.b(new nr7(messagesStorage, j, (byte) 4));
                    break;
                }
                break;
            case 5:
                an.h3(new hp1(obj3, (Object) tLObject, obj2, (TLObject) obj, (Object) tL_error, this.b, (byte) 4));
                break;
            case 6:
                an.h3(new fn7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 17));
                break;
            default:
                h1e h1eVar = (h1e) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                h1eVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (!equals) {
                        if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                            an.h3(new nt2((Object) h1eVar, j2, false, (byte) 6));
                            break;
                        }
                    } else if (eVar != null) {
                        h1eVar.a(j2, arrayList, true);
                        an.h3(new zi2(h1eVar, eVar, (byte) 14));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ wv0(wp7 wp7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = wp7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public /* synthetic */ wv0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ wv0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
