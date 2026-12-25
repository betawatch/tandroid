// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zjb {
    public boolean a;
    public String b;
    public long c;
    public sn1 d;
    public sn1 e;
    public String f;
    public String g;
    public boolean h;
    public final byte i;
    public final String j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;

    /* JADX WARN: Multi-variable type inference failed */
    public zjb(String str, int i) {
        this.j = str;
        this.i = i;
    }

    public final void a(int i, int i2, int i3, uwc uwcVar) {
        if (this.k) {
            return;
        }
        this.k = true;
        TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = new TLMethod_stats_loadAsyncGraph();
        tLMethod_stats_loadAsyncGraph.token = this.f;
        ConnectionsManager.getInstance(i).bindRequestToGuid(ConnectionsManager.getInstance(i).sendRequest(tLMethod_stats_loadAsyncGraph, new g3b(this, uwcVar, (byte) 7), null, null, 0, i3, 1, true), i2);
    }
}
