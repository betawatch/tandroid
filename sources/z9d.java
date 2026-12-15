// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class z9d {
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
    public static z9d b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        z9d z9dVar = new z9d();
        z9dVar.a = i;
        z9dVar.b = j;
        z9dVar.c = j2;
        z9dVar.e = str;
        z9dVar.f = str2;
        z9dVar.g = i2;
        z9dVar.h = i3;
        z9dVar.i = j3;
        z9dVar.j = botApp;
        z9dVar.k = z;
        z9dVar.l = str3;
        z9dVar.m = user;
        z9dVar.n = i4;
        z9dVar.o = z2;
        z9dVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                z9dVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                z9dVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return z9dVar;
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        return z9dVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z9d)) {
            return false;
        }
        z9d z9dVar = (z9d) obj;
        if (this.a != z9dVar.a || this.b != z9dVar.b || this.c != z9dVar.c || !TextUtils.equals(this.f, z9dVar.f) || this.g != z9dVar.g || this.h != z9dVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = z9dVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != z9dVar.k || !TextUtils.equals(this.l, z9dVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = z9dVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == z9dVar.n;
    }
}
