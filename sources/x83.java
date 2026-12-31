// default package

import java.io.File;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x83 extends n26 implements hu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x83(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // hu4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                a93 a93Var = (a93) this.c;
                if (th != null) {
                    a93Var.h.K(new bk4(th));
                }
                if (a93Var.j.b != ojh.d) {
                    ((vf4) a93Var.j.getValue()).close();
                }
                return fgf.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new mm7(((fx2) this.c).a, file);
        }
    }
}
