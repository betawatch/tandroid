// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class x4d {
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
    public static x4d b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        x4d x4dVar = new x4d();
        x4dVar.a = i;
        x4dVar.b = j;
        x4dVar.c = j2;
        x4dVar.e = str;
        x4dVar.f = str2;
        x4dVar.g = i2;
        x4dVar.h = i3;
        x4dVar.i = j3;
        x4dVar.j = botApp;
        x4dVar.k = z;
        x4dVar.l = str3;
        x4dVar.m = user;
        x4dVar.n = i4;
        x4dVar.o = z2;
        x4dVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                x4dVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                x4dVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return x4dVar;
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        return x4dVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x4d)) {
            return false;
        }
        x4d x4dVar = (x4d) obj;
        if (this.a != x4dVar.a || this.b != x4dVar.b || this.c != x4dVar.c || !TextUtils.equals(this.f, x4dVar.f) || this.g != x4dVar.g || this.h != x4dVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = x4dVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != x4dVar.k || !TextUtils.equals(this.l, x4dVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = x4dVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == x4dVar.n;
    }
}
