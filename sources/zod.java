// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class zod implements hg9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ asd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ kg9 d;

    public /* synthetic */ zod(asd asdVar, kg9 kg9Var, String str) {
        this.b = asdVar;
        this.d = kg9Var;
        this.c = str;
    }

    @Override // hg9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        kg9 kg9Var = this.d;
        String str = this.c;
        asd asdVar = this.b;
        iuf iufVar = (iuf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                n4f.j("Not active connection", asdVar.G != 1);
                if (kg9Var != null) {
                    wjd wjdVar = (wjd) iufVar.k();
                    Parcel R = wjdVar.R();
                    R.writeString(str);
                    wjdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                n4f.j("Not active connection", asdVar.G != 1);
                wjd wjdVar2 = (wjd) iufVar.k();
                Parcel R2 = wjdVar2.R();
                R2.writeString(str);
                wjdVar2.W(R2, 12);
                if (kg9Var != null) {
                    wjd wjdVar3 = (wjd) iufVar.k();
                    Parcel R3 = wjdVar3.R();
                    R3.writeString(str);
                    wjdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ zod(asd asdVar, String str, kg9 kg9Var) {
        this.b = asdVar;
        this.c = str;
        this.d = kg9Var;
    }
}
