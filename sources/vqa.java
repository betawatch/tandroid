// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vqa {
    public final SocketFactory a;
    public final ra b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public vqa(SocketFactory socketFactory, ra raVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = raVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        nba nbaVar = new nba();
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        int i = 0;
        ee eeVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                ee eeVar2 = new ee(i4, (byte) 17);
                arrayList.add(new uqa(nbaVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, eeVar, eeVar2));
                eeVar = eeVar2;
                i2 = i4;
            }
        }
        nbaVar.b = arrayList;
        nbaVar.a = new CountDownLatch(((ArrayList) nbaVar.b).size());
        ArrayList arrayList2 = (ArrayList) nbaVar.b;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((uqa) obj).start();
        }
        ((CountDownLatch) nbaVar.a).await();
        Socket socket = (Socket) nbaVar.c;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) nbaVar.d;
        if (exc != null) {
            throw exc;
        }
        throw new z1d(44, "No viable interface to connect");
    }
}
