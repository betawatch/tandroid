// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class xpd implements vh9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xsd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ yh9 d;

    public /* synthetic */ xpd(xsd xsdVar, yh9 yh9Var, String str) {
        this.b = xsdVar;
        this.d = yh9Var;
        this.c = str;
    }

    @Override // vh9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        yh9 yh9Var = this.d;
        String str = this.c;
        xsd xsdVar = this.b;
        hvf hvfVar = (hvf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                o5f.j("Not active connection", xsdVar.G != 1);
                if (yh9Var != null) {
                    vkd vkdVar = (vkd) hvfVar.k();
                    Parcel R = vkdVar.R();
                    R.writeString(str);
                    vkdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                o5f.j("Not active connection", xsdVar.G != 1);
                vkd vkdVar2 = (vkd) hvfVar.k();
                Parcel R2 = vkdVar2.R();
                R2.writeString(str);
                vkdVar2.W(R2, 12);
                if (yh9Var != null) {
                    vkd vkdVar3 = (vkd) hvfVar.k();
                    Parcel R3 = vkdVar3.R();
                    R3.writeString(str);
                    vkdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ xpd(xsd xsdVar, String str, yh9 yh9Var) {
        this.b = xsdVar;
        this.c = str;
        this.d = yh9Var;
    }
}
