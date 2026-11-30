// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zs2 extends u1d {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zs2(String str, o1d o1dVar, int i, byte b) {
        super(str, o1dVar, i);
        this.b = b;
    }

    @Override // u1d
    public final void a() {
        byte b = this.b;
        o1d o1dVar = this.a;
        switch (b) {
            case 0:
                try {
                    o1dVar.b();
                    break;
                } catch (p1d e) {
                    si4 si4Var = o1dVar.d;
                    si4Var.d(e);
                    ArrayList arrayList = (ArrayList) si4Var.s();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        p45 p45Var = (p45) obj;
                        try {
                            try {
                                gl.d3(new kq6((Object) p45Var.c, si4Var.b, p45Var.a, (Object) "connect error: ".concat(q45.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            p45Var.getClass();
                        }
                    }
                    return;
                }
            default:
                o1dVar.d();
                break;
        }
    }
}
