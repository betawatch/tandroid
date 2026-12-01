// default package

import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Arrays;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wsa {
    public final SocketFactory a;
    public final qa b;
    public final short c;
    public int d = 1;
    public short e = 250;
    public boolean f;
    public Socket g;

    /* JADX WARN: Multi-variable type inference failed */
    public wsa(SocketFactory socketFactory, qa qaVar, int i, e2f e2fVar, SSLSocketFactory sSLSocketFactory) {
        this.a = socketFactory;
        this.b = qaVar;
        this.c = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        InetAddress[] inetAddressArr;
        String str = "";
        int i = this.d;
        short s = this.e;
        SocketFactory socketFactory = this.a;
        qa qaVar = this.b;
        ysa ysaVar = new ysa(socketFactory, qaVar, this.c, i, s);
        UnknownHostException unknownHostException = null;
        try {
            inetAddressArr = InetAddress.getAllByName(qaVar.a);
            try {
                Arrays.sort(inetAddressArr, new sx6((byte) 9));
            } catch (UnknownHostException e) {
                e = e;
                unknownHostException = e;
                if (inetAddressArr != null) {
                }
                if (unknownHostException == null) {
                }
                throw new j4d(44, "Failed to resolve hostname " + qaVar + ": " + unknownHostException.getMessage(), unknownHostException);
            }
        } catch (UnknownHostException e2) {
            e = e2;
            inetAddressArr = null;
        }
        if (inetAddressArr != null || inetAddressArr.length <= 0) {
            if (unknownHostException == null) {
                unknownHostException = new UnknownHostException("No IP addresses found");
            }
            throw new j4d(44, "Failed to resolve hostname " + qaVar + ": " + unknownHostException.getMessage(), unknownHostException);
        }
        try {
            Socket a = ysaVar.a(inetAddressArr);
            this.g = a;
            if (a instanceof SSLSocket) {
                SSLSocket sSLSocket = (SSLSocket) a;
                String str2 = qaVar.a;
                if (!this.f || tv7.a.verify(str2, sSLSocket.getSession())) {
                    return;
                }
                try {
                    str = " (" + sSLSocket.getSession().getPeerPrincipal().toString() + ")";
                } catch (Exception unused) {
                }
                throw new dl5(49, m00.j("The certificate of the peer", str, " does not match the expected hostname (", str2, ")"));
            }
        } catch (Exception e3) {
            throw new j4d(44, "Failed to connect to '" + qaVar + "': " + e3.getMessage(), e3);
        }
    }
}
