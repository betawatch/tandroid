// default package

import java.io.File;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x0f implements ax7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ ex7 b;
    public final /* synthetic */ dc7 c;

    public x0f(String str, ex7 ex7Var, dc7 dc7Var, id2 id2Var) {
        this.a = str;
        this.b = ex7Var;
        this.c = dc7Var;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            ex7 ex7Var = this.b;
            int i3 = ex7.a2;
            ex7Var.n(this, i3);
            ex7Var.n(this, ex7.b2);
            dc7 dc7Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    a1f.D(dc7Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            a1f.r(dc7Var);
        }
    }
}
