// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class zrd implements ri9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sud b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ zrd(sud sudVar, String str, String str2, byte b) {
        this.a = b;
        this.b = sudVar;
        this.c = str;
        this.d = str2;
    }

    @Override // ri9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                sud sudVar = this.b;
                String str = this.c;
                String str2 = this.d;
                bxf bxfVar = (bxf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                j7f.j("Not connected to device", sudVar.G == 2);
                qmd qmdVar = (qmd) bxfVar.k();
                Parcel R = qmdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = awd.a;
                R.writeInt(0);
                qmdVar.W(R, 14);
                synchronized (sudVar.s) {
                    if (sudVar.p != null) {
                        sudVar.i(2477);
                    }
                    sudVar.p = taskCompletionSource;
                }
                return;
            default:
                sud sudVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                bxf bxfVar2 = (bxf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = sudVar2.C;
                long incrementAndGet = sudVar2.r.incrementAndGet();
                j7f.j("Not connected to device", sudVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    qmd qmdVar2 = (qmd) bxfVar2.k();
                    Parcel R2 = qmdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    qmdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
