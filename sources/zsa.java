// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zsa {
    public final SocketFactory a;
    public final qa b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public zsa(SocketFactory socketFactory, qa qaVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = qaVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        sda sdaVar = new sda();
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        int i = 0;
        dd ddVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                dd ddVar2 = new dd(i4, (byte) 17);
                arrayList.add(new ysa(sdaVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, ddVar, ddVar2));
                ddVar = ddVar2;
                i2 = i4;
            }
        }
        sdaVar.b = arrayList;
        sdaVar.a = new CountDownLatch(((ArrayList) sdaVar.b).size());
        ArrayList arrayList2 = (ArrayList) sdaVar.b;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((ysa) obj).start();
        }
        ((CountDownLatch) sdaVar.a).await();
        Socket socket = (Socket) sdaVar.c;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) sdaVar.d;
        if (exc != null) {
            throw exc;
        }
        throw new l4d(44, "No viable interface to connect");
    }
}
