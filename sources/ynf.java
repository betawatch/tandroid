// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ynf implements cr9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yqf b;
    public final /* synthetic */ String c;
    public final /* synthetic */ fr9 d;

    public /* synthetic */ ynf(yqf yqfVar, fr9 fr9Var, String str) {
        this.b = yqfVar;
        this.d = fr9Var;
        this.c = str;
    }

    @Override // cr9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        fr9 fr9Var = this.d;
        String str = this.c;
        yqf yqfVar = this.b;
        eth ethVar = (eth) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                g4h.j("Not active connection", yqfVar.G != 1);
                if (fr9Var != null) {
                    zif zifVar = (zif) ethVar.k();
                    Parcel R = zifVar.R();
                    R.writeString(str);
                    zifVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                g4h.j("Not active connection", yqfVar.G != 1);
                zif zifVar2 = (zif) ethVar.k();
                Parcel R2 = zifVar2.R();
                R2.writeString(str);
                zifVar2.W(R2, 12);
                if (fr9Var != null) {
                    zif zifVar3 = (zif) ethVar.k();
                    Parcel R3 = zifVar3.R();
                    R3.writeString(str);
                    zifVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ ynf(yqf yqfVar, String str, fr9 fr9Var) {
        this.b = yqfVar;
        this.c = str;
        this.d = fr9Var;
    }
}
