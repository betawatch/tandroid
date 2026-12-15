// default package

import java.io.File;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xcc implements nv7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ rv7 b;
    public final /* synthetic */ ab7 c;

    public xcc(String str, rv7 rv7Var, ab7 ab7Var, sd2 sd2Var) {
        this.a = str;
        this.b = rv7Var;
        this.c = ab7Var;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            rv7 rv7Var = this.b;
            int i3 = rv7.a2;
            rv7Var.n(this, i3);
            rv7Var.n(this, rv7.b2);
            ab7 ab7Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    adc.D(ab7Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            adc.r(ab7Var);
        }
    }
}
