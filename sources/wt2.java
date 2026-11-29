// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wt2 extends e2d {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wt2(String str, y1d y1dVar, int i, byte b) {
        super(str, y1dVar, i);
        this.b = b;
    }

    @Override // e2d
    public final void a() {
        byte b = this.b;
        y1d y1dVar = this.a;
        switch (b) {
            case 0:
                try {
                    y1dVar.b();
                    break;
                } catch (z1d e) {
                    bj4 bj4Var = y1dVar.d;
                    bj4Var.d(e);
                    ArrayList arrayList = (ArrayList) bj4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        l55 l55Var = (l55) obj;
                        try {
                            try {
                                hm.c3(new er6((Object) l55Var.c, bj4Var.b, l55Var.a, (Object) "connect error: ".concat(m55.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            l55Var.getClass();
                        }
                    }
                    return;
                }
            default:
                y1dVar.d();
                break;
        }
    }
}
