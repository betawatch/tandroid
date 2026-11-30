// default package

import java.io.File;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class x83 extends f16 implements ws4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x83(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                a93 a93Var = (a93) this.c;
                if (th != null) {
                    a93Var.h.G(new wi4(th));
                }
                if (a93Var.j.b != sh5.d) {
                    ((ge4) a93Var.j.getValue()).close();
                }
                return edc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new ml7(((ix2) this.c).a, file);
        }
    }
}
