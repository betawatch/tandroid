// default package

import java.io.File;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zcc implements ov7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ sv7 b;
    public final /* synthetic */ bb7 c;

    public zcc(String str, sv7 sv7Var, bb7 bb7Var, sd2 sd2Var) {
        this.a = str;
        this.b = sv7Var;
        this.c = bb7Var;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            sv7 sv7Var = this.b;
            int i3 = sv7.a2;
            sv7Var.n(this, i3);
            sv7Var.n(this, sv7.b2);
            bb7 bb7Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    cdc.D(bb7Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            cdc.r(bb7Var);
        }
    }
}
