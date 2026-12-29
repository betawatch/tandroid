// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wxa {
    public final SocketFactory a;
    public final sa b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public wxa(SocketFactory socketFactory, sa saVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = saVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Socket a(InetAddress[] inetAddressArr) {
        int i = 0;
        zzf zzfVar = new zzf((byte) 17, (boolean) (0 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        ne neVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                ne neVar2 = new ne(i4, (byte) 16);
                arrayList.add(new vxa(zzfVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, neVar, neVar2));
                neVar = neVar2;
                i2 = i4;
            }
        }
        zzfVar.c = arrayList;
        zzfVar.b = new CountDownLatch(((ArrayList) zzfVar.c).size());
        ArrayList arrayList2 = (ArrayList) zzfVar.c;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((vxa) obj).start();
        }
        ((CountDownLatch) zzfVar.b).await();
        Socket socket = (Socket) zzfVar.d;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) zzfVar.e;
        if (exc != null) {
            throw exc;
        }
        throw new f0g(44, "No viable interface to connect");
    }
}
