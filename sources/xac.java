// default package

import java.io.File;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xac implements nu7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ ru7 b;
    public final /* synthetic */ ca7 c;

    public xac(String str, ru7 ru7Var, ca7 ca7Var, nd2 nd2Var) {
        this.a = str;
        this.b = ru7Var;
        this.c = ca7Var;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            ru7 ru7Var = this.b;
            int i3 = ru7.a2;
            ru7Var.n(this, i3);
            ru7Var.n(this, ru7.b2);
            ca7 ca7Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    abc.D(ca7Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            abc.r(ca7Var);
        }
    }
}
