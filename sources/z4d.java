// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class z4d {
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
    public static z4d b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        z4d z4dVar = new z4d();
        z4dVar.a = i;
        z4dVar.b = j;
        z4dVar.c = j2;
        z4dVar.e = str;
        z4dVar.f = str2;
        z4dVar.g = i2;
        z4dVar.h = i3;
        z4dVar.i = j3;
        z4dVar.j = botApp;
        z4dVar.k = z;
        z4dVar.l = str3;
        z4dVar.m = user;
        z4dVar.n = i4;
        z4dVar.o = z2;
        z4dVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                z4dVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                z4dVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return z4dVar;
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        return z4dVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z4d)) {
            return false;
        }
        z4d z4dVar = (z4d) obj;
        if (this.a != z4dVar.a || this.b != z4dVar.b || this.c != z4dVar.c || !TextUtils.equals(this.f, z4dVar.f) || this.g != z4dVar.g || this.h != z4dVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = z4dVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != z4dVar.k || !TextUtils.equals(this.l, z4dVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = z4dVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == z4dVar.n;
    }
}
