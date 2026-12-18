// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x78 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_textWithEntities e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ f6c h;
    public final /* synthetic */ yvc n;
    public final /* synthetic */ d51 r;
    public final /* synthetic */ Runnable s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ bb9 x;
    public final /* synthetic */ h9b y;

    public /* synthetic */ x78(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, f6c f6cVar, yvc yvcVar, d51 d51Var, Runnable runnable, Runnable runnable2, bb9 bb9Var, h9b h9bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = f6cVar;
        this.n = yvcVar;
        this.r = d51Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = bb9Var;
        this.y = h9bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j88.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
