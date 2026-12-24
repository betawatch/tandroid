// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class y4e implements ir9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r7e b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ y4e(r7e r7eVar, String str, String str2, byte b) {
        this.a = b;
        this.b = r7eVar;
        this.c = str;
        this.d = str2;
    }

    @Override // ir9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                r7e r7eVar = this.b;
                String str = this.c;
                String str2 = this.d;
                x9g x9gVar = (x9g) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                zkf.j("Not connected to device", r7eVar.G == 2);
                szd szdVar = (szd) x9gVar.k();
                Parcel R = szdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = a9e.a;
                R.writeInt(0);
                szdVar.W(R, 14);
                synchronized (r7eVar.s) {
                    if (r7eVar.p != null) {
                        r7eVar.i(2477);
                    }
                    r7eVar.p = taskCompletionSource;
                }
                return;
            default:
                r7e r7eVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                x9g x9gVar2 = (x9g) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = r7eVar2.C;
                long incrementAndGet = r7eVar2.r.incrementAndGet();
                zkf.j("Not connected to device", r7eVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    szd szdVar2 = (szd) x9gVar2.k();
                    Parcel R2 = szdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    szdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
