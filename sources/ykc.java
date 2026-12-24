// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ykc implements fyc {
    public final /* synthetic */ jlc a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ ykc(jlc jlcVar, String str, long j, Boolean bool) {
        this.a = jlcVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // fyc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        pjc pjcVar = (pjc) obj2;
        jlc jlcVar = this.a;
        ArrayList arrayList2 = jlcVar.Q;
        jlcVar.R = 0;
        if (this.b.equals(jlcVar.P)) {
            if (this.c == jlcVar.b0) {
                if (Objects.equals(this.d, jlcVar.c0)) {
                    int size = arrayList.size();
                    boolean z = false;
                    int i = 0;
                    while (i < size) {
                        Object obj4 = arrayList.get(i);
                        i++;
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj4;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= size2) {
                                arrayList2.add(tL_forumTopic);
                                z = true;
                                break;
                            } else {
                                Object obj5 = arrayList2.get(i2);
                                i2++;
                                if (((TLRPC.TL_forumTopic) obj5).id == tL_forumTopic.id) {
                                    break;
                                }
                            }
                        }
                    }
                    jlcVar.T = pjcVar;
                    jlcVar.U = pjcVar == null || !z;
                    jlcVar.n();
                }
            }
        }
    }
}
