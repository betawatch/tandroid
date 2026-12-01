// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xsa extends Thread {
    public final rda a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final dd e;
    public final dd f;

    /* JADX WARN: Multi-variable type inference failed */
    public xsa(rda rdaVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, dd ddVar, dd ddVar2) {
        this.a = rdaVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = ddVar;
        this.f = ddVar2;
    }

    public final void a(Exception exc) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.G(exc);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    public final void b(Socket socket) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.I(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            dd ddVar = this.e;
            if (ddVar != null) {
                ((CountDownLatch) ddVar.c).await(ddVar.b, TimeUnit.MILLISECONDS);
            }
            rda rdaVar = this.a;
            synchronized (rdaVar) {
                z = ((Socket) rdaVar.c) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = tw9.a;
            createSocket.connect(this.c, this.d);
            b(createSocket);
        } catch (Exception e) {
            a(e);
            if (0 != 0) {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            }
        }
    }
}
