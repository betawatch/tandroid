// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class x5d {
    public int a;
    public long b;
    public long c;
    public long d;
    public String e;
    public String f;
    public int g;
    public int h;
    public long i;
    public TLRPC.BotApp j;
    public boolean k;
    public String l;
    public TLRPC.User m;
    public byte n;
    public boolean o;
    public boolean p;
    public TLObject q;
    public long r;

    /* JADX WARN: Multi-variable type inference failed */
    public static x5d b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        x5d x5dVar = new x5d();
        x5dVar.a = i;
        x5dVar.b = j;
        x5dVar.c = j2;
        x5dVar.e = str;
        x5dVar.f = str2;
        x5dVar.g = i2;
        x5dVar.h = i3;
        x5dVar.i = j3;
        x5dVar.j = botApp;
        x5dVar.k = z;
        x5dVar.l = str3;
        x5dVar.m = user;
        x5dVar.n = i4;
        x5dVar.o = z2;
        x5dVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                x5dVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                x5dVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return x5dVar;
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        return x5dVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x5d)) {
            return false;
        }
        x5d x5dVar = (x5d) obj;
        if (this.a != x5dVar.a || this.b != x5dVar.b || this.c != x5dVar.c || !TextUtils.equals(this.f, x5dVar.f) || this.g != x5dVar.g || this.h != x5dVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = x5dVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != x5dVar.k || !TextUtils.equals(this.l, x5dVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = x5dVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == x5dVar.n;
    }
}
