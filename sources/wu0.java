// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class wu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wu0(ze zeVar, long j, j5 j5Var, ol7 ol7Var) {
        this.a = (byte) 2;
        this.d = zeVar;
        this.b = j;
        this.c = j5Var;
        this.e = ol7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                nm.h3(new mg7((bv0) obj3, (ze) obj2, tLObject, this.b, (d8f) obj));
                break;
            case 1:
                nm.h3(new xn1(obj3, (Object) tLObject, obj2, (TLObject) tL_error, obj, this.b, (byte) 2));
                break;
            case 2:
                nm.h3(new mg7(obj2, (Object) tLObject, this.b, obj3, obj, (byte) 8));
                break;
            case 3:
                nm.h3(new mg7(obj3, (Object) tLObject, this.b, obj2, obj, (byte) 11));
                break;
            case 4:
                gj7 gj7Var = (gj7) obj3;
                int[] iArr = (int[]) obj2;
                p5c p5cVar = (p5c) obj;
                if (tL_error == null) {
                    w9d w9dVar = (w9d) tLObject;
                    int i = w9dVar.offset;
                    long j = this.b;
                    if (i > 0) {
                        gj7Var.h0(j, iArr[0], p5cVar);
                    }
                    gj7Var.d4(w9dVar.pts, -1, w9dVar.pts_count);
                    xl7 messagesStorage = gj7Var.getMessagesStorage();
                    messagesStorage.a.b(new wk7(messagesStorage, j, (byte) 4));
                    break;
                }
                break;
            case 5:
                nm.h3(new xn1(obj3, (Object) tLObject, obj2, (TLObject) obj, (Object) tL_error, this.b, (byte) 4));
                break;
            case 6:
                nm.h3(new mg7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 17));
                break;
            default:
                tte tteVar = (tte) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                tteVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (!equals) {
                        if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                            nm.h3(new zq2((Object) tteVar, j2, false, (byte) 6));
                            break;
                        }
                    } else if (eVar != null) {
                        tteVar.a(j2, arrayList, true);
                        nm.h3(new og2(tteVar, eVar, (byte) 14));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ wu0(gj7 gj7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = gj7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public /* synthetic */ wu0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ wu0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
