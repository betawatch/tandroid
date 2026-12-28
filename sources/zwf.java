// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class zwf {
    public int a;
    public long b;
    public long c;
    public long d;
    public String e;
    public String f;
    public int g;
    public int h;
    public long i;
    public iqb j;
    public boolean k;
    public String l;
    public qzc m;
    public byte n;
    public boolean o;
    public boolean p;
    public TLObject q;
    public long r;

    /* JADX WARN: Multi-variable type inference failed */
    public static zwf b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, iqb iqbVar, boolean z, String str3, qzc qzcVar, int i4, boolean z2, boolean z3) {
        zwf zwfVar = new zwf();
        zwfVar.a = i;
        zwfVar.b = j;
        zwfVar.c = j2;
        zwfVar.e = str;
        zwfVar.f = str2;
        zwfVar.g = i2;
        zwfVar.h = i3;
        zwfVar.i = j3;
        zwfVar.j = iqbVar;
        zwfVar.k = z;
        zwfVar.l = str3;
        zwfVar.m = qzcVar;
        zwfVar.n = i4;
        zwfVar.o = z2;
        zwfVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                zwfVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                zwfVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return zwfVar;
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        return zwfVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zwf)) {
            return false;
        }
        zwf zwfVar = (zwf) obj;
        if (this.a != zwfVar.a || this.b != zwfVar.b || this.c != zwfVar.c || !TextUtils.equals(this.f, zwfVar.f) || this.g != zwfVar.g || this.h != zwfVar.h) {
            return false;
        }
        iqb iqbVar = this.j;
        long j = iqbVar == null ? 0L : iqbVar.id;
        iqb iqbVar2 = zwfVar.j;
        if (j != (iqbVar2 == null ? 0L : iqbVar2.id) || this.k != zwfVar.k || !TextUtils.equals(this.l, zwfVar.l)) {
            return false;
        }
        qzc qzcVar = this.m;
        long j2 = qzcVar == null ? 0L : qzcVar.id;
        qzc qzcVar2 = zwfVar.m;
        return j2 == (qzcVar2 != null ? qzcVar2.id : 0L) && this.n == zwfVar.n;
    }
}
