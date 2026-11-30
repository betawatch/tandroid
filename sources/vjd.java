// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class vjd implements ac9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ omd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ vjd(omd omdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = omdVar;
        this.c = str;
        this.d = str2;
    }

    @Override // ac9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                omd omdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                yof yofVar = (yof) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                vye.j("Not connected to device", omdVar.G == 2);
                ned nedVar = (ned) yofVar.k();
                Parcel R = nedVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = xnd.a;
                R.writeInt(0);
                nedVar.W(R, 14);
                synchronized (omdVar.s) {
                    if (omdVar.p != null) {
                        omdVar.i(2477);
                    }
                    omdVar.p = taskCompletionSource;
                }
                return;
            default:
                omd omdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                yof yofVar2 = (yof) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = omdVar2.C;
                long incrementAndGet = omdVar2.r.incrementAndGet();
                vye.j("Not connected to device", omdVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    ned nedVar2 = (ned) yofVar2.k();
                    Parcel R2 = nedVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    nedVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
