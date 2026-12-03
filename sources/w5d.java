// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class w5d {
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
    public static w5d b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        w5d w5dVar = new w5d();
        w5dVar.a = i;
        w5dVar.b = j;
        w5dVar.c = j2;
        w5dVar.e = str;
        w5dVar.f = str2;
        w5dVar.g = i2;
        w5dVar.h = i3;
        w5dVar.i = j3;
        w5dVar.j = botApp;
        w5dVar.k = z;
        w5dVar.l = str3;
        w5dVar.m = user;
        w5dVar.n = i4;
        w5dVar.o = z2;
        w5dVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                w5dVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                w5dVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return w5dVar;
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        return w5dVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w5d)) {
            return false;
        }
        w5d w5dVar = (w5d) obj;
        if (this.a != w5dVar.a || this.b != w5dVar.b || this.c != w5dVar.c || !TextUtils.equals(this.f, w5dVar.f) || this.g != w5dVar.g || this.h != w5dVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = w5dVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != w5dVar.k || !TextUtils.equals(this.l, w5dVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = w5dVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == w5dVar.n;
    }
}
