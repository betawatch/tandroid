// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zd9 {
    public final int a;
    public final p5c b;
    public final int c;
    public final byte[] d;
    public final qy8 e;
    public final d8f f;
    public String g;
    public boolean h;
    public boolean i;
    public final ArrayList j = new ArrayList();

    public zd9(int i, p5c p5cVar, int i2, byte[] bArr, qy8 qy8Var, d8f d8fVar) {
        this.a = i;
        this.b = p5cVar;
        this.c = i2;
        this.d = bArr;
        this.e = qy8Var;
        this.f = d8fVar;
    }

    public final void a() {
        if (this.h || this.i) {
            return;
        }
        byte b = 1;
        this.i = true;
        mzd mzdVar = new mzd();
        String str = this.g;
        mzdVar.limit = str != null ? 10 : 15;
        mzdVar.peer = this.b;
        mzdVar.id = this.c;
        mzdVar.option = this.d;
        mzdVar.offset = str;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(mzdVar, new lc((byte) 0), new ud9(this, b));
    }
}
