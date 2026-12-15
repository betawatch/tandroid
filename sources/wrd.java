// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class wrd implements ui9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ wud b;
    public final /* synthetic */ String c;
    public final /* synthetic */ xi9 d;

    public /* synthetic */ wrd(wud wudVar, xi9 xi9Var, String str) {
        this.b = wudVar;
        this.d = xi9Var;
        this.c = str;
    }

    @Override // ui9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        xi9 xi9Var = this.d;
        String str = this.c;
        wud wudVar = this.b;
        fxf fxfVar = (fxf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                n7f.j("Not active connection", wudVar.G != 1);
                if (xi9Var != null) {
                    umd umdVar = (umd) fxfVar.k();
                    Parcel R = umdVar.R();
                    R.writeString(str);
                    umdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                n7f.j("Not active connection", wudVar.G != 1);
                umd umdVar2 = (umd) fxfVar.k();
                Parcel R2 = umdVar2.R();
                R2.writeString(str);
                umdVar2.W(R2, 12);
                if (xi9Var != null) {
                    umd umdVar3 = (umd) fxfVar.k();
                    Parcel R3 = umdVar3.R();
                    R3.writeString(str);
                    umdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ wrd(wud wudVar, String str, xi9 xi9Var) {
        this.b = wudVar;
        this.c = str;
        this.d = xi9Var;
    }
}
