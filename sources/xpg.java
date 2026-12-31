// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xpg implements fe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ psg b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ xpg(psg psgVar, String str, String str2, byte b) {
        this.a = b;
        this.b = psgVar;
        this.c = str;
        this.d = str2;
    }

    @Override // fe9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                psg psgVar = this.b;
                String str = this.c;
                String str2 = this.d;
                qui quiVar = (qui) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                z6i.j("Not connected to device", psgVar.G == 2);
                pkg pkgVar = (pkg) quiVar.k();
                Parcel R = pkgVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = ytg.a;
                R.writeInt(0);
                pkgVar.W(R, 14);
                synchronized (psgVar.s) {
                    if (psgVar.p != null) {
                        psgVar.i(2477);
                    }
                    psgVar.p = taskCompletionSource;
                }
                return;
            default:
                psg psgVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                qui quiVar2 = (qui) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = psgVar2.C;
                long incrementAndGet = psgVar2.r.incrementAndGet();
                z6i.j("Not connected to device", psgVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    pkg pkgVar2 = (pkg) quiVar2.k();
                    Parcel R2 = pkgVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    pkgVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
