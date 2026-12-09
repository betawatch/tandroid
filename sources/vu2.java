// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vu2 extends e8d {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vu2(String str, y7d y7dVar, int i, byte b) {
        super(str, y7dVar, i);
        this.b = b;
    }

    @Override // e8d
    public final void a() {
        byte b = this.b;
        y7d y7dVar = this.a;
        switch (b) {
            case 0:
                try {
                    y7dVar.b();
                    break;
                } catch (z7d e) {
                    hl4 hl4Var = y7dVar.d;
                    hl4Var.d(e);
                    ArrayList arrayList = (ArrayList) hl4Var.s();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        f95 f95Var = (f95) obj;
                        try {
                            try {
                                bm.f3(new av6((Object) f95Var.c, hl4Var.b, f95Var.a, (Object) "connect error: ".concat(g95.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            f95Var.getClass();
                        }
                    }
                    return;
                }
            default:
                y7dVar.d();
                break;
        }
    }
}
