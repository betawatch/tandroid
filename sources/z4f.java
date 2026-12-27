// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class z4f {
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
    public static z4f b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        z4f z4fVar = new z4f();
        z4fVar.a = i;
        z4fVar.b = j;
        z4fVar.c = j2;
        z4fVar.e = str;
        z4fVar.f = str2;
        z4fVar.g = i2;
        z4fVar.h = i3;
        z4fVar.i = j3;
        z4fVar.j = botApp;
        z4fVar.k = z;
        z4fVar.l = str3;
        z4fVar.m = user;
        z4fVar.n = i4;
        z4fVar.o = z2;
        z4fVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                z4fVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                z4fVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return z4fVar;
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        return z4fVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z4f)) {
            return false;
        }
        z4f z4fVar = (z4f) obj;
        if (this.a != z4fVar.a || this.b != z4fVar.b || this.c != z4fVar.c || !TextUtils.equals(this.f, z4fVar.f) || this.g != z4fVar.g || this.h != z4fVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = z4fVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != z4fVar.k || !TextUtils.equals(this.l, z4fVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = z4fVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == z4fVar.n;
    }
}
