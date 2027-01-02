// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z65 {
    public final int a;
    public final String b;
    public final c c;
    public boolean d;
    public boolean e;
    public String f;
    public int g;
    public int h;
    public int j;
    public r7g k;
    public long l;
    public final v65 m;
    public final v65 n;
    public final v65 o;
    public int i = -1;
    public final zq3 p = new zq3(this, 15);

    /* JADX WARN: Type inference failed for: r0v1, types: [v65] */
    /* JADX WARN: Type inference failed for: r0v2, types: [v65] */
    /* JADX WARN: Type inference failed for: r0v3, types: [v65] */
    public z65(int i, String str, c cVar) {
        final byte b = 0;
        this.m = new Runnable(this) { // from class: v65
            public final /* synthetic */ z65 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                z65 z65Var = this.b;
                switch (b2) {
                    case 0:
                        z65Var.e();
                        break;
                    case 1:
                        if (z65Var.d) {
                            z65Var.d("URL expired; renewing connection");
                            z65Var.a();
                            z65Var.e();
                            break;
                        }
                        break;
                    default:
                        z65Var.f("connection or subscription timed out");
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.n = new Runnable(this) { // from class: v65
            public final /* synthetic */ z65 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                z65 z65Var = this.b;
                switch (b22) {
                    case 0:
                        z65Var.e();
                        break;
                    case 1:
                        if (z65Var.d) {
                            z65Var.d("URL expired; renewing connection");
                            z65Var.a();
                            z65Var.e();
                            break;
                        }
                        break;
                    default:
                        z65Var.f("connection or subscription timed out");
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.o = new Runnable(this) { // from class: v65
            public final /* synthetic */ z65 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                z65 z65Var = this.b;
                switch (b22) {
                    case 0:
                        z65Var.e();
                        break;
                    case 1:
                        if (z65Var.d) {
                            z65Var.d("URL expired; renewing connection");
                            z65Var.a();
                            z65Var.e();
                            break;
                        }
                        break;
                    default:
                        z65Var.f("connection or subscription timed out");
                        break;
                }
            }
        };
        this.a = i;
        this.b = str;
        this.c = cVar;
    }

    public static String b(s7g s7gVar) {
        String str;
        ck5 ck5Var;
        switch (s7gVar.a) {
            case 1:
                str = "NOT_IN_CREATED_STATE";
                break;
            case 2:
                str = "SOCKET_INPUT_STREAM_FAILURE";
                break;
            case 3:
                str = "SOCKET_OUTPUT_STREAM_FAILURE";
                break;
            case 4:
                str = "OPENING_HAHDSHAKE_REQUEST_FAILURE";
                break;
            case 5:
                str = "OPENING_HANDSHAKE_RESPONSE_FAILURE";
                break;
            case 6:
                str = "STATUS_LINE_EMPTY";
                break;
            case 7:
                str = "STATUS_LINE_BAD_FORMAT";
                break;
            case 8:
                str = "NOT_SWITCHING_PROTOCOLS";
                break;
            case 9:
                str = "HTTP_HEADER_FAILURE";
                break;
            case 10:
                str = "NO_UPGRADE_HEADER";
                break;
            case 11:
                str = "NO_WEBSOCKET_IN_UPGRADE_HEADER";
                break;
            case 12:
                str = "NO_CONNECTION_HEADER";
                break;
            case 13:
                str = "NO_UPGRADE_IN_CONNECTION_HEADER";
                break;
            case 14:
                str = "NO_SEC_WEBSOCKET_ACCEPT_HEADER";
                break;
            case 15:
                str = "UNEXPECTED_SEC_WEBSOCKET_ACCEPT_HEADER";
                break;
            case 16:
                str = "EXTENSION_PARSE_ERROR";
                break;
            case 17:
                str = "UNSUPPORTED_EXTENSION";
                break;
            case 18:
                str = "EXTENSIONS_CONFLICT";
                break;
            case 19:
                str = "UNSUPPORTED_PROTOCOL";
                break;
            case 20:
                str = "INSUFFICENT_DATA";
                break;
            case 21:
                str = "INVALID_PAYLOAD_LENGTH";
                break;
            case 22:
                str = "TOO_LONG_PAYLOAD";
                break;
            case 23:
                str = "INSUFFICIENT_MEMORY_FOR_PAYLOAD";
                break;
            case 24:
                str = "INTERRUPTED_IN_READING";
                break;
            case 25:
                str = "IO_ERROR_IN_READING";
                break;
            case 26:
                str = "IO_ERROR_IN_WRITING";
                break;
            case 27:
                str = "FLUSH_ERROR";
                break;
            case 28:
                str = "NON_ZERO_RESERVED_BITS";
                break;
            case 29:
                str = "UNEXPECTED_RESERVED_BIT";
                break;
            case jq7.S /* 30 */:
                str = "FRAME_MASKED";
                break;
            case 31:
                str = "UNKNOWN_OPCODE";
                break;
            case 32:
                str = "FRAGMENTED_CONTROL_FRAME";
                break;
            case 33:
                str = "UNEXPECTED_CONTINUATION_FRAME";
                break;
            case 34:
                str = "CONTINUATION_NOT_CLOSED";
                break;
            case 35:
                str = "TOO_LONG_CONTROL_FRAME_PAYLOAD";
                break;
            case 36:
                str = "MESSAGE_CONSTRUCTION_ERROR";
                break;
            case 37:
                str = "TEXT_MESSAGE_CONSTRUCTION_ERROR";
                break;
            case 38:
                str = "UNEXPECTED_ERROR_IN_READING_THREAD";
                break;
            case 39:
                str = "UNEXPECTED_ERROR_IN_WRITING_THREAD";
                break;
            case 40:
                str = "PERMESSAGE_DEFLATE_UNSUPPORTED_PARAMETER";
                break;
            case 41:
                str = "PERMESSAGE_DEFLATE_INVALID_MAX_WINDOW_BITS";
                break;
            case 42:
                str = "COMPRESSION_ERROR";
                break;
            case 43:
                str = "DECOMPRESSION_ERROR";
                break;
            case 44:
                str = "SOCKET_CONNECT_ERROR";
                break;
            case 45:
                str = "PROXY_HANDSHAKE_ERROR";
                break;
            case 46:
                str = "SOCKET_OVERLAY_ERROR";
                break;
            case 47:
                str = "SSL_HANDSHAKE_ERROR";
                break;
            case 48:
                str = "NO_MORE_FRAME";
                break;
            case 49:
                str = "HOSTNAME_UNVERIFIED";
                break;
            default:
                str = "null";
                break;
        }
        if (!(s7gVar instanceof fx7) || (ck5Var = ((fx7) s7gVar).b) == null) {
            return str;
        }
        StringBuilder l = b50.l(str, ", HTTP ");
        l.append(ck5Var.b);
        return l.toString();
    }

    public final void a() {
        StringBuilder sb = new StringBuilder("disconnecting; socket=");
        sb.append(this.k != null);
        sb.append(", subscribed=");
        sb.append(this.e);
        sb.append(", URL request=");
        sb.append(this.i);
        d(sb.toString());
        this.h++;
        this.e = false;
        pm.r(this.m);
        pm.r(this.n);
        pm.r(this.o);
        pm.r(this.p);
        if (this.i >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.i, true);
            this.i = -1;
        }
        r7g r7gVar = this.k;
        this.k = null;
        if (r7gVar != null) {
            r7gVar.c();
        }
    }

    public final boolean c(r7g r7gVar, int i) {
        return this.d && this.k == r7gVar && this.h == i;
    }

    public final void d(String str) {
        xc4.b("[gram-wallet-streaming] account=" + this.a + " generation=" + this.h + " " + str);
    }

    public final void e() {
        if (this.d) {
            pm.r(this.m);
            final int i = this.h + 1;
            this.h = i;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            d("requesting streaming URL; retry=" + this.j);
            pm.i3(this.o, 30000L);
            this.i = ConnectionsManager.getInstance(this.a).sendRequestTyped(new j9e((byte) 10), new mc((byte) 0), new qjf() { // from class: w65
                /* JADX WARN: Multi-variable type inference failed */
                @Override // qjf
                public final void a(Object obj, Object obj2) {
                    z65 z65Var = z65.this;
                    int i2 = i;
                    long j = elapsedRealtime;
                    utd utdVar = (utd) obj;
                    bvb bvbVar = (bvb) obj2;
                    if (!z65Var.d || z65Var.h != i2) {
                        z65Var.d("ignoring stale URL response; attempt=" + i2);
                        return;
                    }
                    StringBuilder sb = new StringBuilder("URL response after ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    sb.append(" ms; errorCode=");
                    sb.append(bvbVar == null ? "none" : Integer.valueOf(bvbVar.code));
                    z65Var.d(sb.toString());
                    z65Var.i = -1;
                    pm.r(z65Var.o);
                    if (utdVar == null || TextUtils.isEmpty(utdVar.url)) {
                        z65Var.f("could not obtain streaming URL");
                        return;
                    }
                    long currentTime = (utdVar.expires - ConnectionsManager.getInstance(z65Var.a).getCurrentTime()) * 1000;
                    z65Var.d("URL expires=" + utdVar.expires + ", remaining=" + currentTime + " ms");
                    if (currentTime <= 0) {
                        z65Var.f("received expired streaming URL");
                        return;
                    }
                    pm.i3(z65Var.n, currentTime);
                    String str = utdVar.url;
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    z65Var.d("opening websocket; attempt=" + i2);
                    try {
                        u7g u7gVar = new u7g();
                        u7gVar.b = (short) 10000;
                        r7g a = u7gVar.a(str);
                        z65Var.k = a;
                        y65 y65Var = new y65(z65Var, i2, elapsedRealtime2);
                        mi4 mi4Var = a.d;
                        synchronized (((ArrayList) mi4Var.d)) {
                            ((ArrayList) mi4Var.d).add(y65Var);
                            mi4Var.b = true;
                        }
                        pm.i3(z65Var.o, 30000L);
                        r7g r7gVar = z65Var.k;
                        r7gVar.getClass();
                        int i3 = 0;
                        es2 es2Var = new es2("ConnectThread", r7gVar, 3, 0 == true ? 1 : 0);
                        mi4 mi4Var2 = r7gVar.d;
                        if (mi4Var2 != null) {
                            ArrayList arrayList = (ArrayList) mi4Var2.I();
                            int size = arrayList.size();
                            while (i3 < size) {
                                Object obj3 = arrayList.get(i3);
                                i3++;
                                y65 y65Var2 = (y65) obj3;
                                try {
                                    try {
                                        y65Var2.getClass();
                                    } catch (Throwable unused) {
                                    }
                                } catch (Throwable unused2) {
                                    y65Var2.getClass();
                                }
                            }
                        }
                        es2Var.start();
                    } catch (Exception e) {
                        z65Var.f("could not open websocket: ".concat(e.getClass().getSimpleName()));
                    }
                }
            });
        }
    }

    public final void f(String str) {
        if (this.d) {
            a();
            int i = this.j;
            this.j = i + 1;
            long min = Math.min(30000L, 1000 << Math.min(i, 5)) + ((long) (Math.random() * 500.0d));
            d(str + "; retrying in " + min + " ms");
            pm.i3(this.m, min);
        }
    }

    public final void g(String str) {
        d("send -> " + str);
        r7g r7gVar = this.k;
        r7gVar.getClass();
        v7g v7gVar = new v7g();
        v7gVar.a = true;
        v7gVar.e = 1;
        if (str == null || str.length() == 0) {
            v7gVar.g = null;
        } else {
            v7gVar.c(gh7.a(str));
        }
        r7gVar.g(v7gVar);
    }

    public final void h() {
        if (this.d) {
            d("stopping");
            this.d = false;
            a();
        }
    }
}
